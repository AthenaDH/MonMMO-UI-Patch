ALOAD 0
ICONST_0 
PUTFIELD com/monmmo/client/af/h/q.U:Z
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
IFNULL L0
ILOAD 1
BIPUSH 111
IF_ICMPNE L0
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
ICONST_1 
IRETURN 
L0:
GETSTATIC com/monmmo/client/af/h/ba.a:Lcom/monmmo/client/af/h/ba;
ILOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.v:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/ba.a(ILcom/monmmo/client/af/h/bb;)Z
IFEQ L1
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.ab()V
ICONST_1 
IRETURN 
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.v:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.m()Z
IFEQ L3
ILOAD 1
BIPUSH 66
IF_ICMPEQ L2
ILOAD 1
SIPUSH 160
IF_ICMPNE L3
L2:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.v:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.l()V
ICONST_1 
IRETURN 
L3:
ILOAD 1
BIPUSH 111
IF_ICMPNE L4
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.N()Z
IFEQ L4
ICONST_1 
GOTO L5
L4:
ICONST_0 
L5:
IRETURN 
