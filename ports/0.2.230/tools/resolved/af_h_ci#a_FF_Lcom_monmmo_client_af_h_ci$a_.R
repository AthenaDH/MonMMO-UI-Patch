ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.G:Ljava/util/List;
CHECKCAST java/lang/Iterable
ASTORE 3
ICONST_0 
ISTORE 4
ALOAD 3
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 5
L0:
ALOAD 5
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L1
ALOAD 5
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 6
ALOAD 6
CHECKCAST com/monmmo/client/af/h/ci$a
ASTORE 7
ICONST_0 
ISTORE 8
ALOAD 7
FLOAD 1
FLOAD 2
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.e()F
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.a(FFF)Z
IFEQ L0
ALOAD 6
GOTO L2
L1:
ACONST_NULL 
L2:
CHECKCAST com/monmmo/client/af/h/ci$a
ARETURN 
