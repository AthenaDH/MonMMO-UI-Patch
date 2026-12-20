import java.nio.file.*;
import java.lang.classfile.*;
public class OverlayRows {
 public static void main(String[] args)throws Exception {
  var cf=ClassFile.of();var stock=cf.parse(Files.readAllBytes(Path.of(args[0])));var row=cf.parse(Files.readAllBytes(Path.of(args[1])));
  var method=row.methods().stream().filter(m->m.methodName().equalsString("a")&&(m.methodType().stringValue().contains("ZZ")||m.methodType().stringValue().contains("FFZ"))).findFirst().orElseThrow();
  int[] count={0};byte[] out=cf.transformClass(stock,(builder,element)->{
   if(element instanceof MethodModel m&&m.methodName().equalsString("a")&&m.methodType().equalsString(method.methodType().stringValue())) {builder.with(method);count[0]++;}else builder.with(element);
  });
  if(count[0]!=1)throw new IllegalStateException("Expected 1 row method, got "+count[0]);
  Path dest=Path.of(args[2]);Files.createDirectories(dest.getParent());Files.write(dest,out);System.out.println(stock.thisClass().asInternalName()+" replaced "+method.methodType().stringValue());
 }
}
