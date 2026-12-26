ALOAD 0
GETFIELD com/monmmo/client/af/h/el.K:Z
IFNE L0
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
ARETURN 
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.f:Ljava/util/ArrayList;
CHECKCAST java/lang/Iterable
ASTORE 2
ICONST_0 
ISTORE 3
ALOAD 2
ASTORE 4
NEW java/util/ArrayList
DUP 
INVOKESPECIAL java/util/ArrayList.<init>()V
CHECKCAST java/util/Collection
ASTORE 5
ICONST_0 
ISTORE 6
ALOAD 4
ASTORE 7
ICONST_0 
ISTORE 8
ALOAD 7
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 9
L1:
ALOAD 9
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L6
ALOAD 9
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 10
ALOAD 10
ASTORE 11
ICONST_0 
ISTORE 12
ALOAD 11
CHECKCAST com/monmmo/client/af/h/gk
INVOKEVIRTUAL com/monmmo/client/af/h/gk.a()Ljava/lang/String;
ASTORE 13
ICONST_0 
ISTORE 14
ALOAD 0
ALOAD 13
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/el.f(Ljava/lang/String;Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
DUP 
IFNULL L4
ASTORE 15
ICONST_0 
ISTORE 16
ALOAD 5
ALOAD 15
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L5
L4:
POP 
L5:
NOP 
GOTO L1
L6:
NOP 
ALOAD 5
CHECKCAST java/util/List
NOP 
ARETURN 
