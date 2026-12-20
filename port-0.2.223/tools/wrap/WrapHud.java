import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;

/**
 * Puts a try/catch around the Dark Glass trainer bar's per-frame draw, so an error in the HUD (trainer bar, minimap,
 * encounters drawer, tracker) can no longer close the game.
 *
 * usage: java -cp asm.jar:. WrapHud in.jar out.jar
 *
 * z/g/dc.a(ShapeRenderer, SpriteBatch, BitmapFont, OrthographicCamera) is renamed dgRenderUnsafe and a new a(...) calls
 * it inside try/catch. On a Throwable the wrapper drops the half-built draw list (dc.i = null; a fresh one is made next
 * frame), hands the error to com.monmmo.darkglass.DarkGlassSafety.hudFailed (ends an open batch, writes a report once)
 * and clears the HUD and minimap click areas.
 *
 * The HUD's input processor (z/g/HudLayout$1, first in the game's InputMultiplexer, so it sees every click and scroll)
 * gets the same treatment: each of its touch/mouse/scroll handlers runs inside try/catch and answers "not handled" on
 * an error, so the game still gets the event. Every other class and method is copied byte for byte.
 */
public class WrapHud {
    static final String DC = "com/monmmo/client/z/g/dc";
    static final String NAME = "a";
    static final String DESC = "(Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/g2d/BitmapFont;Lcom/badlogic/gdx/graphics/OrthographicCamera;)V";
    static final String SAFE = "com/monmmo/darkglass/DarkGlassSafety";
    static final String INPUT = "com/monmmo/client/z/g/HudLayout$1";
    static final java.util.Set<String> INPUT_METHODS = new java.util.HashSet<>(java.util.Arrays.asList(
            "touchDown", "touchDragged", "touchUp", "touchCancelled", "mouseMoved", "scrolled", "keyDown", "keyUp", "keyTyped"));

    public static void main(String[] args) throws Exception {
        try (ZipInputStream in = new ZipInputStream(new FileInputStream(args[0]));
             ZipOutputStream out = new ZipOutputStream(new FileOutputStream(args[1]))) {
            ZipEntry e;
            int done = 0, inputDone = 0;
            while ((e = in.getNextEntry()) != null) {
                byte[] data = in.readAllBytes();
                if (e.getName().equals(DC + ".class")) {
                    data = wrap(data);
                    done++;
                } else if (e.getName().equals(INPUT + ".class")) {
                    data = wrapInput(data);
                    inputDone++;
                }
                ZipEntry o = new ZipEntry(e.getName());
                o.setTime(e.getTime());
                out.putNextEntry(o);
                out.write(data);
                out.closeEntry();
            }
            if (done != 1) throw new IllegalStateException(DC + " not found");
            if (inputDone != 1) throw new IllegalStateException(INPUT + " not found");
        }
        System.out.println("wrapped " + DC + "." + NAME + DESC);
    }

    static byte[] wrap(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, 0);
        final boolean[] found = {false};
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exc) {
                if (name.equals(NAME) && desc.equals(DESC)) {
                    if (found[0]) throw new IllegalStateException("two targets");
                    found[0] = true;
                    return super.visitMethod((access & ~(Opcodes.ACC_PUBLIC | Opcodes.ACC_PROTECTED)) | Opcodes.ACC_PRIVATE, "dgRenderUnsafe", desc, sig, exc);
                }
                if (name.equals("dgRenderUnsafe")) throw new IllegalStateException("already wrapped");
                return super.visitMethod(access, name, desc, sig, exc);
            }

            @Override
            public void visitEnd() {
                if (!found[0]) throw new IllegalStateException("target method missing");
                MethodVisitor mv = super.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL, NAME, DESC, null, null);
                mv.visitCode();
                Label start = new Label(), end = new Label(), handler = new Label();
                mv.visitTryCatchBlock(start, end, handler, "java/lang/Throwable");
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, SAFE, "install", "()V", false);
                mv.visitLabel(start);
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                for (int i = 1; i <= 4; i++) mv.visitVarInsn(Opcodes.ALOAD, i);
                mv.visitMethodInsn(Opcodes.INVOKESPECIAL, DC, "dgRenderUnsafe", DESC, false);
                mv.visitInsn(Opcodes.RETURN);
                mv.visitLabel(end);
                mv.visitLabel(handler);
                mv.visitFrame(Opcodes.F_FULL, 5, new Object[]{DC, "com/badlogic/gdx/graphics/glutils/ShapeRenderer",
                        "com/badlogic/gdx/graphics/g2d/SpriteBatch", "com/badlogic/gdx/graphics/g2d/BitmapFont",
                        "com/badlogic/gdx/graphics/OrthographicCamera"}, 1, new Object[]{"java/lang/Throwable"});
                mv.visitVarInsn(Opcodes.ASTORE, 5);
                mv.visitVarInsn(Opcodes.ALOAD, 0);
                mv.visitInsn(Opcodes.ACONST_NULL);
                mv.visitFieldInsn(Opcodes.PUTFIELD, DC, "i", "Lcom/monmmo/client/z/l;");
                mv.visitLdcInsn("trainer bar / minimap HUD");
                mv.visitVarInsn(Opcodes.ALOAD, 5);
                mv.visitVarInsn(Opcodes.ALOAD, 1);
                mv.visitVarInsn(Opcodes.ALOAD, 2);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, SAFE, "hudFailed",
                        "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;)V", false);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, DC, "clearHudBounds", "()V", false);
                mv.visitMethodInsn(Opcodes.INVOKESTATIC, "com/monmmo/client/z/g/MinimapWidget", "clearActiveBounds", "()V", false);
                mv.visitInsn(Opcodes.RETURN);
                mv.visitMaxs(5, 6);
                mv.visitEnd();
                super.visitEnd();
            }
        }, 0);
        return cw.toByteArray();
    }

    static byte[] wrapInput(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, 0);
        final java.util.List<String[]> wrapped = new java.util.ArrayList<>();
        cr.accept(new ClassVisitor(Opcodes.ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exc) {
                if ((access & Opcodes.ACC_PUBLIC) != 0 && INPUT_METHODS.contains(name) && desc.endsWith(")Z")) {
                    wrapped.add(new String[]{name, desc});
                    return super.visitMethod((access & ~Opcodes.ACC_PUBLIC) | Opcodes.ACC_PRIVATE, name + "$dgUnsafe", desc, sig, exc);
                }
                return super.visitMethod(access, name, desc, sig, exc);
            }

            @Override
            public void visitEnd() {
                if (wrapped.isEmpty()) throw new IllegalStateException("no input handlers in " + INPUT);
                for (String[] w : wrapped) {
                    String name = w[0], desc = w[1];
                    Type[] args = Type.getArgumentTypes(desc);
                    MethodVisitor mv = super.visitMethod(Opcodes.ACC_PUBLIC, name, desc, null, null);
                    mv.visitCode();
                    Label start = new Label(), end = new Label(), handler = new Label();
                    mv.visitTryCatchBlock(start, end, handler, "java/lang/Throwable");
                    mv.visitLabel(start);
                    mv.visitVarInsn(Opcodes.ALOAD, 0);
                    int slot = 1;
                    Object[] locals = new Object[args.length + 1];
                    locals[0] = INPUT;
                    for (int i = 0; i < args.length; i++) {
                        mv.visitVarInsn(args[i].getOpcode(Opcodes.ILOAD), slot);
                        slot += args[i].getSize();
                        switch (args[i].getSort()) {
                            case Type.FLOAT: locals[i + 1] = Opcodes.FLOAT; break;
                            case Type.INT: case Type.BOOLEAN: case Type.CHAR: case Type.SHORT: case Type.BYTE: locals[i + 1] = Opcodes.INTEGER; break;
                            default: throw new IllegalStateException("unexpected argument in " + name + desc);
                        }
                    }
                    mv.visitMethodInsn(Opcodes.INVOKESPECIAL, INPUT, name + "$dgUnsafe", desc, false);
                    mv.visitInsn(Opcodes.IRETURN);
                    mv.visitLabel(end);
                    mv.visitLabel(handler);
                    mv.visitFrame(Opcodes.F_FULL, locals.length, locals, 1, new Object[]{"java/lang/Throwable"});
                    mv.visitVarInsn(Opcodes.ASTORE, slot);
                    mv.visitLdcInsn("HUD input handler (" + name + ")");
                    mv.visitVarInsn(Opcodes.ALOAD, slot);
                    mv.visitInsn(Opcodes.ACONST_NULL);
                    mv.visitInsn(Opcodes.ACONST_NULL);
                    mv.visitMethodInsn(Opcodes.INVOKESTATIC, SAFE, "hudFailed",
                            "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;)V", false);
                    mv.visitInsn(Opcodes.ICONST_0);
                    mv.visitInsn(Opcodes.IRETURN);
                    mv.visitMaxs(Math.max(4, slot + 1), slot + 1);
                    mv.visitEnd();
                }
                super.visitEnd();
            }
        }, 0);
        System.out.println("wrapped " + INPUT + ": " + wrapped.size() + " handlers");
        return cw.toByteArray();
    }
}
