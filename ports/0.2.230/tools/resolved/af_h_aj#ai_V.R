ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.D()Lcom/monmmo/client/ah/lm;
DUP 
IFNONNULL L0
POP 
RETURN 
L0:
ASTORE 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.c:Lcom/monmmo/client/ah/qa;
INVOKEVIRTUAL com/monmmo/client/ah/qa.g()Z
IFNE L1
ALOAD 0
LDC "Use a PC to move your Pokémon."
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.f:Lcom/monmmo/client/af/m/x$a;
INVOKEINTERFACE com/monmmo/client/af/m/x$a.a()Z
IFEQ L2
ALOAD 0
LDC "You can't move Pokémon during a battle."
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L2:
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L3
ALOAD 0
LDC "You can't release an EGG."
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L3:
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.s()Z
IFEQ L4
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/aj.ax:Ljava/lang/Long;
ALOAD 0
LDC "A Shadow Pokémon cannot be released until it is purified."
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L4:
GETSTATIC com/monmmo/client/af/h/aj.a:Lcom/monmmo/client/af/h/aj$b;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.b:Lcom/monmmo/client/ah/ll;
INVOKEVIRTUAL com/monmmo/client/ah/ll.b()Ljava/util/List;
INVOKEVIRTUAL com/monmmo/client/af/h/aj$b.a(Lcom/monmmo/client/ah/lm;Ljava/util/List;)Z
IFEQ L5
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/aj.ax:Ljava/lang/Long;
ALOAD 0
LDC "That's your last POKéMON!"
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L5:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/m.a(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
ASTORE 2
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.ax:Ljava/lang/Long;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
LSTORE 3
DUP 
IFNONNULL L6
POP 
GOTO L7
L6:
INVOKEVIRTUAL java/lang/Long.longValue()J
LLOAD 3
LCMP 
IFEQ L14
L7:
ALOAD 0
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKESTATIC java/lang/Long.valueOf(J)Ljava/lang/Long;
PUTFIELD com/monmmo/client/af/h/aj.ax:Ljava/lang/Long;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
ASTORE 5
ALOAD 5
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 6
ICONST_0 
ISTORE 7
ILOAD 6
IFLE L8
ICONST_1 
GOTO L9
L8:
ICONST_0 
L9:
IFEQ L10
ALOAD 5
GOTO L11
L10:
ACONST_NULL 
L11:
DUP 
IFNULL L12
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.intValue()I
ISTORE 7
ICONST_0 
ISTORE 8
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ILOAD 7
INVOKEVIRTUAL com/monmmo/client/af/m.g(I)Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[ Its  will go back to your Bag.]
NOP 
DUP 
IFNONNULL L13
L12:
POP 
LDC ""
L13:
ASTORE 3
ALOAD 0
ALOAD 2
ALOAD 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.w:Lcom/monmmo/client/af/h/ak;
INVOKEVIRTUAL com/monmmo/client/af/h/ak.a()Z
IFEQ N14
LDC "Tap RELEASE? to let it go."
GOTO N15
N14:
LDC "Press RELEASE (pad: Y) again to let it go."
N15:
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;[Release ? ]
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L14:
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/aj.ax:Ljava/lang/Long;
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.f:Lcom/monmmo/client/af/m/x$a;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKEINTERFACE com/monmmo/client/af/m/x$a.a(J)Z
IFNE L15
ALOAD 0
LDC "not connected -- nothing released"
INVOKEVIRTUAL com/monmmo/client/af/h/aj.c(Ljava/lang/String;)V
RETURN 
L15:
ALOAD 2
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;J)Ljava/lang/String;[fluid pc: C2S 0x0C release  id= -> SENT]
GETSTATIC java/lang/System.out:Ljava/io/PrintStream;
SWAP 
INVOKEVIRTUAL java/io/PrintStream.println(Ljava/lang/Object;)V
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/h/aj.D:Ljava/lang/Long;
ALOAD 0
ACONST_NULL 
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Ljava/lang/String;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.f:Lcom/monmmo/client/af/m/x$a;
ALOAD 2
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[releasing ..]
INVOKEINTERFACE com/monmmo/client/af/m/x$a.a(Ljava/lang/String;)V
RETURN 
