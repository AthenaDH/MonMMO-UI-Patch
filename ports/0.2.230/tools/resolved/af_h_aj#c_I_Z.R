ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.w:Lcom/monmmo/client/af/h/ak;
INVOKEVIRTUAL com/monmmo/client/af/h/ak.a()Z
IFNE Z1
ALOAD 0
ILOAD 1
INVOKESTATIC darkglass/PcSearch.onKey(Ljava/lang/Object;I)Z
IFEQ Z1
ICONST_1 
IRETURN 
Z1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.F:Lcom/monmmo/client/af/h/aj$i;
GETSTATIC com/monmmo/client/af/h/aj$i.c:Lcom/monmmo/client/af/h/aj$i;
IF_ACMPNE N0
ILOAD 1
BIPUSH 62
IF_ICMPNE N0
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.Q()V
ICONST_1 
IRETURN 
N0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.I:Z
IFNE L0
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.M:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.m()Z
IFEQ L0
ALOAD 0
ILOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/aj.r(I)Z
IRETURN 
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.I:Z
IFNE L1
ICONST_0 
IRETURN 
L1:
ILOAD 1
LOOKUPSWITCH [66, 160] L3 L2 L2
L2:
ALOAD 0
ICONST_1 
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Z)V
ICONST_1 
IRETURN 
L3:
ILOAD 1
BIPUSH 111
IF_ICMPNE L4
ALOAD 0
ICONST_0 
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Z)V
ICONST_1 
IRETURN 
L4:
GETSTATIC com/monmmo/client/af/h/ba.a:Lcom/monmmo/client/af/h/ba;
ILOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.K:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/ba.a(ILcom/monmmo/client/af/h/bb;)Z
IRETURN 
