ALOAD 0
GETFIELD com/monmmo/client/ah/bu.f:Ljava/util/ArrayList;
CHECKCAST java/util/Collection
INVOKEINTERFACE java/util/Collection.isEmpty()Z
IFNE L0
ICONST_1 
GOTO L1
L0:
ICONST_0 
L1:
IFEQ L2
ALOAD 0
GETFIELD com/monmmo/client/ah/bu.f:Ljava/util/ArrayList;
INVOKEVIRTUAL java/util/ArrayList.size()I
INVOKEDYNAMIC makeConcatWithConstants(I)Ljava/lang/String;[chat: the session ended --  line(s) dropped]
GETSTATIC java/lang/System.out:Ljava/io/PrintStream;
SWAP 
INVOKEVIRTUAL java/io/PrintStream.println(Ljava/lang/Object;)V
L2:
ALOAD 0
GETFIELD com/monmmo/client/ah/bu.f:Ljava/util/ArrayList;
INVOKEVIRTUAL java/util/ArrayList.clear()V
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/ah/bu.p()V
ALOAD 0
GETSTATIC com/monmmo/client/ah/bu.M:Lcom/monmmo/client/ah/bw;
PUTFIELD com/monmmo/client/ah/bu.i:Lcom/monmmo/client/ah/bw;
RETURN 
