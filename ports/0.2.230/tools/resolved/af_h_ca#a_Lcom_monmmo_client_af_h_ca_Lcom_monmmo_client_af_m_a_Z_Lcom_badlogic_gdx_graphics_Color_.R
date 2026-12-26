NOP
ILOAD 2
IFNE L0
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a()Lcom/badlogic/gdx/graphics/Color;
GOTO L2
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;)Z
IFEQ L1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
GOTO L2
L1:
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
L2:
ARETURN
