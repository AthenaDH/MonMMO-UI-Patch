ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ek.f()Z
IFNE L0
RETURN 
L0:
ALOAD 1
ALOAD 2
LDC 0.165f
LDC 0.188f
LDC 0.29f
LDC 0.65f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 3
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ek.c()I
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ek.b()I
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ek.a()I
INVOKEVIRTUAL com/monmmo/client/af/h/bo.a(Lcom/monmmo/client/af/m/a;III)Lcom/monmmo/client/af/m/a;
ASTORE 7
ALOAD 1
ALOAD 2
LDC 0.741f
LDC 0.604f
FCONST_1 
LDC 0.85f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
ALOAD 6
IFNONNULL L1
RETURN 
L1:
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
FCONST_2 
FDIV 
FSTORE 8
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 8
FSUB 
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 8
FADD 
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 9
NEW kotlin/jvm/internal/Ref$FloatRef
DUP 
INVOKESPECIAL kotlin/jvm/internal/Ref$FloatRef.<init>()V
ASTORE 10
ALOAD 2
ALOAD 9
ALOAD 10
ALOAD 7
ALOAD 6
ALOAD 3
INVOKEDYNAMIC invoke(Lkotlin/jvm/internal/Ref$FloatRef;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/dg;Lcom/monmmo/client/af/m/a;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ej.a(Lkotlin/jvm/internal/Ref$FloatRef;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/dg;Lcom/monmmo/client/af/m/a;FF)Lkotlin/Unit; (6), (Ljava/lang/Float;Ljava/lang/Float;)Lkotlin/Unit;]
ALOAD 6
ALOAD 3
ALOAD 7
ALOAD 10
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/dg;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lkotlin/jvm/internal/Ref$FloatRef;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ej.a(Lcom/monmmo/client/af/h/dg;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lkotlin/jvm/internal/Ref$FloatRef;FF)Lkotlin/Unit; (6), (Ljava/lang/Float;Ljava/lang/Float;)Lkotlin/Unit;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
RETURN 
