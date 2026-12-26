ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.w:Lcom/monmmo/client/af/h/ak;
INVOKEVIRTUAL com/monmmo/client/af/h/ak.a()Z
IFNE Z1
ALOAD 0
ILOAD 1
INVOKESTATIC darkglass/PcSearch.onChar(Ljava/lang/Object;C)Z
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
IFEQ L0
GETSTATIC com/monmmo/client/af/h/ba.a:Lcom/monmmo/client/af/h/ba;
ILOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.M:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/ba.a(CLcom/monmmo/client/af/h/bb;)Z
IRETURN 
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.I:Z
IFNE L1
ICONST_0 
IRETURN 
L1:
GETSTATIC com/monmmo/client/u/b.a:Lcom/monmmo/client/u/b;
ILOAD 1
INVOKESTATIC java/lang/String.valueOf(C)Ljava/lang/String;
INVOKEVIRTUAL com/monmmo/client/u/b.a(Ljava/lang/String;)Ljava/lang/String;
CHECKCAST java/lang/CharSequence
INVOKEINTERFACE java/lang/CharSequence.length()I
IFNE L2
ICONST_1 
GOTO L3
L2:
ICONST_0 
L3:
IFEQ L4
ILOAD 1
BIPUSH 32
IF_ICMPEQ L4
ICONST_1 
IRETURN 
L4:
GETSTATIC com/monmmo/client/af/h/ba.a:Lcom/monmmo/client/af/h/ba;
ILOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.K:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/ba.a(CLcom/monmmo/client/af/h/bb;)Z
IRETURN 
