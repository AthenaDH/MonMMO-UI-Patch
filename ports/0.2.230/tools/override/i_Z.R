ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.w:Lcom/monmmo/client/af/h/ak;
INVOKEVIRTUAL com/monmmo/client/af/h/ak.a()Z
IFNE Z1
ALOAD 0
INVOKESTATIC darkglass/PcSearch.isFocused(Ljava/lang/Object;)Z
IFEQ Z1
ICONST_1 
IRETURN 
Z1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.I:Z
IFNE L0
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.M:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.m()Z
IFEQ L1
L0:
ICONST_1 
GOTO L2
L1:
ICONST_0 
L2:
IRETURN 
