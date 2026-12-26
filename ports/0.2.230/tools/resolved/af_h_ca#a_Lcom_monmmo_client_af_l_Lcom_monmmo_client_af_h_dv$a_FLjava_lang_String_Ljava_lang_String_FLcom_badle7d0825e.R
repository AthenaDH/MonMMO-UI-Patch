ALOAD 0
ALOAD 1
ALOAD 2
FLOAD 3
ALOAD 4
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FLjava/lang/String;F)Lcom/monmmo/client/af/m/a;
ASTORE 9
ALOAD 2
LDC 125.0f
FLOAD 3
LDC 110.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 10
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 10
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;F)V
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 11
ALOAD 1
ALOAD 7
ALOAD 1
ALOAD 5
FLOAD 11
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 0
ALOAD 1
ALOAD 10
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 8
IFNULL L0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
NEW com/monmmo/client/af/m/a
DUP
ALOAD 9
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
ALOAD 9
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FSUB
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ALOAD 8
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
L0:
ALOAD 10
ARETURN
