ALOAD 0
LLOAD 1
ILOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(JZ)Lcom/monmmo/client/ah/lm;
IFNONNULL L0
ICONST_0
IRETURN
L0:
ALOAD 0
ILOAD 4
PUTFIELD com/monmmo/client/af/h/ca.H:Z
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.F:Ljava/lang/Long;
IFNULL L1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
IFNULL L2
L1:
ALOAD 0
ACONST_NULL
PUTFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
ALOAD 0
GETSTATIC com/monmmo/client/af/h/gp.a:Lcom/monmmo/client/af/h/gp;
PUTFIELD com/monmmo/client/af/h/ca.L:Lcom/monmmo/client/af/h/gp;
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.M:I
ALOAD 0
ICONST_M1
PUTFIELD com/monmmo/client/af/h/ca.N:I
GOTO L5
L2:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.F:Ljava/lang/Long;
LLOAD 1
LSTORE 5
DUP
IFNONNULL L3
POP
GOTO L4
L3:
INVOKEVIRTUAL java/lang/Long.longValue()J
LLOAD 5
LCMP
IFEQ L5
L4:
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.M:I
ALOAD 0
ICONST_M1
PUTFIELD com/monmmo/client/af/h/ca.N:I
L5:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.F:Ljava/lang/Long;
LLOAD 1
LSTORE 5
DUP
IFNONNULL L6
POP
GOTO L7
L6:
INVOKEVIRTUAL java/lang/Long.longValue()J
LLOAD 5
LCMP
IFEQ L8
L7:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.H()V
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.aj:Z
L8:
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.ab:Z
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/ca.ac:Z
ALOAD 0
LLOAD 1
INVOKESTATIC java/lang/Long.valueOf(J)Ljava/lang/Long;
PUTFIELD com/monmmo/client/af/h/ca.F:Ljava/lang/Long;
ALOAD 0
ALOAD 3
PUTFIELD com/monmmo/client/af/h/ca.G:Lkotlin/jvm/functions/Function0;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.O:Lcom/monmmo/client/af/h/n;
INVOKEVIRTUAL com/monmmo/client/af/h/n.a()V
ICONST_1
IRETURN
