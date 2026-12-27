ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 10
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FCMPG
IFLT L0
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 20.0f
FCMPG
IFGE L1
L0:
RETURN
L1:
GETSTATIC com/monmmo/client/af/h/ej.a:Lcom/monmmo/client/af/h/ej;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 2
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ej.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;)V
ILOAD 5
IFEQ L2
GETSTATIC com/monmmo/client/af/h/ej.a:Lcom/monmmo/client/af/h/ej;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 2
ALOAD 4
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ej.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;Z)V
L2:
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
ALOAD 2
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FSTORE 11
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.n:Lcom/monmmo/client/af/h/at;
INVOKEVIRTUAL com/monmmo/client/af/h/at.a()Z
IFEQ N3
LDC 12.0f
GOTO N4
N3:
LDC 6.0f
N4:
FSTORE 19
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 19
FADD
FSTORE 12
ALOAD 6
ASTORE 13
ACONST_NULL
ASTORE 9
ALOAD 13
IFNULL L3
ALOAD 13
ASTORE 14
ICONST_0
ISTORE 15
ALOAD 14
ASTORE 16
GETSTATIC java/util/Locale.ROOT:Ljava/util/Locale;
ASTORE 17
ALOAD 17
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ALOAD 16
ALOAD 17
INVOKEVIRTUAL java/lang/String.toLowerCase(Ljava/util/Locale;)Ljava/lang/String;
ASTORE 18
ALOAD 18
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.c:Lcom/monmmo/client/af/m;
ALOAD 18
INVOKEVIRTUAL com/monmmo/client/af/m.c(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 9
L3:
ALOAD 9
IFNULL L5
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.6f
FMUL
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.2f
FMUL
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 8
ALOAD 1
ALOAD 9
FLOAD 12
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 8
FSUB
FCONST_2
FDIV
FADD
FLOAD 8
FCONST_2
FMUL
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
FLOAD 12
FLOAD 8
FCONST_2
FMUL
LDC 4.0f
FADD
FADD
FSTORE 12
L5:
FLOAD 19
LDC 10.0f
FADD
FSTORE 8
ALOAD 1
ILOAD 5
IFEQ L6
GETSTATIC com/badlogic/gdx/graphics/Color.WHITE:Lcom/badlogic/gdx/graphics/Color;
GOTO L7
L6:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
L7:
ALOAD 1
ALOAD 3
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 8
FSUB
FLOAD 12
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 12
FLOAD 11
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
ALOAD 1
ILOAD 5
IFEQ L8
GETSTATIC com/badlogic/gdx/graphics/Color.WHITE:Lcom/badlogic/gdx/graphics/Color;
GOTO L9
L8:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
L9:
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 19
FSUB
LDC 3.0f
FSUB
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_2
FDIV
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;FF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 2
ALOAD 0
ALOAD 7
ALOAD 2
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/q;Lkotlin/jvm/functions/Function1;Lcom/monmmo/client/af/m/a;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/q.lambda$a$18(Lkotlin/jvm/functions/Function1;Lcom/monmmo/client/af/m/a;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; (5), (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
RETURN
