ICONST_0
BIPUSH 6
INVOKESTATIC kotlin/ranges/RangesKt.until(II)Lkotlin/ranges/IntRange;
ASTORE 1
ICONST_0
ISTORE 2
ALOAD 1
ASTORE 3
NEW java/util/ArrayList
DUP
ALOAD 1
BIPUSH 10
INVOKESTATIC kotlin/collections/CollectionsKt.collectionSizeOrDefault(Ljava/lang/Iterable;I)I
INVOKESPECIAL java/util/ArrayList.<init>(I)V
ASTORE 4
ICONST_0
ISTORE 5
ALOAD 3
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 6
L0:
ALOAD 6
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L15
ALOAD 6
CHECKCAST kotlin/collections/IntIterator
INVOKEVIRTUAL kotlin/collections/IntIterator.nextInt()I
DUP
ISTORE 8
ISTORE 9
ALOAD 4
ASTORE 10
ICONST_0
ISTORE 11
ALOAD 0
GETFIELD com/monmmo/client/af/bn.party:Lcom/monmmo/client/ah/ll;
ILOAD 9
INVOKEVIRTUAL com/monmmo/client/ah/ll.a(I)Lcom/monmmo/client/ah/lm;
ASTORE 12
ALOAD 12
IFNONNULL L1
ACONST_NULL
ASTORE 7
GOTO L14
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/bn.d:Lcom/monmmo/client/af/m;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m.c(Lcom/monmmo/client/ah/lm;)I
ISTORE 15
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
ASTORE 16
ALOAD 16
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 17
ICONST_0
ISTORE 18
ILOAD 17
IFEQ P4
ALOAD 16
GOTO P5
P4:
ACONST_NULL
P5:
ASTORE 19
ALOAD 19
IFNULL P6
ALOAD 19
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 17
ICONST_0
ISTORE 18
ALOAD 0
GETFIELD com/monmmo/client/af/bn.d:Lcom/monmmo/client/af/m;
ILOAD 17
INVOKEVIRTUAL com/monmmo/client/af/m.g(I)Ljava/lang/String;
ASTORE 13
GOTO P7
P6:
ACONST_NULL
ASTORE 13
P7:
ALOAD 13
ASTORE 20
ALOAD 0
GETFIELD com/monmmo/client/af/bn.d:Lcom/monmmo/client/af/m;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m.f(Lcom/monmmo/client/ah/lm;)Ljava/lang/Integer;
ASTORE 21
NEW com/monmmo/client/af/b/u$b
DUP
ALOAD 0
GETFIELD com/monmmo/client/af/bn.d:Lcom/monmmo/client/af/m;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m.a(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.g()I
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
ALOAD 21
IFNULL L4
ALOAD 21
INVOKEVIRTUAL java/lang/Integer.intValue()I
GOTO L5
L4:
ICONST_0
L5:
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.i()I
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.h()I
IFGT L12
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L12
ICONST_1
GOTO L13
L12:
ICONST_0
L13:
ICONST_0
ALOAD 0
GETFIELD com/monmmo/client/af/bn.d:Lcom/monmmo/client/af/m;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
ICONST_0
ICONST_2
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/m.a(Lcom/monmmo/client/af/m;IZILjava/lang/Object;)Lcom/badlogic/gdx/graphics/Texture;
ILOAD 15
ALOAD 20
ICONST_0
SIPUSH 1024
ACONST_NULL
INVOKESPECIAL com/monmmo/client/af/b/u$b.<init>(Ljava/lang/String;IIIIZZLcom/badlogic/gdx/graphics/Texture;ILjava/lang/String;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
ASTORE 7
L14:
ALOAD 10
ALOAD 7
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP
GOTO L0
L15:
ALOAD 4
CHECKCAST java/util/List
ARETURN
