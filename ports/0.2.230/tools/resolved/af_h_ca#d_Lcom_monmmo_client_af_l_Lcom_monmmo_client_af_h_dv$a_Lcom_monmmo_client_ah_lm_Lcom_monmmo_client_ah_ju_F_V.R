ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.h(Lcom/monmmo/client/ah/lm;)Z
IFEQ L0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.e:Lcom/monmmo/client/af/bu$a;
INVOKEINTERFACE com/monmmo/client/af/bu$a.b()Z
IFNE L0
ICONST_1
GOTO L1
L0:
ICONST_0
L1:
ISTORE 6
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.M()Lkotlin/Pair;
ASTORE 7
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.aj:Z
IFEQ L6
GETSTATIC com/monmmo/client/af/h/ac.a:Lcom/monmmo/client/af/h/ac;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.ak:F
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.al:F
ALOAD 7
DUP
IFNULL L2
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
GOTO L3
L2:
POP
LDC NaNf
L3:
ALOAD 7
DUP
IFNULL L4
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
GOTO L5
L4:
POP
LDC NaNf
L5:
INVOKEVIRTUAL com/monmmo/client/af/h/ac.a(FFFF)Z
IFEQ L6
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.aj:Z
L6:
ALOAD 0
ACONST_NULL
PUTFIELD com/monmmo/client/af/h/ca.ah:Ljava/lang/Integer;
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.ai:I
ICONST_0
ISTORE 8
L7:
ILOAD 8
ICONST_4
IF_ICMPGE L46
LDC 37.0f
ILOAD 8
I2F
LDC 46.0f
FMUL
FADD
FSTORE 9
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.l()Ljava/util/List;
ILOAD 8
INVOKESTATIC kotlin/collections/CollectionsKt.getOrNull(Ljava/util/List;I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/lm$b
DUP
IFNULL L11
ASTORE 12
ALOAD 12
ASTORE 13
ICONST_0
ISTORE 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
IFEQ L8
ICONST_1
GOTO L9
L8:
ICONST_0
L9:
IFEQ L10
ALOAD 12
GOTO L12
L10:
ACONST_NULL
GOTO L12
L11:
POP
ACONST_NULL
L12:
ASTORE 10
ALOAD 2
LDC 36.0f
FLOAD 9
FCONST_2
FADD
LDC 160.0f
LDC 37.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 11
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.aj:Z
IFNE L13
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;)Z
IFEQ L13
ICONST_1
GOTO L14
L13:
ICONST_0
L14:
ISTORE 12
ILOAD 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.M:I
IF_ICMPEQ L15
ILOAD 12
IFEQ L16
L15:
ICONST_1
GOTO L17
L16:
ICONST_0
L17:
ISTORE 13
ILOAD 13
IFEQ L18
ALOAD 0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.ai:I
ICONST_1
ILOAD 8
ISHL
IOR
PUTFIELD com/monmmo/client/af/h/ca.ai:I
L18:
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 2
LDC 34.0f
FLOAD 9
ILOAD 13
ILOAD 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.N:I
IF_ICMPNE L19
ICONST_1
GOTO L20
L19:
ICONST_0
L20:
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/h/dv$a;FFZZ)Lkotlin/Pair;
ASTORE 14
ALOAD 14
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 15
ALOAD 14
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 16
ALOAD 10
IFNONNULL L29
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.s()Z
IFEQ L29
ILOAD 8
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.l()Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 18
ISTORE 31
ICONST_0
ISTORE 19
ALOAD 18
INSTANCEOF java/util/Collection
IFEQ L21
ALOAD 18
CHECKCAST java/util/Collection
INVOKEINTERFACE java/util/Collection.isEmpty()Z
IFEQ L21
ICONST_0
GOTO L26
L21:
ICONST_0
ISTORE 20
ALOAD 18
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 21
L22:
ALOAD 21
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L25
ALOAD 21
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 22
ALOAD 22
CHECKCAST com/monmmo/client/ah/lm$b
ASTORE 23
ICONST_0
ISTORE 24
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
IFEQ L23
ICONST_1
GOTO L24
L23:
ICONST_0
L24:
IFEQ L22
IINC 20 1
ILOAD 20
IFGE L22
INVOKESTATIC kotlin/collections/CollectionsKt.throwCountOverflow()V
GOTO L22
L25:
ILOAD 20
L26:
ISTORE 32
ILOAD 31
ILOAD 32
GETSTATIC com/monmmo/client/ah/nu.a:Lcom/monmmo/client/ah/nu;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKEVIRTUAL com/monmmo/client/ah/nu.c(J)Lcom/monmmo/net/game/packets/alp;
DUP
IFNULL L27
INVOKEVIRTUAL com/monmmo/net/game/packets/alp.d()I
GOTO L28
L27:
POP
ICONST_0
L28:
IADD
IF_ICMPGE L29
ICONST_1
GOTO L30
L29:
ICONST_0
L30:
ISTORE 17
ALOAD 10
IFNONNULL L33
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
ILOAD 17
IFEQ L31
LDC "????"
GOTO L32
L31:
LDC "-"
L32:
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2
FDIV
FADD
ALOAD 0
ALOAD 1
ALOAD 15
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
GOTO L42
L33:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
INVOKEVIRTUAL com/monmmo/client/af/m.b()Ljava/util/Map;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
INVOKEINTERFACE java/util/Map.get(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m$c
ASTORE 18
ALOAD 1
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 0.92f
FMUL
FSTORE 19
NEW com/monmmo/client/af/m/a
DUP
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_2
FDIV
FADD
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_2
FDIV
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 20
NEW com/monmmo/client/af/m/a
DUP
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_2
FDIV
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 21
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
INVOKEVIRTUAL com/monmmo/client/af/m.d(I)Ljava/lang/String;
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 6.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 22
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 22
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 1
ALOAD 22
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB
FCONST_2
FDIV
FADD
ALOAD 0
ALOAD 1
ALOAD 20
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 19
LDC 0.06f
FMUL
FSUB
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
DUP
IFNULL L35
INVOKEVIRTUAL com/monmmo/client/af/h/eq.f()Lcom/monmmo/client/af/h/d;
DUP
IFNULL L35
INVOKEVIRTUAL com/monmmo/client/af/h/d.d()Z
IFNE L34
ICONST_1
GOTO L36
L34:
ICONST_0
GOTO L36
L35:
POP
ICONST_0
L36:
IFEQ L37
LDC "--"
GOTO L38
L37:
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.b()I
INVOKESTATIC java/lang/String.valueOf(I)Ljava/lang/String;
L38:
ASTORE 23
ALOAD 18
DUP
IFNULL L39
INVOKEVIRTUAL com/monmmo/client/af/m$c.d()Ljava/lang/Integer;
DUP
IFNULL L39
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 26
ICONST_0
ISTORE 27
ALOAD 23
ALOAD 0
ALOAD 3
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
ILOAD 26
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/ah/lm;II)I
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;I)Ljava/lang/String;[PP  / ]
NOP
DUP
IFNONNULL L40
L39:
POP
ALOAD 23
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[PP ]
L40:
ASTORE 24
FLOAD 5
LDC 0.9f
FMUL
FSTORE 25
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 24
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 15
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 1
ALOAD 24
FLOAD 25
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB
FCONST_2
FDIV
FADD
ALOAD 0
ALOAD 1
ALOAD 21
FLOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 19
LDC 0.06f
FMUL
FADD
FLOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 18
DUP
IFNULL L41
INVOKEVIRTUAL com/monmmo/client/af/m$c.c()Ljava/lang/String;
DUP
IFNULL L41
ASTORE 27
ICONST_0
ISTORE 28
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
ALOAD 27
GETSTATIC java/util/Locale.ROOT:Ljava/util/Locale;
INVOKEVIRTUAL java/lang/String.toLowerCase(Ljava/util/Locale;)Ljava/lang/String;
DUP
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
INVOKEVIRTUAL com/monmmo/client/af/m.c(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
NOP
DUP
IFNULL L41
ASTORE 27
ICONST_0
ISTORE 28
LDC 14.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSTORE 29
ALOAD 27
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
I2F
FLOAD 29
FMUL
ALOAD 27
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
I2F
FDIV
FSTORE 30
ALOAD 1
ALOAD 27
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 30
FSUB
FCONST_2
FDIV
FADD
FCONST_2
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 29
FSUB
FCONST_2
FDIV
FADD
FLOAD 30
FLOAD 29
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
NOP
GOTO L42
L41:
POP
NOP
L42:
ILOAD 12
IFEQ L43
ALOAD 0
ILOAD 8
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
PUTFIELD com/monmmo/client/af/h/ca.ah:Ljava/lang/Integer;
L43:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 11
ALOAD 0
ALOAD 3
ILOAD 8
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/ah/lm;I)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/ah/lm;IFF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ILOAD 6
IFEQ L45
ALOAD 10
IFNULL L45
ALOAD 3
INVOKEDYNAMIC invoke(Lcom/monmmo/client/ah/lm;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.b(Lcom/monmmo/client/ah/lm;I)Z (6), (Ljava/lang/Integer;)Ljava/lang/Boolean;]
ASTORE 18
ILOAD 8
IFLE L44
ALOAD 18
ILOAD 8
ICONST_1
ISUB
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
INVOKEINTERFACE kotlin/jvm/functions/Function1.invoke(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST java/lang/Boolean
INVOKEVIRTUAL java/lang/Boolean.booleanValue()Z
IFEQ L44
ALOAD 0
ALOAD 1
ALOAD 2
FLOAD 9
LDC 9.0f
FADD
ICONST_1
ALOAD 0
ALOAD 3
ILOAD 8
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/ah/lm;I)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/ah/lm;I)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FZLkotlin/jvm/functions/Function0;)V
L44:
ILOAD 8
ICONST_3
IF_ICMPGE L45
ALOAD 18
ILOAD 8
ICONST_1
IADD
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
INVOKEINTERFACE kotlin/jvm/functions/Function1.invoke(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST java/lang/Boolean
INVOKEVIRTUAL java/lang/Boolean.booleanValue()Z
IFEQ L45
ALOAD 0
ALOAD 1
ALOAD 2
FLOAD 9
LDC 24.0f
FADD
ICONST_0
ALOAD 0
ALOAD 3
ILOAD 8
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/ah/lm;I)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.b(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/ah/lm;I)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FZLkotlin/jvm/functions/Function0;)V
L45:
IINC 8 1
GOTO L7
L46:
ALOAD 0
ALOAD 1
ALOAD 2
ALOAD 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.ah:Ljava/lang/Integer;
DUP
IFNULL L47
INVOKEVIRTUAL java/lang/Integer.intValue()I
GOTO L48
L47:
POP
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.M:I
L48:
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;Lcom/monmmo/client/ah/lm;IF)V
RETURN
