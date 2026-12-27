LDC 60.0f
FSTORE 5
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.o()Z
IFEQ L0
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 2
LDC 478.0f
FLOAD 5
LDC 16.0f
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.m()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC com/monmmo/client/af/h/MonMarks.summaryShiny(Lcom/monmmo/client/af/h/dv;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FFFLcom/badlogic/gdx/graphics/Color;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 2
LDC 476.0f
FLOAD 5
FCONST_2
FSUB
LDC 20.0f
LDC 20.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
LDC "Shiny\nThis Pokemon is a different colour."
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
FLOAD 5
LDC 22.0f
FADD
FSTORE 5
L0:
ALOAD 4
DUP
IFNULL L2
INVOKEVIRTUAL com/monmmo/client/ah/ju.e()Z
ICONST_1
IF_ICMPNE L1
ICONST_1
GOTO L3
L1:
ICONST_0
GOTO L3
L2:
POP
ICONST_0
L3:
IFEQ L4
ALOAD 2
LDC 474.0f
FLOAD 5
LDC 24.0f
LDC 16.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 6
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
FCONST_0
FCONST_0
FCONST_0
LDC 0.45f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 6
FCONST_0
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.e()Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;FLcom/badlogic/gdx/graphics/Color;F)V
ALOAD 1
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 9
ICONST_0
ISTORE 10
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.9f
FMUL
FLOAD 9
FDIV
FCONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
NOP
FSTORE 7
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.e()Lcom/badlogic/gdx/graphics/Color;
LDC "HA"
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2
FDIV
FADD
ALOAD 0
ALOAD 1
ALOAD 6
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 6
LDC "Hidden Ability"
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
FLOAD 5
LDC 22.0f
FADD
FSTORE 5
L4:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.r()Z
IFEQ L7
ALOAD 2
LDC 476.0f
FLOAD 5
FCONST_2
FSUB
LDC 20.0f
LDC 20.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 6
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.I()Lcom/badlogic/gdx/graphics/Texture;
ASTORE 8
ALOAD 8
ASTORE 9
ICONST_0
ISTORE 10
ALOAD 0
ICONST_1
PUTFIELD com/monmmo/client/af/h/ca.af:Z
ALOAD 8
ASTORE 7
ALOAD 7
IFNULL L5
ALOAD 1
ALOAD 7
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GOTO L6
L5:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
LDC 0.35f
FCONST_0
FCONST_0
LDC 0.6f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 6
FCONST_0
GETSTATIC com/monmmo/client/af/h/ca.ar:Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;FLcom/badlogic/gdx/graphics/Color;F)V
ALOAD 1
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 10
ICONST_0
ISTORE 11
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.9f
FMUL
FLOAD 10
FDIV
FCONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtMost(FF)F
NOP
FSTORE 8
ALOAD 1
GETSTATIC com/monmmo/client/af/h/ca.ar:Lcom/badlogic/gdx/graphics/Color;
LDC "A"
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2
FDIV
FADD
ALOAD 0
ALOAD 1
ALOAD 6
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 8
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L6:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.V:Ljava/util/ArrayList;
NEW com/monmmo/client/af/h/ca$c
DUP
ALOAD 6
LDC "Alpha\nThe leader of a Mirage Rift swarm."
INVOKESPECIAL com/monmmo/client/af/h/ca$c.<init>(Lcom/monmmo/client/af/m/a;Ljava/lang/String;)V
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP
L7:
RETURN
