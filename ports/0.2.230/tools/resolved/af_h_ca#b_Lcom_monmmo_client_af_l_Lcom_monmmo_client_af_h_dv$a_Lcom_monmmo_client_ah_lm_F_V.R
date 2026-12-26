ALOAD 2
LDC 297.0f
LDC 267.0f
LDC 160.0f
LDC 18.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 5
ALOAD 0
ALOAD 1
ALOAD 5
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FSTORE 6
LDC "Item Held:"
ASTORE 7
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 7
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 6
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 1
ALOAD 7
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FADD
LDC 5.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
FSTORE 8
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
ISTORE 9
ILOAD 9
IFNE L5
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
DUP
IFNULL L1
INVOKEVIRTUAL com/monmmo/client/af/h/eq.f()Lcom/monmmo/client/af/h/d;
DUP
IFNULL L1
INVOKEVIRTUAL com/monmmo/client/af/h/d.d()Z
IFNE L0
ICONST_1
GOTO L2
L0:
ICONST_0
GOTO L2
L1:
POP
ICONST_0
L2:
IFEQ L3
LDC "--"
GOTO L4
L3:
LDC "None"
L4:
FLOAD 8
FLOAD 6
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
RETURN
L5:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
ILOAD 9
INVOKEVIRTUAL com/monmmo/client/af/m.g(I)Ljava/lang/String;
ALOAD 2
LDC 455.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
FLOAD 8
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 10
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 10
FLOAD 8
FLOAD 6
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 2
LDC 466.0f
LDC 275.0f
LDC 24.0f
LDC 24.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 11
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
ILOAD 9
INVOKEVIRTUAL com/monmmo/client/af/m.m(I)Lcom/badlogic/gdx/graphics/Texture;
DUP
IFNONNULL L6
POP
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
INVOKEVIRTUAL com/monmmo/client/af/m.d()Lcom/monmmo/client/af/x;
LDC "party/marker-item"
INVOKEVIRTUAL com/monmmo/client/af/x.b(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
L6:
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
ILOAD 9
INVOKEVIRTUAL com/monmmo/client/af/m.l(I)Ljava/lang/String;
DUP
IFNULL L7
ASTORE 13
ICONST_0
ISTORE 14
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
NEW com/monmmo/client/af/m/a
DUP
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
LDC 500.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FSUB
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ALOAD 13
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 2
LDC 460.0f
LDC 269.0f
LDC 36.0f
LDC 36.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ALOAD 13
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
GOTO L8
L7:
POP
NOP
L8:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.I:Lcom/monmmo/client/af/h/eq;
IFNULL L9
RETURN
L9:
ALOAD 2
LDC 297.0f
LDC 288.0f
LDC 48.0f
LDC 17.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 12
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 12
LDC "Take"
FLOAD 4
ICONST_0
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.g(Lcom/monmmo/client/ah/lm;)Z
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/ca.i(Lcom/monmmo/client/af/h/ca;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 32
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
NOP
ALOAD 0
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ca.l(Lcom/monmmo/client/ah/lm;)Z
IFEQ L10
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 12
LDC "The dead keep what they held."
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
GOTO L11
L10:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.b:Lcom/monmmo/client/ah/ll;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKEVIRTUAL com/monmmo/client/ah/ll.b(J)Z
IFNE L11
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 12
LDC "Withdraw it to the party\nto take its item."
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
L11:
RETURN
