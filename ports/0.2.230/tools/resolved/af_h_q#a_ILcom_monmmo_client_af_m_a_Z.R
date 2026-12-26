ALOAD 0
GETFIELD com/monmmo/client/af/h/q.n:Lcom/monmmo/client/af/h/at;
INVOKEVIRTUAL com/monmmo/client/af/h/at.a()Z
IFEQ N2
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.E:Z
IFEQ N0
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.u:Lcom/monmmo/client/af/h/dg;
GOTO N1
N0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.t:Lcom/monmmo/client/af/h/dg;
N1:
ILOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/dg.a(I)Z
IRETURN
N2:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.B:Z
IFEQ P0
GOTO L3
P0:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.E:Z
IFNE P1
GOTO L4
P1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.z:Lcom/monmmo/client/af/h/p;
ASTORE 4
ALOAD 4
IFNULL L3
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/p.a()Z
IFEQ L3
GOTO L4
L3:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.u:Lcom/monmmo/client/af/h/dg;
ILOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/dg.a(I)Z
ISTORE 3
ILOAD 3
IRETURN
L4:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.t:Lcom/monmmo/client/af/h/dg;
ILOAD 1
INVOKEVIRTUAL com/monmmo/client/af/h/dg.a(I)Z
ISTORE 3
ILOAD 3
IRETURN
