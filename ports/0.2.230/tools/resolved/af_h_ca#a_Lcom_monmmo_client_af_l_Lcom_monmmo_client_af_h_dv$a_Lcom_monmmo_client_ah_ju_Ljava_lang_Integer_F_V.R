ALOAD 0
ALOAD 1
ALOAD 2
ALOAD 0
ICONST_0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
LDC "Information:"
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FLjava/lang/String;F)Lcom/monmmo/client/af/m/a;
POP
ALOAD 2
LDC 20.0f
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
LDC 215.0f
LDC 302.0f
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
FSUB
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 6
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 6
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;F)V
NEW com/monmmo/client/af/m/a
DUP
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 4.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 7
ALOAD 1
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 8
NEW kotlin/jvm/internal/Ref$FloatRef
DUP
INVOKESPECIAL kotlin/jvm/internal/Ref$FloatRef.<init>()V
ASTORE 9
ALOAD 9
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
PUTFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
GETSTATIC com/monmmo/client/af/h/y.a:Lcom/monmmo/client/af/h/y;
ALOAD 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.q:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.intValue()I
ALOAD 4
INVOKEDYNAMIC invoke()Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.f(J)Ljava/lang/String; (6), (Ljava/lang/Long;)Ljava/lang/String;]
INVOKEVIRTUAL com/monmmo/client/af/h/y.a(Lcom/monmmo/client/ah/ju;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 10
L0:
ALOAD 10
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L1
ALOAD 10
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/util/List
ASTORE 11
ALOAD 1
ALOAD 7
FLOAD 5
ALOAD 9
FLOAD 8
ALOAD 11
ACONST_NULL
BIPUSH 64
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;FLkotlin/jvm/internal/Ref$FloatRef;FLjava/util/List;Lcom/badlogic/gdx/graphics/Color;ILjava/lang/Object;)V
GOTO L0
L1:
RETURN
