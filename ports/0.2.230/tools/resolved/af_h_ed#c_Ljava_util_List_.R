ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.c()I
INVOKEVIRTUAL com/monmmo/client/af/m/an.h(I)Ljava/util/List;
ASTORE 1
ALOAD 1
CHECKCAST java/lang/Iterable
ASTORE 3
ICONST_0
ISTORE 4
ALOAD 3
INSTANCEOF java/util/Collection
IFEQ L0
ALOAD 3
CHECKCAST java/util/Collection
INVOKEINTERFACE java/util/Collection.isEmpty()Z
IFEQ L0
ICONST_0
GOTO L3
L0:
ICONST_0
ISTORE 5
ALOAD 3
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 6
L1:
ALOAD 6
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L2
ALOAD 6
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 7
ALOAD 7
CHECKCAST java/lang/Boolean
INVOKEVIRTUAL java/lang/Boolean.booleanValue()Z
ISTORE 8
ICONST_0
ISTORE 9
ILOAD 8
IFEQ L1
IINC 5 1
ILOAD 5
IFGE L1
INVOKESTATIC kotlin/collections/CollectionsKt.throwCountOverflow()V
GOTO L1
L2:
ILOAD 5
L3:
ISTORE 2
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.b()J
LCONST_0
LCMP
IFLT L4
ICONST_1
GOTO L5
L4:
ICONST_0
L5:
ISTORE 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.d()I
ICONST_1
IF_ICMPNE L6
ICONST_1
GOTO L7
L6:
ICONST_0
L7:
ISTORE 4
BIPUSH 8
ANEWARRAY com/monmmo/client/af/h/ed$c
ASTORE 5
ALOAD 5
ICONST_0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.a()Ljava/lang/String;
CHECKCAST java/lang/CharSequence
ASTORE 6
ALOAD 6
INVOKEINTERFACE java/lang/CharSequence.length()I
IFNE L8
ICONST_1
GOTO L9
L8:
ICONST_0
L9:
IFEQ L10
ISTORE 11
ASTORE 10
ICONST_0
ISTORE 7
LDC "?"
ASTORE 13
ALOAD 10
ILOAD 11
ALOAD 13
GOTO L11
L10:
ALOAD 6
L11:
CHECKCAST java/lang/String
ILOAD 3
IFNE L12
LDC "?"
GOTO L14
L12:
ILOAD 4
IFEQ L13
LDC "Female"
GOTO L14
L13:
LDC "Male"
L14:
NOP
ILOAD 3
IFNE L15
GETSTATIC com/monmmo/client/af/h/ed$d.b:Lcom/monmmo/client/af/h/ed$d;
GOTO L17
L15:
ILOAD 4
IFEQ L16
GETSTATIC com/monmmo/client/af/h/ed$d.d:Lcom/monmmo/client/af/h/ed$d;
GOTO L17
L16:
GETSTATIC com/monmmo/client/af/h/ed$d.c:Lcom/monmmo/client/af/h/ed$d;
L17:
ICONST_1
ICONST_0
ICONST_0
BIPUSH 48
ACONST_NULL
ASTORE 14
ISTORE 15
ISTORE 16
ISTORE 17
ISTORE 18
ASTORE 19
ASTORE 20
ASTORE 21
NEW com/monmmo/client/af/h/ed$c
DUP
ALOAD 21
ALOAD 20
ALOAD 19
ILOAD 18
ILOAD 17
ILOAD 16
ILOAD 15
ALOAD 14
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
AASTORE
ALOAD 5
ICONST_1
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "ID"
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ed.q()Ljava/lang/String;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ed.r()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;[   ]
ILOAD 3
IFEQ L18
GETSTATIC com/monmmo/client/af/h/ed$d.a:Lcom/monmmo/client/af/h/ed$d;
GOTO L19
L18:
GETSTATIC com/monmmo/client/af/h/ed$d.b:Lcom/monmmo/client/af/h/ed$d;
L19:
ICONST_0
ICONST_0
ICONST_0
BIPUSH 56
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
AASTORE
ALOAD 5
ICONST_2
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Money"
GETSTATIC com/monmmo/client/af/n/b.a:Lcom/monmmo/client/af/n/b;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.e()I
ICONST_0
ICONST_2
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/n/b.a(Lcom/monmmo/client/af/n/b;IZILjava/lang/Object;)Ljava/lang/String;
ACONST_NULL
ICONST_0
ICONST_0
ICONST_0
BIPUSH 60
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
AASTORE
ALOAD 5
ICONST_3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.g()Ljava/lang/Integer;
ASTORE 7
ISTORE 11
ASTORE 10
ICONST_0
ISTORE 8
ALOAD 7
IFNONNULL L20
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Mon Points"
LDC "?"
GETSTATIC com/monmmo/client/af/h/ed$d.b:Lcom/monmmo/client/af/h/ed$d;
ICONST_0
ICONST_0
ICONST_0
BIPUSH 56
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
GOTO L21
L20:
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Mon Points"
GETSTATIC com/monmmo/client/af/bb.a:Lcom/monmmo/client/af/bb;
ALOAD 7
INVOKEVIRTUAL java/lang/Integer.intValue()I
INVOKEVIRTUAL com/monmmo/client/af/bb.a(I)Ljava/lang/String;
ACONST_NULL
ICONST_0
ICONST_1
ICONST_0
BIPUSH 44
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
L21:
ASTORE 12
ALOAD 10
ILOAD 11
ALOAD 12
AASTORE
ALOAD 5
ICONST_4
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.g:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Boolean
INVOKEVIRTUAL java/lang/Boolean.booleanValue()Z
IFEQ N22
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Rewards calendar"
LDC "Open >"
ACONST_NULL
ICONST_0
ICONST_0
ICONST_1
BIPUSH 28
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
GOTO N23
N22:
ACONST_NULL
N23:
AASTORE
ALOAD 5
ICONST_5
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Pokedex"
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.c:Lcom/monmmo/client/ah/dc;
INVOKEVIRTUAL com/monmmo/client/ah/dc.d()I
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.c:Lcom/monmmo/client/ah/dc;
INVOKEVIRTUAL com/monmmo/client/ah/dc.e()I
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[ seen     caught]
ACONST_NULL
ICONST_0
ICONST_0
ICONST_0
BIPUSH 60
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
AASTORE
ALOAD 5
BIPUSH 6
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Badges"
ILOAD 2
ALOAD 1
INVOKEINTERFACE java/util/List.size()I
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.q()I
IFNE L22
LDC "   (no flag banks)"
GOTO L23
L22:
LDC ""
L23:
INVOKEDYNAMIC makeConcatWithConstants(IILjava/lang/String;)Ljava/lang/String;[/]
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.q()I
IFNE L24
GETSTATIC com/monmmo/client/af/h/ed$d.b:Lcom/monmmo/client/af/h/ed$d;
GOTO L25
L24:
GETSTATIC com/monmmo/client/af/h/ed$d.a:Lcom/monmmo/client/af/h/ed$d;
L25:
ICONST_0
ICONST_0
ICONST_0
BIPUSH 56
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
AASTORE
ALOAD 5
BIPUSH 7
NEW com/monmmo/client/af/h/ed$c
DUP
LDC "Level cap"
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.o()Ljava/lang/String;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.m()Z
IFEQ L26
GETSTATIC com/monmmo/client/af/h/ed$d.a:Lcom/monmmo/client/af/h/ed$d;
GOTO L27
L26:
GETSTATIC com/monmmo/client/af/h/ed$d.b:Lcom/monmmo/client/af/h/ed$d;
L27:
ICONST_0
ICONST_0
ICONST_0
BIPUSH 56
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/h/ed$c.<init>(Ljava/lang/String;Ljava/lang/String;Lcom/monmmo/client/af/h/ed$d;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
AASTORE
ALOAD 5
INVOKESTATIC kotlin/collections/CollectionsKt.listOfNotNull([Ljava/lang/Object;)Ljava/util/List;
ARETURN
