ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.b:Lcom/monmmo/client/ah/ll;
INVOKEVIRTUAL com/monmmo/client/ah/ll.b()Ljava/util/List;
INVOKEINTERFACE java/util/List.size()I
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.v()Z
IFEQ L0
ICONST_1 
GOTO L1
L0:
ICONST_0 
L1:
IADD 
ISTORE 2
ILOAD 2
IFGT L2
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
ARETURN 
L2:
LDC 8.0f
FSTORE 3
ALOAD 0
LDC 40.0f
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(F)F
FSTORE 4
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 3
FSUB 
FSTORE 5
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.C:Lkotlin/jvm/functions/Function3;
DUP 
IFNULL L3
ALOAD 1
FLOAD 5
FLOAD 4
FSUB 
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
FLOAD 5
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
INVOKEINTERFACE kotlin/jvm/functions/Function3.invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.floatValue()F
GOTO L4
L3:
POP 
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
L4:
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
FLOAD 3
FSUB 
FSTORE 6
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.4f
FMUL 
FADD 
FSTORE 7
FLOAD 6
FLOAD 7
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.A:Z
IFEQ N5
LDC 0.06f
GOTO N6
N5:
LDC 0.15f
N6:
FSTORE 9
FLOAD 8
ILOAD 2
I2F 
ILOAD 2
ICONST_1 
ISUB 
I2F 
FLOAD 9
FMUL 
FADD 
FDIV 
FSTORE 10
FLOAD 4
FLOAD 10
INVOKESTATIC java/lang/Math.min(FF)F
LDC 18.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 11
ILOAD 2
ICONST_1 
IF_ICMPLE N7
FLOAD 8
ILOAD 2
I2F 
FLOAD 11
FMUL 
FSUB 
ILOAD 2
ICONST_1 
ISUB 
I2F 
FDIV 
GOTO N8
N7:
FLOAD 8
N8:
FSTORE 12
FLOAD 12
FLOAD 11
FLOAD 9
FMUL 
FLOAD 11
LDC 0.15f
FMUL 
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(FFF)F
FSTORE 13
FLOAD 11
FLOAD 13
FADD 
FSTORE 14
FLOAD 5
FLOAD 11
FCONST_2 
FDIV 
FSUB 
FSTORE 15
ICONST_0 
ILOAD 2
INVOKESTATIC kotlin/ranges/RangesKt.until(II)Lkotlin/ranges/IntRange;
CHECKCAST java/lang/Iterable
ASTORE 16
ICONST_0 
ISTORE 17
ALOAD 16
ASTORE 18
NEW java/util/ArrayList
DUP 
ALOAD 16
BIPUSH 10
INVOKESTATIC kotlin/collections/CollectionsKt.collectionSizeOrDefault(Ljava/lang/Iterable;I)I
INVOKESPECIAL java/util/ArrayList.<init>(I)V
CHECKCAST java/util/Collection
ASTORE 19
ICONST_0 
ISTORE 20
ALOAD 18
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 21
L5:
ALOAD 21
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L8
ALOAD 21
CHECKCAST kotlin/collections/IntIterator
INVOKEVIRTUAL kotlin/collections/IntIterator.nextInt()I
ISTORE 22
ALOAD 19
ILOAD 22
ISTORE 23
ASTORE 26
ICONST_0 
ISTORE 24
ILOAD 23
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.b:Lcom/monmmo/client/ah/ll;
INVOKEVIRTUAL com/monmmo/client/ah/ll.b()Ljava/util/List;
INVOKEINTERFACE java/util/List.size()I
IF_ICMPGE L6
ILOAD 23
GOTO L7
L6:
ICONST_M1 
L7:
ISTORE 25
NEW com/monmmo/client/af/h/ci$a
DUP 
ILOAD 25
FLOAD 15
FLOAD 6
FLOAD 11
FCONST_2 
FDIV 
FSUB 
ILOAD 23
I2F 
FLOAD 14
FMUL 
FSUB 
FLOAD 11
FLOAD 13
FCONST_2 
FDIV 
INVOKESPECIAL com/monmmo/client/af/h/ci$a.<init>(IFFFF)V
ALOAD 26
SWAP 
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L5
L8:
ALOAD 19
CHECKCAST java/util/List
NOP 
ARETURN 
