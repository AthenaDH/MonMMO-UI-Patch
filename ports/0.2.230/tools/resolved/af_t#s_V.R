ALOAD 0
GETFIELD com/monmmo/client/af/t.g:Ljava/lang/StringBuilder;
INVOKEVIRTUAL java/lang/StringBuilder.toString()Ljava/lang/String;
DUP 
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
CHECKCAST java/lang/CharSequence
INVOKESTATIC kotlin/text/StringsKt.trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
INVOKEVIRTUAL java/lang/Object.toString()Ljava/lang/String;
ASTORE 1
GETSTATIC com/monmmo/client/af/t.a:Lcom/monmmo/client/af/t$b;
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/t$b.a(Lcom/monmmo/client/ah/bu;Ljava/lang/String;)Z
IFEQ N0
RETURN 
N0:
ALOAD 0
ICONST_0 
PUTFIELD com/monmmo/client/af/t.e:Z
ALOAD 0
GETFIELD com/monmmo/client/af/t.g:Ljava/lang/StringBuilder;
ICONST_0 
INVOKEVIRTUAL java/lang/StringBuilder.setLength(I)V
ALOAD 1
CHECKCAST java/lang/CharSequence
INVOKEINTERFACE java/lang/CharSequence.length()I
IFNE L0
ICONST_1 
GOTO L1
L0:
ICONST_0 
L1:
IFEQ L2
LDC "chat: nothing typed -- closed, nothing sent"
GETSTATIC java/lang/System.out:Ljava/io/PrintStream;
SWAP 
INVOKEVIRTUAL java/io/PrintStream.println(Ljava/lang/Object;)V
RETURN 
L2:
GETSTATIC com/monmmo/client/af/t.a:Lcom/monmmo/client/af/t$b;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/t$b.a(Ljava/lang/String;)Z
IFEQ L3
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/bu.d(Ljava/lang/String;)V
L3:
ALOAD 0
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/t.c(Ljava/lang/String;)Z
IFEQ L4
ALOAD 0
GETFIELD com/monmmo/client/af/t.d:Lcom/monmmo/client/af/t$a;
INVOKEINTERFACE com/monmmo/client/af/t$a.e()Z
IFEQ L4
ALOAD 1
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[chat: "" -- REFUSED, a battle owns the screen; nothing sent]
GETSTATIC java/lang/System.out:Ljava/io/PrintStream;
SWAP 
INVOKEVIRTUAL java/io/PrintStream.println(Ljava/lang/Object;)V
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
LDC "not during a battle -- type it again once the fight is over"
INVOKEVIRTUAL com/monmmo/client/ah/bu.d(Ljava/lang/String;)V
RETURN 
L4:
ALOAD 0
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/t.b(Ljava/lang/String;)Z
IFEQ L5
RETURN 
L5:
GETSTATIC com/monmmo/client/af/t.a:Lcom/monmmo/client/af/t$b;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/t$b.b(Ljava/lang/String;)Ljava/lang/String;
LDC "/admin eventstudio"
INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z
IFEQ L6
ALOAD 0
GETFIELD com/monmmo/client/af/t.d:Lcom/monmmo/client/af/t$a;
INVOKEINTERFACE com/monmmo/client/af/t$a.d()Z
IFEQ L6
RETURN 
L6:
ALOAD 0
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/af/t.d(Ljava/lang/String;)Z
IFEQ L7
RETURN 
L7:
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
ALOAD 1
INVOKEVIRTUAL com/monmmo/client/ah/bu.c(Ljava/lang/String;)Z
IFEQ L8
RETURN 
L8:
GETSTATIC com/monmmo/client/af/t.a:Lcom/monmmo/client/af/t$b;
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
INVOKEVIRTUAL com/monmmo/client/ah/bu.h()Ljava/lang/String;
NEW com/monmmo/client/af/t$j
DUP 
ALOAD 0
INVOKESPECIAL com/monmmo/client/af/t$j.<init>(Ljava/lang/Object;)V
CHECKCAST kotlin/jvm/functions/Function3
INVOKEVIRTUAL com/monmmo/client/af/t$b.a(Lcom/monmmo/client/ah/bu;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V
RETURN 
