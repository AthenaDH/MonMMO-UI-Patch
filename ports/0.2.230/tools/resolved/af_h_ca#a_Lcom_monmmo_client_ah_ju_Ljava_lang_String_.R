ALOAD 1
DUP
IFNULL L6
ASTORE 2
ICONST_0
ISTORE 3
GETSTATIC com/monmmo/client/af/h/fj.a:Lcom/monmmo/client/af/h/fj;
ALOAD 2
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
DUP
IFNULL L4
ASTORE 4
ALOAD 4
ASTORE 5
ASTORE 6
ASTORE 7
ICONST_0
ISTORE 8
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/eq.e()Lcom/monmmo/client/af/h/ew;
IFNONNULL L0
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/eq.f()Lcom/monmmo/client/af/h/d;
IFNONNULL L0
ICONST_1
GOTO L1
L0:
ICONST_0
L1:
ISTORE 9
ALOAD 7
ALOAD 6
ILOAD 9
IFEQ L2
ALOAD 4
GOTO L3
L2:
ACONST_NULL
L3:
DUP
IFNULL L4
INVOKEVIRTUAL com/monmmo/client/af/h/eq.a()Ljava/lang/String;
DUP
IFNONNULL L5
L4:
POP
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.g:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/String
L5:
ACONST_NULL
ICONST_4
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/fj.a(Lcom/monmmo/client/af/h/fj;Lcom/monmmo/client/ah/ju;Ljava/lang/String;Ljava/time/format/DateTimeFormatter;ILjava/lang/Object;)Ljava/lang/String;
NOP
DUP
IFNONNULL L7
L6:
POP
LDC "--"
L7:
ARETURN
