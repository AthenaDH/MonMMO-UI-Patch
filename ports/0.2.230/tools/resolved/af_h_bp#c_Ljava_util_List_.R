ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.b:Lcom/monmmo/client/ah/ix;
INVOKEVIRTUAL com/monmmo/client/ah/ix.c()Z
IFNE L0
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
ARETURN 
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.e:Lcom/monmmo/client/af/h/bp$b;
INVOKEINTERFACE com/monmmo/client/af/h/bp$b.a()J
LSTORE 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.b:Lcom/monmmo/client/ah/ix;
INVOKEVIRTUAL com/monmmo/client/ah/ix.e()Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 3
ICONST_0 
ISTORE 4
ALOAD 3
INSTANCEOF java/util/Collection
IFEQ L1
ALOAD 3
CHECKCAST java/util/Collection
INVOKEINTERFACE java/util/Collection.isEmpty()Z
IFEQ L1
ICONST_1 
GOTO L6
L1:
ALOAD 3
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 5
L2:
ALOAD 5
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L5
ALOAD 5
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 6
ALOAD 6
CHECKCAST com/monmmo/client/ah/ix$c
ASTORE 7
ICONST_0 
ISTORE 8
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
LLOAD 1
LCMP 
IFEQ L3
ICONST_1 
GOTO L4
L3:
ICONST_0 
L4:
IFEQ L2
ICONST_0 
GOTO L6
L5:
ICONST_1 
L6:
IFEQ L7
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
ARETURN 
L7:
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.b:Lcom/monmmo/client/ah/ix;
INVOKEVIRTUAL com/monmmo/client/ah/ix.d()J
LSTORE 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.b:Lcom/monmmo/client/ah/ix;
INVOKEVIRTUAL com/monmmo/client/ah/ix.e()Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 5
ICONST_0 
ISTORE 6
ALOAD 5
ASTORE 7
NEW java/util/ArrayList
DUP 
INVOKESPECIAL java/util/ArrayList.<init>()V
CHECKCAST java/util/Collection
ASTORE 8
ICONST_0 
ISTORE 9
ALOAD 7
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 10
L8:
ALOAD 10
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L11
ALOAD 10
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 11
ALOAD 11
CHECKCAST com/monmmo/client/ah/ix$c
ASTORE 12
ICONST_0 
ISTORE 13
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
LLOAD 3
LCMP 
IFNE L9
ICONST_1 
GOTO L10
L9:
ICONST_0 
L10:
IFEQ L8
ALOAD 8
ALOAD 11
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L8
L11:
ALOAD 8
CHECKCAST java/util/List
NOP 
CHECKCAST java/util/Collection
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.b:Lcom/monmmo/client/ah/ix;
INVOKEVIRTUAL com/monmmo/client/ah/ix.e()Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 5
ASTORE 31
ICONST_0 
ISTORE 6
ALOAD 5
ASTORE 7
NEW java/util/ArrayList
DUP 
INVOKESPECIAL java/util/ArrayList.<init>()V
CHECKCAST java/util/Collection
ASTORE 8
ICONST_0 
ISTORE 9
ALOAD 7
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 10
L12:
ALOAD 10
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L15
ALOAD 10
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 11
ALOAD 11
CHECKCAST com/monmmo/client/ah/ix$c
ASTORE 12
ICONST_0 
ISTORE 13
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
LLOAD 3
LCMP 
IFEQ L13
ICONST_1 
GOTO L14
L13:
ICONST_0 
L14:
IFEQ L12
ALOAD 8
ALOAD 11
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L12
L15:
ALOAD 8
CHECKCAST java/util/List
NOP 
ALOAD 31
SWAP 
CHECKCAST java/lang/Iterable
INVOKESTATIC kotlin/collections/CollectionsKt.plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 5
ICONST_0 
ISTORE 6
ALOAD 5
ASTORE 7
NEW java/util/ArrayList
DUP 
ALOAD 5
BIPUSH 10
INVOKESTATIC kotlin/collections/CollectionsKt.collectionSizeOrDefault(Ljava/lang/Iterable;I)I
INVOKESPECIAL java/util/ArrayList.<init>(I)V
CHECKCAST java/util/Collection
ASTORE 8
ICONST_0 
ISTORE 9
ALOAD 7
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 10
L16:
ALOAD 10
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L28
ALOAD 10
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 11
ALOAD 8
ALOAD 11
CHECKCAST com/monmmo/client/ah/ix$c
ASTORE 12
ASTORE 31
ICONST_0 
ISTORE 13
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
LLOAD 1
LCMP 
IFNE L17
ICONST_1 
GOTO L18
L17:
ICONST_0 
L18:
ISTORE 14
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.b()Ljava/lang/String;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
LLOAD 3
LCMP 
IFNE L19
ICONST_1 
GOTO L20
L19:
ICONST_0 
L20:
ILOAD 14
IFNE L21
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.c()Z
IFEQ L22
L21:
ICONST_1 
GOTO L23
L22:
ICONST_0 
L23:
NOP 
ILOAD 14
IFEQ N26
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.e:Lcom/monmmo/client/af/h/bp$b;
INVOKEINTERFACE com/monmmo/client/af/h/bp$b.c()Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 15
GETSTATIC com/monmmo/client/af/h/bp.a:Lcom/monmmo/client/af/h/bp$a;
ASTORE 16
ISTORE 17
ISTORE 18
ASTORE 19
LSTORE 20
ICONST_0 
ISTORE 22
ALOAD 15
ASTORE 23
NEW java/util/ArrayList
DUP 
ALOAD 15
BIPUSH 10
INVOKESTATIC kotlin/collections/CollectionsKt.collectionSizeOrDefault(Ljava/lang/Iterable;I)I
INVOKESPECIAL java/util/ArrayList.<init>(I)V
CHECKCAST java/util/Collection
ASTORE 24
ICONST_0 
ISTORE 25
ALOAD 23
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 26
N24:
ALOAD 26
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ N25
ALOAD 26
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 27
ALOAD 24
ALOAD 27
CHECKCAST com/monmmo/client/ah/lm
ASTORE 28
ASTORE 29
ICONST_0 
ISTORE 30
ALOAD 16
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/af/h/bp$a.a(Lcom/monmmo/client/ah/lm;)Lcom/monmmo/client/x/f$c;
ALOAD 29
SWAP 
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO N24
N25:
ALOAD 24
CHECKCAST java/util/List
NOP 
ASTORE 29
LLOAD 20
ALOAD 19
ILOAD 18
ILOAD 17
ALOAD 29
GOTO L27
N26:
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.c()Z
IFEQ L26
ALOAD 0
GETFIELD com/monmmo/client/af/h/bp.c:Lcom/monmmo/client/x/e;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/ix$c.a()J
INVOKEVIRTUAL com/monmmo/client/x/e.a(J)Lcom/monmmo/client/x/f$b;
DUP 
IFNULL L24
INVOKEVIRTUAL com/monmmo/client/x/f$b.e()Ljava/util/List;
GOTO L25
L24:
POP 
ACONST_NULL 
L25:
DUP 
IFNONNULL L27
POP 
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
GOTO L27
L26:
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
L27:
ILOAD 14
ISTORE 32
ASTORE 33
ISTORE 34
ISTORE 35
ASTORE 36
LSTORE 37
NEW com/monmmo/client/af/h/bp$c
DUP 
LLOAD 37
ALOAD 36
ILOAD 35
ILOAD 34
ALOAD 33
ILOAD 32
INVOKESPECIAL com/monmmo/client/af/h/bp$c.<init>(JLjava/lang/String;ZZLjava/util/List;Z)V
NOP 
ALOAD 31
SWAP 
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L16
L28:
ALOAD 8
CHECKCAST java/util/List
NOP 
ARETURN 
