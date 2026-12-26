ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 6
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 2
FCONST_0 
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;FLcom/badlogic/gdx/graphics/Color;F)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 2
INVOKEDYNAMIC invoke()Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/aj.d(FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.b()I
BIPUSH 30
IADD 
ICONST_1 
ISUB 
BIPUSH 30
IDIV 
ISTORE 7
ALOAD 0
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.H()I
ICONST_0 
ILOAD 7
ICONST_1 
ISUB 
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(III)I
PUTFIELD com/monmmo/client/af/h/aj.H:I
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 4.0f
FLOAD 4
FMUL 
FADD 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 5
FSUB 
LDC 4.0f
FLOAD 4
FMUL 
FSUB 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 8.0f
FLOAD 4
FMUL 
FSUB 
FLOAD 5
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 8
LDC 34.0f
FLOAD 4
FMUL 
FSTORE 9
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 120.0f
FLOAD 4
FMUL 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.29f
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
FLOAD 5
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 10
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ak:Lcom/monmmo/client/af/h/aj$a;
INVOKEVIRTUAL com/monmmo/client/af/h/aj$a.a()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[Sort: ]
FLOAD 6
ICONST_0 
ICONST_0 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.k(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 96
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 9
FCONST_2 
FMUL 
FSUB 
LDC 4.0f
FLOAD 4
FMUL 
FSUB 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 9
FLOAD 5
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
LDC "<"
FLOAD 6
ICONST_0 
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.H()I
IFLE L0
ICONST_1 
GOTO L1
L0:
ICONST_0 
L1:
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.l(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 32
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 9
FSUB 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 9
FLOAD 5
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
LDC ">"
FLOAD 6
ICONST_0 
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.H()I
ILOAD 7
ICONST_1 
ISUB 
IF_ICMPGE L2
ICONST_1 
GOTO L3
L2:
ICONST_0 
L3:
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.m(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 32
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.H()I
ICONST_1 
IADD 
ILOAD 7
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[/]
ASTORE 11
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
ALOAD 11
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 9
FCONST_2 
FMUL 
FSUB 
LDC 10.0f
FLOAD 4
FMUL 
FSUB 
ALOAD 1
ALOAD 11
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 5
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
FCONST_2 
FDIV 
FADD 
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.b()I
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.f()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(ILjava/lang/String;)Ljava/lang/String;[ boxes  -  ]
ASTORE 12
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 9
FCONST_2 
FMUL 
FSUB 
LDC 24.0f
FLOAD 4
FMUL 
FSUB 
ALOAD 1
ALOAD 11
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB 
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 13
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.e()Z
IFEQ N4
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.j()Lcom/badlogic/gdx/graphics/Color;
GOTO N5
N4:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
N5:
ALOAD 1
ALOAD 12
FLOAD 13
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
LDC 6.0f
FLOAD 4
FMUL 
FADD 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 5
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
FCONST_2 
FDIV 
FADD 
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 14
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
INVOKEVIRTUAL com/monmmo/client/ah/lp.a()Ljava/lang/Integer;
IFNONNULL N6
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
GOTO N13
N6:
ICONST_2 
ANEWARRAY java/lang/String
ASTORE 16
ALOAD 16
ICONST_0 
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
INVOKEVIRTUAL com/monmmo/client/ah/lp.c()I
IFLE N7
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
INVOKEVIRTUAL com/monmmo/client/ah/lp.c()I
INVOKEDYNAMIC makeConcatWithConstants(I)Ljava/lang/String;[ in reserve. Use /reserve swap <reserve #> <PC #>.]
GOTO N8
N7:
LDC "Start with 10 boxes. First win in each League adds 4."
N8:
AASTORE 
ALOAD 16
ICONST_1 
NOP 
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
INVOKEVIRTUAL com/monmmo/client/ah/lp.b()Ljava/lang/Integer;
DUP 
IFNONNULL N9
POP 
GOTO N10
N9:
INVOKEVIRTUAL java/lang/Integer.intValue()I
IFNE N10
LDC "PC Expansion Drive purchase limit reached."
GOTO N12
N10:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
INVOKEVIRTUAL com/monmmo/client/ah/lp.e()Z
IFEQ N11
LDC "PC Expansion Drive adds 1 reserve box for 400 MP in Shop > Items."
GOTO N12
N11:
LDC "PC Expansion Drive adds 1 box for 400 MP in Shop > Items."
N12:
AASTORE 
ALOAD 16
INVOKESTATIC kotlin/collections/CollectionsKt.listOf([Ljava/lang/Object;)Ljava/util/List;
N13:
ASTORE 15
ALOAD 15
INVOKEINTERFACE java/util/List.isEmpty()Z
IFEQ N14
FCONST_0 
GOTO N15
N14:
FLOAD 14
ALOAD 15
INVOKEINTERFACE java/util/List.size()I
I2F 
FMUL 
LDC 8.0f
FLOAD 4
FMUL 
FADD 
N15:
FSTORE 16
ALOAD 15
CHECKCAST java/lang/Iterable
ASTORE 17
ICONST_0 
ISTORE 18
ICONST_0 
ISTORE 19
ALOAD 17
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 20
N16:
ALOAD 20
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ N18
ALOAD 20
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 21
ILOAD 19
IINC 19 1
ISTORE 22
ILOAD 22
IFGE N17
INVOKESTATIC kotlin/collections/CollectionsKt.throwIndexOverflow()V
N17:
ILOAD 22
ALOAD 21
CHECKCAST java/lang/String
ASTORE 23
ISTORE 24
ICONST_0 
ISTORE 25
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 23
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 16
FADD 
ILOAD 24
I2F 
FLOAD 14
FMUL 
FSUB 
LDC 4.0f
FLOAD 4
FMUL 
FSUB 
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
NOP 
NOP 
GOTO N16
N18:
NOP 
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 4.0f
FLOAD 4
FMUL 
FADD 
FLOAD 16
FADD 
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FSUB 
LDC 8.0f
FLOAD 4
FMUL 
FSUB 
FLOAD 16
FSUB 
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 17
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.H()I
BIPUSH 30
IMUL 
ISTORE 18
BIPUSH 30
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.b()I
ILOAD 18
ISUB 
INVOKESTATIC java/lang/Math.min(II)I
ISTORE 19
ALOAD 0
ILOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/aj.q(I)I
ISTORE 20
ILOAD 19
ILOAD 20
IADD 
ICONST_1 
ISUB 
ILOAD 20
IDIV 
ISTORE 21
LDC 3.0f
FLOAD 4
FMUL 
FSTORE 22
ALOAD 17
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ILOAD 20
ICONST_1 
ISUB 
I2F 
FLOAD 22
FMUL 
FSUB 
ILOAD 20
I2F 
FDIV 
FSTORE 23
ALOAD 17
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ILOAD 21
ICONST_1 
ISUB 
I2F 
FLOAD 22
FMUL 
FSUB 
ILOAD 21
I2F 
FDIV 
LDC 4.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 24
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.aw()[I
ASTORE 25
ALOAD 0
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a([I)Ljava/util/List;
ASTORE 26
ICONST_0 
ISTORE 27
L4:
ILOAD 27
ILOAD 19
IF_ICMPGE L13
ALOAD 26
ILOAD 18
ILOAD 27
IADD 
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 28
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 17
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ILOAD 27
ILOAD 20
IREM 
I2F 
FLOAD 23
FLOAD 22
FADD 
FMUL 
FADD 
ALOAD 17
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ILOAD 27
ILOAD 20
IDIV 
ICONST_1 
IADD 
I2F 
FLOAD 24
FMUL 
FSUB 
ILOAD 27
ILOAD 20
IDIV 
I2F 
FLOAD 22
FMUL 
FSUB 
FLOAD 23
FLOAD 24
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 29
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 29
LDC ""
FLOAD 6
ILOAD 28
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.A()I
IF_ICMPEQ L5
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.G:I
ILOAD 27
IF_ICMPNE L6
L5:
ICONST_1 
GOTO L7
L6:
ICONST_0 
L7:
ICONST_0 
ALOAD 0
ILOAD 28
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;I)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.b(Lcom/monmmo/client/af/h/aj;I)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 64
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 0
ALOAD 1
ALOAD 29
ILOAD 28
FLOAD 14
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;IF)V
ALOAD 1
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
ILOAD 28
INVOKEVIRTUAL com/monmmo/client/ah/lp.b(I)Ljava/lang/String;
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 6.0f
FLOAD 4
FMUL 
FSUB 
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 30
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
ALOAD 30
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 1
ALOAD 30
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB 
FCONST_2 
FDIV 
FADD 
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 3.0f
FLOAD 4
FMUL 
FSUB 
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 2.2f
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FMUL 
FCMPL 
IFLT L12
ALOAD 25
ILOAD 28
IALOAD 
GETSTATIC com/monmmo/client/ah/qa.a:Lcom/monmmo/client/ah/qa$a;
ILOAD 28
INVOKEVIRTUAL com/monmmo/client/ah/qa$a.a(I)I
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[/]
ASTORE 31
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 25
ILOAD 28
IALOAD 
IFLE L10
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
GOTO L11
L10:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
L11:
ALOAD 31
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 1
ALOAD 31
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB 
FCONST_2 
FDIV 
FADD 
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
LDC 4.0f
FLOAD 4
FMUL 
FADD 
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L12:
IINC 27 1
GOTO L4
L13:
RETURN 
