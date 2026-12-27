ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.b:Lcom/monmmo/client/ah/ll;
INVOKEVIRTUAL com/monmmo/client/ah/ll.b()Ljava/util/List;
ILOAD 3
INVOKESTATIC kotlin/collections/CollectionsKt.getOrNull(Ljava/util/List;I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/lm
ASTORE 5
ALOAD 5
IFNONNULL L0
RETURN
L0:
ALOAD 5
ASTORE 6
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
IFLT L1
ICONST_1
GOTO L2
L1:
ICONST_0
L2:
ISTORE 7
ILOAD 7
IFEQ L3
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.i()I
ILOAD 3
IF_ICMPNE L3
ILOAD 3
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
IF_ICMPEQ L3
ICONST_1
GOTO L4
L3:
ICONST_0
L4:
DUP
ISTORE 4
ISTORE 8
ILOAD 3
IFNE P5
ILOAD 7
IFNE P5
ICONST_1
GOTO P6
P5:
ICONST_0
P6:
ISTORE 9
ILOAD 7
IFEQ P7
ILOAD 3
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
IF_ICMPNE P7
ICONST_1
GOTO P8
P7:
ICONST_0
P8:
ISTORE 10
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE P9
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
IFGT P9
ICONST_1
GOTO P10
P9:
ICONST_0
P10:
ISTORE 11
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.o()Z
IFEQ P11
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE P11
ICONST_1
GOTO P12
P11:
ICONST_0
P12:
ISTORE 12
ILOAD 12
IFEQ P13
LDC 0.5f
LDC 0.5f
INVOKESTATIC java/lang/System.currentTimeMillis()J
LDC 60000l
LREM
L2D
LDC 0.0045d
DMUL
ILOAD 3
I2D
LDC 1.1d
DMUL
DADD
INVOKESTATIC java/lang/Math.sin(D)D
D2F
FMUL
FADD
GOTO P14
P13:
FCONST_0
P14:
FSTORE 13
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.B()Lkotlin/Pair;
ASTORE 14
ILOAD 7
IFNE P15
ALOAD 14
IFNULL P15
ALOAD 2
ALOAD 14
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
ALOAD 14
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
INVOKEVIRTUAL com/monmmo/client/af/m/a.a(FF)Z
IFEQ P15
ICONST_1
GOTO P16
P15:
ICONST_0
P16:
ISTORE 15
ILOAD 9
IFNE P17
ILOAD 10
IFNE P17
ILOAD 4
IFEQ P18
P17:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.243f
LDC 0.192f
LDC 0.408f
LDC 0.92f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P22
P18:
ILOAD 11
IFEQ P19
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.18f
LDC 0.11f
LDC 0.165f
LDC 0.9f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P22
P19:
ILOAD 12
IFEQ P20
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.155f
LDC 0.04f
FLOAD 13
FMUL
FADD
LDC 0.14f
LDC 0.03f
FLOAD 13
FMUL
FADD
LDC 0.185f
LDC 0.93f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P22
P20:
ILOAD 15
IFEQ P21
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.133f
LDC 0.153f
LDC 0.267f
LDC 0.92f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P22
P21:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.082f
LDC 0.098f
LDC 0.18f
LDC 0.9f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
P22:
ASTORE 16
ILOAD 12
IFEQ P25
ILOAD 11
IFNE P25
ILOAD 9
IFNE P23
ILOAD 10
IFNE P23
ILOAD 4
IFEQ P24
P23:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.95f
LDC 0.78f
LDC 0.14f
FLOAD 13
FMUL
FADD
LDC 0.55f
LDC 0.25f
FLOAD 13
FMUL
FADD
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P30
P24:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
FCONST_1
LDC 0.84f
LDC 0.1f
FLOAD 13
FMUL
FADD
LDC 0.34f
LDC 0.18f
FLOAD 13
FMUL
FADD
LDC 0.9f
LDC 0.1f
FLOAD 13
FMUL
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P30
P25:
ILOAD 9
IFNE P26
ILOAD 10
IFNE P26
ILOAD 4
IFEQ P27
P26:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.741f
LDC 0.604f
FCONST_1
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P30
P27:
ILOAD 11
IFEQ P28
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.976f
LDC 0.502f
LDC 0.576f
LDC 0.9f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P30
P28:
ILOAD 15
IFEQ P29
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.62f
LDC 0.64f
LDC 0.8f
LDC 0.95f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
GOTO P30
P29:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.475f
LDC 0.498f
LDC 0.627f
LDC 0.85f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
P30:
ASTORE 17
LDC 12.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESTATIC java/lang/Math.min(FF)F
LDC 0.25f
FMUL
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FSTORE 18
ILOAD 12
IFEQ P31
ALOAD 0
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 19
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
FCONST_1
LDC 0.84f
LDC 0.34f
LDC 0.08f
LDC 0.1f
FLOAD 13
FMUL
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
FCONST_1
LDC 0.85f
LDC 0.36f
LDC 0.28f
LDC 0.28f
FLOAD 13
FMUL
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 19
FSUB
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 19
FSUB
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 19
FCONST_2
FMUL
FADD
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 19
FCONST_2
FMUL
FADD
FLOAD 18
FLOAD 19
FADD
LDC 1.4f
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
P31:
ALOAD 1
ALOAD 16
ALOAD 17
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 18
ILOAD 12
IFEQ L5
LDC 1.55f
GOTO P33
L5:
LDC 1.3f
P33:
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 0
LDC 9.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 19
ALOAD 0
LDC 6.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 20
ALOAD 0
LDC 44.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 20
FCONST_2
FMUL
FSUB
INVOKESTATIC java/lang/Math.min(FF)F
LDC 16.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 21
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 19
FADD
FSTORE 22
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 21
FSUB
FCONST_2
FDIV
FADD
FSTORE 23
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.o()Z
INVOKEVIRTUAL com/monmmo/client/af/m.a(IZ)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 24
ILOAD 12
IFEQ P35
FLOAD 22
FLOAD 21
LDC 0.5f
FMUL
FADD
FSTORE 25
FLOAD 23
FLOAD 21
LDC 0.5f
FMUL
FADD
FSTORE 26
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
FCONST_1
LDC 0.86f
LDC 0.36f
LDC 0.16f
LDC 0.14f
FLOAD 13
FMUL
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
FCONST_1
LDC 0.88f
LDC 0.42f
LDC 0.35f
LDC 0.25f
FLOAD 13
FMUL
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
FLOAD 22
ALOAD 0
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
FLOAD 23
ALOAD 0
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
FLOAD 21
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FLOAD 21
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FLOAD 21
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
LDC 0.5f
FMUL
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
INVOKESTATIC java/lang/System.currentTimeMillis()J
LDC 60000l
LREM
L2D
LDC 0.0055d
DMUL
ILOAD 3
I2D
LDC 1.7d
DMUL
DADD
DSTORE 27
ICONST_0
ISTORE 29
P34:
ILOAD 29
ICONST_3
IF_ICMPGE P35
DLOAD 27
ILOAD 29
I2D
LDC 2.094d
DMUL
DADD
DSTORE 30
LDC 0.4f
LDC 0.6f
LDC 0.5f
LDC 0.5f
DLOAD 27
LDC 2.1d
DMUL
ILOAD 29
I2D
LDC 2.3d
DMUL
DADD
INVOKESTATIC java/lang/Math.sin(D)D
D2F
FMUL
FADD
FMUL
FADD
FSTORE 32
FLOAD 25
DLOAD 30
INVOKESTATIC java/lang/Math.cos(D)D
D2F
FLOAD 21
LDC 0.46f
FMUL
FMUL
FADD
FSTORE 33
FLOAD 26
DLOAD 30
INVOKESTATIC java/lang/Math.sin(D)D
D2F
FLOAD 21
LDC 0.44f
FMUL
FMUL
FADD
FSTORE 34
ALOAD 0
LDC 2.2f
LDC 1.1f
FLOAD 32
FMUL
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 35
ALOAD 0
LDC 1.2f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 36
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
FCONST_1
LDC 0.94f
LDC 0.52f
FLOAD 32
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ASTORE 37
ALOAD 1
ALOAD 37
FLOAD 33
FLOAD 35
FSUB
FLOAD 34
FLOAD 36
LDC 0.5f
FMUL
FSUB
FLOAD 35
FCONST_2
FMUL
FLOAD 36
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
ALOAD 1
ALOAD 37
FLOAD 33
FLOAD 36
LDC 0.5f
FMUL
FSUB
FLOAD 34
FLOAD 35
FSUB
FLOAD 36
FLOAD 35
FCONST_2
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
IINC 29 1
GOTO P34
P35:
ALOAD 1
ALOAD 24
FLOAD 22
FLOAD 23
FLOAD 21
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/ah/lm;)Z
IFEQ L7
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 1
ALOAD 24
FLOAD 22
FLOAD 23
FLOAD 21
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Texture;FFFF)V
L7:
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
IFEQ L8
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L8
ALOAD 0
ALOAD 1
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
FLOAD 22
FLOAD 23
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(Lcom/monmmo/client/af/l;IFFF)V
L8:
FLOAD 22
FLOAD 21
FADD
ALOAD 0
LDC 10.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 25
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
ALOAD 0
LDC 11.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
FSTORE 26
FLOAD 26
FLOAD 25
FSUB
LDC 20.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 27
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.i:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.G()F
FSTORE 28
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.i:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 29
ALOAD 1
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 0
LDC 3.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 30
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 20
FSUB
FLOAD 30
LDC 0.15f
FMUL
FSUB
FSTORE 31
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ P38
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.a(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
FLOAD 27
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 32
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 32
FLOAD 25
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 0.78f
FMUL
FADD
FCONST_2
FDIV
FADD
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
RETURN
P38:
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.g()I
INVOKEDYNAMIC makeConcatWithConstants(I)Ljava/lang/String;[Lv.]
ASTORE 32
ALOAD 1
ALOAD 32
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 0
LDC 6.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 33
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.c(Lcom/monmmo/client/ah/lm;)I
ISTORE 34
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
INVOKEVIRTUAL com/monmmo/client/af/m.d()Lcom/monmmo/client/af/x;
ALOAD 0
ILOAD 34
INVOKEVIRTUAL com/monmmo/client/af/h/ci.g(I)Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[party/gender/-glyph]
INVOKEVIRTUAL com/monmmo/client/af/x.b(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 35
ALOAD 35
IFNONNULL L9
ALOAD 0
ILOAD 34
INVOKEVIRTUAL com/monmmo/client/af/h/ci.h(I)Ljava/lang/String;
GOTO L10
L9:
LDC ""
L10:
ASTORE 36
ALOAD 1
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 0.78f
FMUL
FCONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 37
ALOAD 35
IFNULL L11
FLOAD 37
LDC 0.4375f
FMUL
GOTO L15
L11:
ALOAD 36
INVOKEINTERFACE java/lang/CharSequence.length()I
IFLE L14
ALOAD 1
ALOAD 36
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
GOTO L15
L14:
FCONST_0
L15:
FSTORE 38
FLOAD 27
FLOAD 33
FSUB
FLOAD 38
FCONST_0
FCMPL
IFLE L16
FLOAD 38
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
GOTO L17
L16:
FCONST_0
L17:
FSUB
LDC 20.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 39
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.a(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
FLOAD 39
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 40
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 40
FLOAD 25
FLOAD 31
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 25
ALOAD 1
ALOAD 40
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FADD
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 41
ALOAD 35
IFNULL L22
ALOAD 1
ALOAD 35
FLOAD 41
FLOAD 31
FLOAD 37
FSUB
FLOAD 38
FLOAD 37
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GOTO L26
L22:
ALOAD 36
INVOKEINTERFACE java/lang/CharSequence.length()I
IFLE L26
ALOAD 1
ALOAD 0
ILOAD 34
INVOKEVIRTUAL com/monmmo/client/af/h/ci.i(I)Lcom/badlogic/gdx/graphics/Color;
ALOAD 36
FLOAD 41
FLOAD 31
FLOAD 28
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L26:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ALOAD 32
FLOAD 26
FLOAD 31
ALOAD 0
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.c:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.f(Lcom/monmmo/client/ah/lm;)Ljava/lang/Integer;
ASTORE 42
ALOAD 42
IFNULL P48
ALOAD 42
INVOKEVIRTUAL java/lang/Integer.intValue()I
IFLE P48
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
ALOAD 42
INVOKEDYNAMIC makeConcatWithConstants(ILjava/lang/Integer;)Ljava/lang/String;[ / ]
GOTO P49
P48:
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
INVOKEDYNAMIC makeConcatWithConstants(I)Ljava/lang/String;[ / ?]
P49:
ASTORE 43
ALOAD 1
ALOAD 43
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSTORE 44
ALOAD 0
LDC 6.5f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 45
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 20
FADD
ALOAD 0
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 46
FLOAD 46
FLOAD 45
FADD
ALOAD 1
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FADD
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 47
GETSTATIC com/monmmo/client/af/m/z.a:Lcom/monmmo/client/af/m/z$b;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.i()I
INVOKEVIRTUAL com/monmmo/client/af/m/z$b.a(I)Ljava/lang/String;
ASTORE 48
ALOAD 48
IFNONNULL P50
ILOAD 11
IFEQ P50
LDC "FNT"
ASTORE 48
P50:
ALOAD 48
IFNULL P51
ALOAD 1
ALOAD 48
FLOAD 29
LDC 0.85f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 0
LDC 8.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 49
ALOAD 1
FLOAD 29
LDC 0.85f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 50
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.976f
LDC 0.502f
LDC 0.576f
LDC 0.25f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.976f
LDC 0.502f
LDC 0.576f
LDC 0.85f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
FLOAD 25
FLOAD 47
FLOAD 50
FSUB
ALOAD 0
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FLOAD 49
FLOAD 50
FLOAD 50
FCONST_2
FDIV
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 48
FLOAD 25
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FLOAD 47
ALOAD 0
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
FLOAD 29
LDC 0.85f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
GOTO P52
P51:
ILOAD 9
IFEQ P52
FLOAD 29
LDC 0.85f
FMUL
FSTORE 49
ALOAD 1
LDC "Following"
FLOAD 49
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 0
LDC 10.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 50
ALOAD 1
FLOAD 49
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 0
LDC 4.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FSTORE 51
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.18f
LDC 0.14f
LDC 0.32f
LDC 0.85f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.741f
LDC 0.604f
FCONST_1
LDC 0.75f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
FLOAD 25
FLOAD 47
FLOAD 51
FSUB
ALOAD 0
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FLOAD 50
FLOAD 51
FLOAD 51
FCONST_2
FDIV
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.i()Lcom/badlogic/gdx/graphics/Color;
LDC "Following"
FLOAD 25
ALOAD 0
LDC 5.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FADD
FLOAD 47
ALOAD 0
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
FLOAD 49
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
P52:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ALOAD 43
FLOAD 26
FLOAD 47
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 26
FLOAD 25
FSUB
FLOAD 44
FSUB
ALOAD 0
LDC 10.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSUB
LDC 36.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 49
NEW com/monmmo/client/af/m/a
DUP
FLOAD 25
FLOAD 46
FLOAD 49
FLOAD 45
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 50
ALOAD 0
ALOAD 1
ALOAD 50
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
ALOAD 42
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;ILjava/lang/Integer;)V
RETURN
