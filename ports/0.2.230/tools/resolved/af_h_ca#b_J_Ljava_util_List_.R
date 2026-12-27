ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.ac:Z
IFEQ L2
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.b:Lcom/monmmo/client/ah/ll;
LLOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/ll.a(J)Lcom/monmmo/client/ah/lm;
DUP
IFNULL L0
ASTORE 6
ICONST_0
ISTORE 7
ALOAD 6
INVOKESTATIC kotlin/collections/CollectionsKt.listOf(Ljava/lang/Object;)Ljava/util/List;
NOP
DUP
IFNONNULL L1
L0:
POP
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
L1:
ARETURN
L2:
ALOAD 0
LLOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.c(J)Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 3
ICONST_0
ISTORE 4
ALOAD 3
ASTORE 5
NEW java/util/ArrayList
DUP
INVOKESPECIAL java/util/ArrayList.<init>()V
CHECKCAST java/util/Collection
ASTORE 6
ICONST_0
ISTORE 7
ALOAD 5
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 8
L3:
ALOAD 8
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L7
ALOAD 8
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 9
ALOAD 9
CHECKCAST com/monmmo/client/ah/lm
ASTORE 10
ICONST_0
ISTORE 11
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L4
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.L:Lcom/monmmo/client/af/h/gp;
GETSTATIC com/monmmo/client/af/h/gp.a:Lcom/monmmo/client/af/h/gp;
IF_ACMPEQ L4
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
LLOAD 1
LCMP
IFNE L5
L4:
ICONST_1
GOTO L6
L5:
ICONST_0
L6:
IFEQ L3
ALOAD 6
ALOAD 9
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP
GOTO L3
L7:
ALOAD 6
CHECKCAST java/util/List
NOP
ARETURN
