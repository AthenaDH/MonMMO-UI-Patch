ILOAD 5
IFEQ L0
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
GOTO L1
L0:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.q()Ljava/util/List;
L1:
ASTORE 6
ALOAD 6
CHECKCAST java/lang/Iterable
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 7
ICONST_0
ISTORE 8
L2:
ALOAD 7
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L6
ILOAD 8
ISTORE 9
ILOAD 8
ICONST_1
IADD
ISTORE 8
ALOAD 7
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/gp
ASTORE 10
LDC 11.0f
ILOAD 9
I2F
LDC 21.0f
FMUL
FADD
FSTORE 11
ALOAD 2
FLOAD 11
FCONST_1
FSUB
LDC 5.5f
LDC 21.0f
LDC 24.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 12
ALOAD 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.L:Lcom/monmmo/client/af/h/gp;
IF_ACMPEQ L3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;)Z
IFEQ L4
L3:
ICONST_1
GOTO L5
L4:
ICONST_0
L5:
ISTORE 13
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 2
FLOAD 11
LDC 7.5f
ALOAD 10
ILOAD 13
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/h/dv$a;FFLcom/monmmo/client/af/h/gp;Z)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 12
ALOAD 0
ALOAD 10
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/af/h/gp;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/af/h/gp;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 12
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/h/gp.a()Ljava/lang/String;
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
GOTO L2
L6:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.c()Lcom/monmmo/client/af/m/a;
DUP
IFNULL L7
ASTORE 11
ICONST_0
ISTORE 12
LDC 474.0f
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a()Lcom/monmmo/client/af/m/a;
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FSUB
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FDIV
LDC 4.0f
FSUB
INVOKESTATIC java/lang/Math.min(FF)F
NOP
NOP
GOTO L8
L7:
POP
LDC 474.0f
L8:
FSTORE 7
LDC 474.0f
FLOAD 7
FSUB
FSTORE 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
DUP
IFNULL L9
INVOKEVIRTUAL com/monmmo/client/af/h/eq.f()Lcom/monmmo/client/af/h/d;
GOTO L10
L9:
POP
ACONST_NULL
L10:
ASTORE 9
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
IFNULL L11
ALOAD 9
IFNONNULL L11
ICONST_1
GOTO L12
L11:
ICONST_0
L12:
ISTORE 10
ALOAD 2
FCONST_0
LDC 4.0f
LDC 506.0f
LDC 28.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 11
ALOAD 2
LDC 279.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
FSTORE 12
ALOAD 2
ILOAD 10
IFEQ L13
FLOAD 7
FCONST_2
FSUB
GOTO L14
L13:
LDC 441.0f
FLOAD 8
FSUB
LDC 4.0f
FSUB
L14:
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
FSTORE 13
ALOAD 1
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.v()Ljava/lang/String;
FLOAD 13
FLOAD 12
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 14
ALOAD 1
ALOAD 14
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSTORE 15
ALOAD 2
LDC 385.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
FLOAD 15
FCONST_2
FDIV
FSUB
FLOAD 12
FLOAD 13
FLOAD 15
FSUB
FLOAD 12
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(FFF)F
FSTORE 16
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 14
FLOAD 16
ALOAD 0
ALOAD 1
ALOAD 11
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 2
LDC 478.0f
LDC 7.0f
LDC 20.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 17
ILOAD 10
IFNE L22
ALOAD 2
LDC 441.0f
FLOAD 8
FSUB
LDC 8.0f
LDC 16.0f
LDC 20.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 18
ALOAD 2
LDC 458.0f
FLOAD 8
FSUB
LDC 8.0f
LDC 16.0f
LDC 20.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 19
ALOAD 9
DUP
IFNULL L16
INVOKEVIRTUAL com/monmmo/client/af/h/d.f()I
ICONST_1
IF_ICMPLE L15
ICONST_1
GOTO L21
L15:
ICONST_0
GOTO L21
L16:
POP
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.F:Ljava/lang/Long;
DUP
IFNULL L20
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.longValue()J
LSTORE 23
ICONST_0
ISTORE 25
ALOAD 0
LLOAD 23
INVOKEVIRTUAL com/monmmo/client/af/h/ca.b(J)Ljava/util/List;
INVOKEINTERFACE java/util/List.size()I
ICONST_1
IF_ICMPLE L17
ICONST_1
GOTO L18
L17:
ICONST_0
L18:
NOP
ICONST_1
IF_ICMPNE L19
ICONST_1
GOTO L21
L19:
ICONST_0
GOTO L21
L20:
POP
ICONST_0
L21:
ISTORE 20
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 2
LDC 445.0f
FLOAD 8
FSUB
LDC 12.0f
ICONST_1
ALOAD 0
ALOAD 18
ILOAD 20
INVOKESTATIC com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/af/m/a;Z)Lcom/badlogic/gdx/graphics/Color;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FFZLcom/badlogic/gdx/graphics/Color;)V
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 2
LDC 462.0f
FLOAD 8
FSUB
LDC 12.0f
ICONST_0
ALOAD 0
ALOAD 19
ILOAD 20
INVOKESTATIC com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/af/m/a;Z)Lcom/badlogic/gdx/graphics/Color;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FFZLcom/badlogic/gdx/graphics/Color;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 18
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.b(Lcom/monmmo/client/af/h/ca;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 19
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.c(Lcom/monmmo/client/af/h/ca;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
L22:
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 2
LDC 483.0f
LDC 12.5f
ALOAD 0
ALOAD 17
ICONST_1
INVOKESTATIC com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/af/m/a;Z)Lcom/badlogic/gdx/graphics/Color;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FFLcom/badlogic/gdx/graphics/Color;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 17
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.d(Lcom/monmmo/client/af/h/ca;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.e(Lcom/monmmo/client/ah/lm;)Lcom/monmmo/client/af/h/ca$b;
ASTORE 18
ALOAD 18
GETSTATIC com/monmmo/client/af/h/ca$b.a:Lcom/monmmo/client/af/h/ca$b;
IF_ACMPEQ L25
LDC 11.0f
ALOAD 6
INVOKEINTERFACE java/util/List.size()I
I2F
LDC 21.0f
FMUL
FADD
LDC 6.0f
FADD
FSTORE 19
LDC 266.0f
FLOAD 19
FSUB
FSTORE 20
ALOAD 1
LDC "Link in chat"
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FDIV
LDC 14.0f
FADD
FLOAD 20
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FSTORE 21
ALOAD 2
FLOAD 19
LDC 9.0f
FLOAD 21
LDC 18.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 22
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 22
LDC "Link in chat"
FLOAD 4
ICONST_0
ALOAD 18
GETSTATIC com/monmmo/client/af/h/ca$b.c:Lcom/monmmo/client/af/h/ca$b;
IF_ACMPNE L23
ICONST_1
GOTO L24
L23:
ICONST_0
L24:
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.h(Lcom/monmmo/client/af/h/ca;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 32
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 0
ALOAD 22
PUTFIELD com/monmmo/client/af/h/ca.J:Lcom/monmmo/client/af/m/a;
ALOAD 18
GETSTATIC com/monmmo/client/af/h/ca$b.b:Lcom/monmmo/client/af/h/ca$b;
IF_ACMPNE L25
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 22
LDC "Pokémon links are not\navailable on this server yet."
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
L25:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.w()Lcom/monmmo/client/af/h/ew;
DUP
IFNULL L30
ASTORE 21
ALOAD 21
ASTORE 22
ICONST_0
ISTORE 23
ALOAD 22
INVOKEVIRTUAL com/monmmo/client/af/h/ew.c()Z
IFNE L26
ICONST_1
GOTO L27
L26:
ICONST_0
L27:
IFEQ L28
ALOAD 21
GOTO L29
L28:
ACONST_NULL
L29:
DUP
IFNULL L30
ASTORE 22
ICONST_0
ISTORE 23
ALOAD 0
ALOAD 22
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ew;)Ljava/lang/String;
ASTORE 24
LDC 11.0f
ALOAD 6
INVOKEINTERFACE java/util/List.size()I
I2F
LDC 21.0f
FMUL
FADD
LDC 6.0f
FADD
FSTORE 25
LDC 266.0f
FLOAD 25
FSUB
FSTORE 26
ALOAD 1
ALOAD 24
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FDIV
LDC 14.0f
FADD
FLOAD 26
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FSTORE 27
ALOAD 2
FLOAD 25
LDC 9.0f
FLOAD 27
LDC 18.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 28
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 28
ALOAD 24
FLOAD 4
ICONST_0
ICONST_1
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.g(Lcom/monmmo/client/af/h/ca;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 32
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 0
ALOAD 28
PUTFIELD com/monmmo/client/af/h/ca.ad:Lcom/monmmo/client/af/m/a;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 28
LDC "Opens the GTL's purchase confirmation. Nothing is spent until you confirm."
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
GOTO L31
L30:
POP
NOP
L31:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.K:Lcom/monmmo/client/af/m/a;
DUP
IFNULL L32
ASTORE 21
ICONST_0
ISTORE 22
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 21
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
GOTO L33
L32:
POP
NOP
L33:
RETURN
