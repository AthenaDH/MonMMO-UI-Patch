ALOAD 0
GETFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
IFNULL L0
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/q.J:Lcom/monmmo/client/af/h/q$c;
ICONST_1 
IRETURN 
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.v:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.m()Z
IFEQ L1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.v:Lcom/monmmo/client/af/h/bb;
INVOKEVIRTUAL com/monmmo/client/af/h/bb.l()V
ICONST_1 
IRETURN 
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.E:Z
IFEQ L2
ALOAD 0
ICONST_0 
PUTFIELD com/monmmo/client/af/h/q.E:Z
ICONST_1 
IRETURN 
L2:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.C:I
IFLT L3
ALOAD 0
ICONST_M1 
PUTFIELD com/monmmo/client/af/h/q.C:I
ICONST_1 
IRETURN 
L3:
ICONST_0 
IRETURN 
