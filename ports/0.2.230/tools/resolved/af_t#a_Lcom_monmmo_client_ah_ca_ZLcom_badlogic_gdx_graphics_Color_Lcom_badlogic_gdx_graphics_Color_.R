ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/ca.c()Lcom/monmmo/client/ah/bw;
DUP 
IFNULL L0
ASTORE 4
ICONST_0 
ISTORE 5
GETSTATIC com/monmmo/client/af/s.a:Lcom/monmmo/client/af/s;
ALOAD 4
ILOAD 2
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/s.a(Lcom/monmmo/client/ah/bw;ZLcom/badlogic/gdx/graphics/Color;)Lcom/badlogic/gdx/graphics/Color;
NOP 
DUP 
IFNONNULL L2
L0:
POP 
ILOAD 2
IFEQ L1
GETSTATIC com/monmmo/client/af/t.W:Lcom/badlogic/gdx/graphics/Color;
GOTO L2
L1:
GETSTATIC com/monmmo/client/af/t.X:Lcom/badlogic/gdx/graphics/Color;
L2:
ARETURN 
