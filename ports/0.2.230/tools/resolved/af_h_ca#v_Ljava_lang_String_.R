ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
DUP
IFNULL L6
ASTORE 1
ALOAD 1
ASTORE 2
ICONST_0
ISTORE 3
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/eq.f()Lcom/monmmo/client/af/h/d;
IFNONNULL L0
ICONST_1
GOTO L1
L0:
ICONST_0
L1:
IFEQ L2
ALOAD 1
GOTO L3
L2:
ACONST_NULL
L3:
DUP
IFNULL L6
ASTORE 3
ICONST_0
ISTORE 4
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/eq.e()Lcom/monmmo/client/af/h/ew;
IFNULL L4
LDC "GTL listing"
GOTO L5
L4:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/eq.a()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;['s Pokémon]
L5:
NOP
DUP
IFNONNULL L7
L6:
POP
LDC "Summary"
L7:
ARETURN
