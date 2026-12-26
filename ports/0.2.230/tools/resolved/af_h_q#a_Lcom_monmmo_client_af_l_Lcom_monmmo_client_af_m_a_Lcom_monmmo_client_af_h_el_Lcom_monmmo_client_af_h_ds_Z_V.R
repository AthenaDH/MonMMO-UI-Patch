NEW kotlin/jvm/internal/Ref$ObjectRef
DUP 
INVOKESPECIAL kotlin/jvm/internal/Ref$ObjectRef.<init>()V
ASTORE 14
ALOAD 14
ALOAD 2
PUTFIELD kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
ALOAD 0
ALOAD 1
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/ds;)F
FSTORE 13
FLOAD 13
ALOAD 14
FCONST_0 
ICONST_4 
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.b(FLkotlin/jvm/internal/Ref$ObjectRef;FILjava/lang/Object;)Lcom/monmmo/client/af/m/a;
ASTORE 22
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 22
LDC 100.0f
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL 
ALOAD 22
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.35f
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
INVOKEVIRTUAL com/monmmo/client/af/h/bo.e(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
ASTORE 23
ALOAD 23
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 24
ALOAD 23
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 25
ALOAD 0
ALOAD 1
ALOAD 24
ILOAD 5
IFEQ L0
LDC "< Index"
GOTO L1
L0:
LDC "< Back"
L1:
INVOKESTATIC kotlin/collections/CollectionsKt.listOf(Ljava/lang/Object;)Ljava/util/List;
ALOAD 4
ICONST_M1 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$7(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/util/List;Lcom/monmmo/client/af/h/ds;ILkotlin/jvm/functions/Function1;)V
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.N:F
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 26
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 26
LDC 174.0f
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL 
ALOAD 26
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
INVOKESTATIC java/lang/Math.min(FF)F
INVOKEVIRTUAL com/monmmo/client/af/h/bo.f(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 27
ICONST_3 
ANEWARRAY java/lang/String
DUP 
ICONST_0 
LDC "<"
AASTORE 
DUP 
ICONST_1 
LDC ">"
AASTORE 
DUP 
ICONST_2 
LDC "Cry"
AASTORE 
ASTORE 28
ALOAD 0
ALOAD 1
ALOAD 27
ALOAD 28
INVOKESTATIC kotlin/collections/CollectionsKt.listOf([Ljava/lang/Object;)Ljava/util/List;
ALOAD 4
ICONST_M1 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$8(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/util/List;Lcom/monmmo/client/af/h/ds;ILkotlin/jvm/functions/Function1;)V
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.r()Lcom/monmmo/client/af/e/b;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.I()I
INVOKEVIRTUAL com/monmmo/client/af/e/b.a(I)Z
ISTORE 12
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 13
LDC 7.0f
FMUL 
FCMPL 
IFLT L2
ALOAD 1
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 29
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
FCONST_2 
FMUL 
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.f()F
FLOAD 29
LDC 1.45f
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
FADD 
ALOAD 1
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.G()F
LDC 1.35f
FMUL 
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FADD 
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
FADD 
FSTORE 30
ALOAD 14
GETFIELD kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.3f
FMUL 
FLOAD 30
ALOAD 14
GETFIELD kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.5f
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
LDC 168.0f
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL 
FLOAD 30
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FSTORE 21
GOTO L3
L2:
FCONST_0 
FSTORE 21
L3:
FLOAD 21
FSTORE 29
FLOAD 13
ALOAD 14
FLOAD 29
INVOKESTATIC com/monmmo/client/af/h/q.b(FLkotlin/jvm/internal/Ref$ObjectRef;F)Lcom/monmmo/client/af/m/a;
ASTORE 30
ALOAD 0
ALOAD 1
ALOAD 30
ALOAD 4
ILOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;Z)V
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 430.0f
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL 
FCMPG 
IFGE L4
ICONST_2 
GOTO L5
L4:
ICONST_1 
L5:
ISTORE 31
FLOAD 13
ALOAD 14
FLOAD 13
ILOAD 31
I2F 
FMUL 
INVOKESTATIC com/monmmo/client/af/h/q.b(FLkotlin/jvm/internal/Ref$ObjectRef;F)Lcom/monmmo/client/af/m/a;
ASTORE 32
ALOAD 0
ALOAD 1
ALOAD 32
ALOAD 4
ILOAD 31
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;I)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
GETSTATIC com/monmmo/client/af/h/r.b:Lcom/monmmo/client/af/h/r;
IF_ACMPEQ L6
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
GETSTATIC com/monmmo/client/af/h/r.d:Lcom/monmmo/client/af/h/r;
IF_ACMPEQ L6
GOTO L13
L6:
FLOAD 13
ALOAD 14
FCONST_0 
ICONST_4 
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.b(FLkotlin/jvm/internal/Ref$ObjectRef;FILjava/lang/Object;)Lcom/monmmo/client/af/m/a;
ASTORE 33
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
GETSTATIC com/monmmo/client/af/h/r.d:Lcom/monmmo/client/af/h/r;
IF_ACMPNE L7
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.i:Lkotlin/jvm/functions/Function4;
IFNULL L7
ILOAD 12
IFEQ L7
ICONST_1 
GOTO L8
L7:
ICONST_0 
L8:
ISTORE 20
GETSTATIC com/monmmo/client/af/h/q.a:Lcom/monmmo/client/af/h/q$a;
ALOAD 33
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
ILOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/q$a.a(FFZ)Lkotlin/Pair;
ASTORE 34
ALOAD 34
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
FSTORE 35
ALOAD 34
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
FSTORE 19
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 33
FLOAD 35
INVOKEVIRTUAL com/monmmo/client/af/h/bo.e(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
ASTORE 36
ALOAD 36
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 8
ALOAD 36
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 7
ALOAD 0
ASTORE 18
ALOAD 1
ASTORE 17
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 8
FCONST_2 
INVOKEVIRTUAL com/monmmo/client/af/h/bo.b(Lcom/monmmo/client/af/m/a;F)Lcom/monmmo/client/af/m/a;
ASTORE 16
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.I:Ljava/lang/Integer;
ASTORE 15
ALOAD 15
IFNONNULL P9
GOTO L9
P9:
ALOAD 15
CHECKCAST java/lang/Integer
ASTORE 37
GETSTATIC com/monmmo/client/ah/ac.a:Lcom/monmmo/client/ah/ac$a;
ASTORE 38
ALOAD 37
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 39
ALOAD 16
ASTORE 40
ALOAD 17
ASTORE 41
ALOAD 18
ASTORE 42
ICONST_0 
ISTORE 43
ALOAD 38
ILOAD 39
INVOKEVIRTUAL com/monmmo/client/ah/ac$a.a(I)Ljava/lang/String;
ASTORE 44
ALOAD 42
ASTORE 18
ALOAD 41
ASTORE 17
ALOAD 40
ASTORE 16
ALOAD 44
ASTORE 45
ALOAD 45
ASTORE 15
ALOAD 45
IFNULL L9
GOTO L10
L9:
LDC "All regions"
ASTORE 15
L10:
ALOAD 18
ALOAD 17
ALOAD 16
ALOAD 15
CHECKCAST java/lang/String
ALOAD 4
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
GETSTATIC com/monmmo/client/af/h/q$c.d:Lcom/monmmo/client/af/h/q$c;
IF_ACMPNE L11
ICONST_1 
GOTO L12
L11:
ICONST_0 
L12:
ACONST_NULL 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$9(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
BIPUSH 32
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/h/q;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Lcom/monmmo/client/af/h/ds;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
ILOAD 20
IFEQ L13
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 7
FLOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/bo.e(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 6
ALOAD 0
ALOAD 1
ALOAD 6
LDC "Area map"
INVOKESTATIC kotlin/collections/CollectionsKt.listOf(Ljava/lang/Object;)Ljava/util/List;
ALOAD 4
ICONST_M1 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$10(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/util/List;Lcom/monmmo/client/af/h/ds;ILkotlin/jvm/functions/Function1;)V
L13:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
GETSTATIC com/monmmo/client/af/h/r.e:Lcom/monmmo/client/af/h/r;
IF_ACMPNE L18
ILOAD 12
IFEQ L18
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.r()Lcom/monmmo/client/af/e/b;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.I()I
INVOKEVIRTUAL com/monmmo/client/af/e/b.b(I)Z
IFEQ L18
ICONST_2 
ANEWARRAY java/lang/String
DUP 
ICONST_0 
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.H:Z
IFEQ L14
LDC "Back"
GOTO L15
L14:
LDC "Front"
L15:
AASTORE 
DUP 
ICONST_1 
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.G:Z
IFEQ L16
LDC "Shiny"
GOTO L17
L16:
LDC "Normal"
L17:
AASTORE 
ASTORE 11
ALOAD 0
ALOAD 1
FLOAD 13
ALOAD 14
FCONST_0 
ICONST_4 
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.b(FLkotlin/jvm/internal/Ref$ObjectRef;FILjava/lang/Object;)Lcom/monmmo/client/af/m/a;
ALOAD 11
INVOKESTATIC kotlin/collections/CollectionsKt.listOf([Ljava/lang/Object;)Ljava/util/List;
ALOAD 4
ICONST_M1 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$11(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/util/List;Lcom/monmmo/client/af/h/ds;ILkotlin/jvm/functions/Function1;)V
L18:
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 14
GETFIELD kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.f()F
ALOAD 14
GETFIELD kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.12f
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
INVOKEVIRTUAL com/monmmo/client/af/h/bo.d(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
ASTORE 15
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.X()Ljava/util/List;
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.D:I
INVOKESTATIC kotlin/collections/CollectionsKt.getOrNull(Ljava/util/List;I)Ljava/lang/Object;
CHECKCAST java/lang/Integer
ASTORE 16
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 15
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
FCONST_2 
FDIV 
INVOKEVIRTUAL com/monmmo/client/af/h/bo.c(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
GETSTATIC com/monmmo/client/af/h/r.a:Lcom/monmmo/client/af/h/r;
IF_ACMPNE P20
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.r()Lcom/monmmo/client/af/e/b;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.I()I
INVOKEVIRTUAL com/monmmo/client/af/e/b.b(I)Z
IFNE P20
ICONST_1 
GOTO P21
P20:
ICONST_0 
P21:
ISTORE 17
ILOAD 17
IFEQ P22
ALOAD 0
ALOAD 1
ALOAD 10
CHECKCAST com/monmmo/client/af/m/a
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.dgOverviewBody(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;)V
GOTO P23
P22:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.s()Lcom/monmmo/client/af/h/o;
ALOAD 1
ALOAD 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 10
CHECKCAST com/monmmo/client/af/m/a
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.u:Lcom/monmmo/client/af/h/dg;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.s()Lcom/monmmo/client/af/h/o;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.I()I
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.I:Ljava/lang/Integer;
INVOKEVIRTUAL com/monmmo/client/af/h/o.a(ILcom/monmmo/client/af/h/r;Ljava/lang/Integer;)Ljava/util/List;
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.d:Lcom/monmmo/client/af/bt;
ALOAD 4
ALOAD 16
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$12(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/o.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/el;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/dg;Ljava/util/List;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/h/ds;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V
P23:
GETSTATIC com/monmmo/client/af/dg.a:Lcom/monmmo/client/af/dg;
INVOKEVIRTUAL com/monmmo/client/af/dg.c()Z
ISTORE 18
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
INVOKESTATIC com/monmmo/client/af/h/q.mapP(Lcom/monmmo/client/af/h/r;)I
TABLESWITCH 1..4 L29 L19 L21 L23 L27
L19:
ILOAD 18
IFEQ L20
LDC "Tap a Pokemon to follow it  /  B: index"
GOTO P26
L20:
LDC "Up/Down: select  /  A: follow  /  B: index"
P26:
ASTORE 19
GOTO P42
L21:
ILOAD 18
IFEQ L22
LDC "Front / Back and Normal / Shiny above  /  B: index"
GOTO P29
L22:
LDC "A: cycle preview  /  L/R: tabs  /  B: index"
P29:
ASTORE 19
GOTO P42
L23:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.i:Lkotlin/jvm/functions/Function4;
IFNONNULL L25
ILOAD 18
IFEQ L24
LDC "Region above  /  drag to scroll  /  B: index"
GOTO P32
L24:
LDC "A: region  /  L/R: tabs  /  B: index"
P32:
ASTORE 19
GOTO P42
L25:
ILOAD 18
IFEQ L26
LDC "Region / Area map above  /  B: index"
GOTO P35
L26:
LDC "A: area map  /  L/R: tabs  /  B: index"
P35:
ASTORE 19
GOTO P42
L27:
ILOAD 18
IFEQ L28
LDC "Region above  /  drag to scroll  /  B: index"
GOTO P38
L28:
LDC "A: region  /  L/R: tabs  /  B: index"
P38:
ASTORE 19
GOTO P42
L29:
ILOAD 18
IFEQ L30
LDC "Tabs above  /  drag to scroll  /  B: index"
GOTO L31
L30:
LDC "L/R: tabs  /  Up/Down: scroll  /  B: index"
L31:
ASTORE 19
P42:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.t()Ljava/lang/String;
ASTORE 9
ALOAD 9
IFNULL L32
ALOAD 15
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 500.0f
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL 
FCMPL 
IFLE L32
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 15
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
LDC 128.0f
ALOAD 0
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL 
INVOKEVIRTUAL com/monmmo/client/af/h/bo.f(Lcom/monmmo/client/af/m/a;F)Lkotlin/Pair;
ASTORE 20
ALOAD 20
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 7
ALOAD 20
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 6
ALOAD 0
ALOAD 1
ALOAD 6
ALOAD 19
ALOAD 4
ICONST_1 
ICONST_0 
ICONST_0 
BIPUSH 96
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/h/q;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Lcom/monmmo/client/af/h/ds;ZZZILjava/lang/Object;)V
ALOAD 0
ALOAD 1
ALOAD 7
ALOAD 9
CHECKCAST java/lang/String
ALOAD 4
ICONST_1 
ICONST_0 
ICONST_0 
BIPUSH 96
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/h/q;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Lcom/monmmo/client/af/h/ds;ZZZILjava/lang/Object;)V
GOTO L33
L32:
ALOAD 0
ALOAD 1
ALOAD 15
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ALOAD 19
ALOAD 4
ICONST_1 
ICONST_0 
ICONST_0 
BIPUSH 96
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/h/q;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Lcom/monmmo/client/af/h/ds;ZZZILjava/lang/Object;)V
L33:
RETURN 
