ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.f:Lcom/monmmo/client/a/b;
ASTORE 5
ALOAD 5
IFNONNULL L0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.o:Lcom/monmmo/client/af/h/bc;
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/bc.d(FF)Z
IRETURN
L0:
ALOAD 5
ASTORE 6
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.j:Lcom/monmmo/client/af/c$a;
ASTORE 7
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.i:Lcom/monmmo/client/af/c$b;
GETSTATIC com/monmmo/client/af/c$b.b:Lcom/monmmo/client/af/c$b;
IF_ACMPNE L1
ALOAD 7
IFNULL L1
GETSTATIC com/monmmo/client/af/c.a:Lcom/monmmo/client/af/c;
ALOAD 7
ALOAD 6
FLOAD 1
FLOAD 2
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ed;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ed.lambda$a$0(Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/c$a;Lcom/monmmo/client/a/b;FFLkotlin/jvm/functions/Function1;)Z
IRETURN
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.k:Ljava/util/List;
ASTORE 8
ICONST_0
ISTORE 9
ALOAD 8
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 10
L2:
ALOAD 10
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L4
ALOAD 10
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 11
ALOAD 11
CHECKCAST kotlin/Pair
ASTORE 12
ICONST_0
ISTORE 13
ALOAD 12
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a(FF)Z
IFNE L3
GOTO L2
L3:
ALOAD 11
ASTORE 4
GOTO L5
L4:
ACONST_NULL
ASTORE 4
L5:
ALOAD 4
CHECKCAST kotlin/Pair
ASTORE 5
ALOAD 5
IFNULL L6
ALOAD 5
ASTORE 6
ICONST_0
ISTORE 7
ALOAD 0
ALOAD 6
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/c$b
INVOKEVIRTUAL com/monmmo/client/af/h/ed.a(Lcom/monmmo/client/af/c$b;)V
ICONST_1
IRETURN
L6:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.o:Lcom/monmmo/client/af/h/bc;
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/bc.d(FF)Z
IRETURN
