ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.n:Z
IFEQ L0
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.e()Z
IFNE L1
L0:
ICONST_0
IRETURN
L1:
ALOAD 1
INVOKEVIRTUAL com/monmmo/d/n.b()Lcom/monmmo/d/n$a;
GETSTATIC com/monmmo/d/n$a.a:Lcom/monmmo/d/n$a;
IF_ACMPEQ L2
ICONST_0
IRETURN
L2:
ALOAD 1
INVOKEVIRTUAL com/monmmo/d/n.a()Lcom/monmmo/d/a;
GETSTATIC com/monmmo/client/af/h/ca$d.b:[I
SWAP
INVOKEVIRTUAL com/monmmo/d/a.ordinal()I
IALOAD
TABLESWITCH 1..5 L15 L3 L3 L6 L8 L10
L3:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.x:Ljava/lang/Long;
IFNULL L4
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.t()V
GOTO L5
L4:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.o()V
L5:
ICONST_1
GOTO L16
L6:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.w()Lcom/monmmo/client/af/h/ew;
IFNULL L7
ALOAD 0
ICONST_M1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.c(I)Z
GOTO L16
L7:
ALOAD 0
ICONST_M1
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(IZ)Z
GOTO L16
L8:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.w()Lcom/monmmo/client/af/h/ew;
IFNULL L9
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.c(I)Z
GOTO L16
L9:
ALOAD 0
ICONST_1
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(IZ)Z
GOTO L16
L10:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.w()Lcom/monmmo/client/af/h/ew;
DUP
IFNULL L12
INVOKEVIRTUAL com/monmmo/client/af/h/ew.c()Z
IFNE L11
ICONST_1
GOTO L13
L11:
ICONST_0
GOTO L13
L12:
POP
ICONST_0
L13:
IFEQ L14
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.x()Z
GOTO L16
L14:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.D()Z
GOTO L16
L15:
ICONST_0
L16:
IRETURN
