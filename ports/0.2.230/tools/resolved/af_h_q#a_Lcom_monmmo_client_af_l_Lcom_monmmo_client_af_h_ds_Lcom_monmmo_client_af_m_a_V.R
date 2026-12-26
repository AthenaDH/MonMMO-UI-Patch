ALOAD 0
GETFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
ASTORE 5
ALOAD 5
IFNONNULL L0
ALOAD 0
ASTORE 6
ICONST_0
ISTORE 7
ALOAD 6
ACONST_NULL
PUTFIELD com/monmmo/client/af/h/q.L:Lcom/monmmo/client/af/m/a;
RETURN
L0:
ALOAD 5
ASTORE 6
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.K:Lcom/monmmo/client/af/m/a;
ASTORE 7
ALOAD 7
IFNONNULL L1
ALOAD 0
ASTORE 8
ICONST_0
ISTORE 9
ALOAD 8
ACONST_NULL
PUTFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
ALOAD 8
ACONST_NULL
PUTFIELD com/monmmo/client/af/h/q.L:Lcom/monmmo/client/af/m/a;
RETURN
L1:
ALOAD 7
ASTORE 8
ALOAD 0
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/h/q$c;)Ljava/util/List;
ASTORE 9
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.n:Lcom/monmmo/client/af/h/at;
INVOKEVIRTUAL com/monmmo/client/af/h/at.a()Z
IFEQ N2
LDC 40.0f
ALOAD 0
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL
GOTO N3
N2:
ALOAD 0
ALOAD 1
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/q.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/ds;)F
N3:
FSTORE 11
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 4.0f
FSUB
FLOAD 11
FDIV
F2I
ICONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 12
ALOAD 9
INVOKEINTERFACE java/util/List.size()I
I2F
ILOAD 12
I2F
FDIV
F2D
INVOKESTATIC java/lang/Math.ceil(D)D
D2I
ALOAD 9
INVOKEINTERFACE java/util/List.size()I
BIPUSH 8
IF_ICMPLE L2
ICONST_2
GOTO L3
L2:
ICONST_1
L3:
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 13
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 110.0f
ALOAD 0
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL
FDIV
F2I
ICONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 14
ILOAD 13
ILOAD 14
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(II)I
ISTORE 15
ALOAD 9
INVOKEINTERFACE java/util/List.size()I
I2F
ILOAD 15
I2F
FDIV
F2D
INVOKESTATIC java/lang/Math.ceil(D)D
D2I
ICONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 16
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 150.0f
ALOAD 0
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL
INVOKESTATIC java/lang/Math.max(FF)F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ILOAD 15
I2F
FDIV
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FSTORE 17
FLOAD 17
ILOAD 15
I2F
FMUL
FSTORE 18
ILOAD 16
I2F
FLOAD 11
FMUL
LDC 4.0f
FADD
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FSTORE 19
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 18
FSUB
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(FFF)F
FSTORE 20
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 19
FSUB
FSTORE 21
FLOAD 21
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCMPG
IFGE L4
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FSTORE 21
L4:
FLOAD 21
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 19
FSUB
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(FFF)F
FSTORE 21
ALOAD 0
NEW com/monmmo/client/af/m/a
DUP
FLOAD 20
FLOAD 21
FLOAD 18
FLOAD 19
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
DUP
ASTORE 4
PUTFIELD com/monmmo/client/af/h/q.L:Lcom/monmmo/client/af/m/a;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
LDC 0.068f
LDC 0.084f
LDC 0.172f
LDC 0.96f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 8.0f
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
ALOAD 0
ALOAD 1
ALOAD 4
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 2
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ds.l()F
FCONST_2
FMUL
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/h/ds;F)Lcom/badlogic/gdx/graphics/Color;
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/badlogic/gdx/graphics/Color;F)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 4
INVOKEDYNAMIC invoke()Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$19(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; (6), (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 9
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 22
ICONST_0
ISTORE 23
L5:
ALOAD 22
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L10
ILOAD 23
IINC 23 1
ISTORE 24
ALOAD 22
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/q$b
ASTORE 25
ILOAD 24
ILOAD 16
IDIV
ISTORE 26
ILOAD 24
ILOAD 16
IREM
ISTORE 27
NEW com/monmmo/client/af/m/a
DUP
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ILOAD 26
I2F
FLOAD 17
FMUL
FADD
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FCONST_2
FSUB
ILOAD 27
ICONST_1
IADD
I2F
FLOAD 11
FMUL
FSUB
FLOAD 17
FLOAD 11
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 28
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 0.5f
FSUB
FCMPG
IFGE P6
GOTO L5
P6:
GETSTATIC com/monmmo/client/af/h/ej.a:Lcom/monmmo/client/af/h/ej;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 28
ALOAD 2
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/q$b.c()Z
INVOKEVIRTUAL com/monmmo/client/af/h/ej.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;Z)V
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 28
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.n:Lcom/monmmo/client/af/h/at;
INVOKEVIRTUAL com/monmmo/client/af/h/at.a()Z
IFEQ N8
LDC 12.0f
GOTO N9
N8:
LDC 6.0f
N9:
INVOKEVIRTUAL com/monmmo/client/af/h/bo.a(Lcom/monmmo/client/af/m/a;F)Lcom/monmmo/client/af/m/a;
ASTORE 29
FCONST_0
FSTORE 30
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FSTORE 30
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/q$b.b()Ljava/lang/String;
ASTORE 31
ALOAD 31
IFNULL L7
ALOAD 31
ASTORE 32
ICONST_0
ISTORE 33
ALOAD 32
ASTORE 34
GETSTATIC java/util/Locale.ROOT:Ljava/util/Locale;
ASTORE 35
ALOAD 35
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ALOAD 34
ALOAD 35
INVOKEVIRTUAL java/lang/String.toLowerCase(Ljava/util/Locale;)Ljava/lang/String;
ASTORE 36
ALOAD 36
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.c:Lcom/monmmo/client/af/m;
ALOAD 36
INVOKEVIRTUAL com/monmmo/client/af/m.c(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 37
ALOAD 37
IFNULL L7
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.6f
FMUL
FSTORE 38
ALOAD 1
ALOAD 37
FLOAD 30
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 38
FSUB
FCONST_2
FDIV
FADD
FLOAD 38
FCONST_2
FMUL
FLOAD 38
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
FLOAD 30
FLOAD 38
FCONST_2
FMUL
LDC 4.0f
FADD
FADD
FSTORE 30
L7:
ALOAD 1
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/q$b.c()Z
IFEQ L8
GETSTATIC com/badlogic/gdx/graphics/Color.WHITE:Lcom/badlogic/gdx/graphics/Color;
GOTO L9
L8:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
L9:
ALOAD 1
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/q$b.a()Ljava/lang/String;
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 30
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 30
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
ALOAD 28
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 28
ALOAD 0
ALOAD 25
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;Lcom/monmmo/client/af/h/q$b;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$20(Lcom/monmmo/client/af/h/q$b;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
GOTO L5
L10:
RETURN
