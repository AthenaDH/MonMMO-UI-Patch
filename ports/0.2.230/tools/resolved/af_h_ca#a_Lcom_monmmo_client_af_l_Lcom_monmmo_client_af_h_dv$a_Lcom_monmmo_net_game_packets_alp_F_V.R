ALOAD 3
DUP
IFNULL L0
INVOKEVIRTUAL com/monmmo/net/game/packets/alp.i()I
GOTO L1
L0:
POP
ICONST_5
L1:
ISTORE 5
ALOAD 0
ALOAD 1
ALOAD 2
ALOAD 0
ICONST_4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
LDC "Heart Gauge"
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FLjava/lang/String;F)Lcom/monmmo/client/af/m/a;
POP
ALOAD 2
LDC 20.0f
ALOAD 0
ICONST_5
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
FCONST_1
FSUB
LDC 215.0f
LDC 16.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 6
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 6
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;F)V
NEW com/monmmo/client/af/m/a
DUP
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 3.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 6.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 4.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 7
LDC 3.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSTORE 8
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 8
ICONST_4
I2F
FMUL
FSUB
ICONST_5
I2F
FDIV
FSTORE 9
ALOAD 3
DUP
IFNULL L2
ASTORE 13
ICONST_0
ISTORE 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/net/game/packets/alp.b()I
I2F
ICONST_5
I2F
FMUL
ALOAD 13
INVOKEVIRTUAL com/monmmo/net/game/packets/alp.c()I
ICONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
I2F
FDIV
NOP
GOTO L3
L2:
POP
LDC 5.0f
L3:
FSTORE 10
ICONST_0
ISTORE 11
L4:
ILOAD 11
ICONST_5
IF_ICMPGE L5
NEW com/monmmo/client/af/m/a
DUP
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ILOAD 11
I2F
FLOAD 9
FLOAD 8
FADD
FMUL
FADD
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 9
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 12
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 12
FLOAD 10
ILOAD 11
I2F
FSUB
FCONST_0
FCONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(FFF)F
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
GETSTATIC com/monmmo/client/af/h/ca.ap:Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/Float;Lcom/badlogic/gdx/graphics/Color;F)V
IINC 11 1
GOTO L4
L5:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
ALOAD 6
ALOAD 3
DUP
IFNULL L6
ASTORE 13
ASTORE 16
ASTORE 15
ICONST_0
ISTORE 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/net/game/packets/alp.b()I
ALOAD 13
INVOKEVIRTUAL com/monmmo/net/game/packets/alp.c()I
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[Heart Gauge  / ]
ASTORE 17
ALOAD 15
ALOAD 16
ALOAD 17
NOP
DUP
IFNONNULL L7
L6:
POP
LDC "Heart Gauge"
L7:
ASTORE 18
ASTORE 19
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 19
ALOAD 18
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
GETSTATIC com/monmmo/client/af/h/ca.ao:Ljava/util/List;
ASTORE 12
ICONST_0
ILOAD 5
IF_ICMPGT L9
ILOAD 5
ALOAD 12
INVOKEINTERFACE java/util/List.size()I
IF_ICMPGE L8
ICONST_1
GOTO L10
L8:
ICONST_0
GOTO L10
L9:
ICONST_0
L10:
IFEQ L11
ALOAD 12
ILOAD 5
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
GOTO L12
L11:
ILOAD 5
ISTORE 13
ICONST_0
ISTORE 14
GETSTATIC com/monmmo/client/af/h/ca.ao:Ljava/util/List;
INVOKESTATIC kotlin/collections/CollectionsKt.last(Ljava/util/List;)Ljava/lang/Object;
CHECKCAST java/lang/String
NOP
L12:
CHECKCAST java/lang/String
ASTORE 11
ALOAD 2
LDC 24.0f
ALOAD 0
BIPUSH 6
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
FCONST_2
FADD
LDC 210.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 12
ALOAD 1
ILOAD 5
IFNE L13
GETSTATIC com/monmmo/client/af/h/ca.ap:Lcom/badlogic/gdx/graphics/Color;
GOTO L14
L13:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
L14:
ALOAD 1
ALOAD 11
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 4
LDC 0.92f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 0
ALOAD 1
ALOAD 12
FLOAD 4
LDC 0.92f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 4
LDC 0.92f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
RETURN
