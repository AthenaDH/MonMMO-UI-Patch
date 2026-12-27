ILOAD 4
ICONST_1
IF_ICMPNE L0
INVOKESTATIC com/monmmo/client/af/h/r.b()Lkotlin/enums/EnumEntries;
INVOKEINTERFACE kotlin/enums/EnumEntries.size()I
GOTO L1
L0:
ICONST_3
L1:
ISTORE 5
ICONST_0
ISTORE 6
L2:
ILOAD 6
ILOAD 4
IF_ICMPGE L10
NEW com/monmmo/client/af/m/a
DUP
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ILOAD 6
ICONST_1
IADD
I2F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FMUL
ILOAD 4
I2F
FDIV
FSUB
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ILOAD 4
I2F
FDIV
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 7
INVOKESTATIC com/monmmo/client/af/h/r.b()Lkotlin/enums/EnumEntries;
ILOAD 6
ILOAD 5
IMUL
INVOKESTATIC kotlin/collections/CollectionsKt.drop(Ljava/lang/Iterable;I)Ljava/util/List;
ILOAD 5
INVOKESTATIC kotlin/collections/CollectionsKt.take(Ljava/lang/Iterable;I)Ljava/util/List;
ASTORE 8
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 7
ALOAD 8
INVOKEINTERFACE java/util/List.size()I
INVOKEVIRTUAL com/monmmo/client/af/h/bo.b(Lcom/monmmo/client/af/m/a;I)Ljava/util/List;
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 9
ICONST_0
ISTORE 10
L3:
ALOAD 9
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L9
ILOAD 10
IINC 10 1
ISTORE 11
ALOAD 9
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 12
ALOAD 8
ILOAD 11
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/r
ASTORE 13
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FCMPG
IFGE P4
GOTO L3
P4:
ALOAD 13
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.F:Lcom/monmmo/client/af/h/r;
IF_ACMPNE L4
ICONST_1
GOTO L5
L4:
ICONST_0
L5:
ISTORE 14
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
LDC 1.15f
FMUL
FSTORE 15
ALOAD 1
ILOAD 14
IFEQ P7
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
GOTO P8
P7:
GETSTATIC com/monmmo/client/af/h/q.DG_MUTED:Lcom/badlogic/gdx/graphics/Color;
P8:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/h/r.a()Ljava/lang/String;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.5f
FMUL
FADD
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
ALOAD 12
FLOAD 15
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 15
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ILOAD 14
IFEQ L8
LDC 3.0f
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FMUL
FCONST_1
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.18f
FMUL
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 16
ALOAD 1
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.1f
FMUL
FADD
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 0.5f
FADD
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.8f
FMUL
FCONST_1
INVOKESTATIC java/lang/Math.max(FF)F
FLOAD 16
FLOAD 16
LDC 0.5f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
L8:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 12
ALOAD 0
ALOAD 13
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;Lcom/monmmo/client/af/h/r;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$13(Lcom/monmmo/client/af/h/r;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
GOTO L3
L9:
IINC 6 1
GOTO L2
L10:
ALOAD 1
GETSTATIC com/monmmo/client/af/h/q.DG_BORDER:Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
FADD
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
FSUB
FCONST_1
INVOKESTATIC java/lang/Math.max(FF)F
FCONST_1
LDC 0.5f
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
RETURN
