ALOAD 0
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(Lcom/monmmo/client/af/m/a;)Ljava/util/List;
ASTORE 6
ALOAD 0
ALOAD 6
PUTFIELD com/monmmo/client/af/h/ci.G:Ljava/util/List;
ALOAD 0
ALOAD 0
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/ci.d(Ljava/util/List;)Lcom/monmmo/client/af/m/a;
PUTFIELD com/monmmo/client/af/h/ci.x:Lcom/monmmo/client/af/m/a;
ALOAD 0
ALOAD 6
CHECKCAST java/lang/Iterable
ASTORE 8
ASTORE 15
ICONST_0 
ISTORE 9
ALOAD 8
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 10
L0:
ALOAD 10
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L3
ALOAD 10
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 11
ALOAD 11
CHECKCAST com/monmmo/client/af/h/ci$a
ASTORE 12
ICONST_0 
ISTORE 13
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.a()I
ICONST_M1 
IF_ICMPNE L1
ICONST_1 
GOTO L2
L1:
ICONST_0 
L2:
IFEQ L0
ALOAD 11
GOTO L4
L3:
ACONST_NULL 
L4:
ALOAD 15
SWAP 
CHECKCAST com/monmmo/client/af/h/ci$a
DUP 
IFNULL L5
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.f()Lcom/monmmo/client/af/m/a;
GOTO L6
L5:
POP 
ACONST_NULL 
L6:
PUTFIELD com/monmmo/client/af/h/ci.o:Lcom/monmmo/client/af/m/a;
ALOAD 6
INVOKEINTERFACE java/util/List.isEmpty()Z
IFEQ L7
RETURN 
L7:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.i:Lcom/monmmo/client/af/h/ds;
GETSTATIC com/monmmo/client/af/h/m.d:Lcom/monmmo/client/af/h/m;
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
ICONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
FCONST_0 
ACONST_NULL 
BIPUSH -2
BIPUSH 31
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/ds.a(Lcom/monmmo/client/af/h/ds;Lcom/monmmo/client/af/h/m;FFFFFFFFFFFFFFFFFFFFFIFFFFFFFFFFFFFLcom/monmmo/client/af/h/ep;IILjava/lang/Object;)Lcom/monmmo/client/af/h/ds;
ASTORE 7
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.A:Z
IFEQ N9
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.s:Lcom/monmmo/client/af/h/gg;
DUP 
IFNULL N8
INVOKEINTERFACE com/monmmo/client/af/h/gg.e()Lcom/monmmo/client/ah/lm;
GOTO N10
N8:
POP 
ACONST_NULL 
GOTO N10
N9:
ACONST_NULL 
N10:
ASTORE 8
ALOAD 6
CHECKCAST java/lang/Iterable
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 9
ICONST_0 
ISTORE 10
L8:
ALOAD 9
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L10
ILOAD 10
ISTORE 11
ILOAD 10
ICONST_1 
IADD 
ISTORE 10
ALOAD 9
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/ci$a
ASTORE 12
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.f()Lcom/monmmo/client/af/m/a;
ASTORE 13
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.u:Lcom/monmmo/client/af/h/en;
ALOAD 3
ALOAD 4
ICONST_1 
ILOAD 11
IADD 
NEW com/monmmo/client/af/h/ct
DUP 
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/h/ct.<init>(FFFF)V
ALOAD 7
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/h/ds.b(FF)Lcom/monmmo/client/af/h/ep;
INVOKEVIRTUAL com/monmmo/client/af/h/en.a(Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;ILcom/monmmo/client/af/h/ct;Lcom/monmmo/client/af/h/ep;)Z
POP 
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.a()I
ICONST_M1 
IF_ICMPNE L9
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.d()F
LDC 0.5f
FMUL 
FSTORE 14
ALOAD 0
ALOAD 1
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.b()F
FLOAD 14
FCONST_2 
FDIV 
FSUB 
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.c()F
FLOAD 14
FCONST_2 
FDIV 
FSUB 
FLOAD 14
FLOAD 14
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
GOTO L8
L9:
ALOAD 0
ALOAD 1
ALOAD 12
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/af/h/ci.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/ci$a;Lcom/monmmo/client/ah/lm;)V
GOTO L8
L10:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.b:Lcom/monmmo/client/ah/ll;
INVOKEVIRTUAL com/monmmo/client/ah/ll.b()Ljava/util/List;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ci.j()I
INVOKESTATIC kotlin/collections/CollectionsKt.getOrNull(Ljava/util/List;I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/lm
DUP 
IFNULL L11
ASTORE 11
ICONST_0 
ISTORE 12
ALOAD 6
INVOKESTATIC kotlin/collections/CollectionsKt.first(Ljava/util/List;)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/ci$a
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.d()F
LDC 0.66f
FMUL 
FSTORE 13
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.D:Lkotlin/jvm/functions/Function1;
ALOAD 11
INVOKEINTERFACE kotlin/jvm/functions/Function1.invoke(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/Texture
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.p:Lcom/monmmo/client/af/h/gf;
INVOKEVIRTUAL com/monmmo/client/af/h/gf.d()F
FLOAD 13
FCONST_2 
FDIV 
FSUB 
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.p:Lcom/monmmo/client/af/h/gf;
INVOKEVIRTUAL com/monmmo/client/af/h/gf.e()F
FLOAD 13
FCONST_2 
FDIV 
FSUB 
FLOAD 13
FLOAD 13
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
NOP 
GOTO L12
L11:
POP 
NOP 
L12:
ALOAD 1
ALOAD 2
ALOAD 3
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;)V
RETURN 
