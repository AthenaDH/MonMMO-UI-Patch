ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.d()F
FCONST_2 
FDIV 
FSTORE 3
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.d()F
LDC 0.2f
FMUL 
FCONST_2 
FDIV 
FSTORE 4
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.b()F
FLOAD 3
LDC 0.7f
FMUL 
FSUB 
FSTORE 5
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ci$a.c()F
FLOAD 3
LDC 0.7f
FMUL 
FADD 
FSTORE 6
ALOAD 1
FLOAD 5
FLOAD 6
FCONST_0 
FLOAD 4
LDC 1.5f
FADD 
FCONST_0 
LDC 360.0f
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.w:Lcom/monmmo/client/af/h/bj;
LDC 0.05f
LDC 0.06f
LDC 0.09f
LDC 0.95f
INVOKEVIRTUAL com/monmmo/client/af/h/bj.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
INVOKEVIRTUAL com/monmmo/client/af/l.a(FFFFFFLcom/badlogic/gdx/graphics/Color;)V
ALOAD 1
FLOAD 5
FLOAD 6
FCONST_0 
FLOAD 4
FCONST_0 
LDC 360.0f
ALOAD 0
GETFIELD com/monmmo/client/af/h/ci.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.i()Lcom/badlogic/gdx/graphics/Color;
INVOKEVIRTUAL com/monmmo/client/af/l.a(FFFFFFLcom/badlogic/gdx/graphics/Color;)V
RETURN 
