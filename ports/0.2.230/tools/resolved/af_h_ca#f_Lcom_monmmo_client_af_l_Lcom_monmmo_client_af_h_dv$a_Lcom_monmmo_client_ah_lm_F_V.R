ALOAD 0
ALOAD 1
ALOAD 2
ALOAD 0
ICONST_0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
LDC "Release:"
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FLjava/lang/String;F)Lcom/monmmo/client/af/m/a;
POP
LDC 215.0f
FSTORE 5
LDC 280.0f
FSTORE 6
ALOAD 2
LDC 20.0f
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
FLOAD 5
FLOAD 6
LDC 6.0f
FSUB
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
FSUB
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 7
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 7
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;F)V
NEW com/monmmo/client/af/m/a
DUP
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 4.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 8
ALOAD 1
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 9
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FSTORE 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.x:Ljava/lang/Long;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
LSTORE 12
DUP
IFNONNULL L0
POP
GOTO L1
L0:
INVOKEVIRTUAL java/lang/Long.longValue()J
LLOAD 12
LCMP
IFNE L1
ICONST_1
GOTO L2
L1:
ICONST_0
L2:
ISTORE 11
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.z:Ljava/lang/Long;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
LSTORE 13
DUP
IFNONNULL L3
POP
GOTO L4
L3:
INVOKEVIRTUAL java/lang/Long.longValue()J
LLOAD 13
LCMP
IFNE L4
ICONST_1
GOTO L5
L4:
ICONST_0
L5:
ISTORE 12
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.b(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
ASTORE 13
NOP
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.s()Z
IFEQ L6
ALOAD 13
DUP
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNull(Ljava/lang/Object;)V
GOTO L10
L6:
ILOAD 12
IFEQ L7
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
GOTO L10
L7:
ILOAD 11
IFEQ L8
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.c(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
GOTO L10
L8:
ALOAD 13
DUP
IFNULL L9
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[\n\nReleasing a Pokémon sets it free for good.\n\nThis cannot be undone.]
GOTO L10
L9:
POP
LDC "Releasing a Pokémon sets it free for good.\n\nThis cannot be undone."
L10:
ASTORE 14
ALOAD 14
CHECKCAST java/lang/CharSequence
ICONST_1
NEWARRAY 5
ASTORE 16
ALOAD 16
ICONST_0
BIPUSH 10
CASTORE
ALOAD 16
ICONST_0
ICONST_0
BIPUSH 6
ACONST_NULL
INVOKESTATIC kotlin/text/StringsKt.split$default(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 15
L11:
ALOAD 15
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L17
ALOAD 15
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 16
ALOAD 16
CHECKCAST java/lang/CharSequence
INVOKEINTERFACE java/lang/CharSequence.length()I
IFNE L12
ICONST_1
GOTO L13
L12:
ICONST_0
L13:
IFEQ L14
LDC ""
INVOKESTATIC kotlin/collections/CollectionsKt.listOf(Ljava/lang/Object;)Ljava/util/List;
GOTO L15
L14:
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
ALOAD 16
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ICONST_4
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Ljava/lang/String;FIF)Ljava/util/List;
L15:
ASTORE 17
ALOAD 17
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 18
L16:
ALOAD 18
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L11
ALOAD 18
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 19
FLOAD 10
FLOAD 9
FSUB
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCMPG
IFLT L11
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 19
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 10
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 10
FLOAD 9
FSUB
FSTORE 10
GOTO L16
L17:
NEW java/util/LinkedHashMap
DUP
INVOKESPECIAL java/util/LinkedHashMap.<init>()V
ASTORE 15
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.s()Z
IFNE L22
ILOAD 12
IFEQ L18
GOTO L22
L18:
ILOAD 11
IFEQ L21
FLOAD 5
LDC 6.0f
FSUB
FCONST_2
FDIV
FSTORE 16
ALOAD 2
LDC 20.0f
FLOAD 6
FLOAD 16
LDC 22.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 17
ALOAD 2
LDC 20.0f
FLOAD 16
FADD
LDC 6.0f
FADD
FLOAD 6
FLOAD 16
LDC 22.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 18
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 17
LDC "No, keep it"
FLOAD 4
ICONST_0
ICONST_0
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.j(Lcom/monmmo/client/af/h/ca;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 96
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.C:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.longValue()J
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.y:J
LSUB
LDC 800l
LCMP
IFLT L19
ICONST_1
GOTO L20
L19:
ICONST_0
L20:
ISTORE 19
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 18
LDC "Yes, release"
FLOAD 4
ICONST_0
ILOAD 19
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.k(Lcom/monmmo/client/af/h/ca;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 32
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 15
CHECKCAST java/util/Map
LDC "No, keep it"
ALOAD 17
INVOKEINTERFACE java/util/Map.put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
POP
ALOAD 15
CHECKCAST java/util/Map
LDC "Yes, release"
ALOAD 18
INVOKEINTERFACE java/util/Map.put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
POP
GOTO L22
L21:
ALOAD 2
LDC 20.0f
FLOAD 6
FLOAD 5
LDC 22.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 16
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 16
LDC "Release this Pokémon"
FLOAD 4
ICONST_0
ICONST_0
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.l(Lcom/monmmo/client/af/h/ca;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 96
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
ALOAD 15
CHECKCAST java/util/Map
LDC "Release this Pokémon"
ALOAD 16
INVOKEINTERFACE java/util/Map.put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
POP
L22:
ALOAD 0
ALOAD 15
CHECKCAST java/util/Map
PUTFIELD com/monmmo/client/af/h/ca.D:Ljava/util/Map;
RETURN
