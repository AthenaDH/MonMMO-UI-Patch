ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.b:Lcom/monmmo/client/ah/ll;
INVOKEVIRTUAL com/monmmo/client/ah/ll.b()Ljava/util/List;
ILOAD 4
INVOKESTATIC kotlin/collections/CollectionsKt.getOrNull(Ljava/util/List;I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/lm
ASTORE 13
ALOAD 13
IFNONNULL L0
ICONST_0
IRETURN
L0:
ALOAD 13
ASTORE 14
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.h:Lcom/monmmo/client/af/h/fy;
INVOKEVIRTUAL com/monmmo/client/af/h/fy.c()F
FSTORE 15
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
IFLT L1
ICONST_1
GOTO L2
L1:
ICONST_0
L2:
ISTORE 16
ILOAD 16
IFNE L3
ALOAD 2
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;)Z
IFEQ L3
ICONST_1
GOTO L4
L3:
ICONST_0
L4:
ISTORE 17
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L5
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
IFGT L5
ICONST_1
GOTO L6
L5:
ICONST_0
L6:
ISTORE 18
GETSTATIC com/monmmo/client/af/h/cf.a:Lcom/monmmo/client/af/h/cf;
ALOAD 1
ALOAD 2
ALOAD 3
ILOAD 17
ILOAD 16
IFEQ L7
ILOAD 4
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
IF_ICMPNE L7
ICONST_1
GOTO L8
L7:
ICONST_0
L8:
ILOAD 18
ILOAD 16
IFEQ L9
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.i()I
ILOAD 4
IF_ICMPNE L9
ILOAD 4
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
IF_ICMPEQ L9
ICONST_1
GOTO L10
L9:
ICONST_0
L10:
INVOKEVIRTUAL com/monmmo/client/af/h/cf.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;ZZZZ)V
NEW com/monmmo/client/af/m/a
DUP
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 3.0f
FLOAD 15
FMUL
FADD
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 3.0f
FLOAD 15
FMUL
FADD
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 6.0f
FLOAD 15
FMUL
FSUB
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 6.0f
FLOAD 15
FMUL
FSUB
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 19
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.i:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 20
NEW com/monmmo/client/af/m/a
DUP
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 15
FADD
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 0
LDC 7.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 21
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L11
FCONST_0
GOTO L12
L11:
ALOAD 1
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
LDC 5.0f
FLOAD 15
FMUL
FADD
L12:
FSTORE 22
NEW com/monmmo/client/af/m/a
DUP
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 21
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FCONST_2
FLOAD 15
FMUL
FADD
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 22
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 23
NEW com/monmmo/client/af/m/a
DUP
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 24
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 6.0f
FLOAD 15
FMUL
FADD
INVOKESTATIC java/lang/Math.min(FF)F
LDC 6.0f
FLOAD 15
FMUL
FADD
FCONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 25
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 25
FSUB
FCONST_2
FDIV
FADD
FSTORE 26
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 25
FSUB
FCONST_2
FDIV
FADD
LDC 3.0f
FLOAD 15
FMUL
FADD
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 4.0f
FLOAD 15
FMUL
FSUB
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 27
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
ICONST_0
ICONST_2
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/m.a(Lcom/monmmo/client/af/m;IZILjava/lang/Object;)Lcom/badlogic/gdx/graphics/Texture;
FLOAD 26
FLOAD 27
FLOAD 25
FLOAD 25
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/ah/lm;)Z
IFEQ L13
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
ICONST_0
ICONST_2
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/m.a(Lcom/monmmo/client/af/m;IZILjava/lang/Object;)Lcom/badlogic/gdx/graphics/Texture;
FLOAD 26
FLOAD 27
FLOAD 25
FLOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Texture;FFFF)V
L13:
GETSTATIC com/monmmo/client/af/m/z.a:Lcom/monmmo/client/af/m/z$b;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.i()I
INVOKEVIRTUAL com/monmmo/client/af/m/z$b.a(I)Ljava/lang/String;
DUP
ASTORE 12
IFNONNULL P16
ILOAD 18
IFEQ L14
LDC "FNT"
GOTO L15
L14:
ACONST_NULL
L15:
ASTORE 12
P16:
ALOAD 12
ASTORE 28
FLOAD 20
LDC 0.8f
FMUL
FSTORE 29
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FCONST_2
FLOAD 15
FMUL
FSUB
FSTORE 30
ALOAD 28
IFNULL L16
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L16
GETSTATIC com/monmmo/client/af/h/cf.a:Lcom/monmmo/client/af/h/cf;
ALOAD 1
ALOAD 2
ALOAD 28
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FCONST_2
FLOAD 15
FMUL
FADD
FLOAD 30
FLOAD 29
FLOAD 15
INVOKEVIRTUAL com/monmmo/client/af/h/cf.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Ljava/lang/String;FFFF)F
POP
FLOAD 30
ALOAD 1
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
LDC 8.0f
FLOAD 15
FMUL
FADD
FSUB
FSTORE 30
L16:
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.o()Z
IFEQ L17
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 4.0f
FLOAD 15
FMUL
FADD
FLOAD 30
ALOAD 1
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
LDC 0.2f
FMUL
FSUB
FLOAD 20
ACONST_NULL
ACONST_NULL
BIPUSH 48
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;FFFLcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;ILjava/lang/Object;)V
L17:
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
IFEQ L20
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L20
ALOAD 0
LDC 20.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 11
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
INVOKEVIRTUAL com/monmmo/client/af/m.m(I)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 31
ALOAD 31
IFNONNULL L18
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
INVOKEVIRTUAL com/monmmo/client/af/m.d()Lcom/monmmo/client/af/x;
LDC "party/marker-item"
INVOKEVIRTUAL com/monmmo/client/af/x.b(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 31
L18:
ALOAD 31
ASTORE 10
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 11
FSUB
FCONST_2
FLOAD 15
FMUL
FSUB
FSTORE 32
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 11
FSUB
FCONST_2
FLOAD 15
FMUL
FSUB
FSTORE 33
ALOAD 10
IFNULL L19
ALOAD 1
ALOAD 10
CHECKCAST com/badlogic/gdx/graphics/Texture
FLOAD 32
FLOAD 33
FLOAD 11
FLOAD 11
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GOTO L20
L19:
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
FLOAD 32
FLOAD 11
LDC 4.0f
FDIV
FADD
FLOAD 33
FLOAD 11
LDC 4.0f
FDIV
FADD
FLOAD 11
FCONST_2
FDIV
FLOAD 11
FCONST_2
FDIV
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
L20:
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L21
ILOAD 17
IRETURN
L21:
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2
FLOAD 15
FMUL
FADD
ALOAD 1
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD
FSTORE 11
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.g()I
INVOKEDYNAMIC makeConcatWithConstants(I)Ljava/lang/String;[Lv ]
ASTORE 10
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
ALOAD 10
CHECKCAST java/lang/String
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 11
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m.c(Lcom/monmmo/client/ah/lm;)I
ISTORE 31
ALOAD 0
ILOAD 31
INVOKEVIRTUAL com/monmmo/client/af/h/ci.h(I)Ljava/lang/String;
ASTORE 32
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FSTORE 33
ALOAD 32
INVOKEINTERFACE java/lang/CharSequence.length()I
IFLE L26
ALOAD 1
ALOAD 32
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSTORE 9
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ILOAD 31
IFNE L24
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.n()Lcom/badlogic/gdx/graphics/Color;
GOTO L25
L24:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.o()Lcom/badlogic/gdx/graphics/Color;
L25:
ALOAD 32
FLOAD 33
FLOAD 9
FSUB
FLOAD 11
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 33
FLOAD 9
LDC 3.0f
FLOAD 15
FMUL
FADD
FSUB
FSTORE 33
L26:
FLOAD 33
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 1
ALOAD 10
CHECKCAST java/lang/String
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FADD
LDC 5.0f
FLOAD 15
FMUL
FADD
DUP
FSTORE 9
FSUB
DUP
FSTORE 8
FCONST_0
FCMPL
IFLE L27
ALOAD 1
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m.a(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
DUP
ASTORE 6
CHECKCAST java/lang/String
FLOAD 8
FLOAD 20
FLOAD 8
FMUL
ALOAD 1
ALOAD 6
CHECKCAST java/lang/String
FLOAD 20
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FDIV
FLOAD 20
LDC 0.8f
FMUL
FLOAD 20
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(FFF)F
DUP
FSTORE 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
DUP
ASTORE 7
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FLOAD 8
LDC 0.5f
FADD
FCMPG
IFGT L27
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
ALOAD 7
FLOAD 9
FLOAD 11
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L27:
GETSTATIC com/monmmo/client/af/h/cf.a:Lcom/monmmo/client/af/h/cf;
ALOAD 1
ALOAD 2
ALOAD 21
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m.f(Lcom/monmmo/client/ah/lm;)Ljava/lang/Integer;
DUP
ASTORE 6
IFNULL L28
ALOAD 6
CHECKCAST java/lang/Integer
INVOKEVIRTUAL java/lang/Integer.intValue()I
IFLE L28
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
I2F
ALOAD 6
CHECKCAST java/lang/Integer
INVOKEVIRTUAL java/lang/Integer.intValue()I
I2F
FDIV
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
GOTO L29
L28:
ACONST_NULL
L29:
FLOAD 15
INVOKEVIRTUAL com/monmmo/client/af/h/cf.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/Float;F)V
ILOAD 17
IRETURN
