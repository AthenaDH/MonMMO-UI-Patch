ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.F:Lcom/monmmo/client/af/h/aj$i;
GETSTATIC com/monmmo/client/af/h/aj$i.a:Lcom/monmmo/client/af/h/aj$i;
IF_ACMPEQ L0
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.E:Z
IFEQ L1
L0:
ALOAD 0
GETSTATIC com/monmmo/client/af/h/aj$i.a:Lcom/monmmo/client/af/h/aj$i;
PUTFIELD com/monmmo/client/af/h/aj.F:Lcom/monmmo/client/af/h/aj$i;
RETURN 
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 3
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/aj.b(Lcom/monmmo/client/af/h/aj;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 7
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 12.0f
FLOAD 5
FMUL 
FADD 
FSTORE 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.F:Lcom/monmmo/client/af/h/aj$i;
GETSTATIC com/monmmo/client/af/h/aj$l.a:[I
SWAP 
INVOKEVIRTUAL com/monmmo/client/af/h/aj$i.ordinal()I
IALOAD 
TABLESWITCH 1..5 L13 L10 L9 L12 L2 L11
L2:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.5f
FMUL 
LDC 170.0f
FLOAD 5
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 9
GETSTATIC com/monmmo/client/af/h/aj.aR:Ljava/util/List;
ASTORE 10
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 9
FSUB 
FCONST_2 
FDIV 
FADD 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 10
INVOKEINTERFACE java/util/List.size()I
I2F 
FLOAD 8
FCONST_2 
FLOAD 5
FMUL 
FADD 
FMUL 
FSUB 
LDC 6.0f
FLOAD 5
FMUL 
FSUB 
FLOAD 9
ALOAD 10
INVOKEINTERFACE java/util/List.size()I
I2F 
FLOAD 8
FCONST_2 
FLOAD 5
FMUL 
FADD 
FMUL 
LDC 4.0f
FLOAD 5
FMUL 
FADD 
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 11
ALOAD 0
ALOAD 11
PUTFIELD com/monmmo/client/af/h/aj.aE:Lcom/monmmo/client/af/m/a;
ALOAD 1
ALOAD 6
DUP 
IFNONNULL L3
POP 
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
FCONST_0 
FCONST_0 
FCONST_0 
LDC 0.82f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
L3:
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 11
FCONST_0 
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;FLcom/badlogic/gdx/graphics/Color;F)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 11
INVOKEDYNAMIC invoke()Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/aj.b(FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 10
CHECKCAST java/lang/Iterable
ASTORE 12
ICONST_0 
ISTORE 13
ICONST_0 
ISTORE 14
ALOAD 12
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 15
L4:
ALOAD 15
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L8
ALOAD 15
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 16
ILOAD 14
IINC 14 1
ISTORE 17
ILOAD 17
IFGE L5
INVOKESTATIC kotlin/collections/CollectionsKt.throwIndexOverflow()V
L5:
ILOAD 17
ALOAD 16
CHECKCAST java/lang/String
ASTORE 18
ISTORE 19
ICONST_0 
ISTORE 20
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 3.0f
FLOAD 5
FMUL 
FADD 
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ILOAD 19
ICONST_1 
IADD 
I2F 
FLOAD 8
FCONST_2 
FLOAD 5
FMUL 
FADD 
FMUL 
FSUB 
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 6.0f
FLOAD 5
FMUL 
FSUB 
FLOAD 8
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 21
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 21
ALOAD 18
FLOAD 7
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.G:I
ILOAD 19
IF_ICMPNE L6
ICONST_1 
GOTO L7
L6:
ICONST_0 
L7:
ICONST_0 
ALOAD 0
ILOAD 19
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;I)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/af/h/aj;I)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 64
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
NOP 
NOP 
GOTO L4
L8:
NOP 
GOTO L14
L9:
ALOAD 0
ALOAD 1
ALOAD 3
ALOAD 4
FLOAD 5
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/h/aj.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;FF)V
GOTO L14
L10:
ALOAD 0
ALOAD 1
ALOAD 3
ALOAD 4
FLOAD 5
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/h/aj.d(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;FF)V
GOTO L14
L11:
ALOAD 0
ALOAD 1
ALOAD 3
ALOAD 4
FLOAD 5
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;FF)V
GOTO L14
L12:
ALOAD 0
ALOAD 1
ALOAD 3
ALOAD 4
FLOAD 5
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;FF)V
GOTO L14
L13:
NOP 
L14:
RETURN 
