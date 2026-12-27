ALOAD 0
GETFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
IFNULL L3
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.L:Lcom/monmmo/client/af/m/a;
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
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
ICONST_1 
IRETURN 
L3:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.A:Lcom/monmmo/client/af/m/a;
DUP 
IFNULL L5
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a(FF)Z
ICONST_1 
IF_ICMPNE L4
ICONST_1 
GOTO L6
L4:
ICONST_0 
GOTO L6
L5:
POP 
ICONST_0 
L6:
IFNE L7
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.v:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.l()V
L7:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
IFNONNULL L11
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.z:Lcom/monmmo/client/af/h/p;
DUP 
IFNULL L9
INVOKEVIRTUAL com/monmmo/client/af/h/p.b()Lcom/monmmo/client/af/m/a;
DUP 
IFNULL L9
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a(FF)Z
ICONST_1 
IF_ICMPNE L8
ICONST_1 
GOTO L10
L8:
ICONST_0 
GOTO L10
L9:
POP 
ICONST_0 
L10:
IFEQ L11
ALOAD 0
ICONST_0 
PUTFIELD com/monmmo/client/af/h/q.E:Z
L11:
ALOAD 0
ICONST_M1 
PUTFIELD com/monmmo/client/af/h/q.C:I
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
FLOAD 1
FLOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/bc.d(FF)Z
IRETURN 
