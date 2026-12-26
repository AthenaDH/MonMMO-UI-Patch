ALOAD 0
ALOAD 1
IF_ACMPNE L0
ICONST_1
IRETURN
L0:
ALOAD 1
INSTANCEOF com/monmmo/client/af/h/ed$c
IFNE L1
ICONST_0
IRETURN
L1:
ALOAD 1
CHECKCAST com/monmmo/client/af/h/ed$c
ASTORE 2
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed$c.a:Ljava/lang/String;
ALOAD 2
GETFIELD com/monmmo/client/af/h/ed$c.a:Ljava/lang/String;
INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z
IFNE L2
ICONST_0
IRETURN
L2:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed$c.b:Ljava/lang/String;
ALOAD 2
GETFIELD com/monmmo/client/af/h/ed$c.b:Ljava/lang/String;
INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z
IFNE L3
ICONST_0
IRETURN
L3:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed$c.c:Lcom/monmmo/client/af/h/ed$d;
ALOAD 2
GETFIELD com/monmmo/client/af/h/ed$c.c:Lcom/monmmo/client/af/h/ed$d;
IF_ACMPEQ L4
ICONST_0
IRETURN
L4:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed$c.d:Z
ALOAD 2
GETFIELD com/monmmo/client/af/h/ed$c.d:Z
IF_ICMPEQ L5
ICONST_0
IRETURN
L5:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed$c.e:Z
ALOAD 2
GETFIELD com/monmmo/client/af/h/ed$c.e:Z
IF_ICMPEQ L6
ICONST_0
IRETURN
L6:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed$c.f:Z
ALOAD 2
GETFIELD com/monmmo/client/af/h/ed$c.f:Z
IF_ICMPEQ N7
ICONST_0
IRETURN
N7:
ICONST_1
IRETURN
