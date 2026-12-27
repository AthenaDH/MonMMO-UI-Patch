ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.M:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.m()Z
IFEQ L3
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.aG:Lcom/monmmo/client/af/m/a;
DUP 
IFNULL L1
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a(FF)Z
ICONST_1 
IF_ICMPNE L0
ICONST_1 
GOTO L2
L0:
ICONST_0 
GOTO L2
L1:
POP 
ICONST_0 
L2:
IFNE L3
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.M:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.l()V
L3:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.w:Lcom/monmmo/client/af/h/ak;
INVOKEVIRTUAL com/monmmo/client/af/h/ak.a()Z
IFNE Z1
ALOAD 0
FLOAD 1
FLOAD 2
INVOKESTATIC darkglass/PcSearch.onClick(Ljava/lang/Object;FF)Z
IFEQ Z1
ICONST_1 
IRETURN 
Z1:
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/aj.aA:Lcom/monmmo/client/af/h/aj$k;
ALOAD 0
ALOAD 0
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(FF)Lcom/monmmo/client/af/h/aj$k;
IFNULL L4
ICONST_1 
GOTO L5
L4:
ICONST_0 
L5:
PUTFIELD com/monmmo/client/af/h/aj.aL:Z
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.w:Lcom/monmmo/client/af/h/ak;
ALOAD 0
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(FF)Lcom/monmmo/client/af/h/aj$k;
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/ak.a(Lcom/monmmo/client/af/h/aj$k;FF)Z
IFEQ N6
ICONST_1 
IRETURN 
N6:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/bc.d(FF)Z
IRETURN 
