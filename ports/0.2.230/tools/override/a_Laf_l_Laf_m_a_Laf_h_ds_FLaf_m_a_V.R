NEW java/util/ArrayList
DUP 
INVOKESPECIAL java/util/ArrayList.<init>()V
ASTORE 6
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.E()Lcom/monmmo/client/ah/rm;
ASTORE 7
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.D()Lcom/monmmo/client/ah/lm;
ASTORE 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ao:Lcom/monmmo/client/af/h/aj$e;
ASTORE 9
ALOAD 9
IFNULL L1
ALOAD 9
INVOKEVIRTUAL com/monmmo/client/af/h/aj$e.a()Ljava/lang/Long;
IFNULL L0
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Bag"
ICONST_0 
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.p(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L0:
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Put back"
ICONST_0 
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.q(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L8
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ar:Lcom/monmmo/client/af/h/aj$d;
IFNONNULL L2
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.as:Ljava/lang/Integer;
IFNULL L3
L2:
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Put back"
ICONST_0 
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.r(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L8
L3:
ALOAD 8
IFNONNULL L8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.E:Z
IFNE L8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.au:Lkotlin/collections/ArrayDeque;
INVOKEVIRTUAL kotlin/collections/ArrayDeque.isEmpty()Z
IFEQ L8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ap:Lcom/monmmo/client/af/h/aj$g;
IFNONNULL L8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.an:Lcom/monmmo/client/af/h/aj$h;
GETSTATIC com/monmmo/client/af/h/aj$h.c:Lcom/monmmo/client/af/h/aj$h;
IF_ACMPNE L4
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Bag items"
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.aq:Z
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.s(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L4:
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.an:Lcom/monmmo/client/af/h/aj$h;
INVOKEVIRTUAL com/monmmo/client/af/h/aj$h.a()Ljava/lang/String;
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.an:Lcom/monmmo/client/af/h/aj$h;
GETSTATIC com/monmmo/client/af/h/aj$h.a:Lcom/monmmo/client/af/h/aj$h;
IF_ACMPEQ L5
ICONST_1 
GOTO L6
L5:
ICONST_0 
L6:
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.t(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.E()Lcom/monmmo/client/ah/rm;
IFNONNULL L8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.p:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST kotlin/jvm/functions/Function0
DUP 
IFNULL L7
ASTORE 12
ICONST_0 
ISTORE 13
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Rescue Vault"
ICONST_0 
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 12
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
NOP 
GOTO L8
L7:
POP 
NOP 
L8:
ALOAD 9
IFNONNULL L21
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ar:Lcom/monmmo/client/af/h/aj$d;
IFNONNULL L21
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.as:Ljava/lang/Integer;
IFNULL L9
GOTO L21
L9:
ALOAD 8
IFNULL L16
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.E:Z
IFNE L15
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ax:Ljava/lang/Long;
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
LSTORE 11
DUP 
IFNONNULL L10
POP 
GOTO L11
L10:
INVOKEVIRTUAL java/lang/Long.longValue()J
LLOAD 11
LCMP 
IFNE L11
ICONST_1 
GOTO L12
L11:
ICONST_0 
L12:
ISTORE 10
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
ILOAD 10
IFEQ L13
LDC "RELEASE?"
GOTO L14
L13:
LDC "RELEASE"
L14:
ILOAD 10
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ay:Lkotlin/jvm/functions/Function0;
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L15:
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Put back"
ICONST_0 
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.u(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L21
L16:
ALOAD 7
IFNULL L21
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/ah/rm.r()Z
IFNE L17
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.E:Z
IFEQ L20
L17:
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.E:Z
IFEQ L18
LDC "Back to box"
GOTO L19
L18:
LDC "Graveyard"
L19:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.E:Z
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.v(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L20:
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/ah/rm.c()Lcom/monmmo/client/ah/rm$i;
GETSTATIC com/monmmo/client/ah/rm$i.e:Lcom/monmmo/client/ah/rm$i;
IF_ACMPNE L21
ALOAD 6
CHECKCAST java/util/Collection
NEW kotlin/Triple
DUP 
LDC "Quit trial"
ICONST_0 
INVOKESTATIC java/lang/Boolean.valueOf(Z)Ljava/lang/Boolean;
ALOAD 7
INVOKEDYNAMIC invoke(Lcom/monmmo/client/ah/rm;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/ah/rm;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
INVOKESPECIAL kotlin/Triple.<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L21:
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FSTORE 10
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 6.0f
FLOAD 4
FMUL 
FSUB 
FCONST_1 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 11
NEW java/util/ArrayList
DUP 
INVOKESPECIAL java/util/ArrayList.<init>()V
ASTORE 12
ALOAD 6
CHECKCAST java/util/List
INVOKESTATIC kotlin/collections/CollectionsKt.asReversedMutable(Ljava/util/List;)Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 13
L22:
ALOAD 13
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L25
ALOAD 13
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST kotlin/Triple
ASTORE 14
ALOAD 14
INVOKEVIRTUAL kotlin/Triple.component1()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 15
ALOAD 14
INVOKEVIRTUAL kotlin/Triple.component2()Ljava/lang/Object;
CHECKCAST java/lang/Boolean
INVOKEVIRTUAL java/lang/Boolean.booleanValue()Z
ISTORE 16
ALOAD 14
INVOKEVIRTUAL kotlin/Triple.component3()Ljava/lang/Object;
CHECKCAST kotlin/jvm/functions/Function0
ASTORE 17
ALOAD 1
ALOAD 15
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
LDC 26.0f
FLOAD 4
FMUL 
FADD 
FSTORE 18
NEW com/monmmo/client/af/m/a
DUP 
FLOAD 10
FLOAD 18
FSUB 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 3.0f
FLOAD 4
FMUL 
FADD 
FLOAD 18
FLOAD 11
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 19
ALOAD 17
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ay:Lkotlin/jvm/functions/Function0;
IF_ACMPNE L23
ALOAD 0
ALOAD 1
ALOAD 19
ALOAD 15
ILOAD 16
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;ZLcom/monmmo/client/af/h/ds;)V
GOTO L24
L23:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 19
ALOAD 15
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
ILOAD 16
ICONST_0 
ALOAD 17
BIPUSH 64
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
L24:
ALOAD 12
CHECKCAST java/util/Collection
ALOAD 15
ALOAD 19
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
FLOAD 10
FLOAD 18
LDC 6.0f
FLOAD 4
FMUL 
FADD 
FSUB 
FSTORE 10
GOTO L22
L25:
NOP 
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.g()Z
IFNE L26
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.j()Lcom/badlogic/gdx/graphics/Color;
GOTO L32
L26:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.al:Ljava/lang/String;
IFNULL L27
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.am:Z
IFEQ L27
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
GOTO L32
L27:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.al:Ljava/lang/String;
IFNONNULL L28
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.e()Z
IFEQ L29
L28:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.j()Lcom/badlogic/gdx/graphics/Color;
GOTO L32
L29:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.D()Lcom/monmmo/client/ah/lm;
IFNONNULL L30
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.am()Ljava/lang/String;
IFNULL L30
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
GOTO L32
L30:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.D()Lcom/monmmo/client/ah/lm;
IFNULL L31
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
GOTO L32
L31:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
L32:
ASTORE 13
ALOAD 5
DUP 
IFNONNULL L33
POP 
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 10
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FSUB 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
L33:
ASTORE 14
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 8.0f
FLOAD 4
FMUL 
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 15
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.an()Ljava/lang/String;
ASTORE 16
ALOAD 1
ALOAD 16
FLOAD 15
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 17
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 13
ALOAD 17
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FCONST_2 
FLOAD 4
FMUL 
FADD 
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
FCONST_2 
FDIV 
FADD 
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
NEW com/monmmo/client/af/h/aj$c
DUP 
ALOAD 2
ALOAD 12
CHECKCAST java/util/List
ALOAD 17
ALOAD 16
INVOKESPECIAL com/monmmo/client/af/h/aj$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
PUTFIELD com/monmmo/client/af/h/aj.aH:Lcom/monmmo/client/af/h/aj$c;
RETURN 
