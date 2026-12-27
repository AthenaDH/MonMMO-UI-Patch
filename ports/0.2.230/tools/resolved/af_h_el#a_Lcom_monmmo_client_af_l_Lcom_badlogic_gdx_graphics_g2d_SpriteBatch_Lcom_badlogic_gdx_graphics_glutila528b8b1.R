NEW com/monmmo/client/af/m/a
DUP 
FCONST_0 
FCONST_0 
ALOAD 4
GETFIELD com/badlogic/gdx/graphics/OrthographicCamera.viewportWidth:F
ALOAD 4
GETFIELD com/badlogic/gdx/graphics/OrthographicCamera.viewportHeight:F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 7
ALOAD 0
ALOAD 7
PUTFIELD com/monmmo/client/af/h/el.m:Lcom/monmmo/client/af/m/a;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/el.L()V
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/el.F()Z
ISTORE 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.d:Lcom/monmmo/client/af/h/aw;
INVOKEVIRTUAL com/monmmo/client/af/h/aw.a()Ljava/util/List;
ASTORE 9
LCONST_0 
LSTORE 10
ICONST_0 
ISTORE 12
ALOAD 9
CHECKCAST java/util/Collection
INVOKEINTERFACE java/util/Collection.size()I
ISTORE 13
L0:
ILOAD 12
ILOAD 13
IF_ICMPGE L2
ILOAD 12
BIPUSH 64
IF_ICMPGE L1
ALOAD 0
ALOAD 9
ILOAD 12
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/u
INVOKEVIRTUAL com/monmmo/client/af/h/el.a(Lcom/monmmo/client/af/h/u;)Lcom/badlogic/gdx/graphics/Texture;
IFNULL L1
LLOAD 10
LCONST_1 
ILOAD 12
LSHL 
LOR 
LSTORE 10
L1:
IINC 12 1
GOTO L0
L2:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/el.i()Z
IFEQ L6
ILOAD 8
IFNE L5
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.n:F
INVOKESTATIC java/lang/Float.isNaN(F)Z
IFNE L5
LLOAD 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.aa:J
LCMP 
IFNE L5
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.q:F
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCMPG 
IFNE L3
ICONST_1 
GOTO L4
L3:
ICONST_0 
L4:
IFEQ L5
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.r:I
ALOAD 9
INVOKEINTERFACE java/util/List.size()I
IF_ICMPEQ L6
L5:
ICONST_1 
GOTO L7
L6:
ICONST_0 
L7:
ISTORE 12
ILOAD 12
IFEQ L8
ALOAD 0
FCONST_1 
PUTFIELD com/monmmo/client/af/h/el.p:F
L8:
ILOAD 12
IFNE L11
ILOAD 8
IFNE L11
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.n:F
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/el.j()Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.v()F
FCMPG 
IFNE L9
ICONST_1 
GOTO L10
L9:
ICONST_0 
L10:
IFEQ L11
LLOAD 10
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.aa:J
LCMP 
IFEQ L12
L11:
ALOAD 0
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/el.a(Lcom/monmmo/client/af/l;)V
ALOAD 0
LLOAD 10
PUTFIELD com/monmmo/client/af/h/el.aa:J
ILOAD 12
IFEQ L12
ALOAD 0
ALOAD 1
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/el.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
L12:
NEW java/util/ArrayList
DUP 
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.f:Ljava/util/ArrayList;
INVOKEVIRTUAL java/util/ArrayList.size()I
INVOKESPECIAL java/util/ArrayList.<init>(I)V
ASTORE 13
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.f:Ljava/util/ArrayList;
INVOKEVIRTUAL java/util/ArrayList.iterator()Ljava/util/Iterator;
DUP 
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ASTORE 14
L13:
ALOAD 14
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L16
ALOAD 14
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
DUP 
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
CHECKCAST com/monmmo/client/af/h/gk
INVOKEVIRTUAL com/monmmo/client/af/h/gk.a()Ljava/lang/String;
ASTORE 15
ALOAD 0
ALOAD 15
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/el.f(Ljava/lang/String;Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
DUP 
IFNONNULL L15
POP 
GOTO L13
L15:
ASTORE 16
ALOAD 13
CHECKCAST java/util/Collection
ALOAD 15
INVOKESTATIC com/monmmo/client/af/h/gk.d(Ljava/lang/String;)Lcom/monmmo/client/af/h/gk;
ALOAD 16
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L13
L16:
ALOAD 13
CHECKCAST java/util/List
ASTORE 15
ICONST_0 
ISTORE 16
ALOAD 15
ALOAD 15
INVOKEINTERFACE java/util/List.size()I
INVOKEINTERFACE java/util/List.listIterator(I)Ljava/util/ListIterator;
ASTORE 17
N16:
ALOAD 17
INVOKEINTERFACE java/util/ListIterator.hasPrevious()Z
IFEQ N17
ALOAD 17
INVOKEINTERFACE java/util/ListIterator.previous()Ljava/lang/Object;
CHECKCAST kotlin/Pair
ASTORE 18
ICONST_0 
ISTORE 19
ALOAD 0
ALOAD 18
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/gk
INVOKEVIRTUAL com/monmmo/client/af/h/gk.a()Ljava/lang/String;
INVOKEVIRTUAL com/monmmo/client/af/h/el.j(Ljava/lang/String;)Z
IFEQ N16
ALOAD 17
INVOKEINTERFACE java/util/ListIterator.nextIndex()I
GOTO N18
N17:
ICONST_M1 
N18:
ISTORE 14
ALOAD 13
CHECKCAST java/lang/Iterable
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 15
ICONST_0 
ISTORE 16
L17:
ALOAD 15
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ N32
ILOAD 16
ISTORE 17
ILOAD 16
ICONST_1 
IADD 
ISTORE 16
ALOAD 15
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST kotlin/Pair
ASTORE 18
ILOAD 17
ILOAD 14
IF_ICMPLT L17
ALOAD 18
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/gk
INVOKEVIRTUAL com/monmmo/client/af/h/gk.a()Ljava/lang/String;
ASTORE 19
ALOAD 18
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 20
ALOAD 0
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/el.j(Ljava/lang/String;)Z
ISTORE 21
ALOAD 0
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/el.a(Ljava/lang/String;)Lcom/monmmo/client/af/h/ds;
ASTORE 22
ILOAD 21
IFEQ N20
ALOAD 1
GETSTATIC com/monmmo/client/af/h/el.ar:Lcom/badlogic/gdx/graphics/Color;
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
GOTO N21
N20:
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.i:Lcom/monmmo/client/af/h/en;
ALOAD 2
ALOAD 4
ICONST_0 
ILOAD 17
IADD 
ALOAD 0
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/el.i(Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/h/ct;
ALOAD 22
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/h/ds.b(FF)Lcom/monmmo/client/af/h/ep;
INVOKEVIRTUAL com/monmmo/client/af/h/en.a(Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;ILcom/monmmo/client/af/h/ct;Lcom/monmmo/client/af/h/ep;)Z
IFNE N21
ALOAD 1
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.082f
LDC 0.098f
LDC 0.18f
LDC 0.92f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.475f
LDC 0.498f
LDC 0.627f
LDC 0.85f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 12.0f
LDC 1.3f
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
N21:
ALOAD 0
ALOAD 19
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/el.g(Ljava/lang/String;Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
ASTORE 23
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.h:Ljava/util/LinkedHashMap;
ALOAD 19
INVOKESTATIC com/monmmo/client/af/h/gk.d(Ljava/lang/String;)Lcom/monmmo/client/af/h/gk;
INVOKEVIRTUAL java/util/LinkedHashMap.get(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/df
ASTORE 24
ALOAD 24
DUP 
IFNULL L18
ALOAD 1
ALOAD 23
ALOAD 0
INVOKEINTERFACE com/monmmo/client/af/h/df.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/el;)V
GOTO L19
L18:
POP 
ALOAD 6
ALOAD 19
INVOKESTATIC com/monmmo/client/af/h/gk.d(Ljava/lang/String;)Lcom/monmmo/client/af/h/gk;
ALOAD 23
ALOAD 1
INVOKEINTERFACE kotlin/jvm/functions/Function3.invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
POP 
L19:
ILOAD 21
IFNE N24
ALOAD 0
ALOAD 1
ALOAD 5
ALOAD 19
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/h/el.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Ljava/lang/String;Lcom/monmmo/client/af/m/a;)V
N24:
ALOAD 0
ALOAD 19
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/el.b(Ljava/lang/String;Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
IFNULL L20
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.l:Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.b:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.i()F
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.b:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.j()F
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.b:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.k()F
LDC 0.2f
INVOKEVIRTUAL com/badlogic/gdx/graphics/Color.set(FFFF)Lcom/badlogic/gdx/graphics/Color;
POP 
ILOAD 21
IFEQ N25
GETSTATIC com/monmmo/client/af/h/gq.a:Lcom/monmmo/client/af/h/gq;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/gq.a:Lcom/monmmo/client/af/h/gq;
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.ad:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/gr$a
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/gr$a.a(Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
INVOKEVIRTUAL com/monmmo/client/af/h/gq.c(Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.l:Lcom/badlogic/gdx/graphics/Color;
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.b:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.F()F
INVOKEVIRTUAL com/monmmo/client/af/h/gq.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;F)V
GOTO L20
N25:
GETSTATIC com/monmmo/client/af/h/gq.a:Lcom/monmmo/client/af/h/gq;
ALOAD 1
ALOAD 20
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.l:Lcom/badlogic/gdx/graphics/Color;
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.b:Lcom/monmmo/client/af/h/ds;
INVOKEVIRTUAL com/monmmo/client/af/h/ds.G()F
INVOKEVIRTUAL com/monmmo/client/af/h/gq.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;F)V
L20:
ALOAD 24
DUP 
IFNULL L21
ALOAD 1
ALOAD 23
ALOAD 0
INVOKEINTERFACE com/monmmo/client/af/h/df.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/el;)V
GOTO L22
L21:
POP 
L22:
ALOAD 1
ALOAD 3
ALOAD 2
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;)V
ALOAD 24
IFNULL L17
L23:
NOP 
ALOAD 24
ALOAD 2
ALOAD 4
INVOKEINTERFACE com/monmmo/client/af/h/df.a(Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;)V
L24:
GOTO L17
L25:
ASTORE 25
ALOAD 19
ALOAD 25
INVOKEVIRTUAL java/lang/Object.getClass()Ljava/lang/Class;
INVOKESTATIC kotlin/jvm/internal/Reflection.getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/reflect/KClass;
INVOKEINTERFACE kotlin/reflect/KClass.getSimpleName()Ljava/lang/String;
ALOAD 25
INVOKEVIRTUAL java/lang/Exception.getMessage()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;[fluidity: .drawGl FAILED (: ) -- the window keeps its chrome]
ASTORE 26
GETSTATIC java/lang/System.out:Ljava/io/PrintStream;
ALOAD 26
INVOKEVIRTUAL java/io/PrintStream.println(Ljava/lang/Object;)V
ALOAD 25
INVOKEVIRTUAL java/lang/Exception.printStackTrace()V
ALOAD 2
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/SpriteBatch.isDrawing()Z
IFEQ L17
ALOAD 2
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/SpriteBatch.end()V
GOTO L17
N32:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/el.K()Z
IFEQ L26
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.S:Ljava/lang/String;
IFNULL L27
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/el.D()V
GOTO L27
L26:
ALOAD 0
GETFIELD com/monmmo/client/af/h/el.N:Ljava/lang/String;
IFNONNULL L27
ALOAD 0
ALOAD 1
ALOAD 2
ALOAD 3
ALOAD 4
ALOAD 5
ALOAD 7
ICONST_0 
BIPUSH 64
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/el.a(Lcom/monmmo/client/af/h/el;Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/OrthographicCamera;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;ZILjava/lang/Object;)V
L27:
RETURN 
TRY L23 L24 L25 java/lang/Exception
