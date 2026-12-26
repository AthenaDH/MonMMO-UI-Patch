ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.n()Lcom/monmmo/client/ah/lm;
DUP
IFNONNULL L0
POP
ICONST_0
IRETURN
L0:
ASTORE 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.L:Lcom/monmmo/client/af/h/gp;
GETSTATIC com/monmmo/client/af/h/gp.e:Lcom/monmmo/client/af/h/gp;
IF_ACMPNE L1
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.b(I)Z
IFEQ L1
ICONST_1
IRETURN
L1:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.q()Ljava/util/List;
ASTORE 2
ALOAD 2
ALOAD 2
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.L:Lcom/monmmo/client/af/h/gp;
INVOKEINTERFACE java/util/List.indexOf(Ljava/lang/Object;)I
ICONST_1
IADD
ALOAD 2
INVOKEINTERFACE java/util/List.size()I
IREM
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/gp
ASTORE 3
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/gp;)V
ALOAD 3
GETSTATIC com/monmmo/client/af/h/gp.e:Lcom/monmmo/client/af/h/gp;
IF_ACMPNE L12
ALOAD 0
NEW kotlin/ranges/IntRange
DUP
ICONST_0
ICONST_3
INVOKESPECIAL kotlin/ranges/IntRange.<init>(II)V
CHECKCAST java/lang/Iterable
ASTORE 4
ASTORE 12
ICONST_0
ISTORE 5
ALOAD 4
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 6
L2:
ALOAD 6
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L8
ALOAD 6
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 7
ALOAD 7
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 8
ICONST_0
ISTORE 9
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.l()Ljava/util/List;
ILOAD 8
INVOKESTATIC kotlin/collections/CollectionsKt.getOrNull(Ljava/util/List;I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/lm$b
DUP
IFNULL L6
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
ISTORE 10
ICONST_0
ISTORE 11
ILOAD 10
IFEQ L3
ICONST_1
GOTO L4
L3:
ICONST_0
L4:
NOP
ICONST_1
IF_ICMPNE L5
ICONST_1
GOTO L7
L5:
ICONST_0
GOTO L7
L6:
POP
ICONST_0
L7:
IFEQ L2
ALOAD 7
GOTO L9
L8:
ACONST_NULL
L9:
ALOAD 12
SWAP
CHECKCAST java/lang/Integer
DUP
IFNULL L10
INVOKEVIRTUAL java/lang/Integer.intValue()I
GOTO L11
L10:
POP
ICONST_0
L11:
PUTFIELD com/monmmo/client/af/h/ca.M:I
ALOAD 0
ICONST_M1
PUTFIELD com/monmmo/client/af/h/ca.N:I
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.N()V
L12:
ICONST_1
IRETURN
