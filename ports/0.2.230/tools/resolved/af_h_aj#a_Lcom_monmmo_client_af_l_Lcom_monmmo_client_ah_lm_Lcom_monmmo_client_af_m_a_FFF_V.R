ALOAD 1
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 8.0f
FLOAD 6
FMUL 
FADD 
FSTORE 7
FLOAD 4
FLOAD 7
FSUB 
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCMPG 
IFGE L0
RETURN 
L0:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.w()Lcom/monmmo/client/ah/lp;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKEVIRTUAL com/monmmo/client/ah/lp.a(J)I
ISTORE 8
LDC 4.0f
FLOAD 6
FMUL 
FSTORE 9
FLOAD 7
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 9
ICONST_5 
I2F 
FMUL 
FSUB 
BIPUSH 6
I2F 
FDIV 
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 10
FLOAD 10
BIPUSH 6
I2F 
FMUL 
FLOAD 9
ICONST_5 
I2F 
FMUL 
FADD 
FSTORE 11
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 11
FSUB 
FCONST_2 
FDIV 
FADD 
FSTORE 12
ICONST_0 
ISTORE 13
L1:
ILOAD 13
BIPUSH 6
IF_ICMPGE L6
NEW com/monmmo/client/af/m/a
DUP 
FLOAD 12
ILOAD 13
I2F 
FLOAD 10
FLOAD 9
FADD 
FMUL 
FADD 
FLOAD 4
FLOAD 7
FSUB 
FLOAD 7
FLOAD 10
FSUB 
FCONST_2 
FDIV 
FADD 
FLOAD 10
FLOAD 10
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 14
GETSTATIC com/monmmo/client/af/h/ck.a:Lcom/monmmo/client/af/h/ck;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
FCONST_0 
FCONST_0 
FCONST_0 
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;)Z
IFEQ L2
LDC 0.45f
GOTO L3
L2:
LDC 0.22f
L3:
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 14
LDC 3.0f
ICONST_0 
ICONST_0 
BIPUSH 48
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/ck.a(Lcom/monmmo/client/af/h/ck;Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Lcom/monmmo/client/af/m/a;FZZILjava/lang/Object;)V
FLOAD 10
LDC 0.62f
FMUL 
FSTORE 15
GETSTATIC com/monmmo/client/af/h/ga.a:Lcom/monmmo/client/af/h/ga;
ALOAD 1
ILOAD 13
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 10
FLOAD 15
FSUB 
FCONST_2 
FDIV 
FADD 
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 10
FLOAD 15
FSUB 
FCONST_2 
FDIV 
FADD 
FLOAD 15
GETSTATIC com/monmmo/client/af/h/ga.a:Lcom/monmmo/client/af/h/ga;
ILOAD 8
ILOAD 13
INVOKEVIRTUAL com/monmmo/client/af/h/ga.a(II)Z
IFEQ L4
GETSTATIC com/monmmo/client/af/h/ga.a:Lcom/monmmo/client/af/h/ga;
INVOKEVIRTUAL com/monmmo/client/af/h/ga.a()Lcom/badlogic/gdx/graphics/Color;
GOTO L5
L4:
GETSTATIC com/monmmo/client/af/h/ga.a:Lcom/monmmo/client/af/h/ga;
INVOKEVIRTUAL com/monmmo/client/af/h/ga.b()Lcom/badlogic/gdx/graphics/Color;
L5:
INVOKEVIRTUAL com/monmmo/client/af/h/ga.a(Lcom/monmmo/client/af/l;IFFFLcom/badlogic/gdx/graphics/Color;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 14
ALOAD 0
ALOAD 2
ILOAD 13
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;Lcom/monmmo/client/ah/lm;I)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/af/h/aj;Lcom/monmmo/client/ah/lm;IFF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
IINC 13 1
GOTO L1
L6:
RETURN 
