ALOAD 1
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 4.0f
FADD 
FSTORE 17
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.k()V
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.n()Ljava/util/List;
ASTORE 15
ALOAD 0
ALOAD 2
FLOAD 17
ALOAD 15
INVOKEINTERFACE java/util/List.size()I
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/m/a;FI)Lcom/monmmo/client/af/c$a;
ASTORE 18
ALOAD 0
ALOAD 3
ALOAD 18
INVOKEVIRTUAL com/monmmo/client/af/c$a.l()I
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/a/b;I)I
ISTORE 14
ALOAD 15
ILOAD 14
INVOKESTATIC kotlin/collections/CollectionsKt.drop(Ljava/lang/Iterable;I)Ljava/util/List;
ASTORE 19
ALOAD 0
ALOAD 2
FLOAD 17
ALOAD 19
INVOKEINTERFACE java/util/List.size()I
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/m/a;FI)Lcom/monmmo/client/af/c$a;
ASTORE 13
ALOAD 0
ALOAD 1
ALOAD 4
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.a()Ljava/util/List;
GETSTATIC com/monmmo/client/af/c$b.b:Lcom/monmmo/client/af/c$b;
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Ljava/util/List;Lcom/monmmo/client/af/c$b;F)V
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.b()Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 20
L0:
ALOAD 20
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L7
ALOAD 20
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 21
ALOAD 21
CHECKCAST kotlin/Pair
ASTORE 22
ALOAD 22
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST com/monmmo/client/a/j
ASTORE 23
ALOAD 22
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 16
ALOAD 23
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.a()Lcom/monmmo/client/a/j;
IF_ACMPNE L1
ICONST_1 
GOTO L2
L1:
ICONST_0 
L2:
ISTORE 24
ALOAD 1
ILOAD 24
IFEQ L3
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_TAB:Lcom/badlogic/gdx/graphics/Color;
GOTO P4
L3:
GETSTATIC com/monmmo/client/af/c.DG_CARD:Lcom/badlogic/gdx/graphics/Color;
P4:
ILOAD 24
IFEQ P5
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
GOTO L4
P5:
GETSTATIC com/monmmo/client/af/c.DG_BORDER:Lcom/badlogic/gdx/graphics/Color;
L4:
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FCONST_1 
FADD 
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_1 
FADD 
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FSUB 
FCONST_1 
INVOKESTATIC java/lang/Math.max(FF)F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_2 
FSUB 
FCONST_1 
INVOKESTATIC java/lang/Math.max(FF)F
LDC 5.0f
ILOAD 24
IFEQ L5
LDC 1.3f
GOTO L6
L5:
LDC 0.9f
L6:
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/a/j.b()Ljava/lang/String;
GETSTATIC java/util/Locale.ROOT:Ljava/util/Locale;
INVOKEVIRTUAL java/lang/String.toUpperCase(Ljava/util/Locale;)Ljava/lang/String;
ASTORE 25
ICONST_0
ISTORE 38
ALOAD 23
GETSTATIC com/monmmo/client/a/j.c:Lcom/monmmo/client/a/j;
IF_ACMPNE X29
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.j()I
ISTORE 38
X29:
ILOAD 38
IFLE X30
ALOAD 25
LDC " ("
INVOKEVIRTUAL java/lang/String.concat(Ljava/lang/String;)Ljava/lang/String;
ILOAD 38
INVOKESTATIC java/lang/String.valueOf(I)Ljava/lang/String;
INVOKEVIRTUAL java/lang/String.concat(Ljava/lang/String;)Ljava/lang/String;
LDC ")"
INVOKEVIRTUAL java/lang/String.concat(Ljava/lang/String;)Ljava/lang/String;
ASTORE 25
X30:
FLOAD 5
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 8.0f
FSUB 
ALOAD 1
ALOAD 25
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FCONST_1 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FDIV 
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 26
ALOAD 1
ILOAD 24
ILOAD 38
IOR
IFEQ P9
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
GOTO P10
P9:
GETSTATIC com/monmmo/client/af/c.DG_MUTED:Lcom/badlogic/gdx/graphics/Color;
P10:
ALOAD 25
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
FADD 
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
ALOAD 16
FLOAD 26
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 26
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ILOAD 24
IFEQ P11
LDC 36.0f
ALOAD 1
ALOAD 25
FLOAD 26
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
LDC 0.62f
FMUL 
INVOKESTATIC java/lang/Math.max(FF)F
FSTORE 27
ALOAD 1
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 27
FSUB 
LDC 0.5f
FMUL 
FADD 
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 1.5f
FADD 
FLOAD 27
FCONST_2 
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
P11:
GOTO L0
L7:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.c()Ljava/util/List;
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 20
ICONST_0 
ISTORE 21
L8:
ALOAD 20
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L11
ILOAD 21
IINC 21 1
ISTORE 22
ALOAD 20
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ASTORE 16
ALOAD 19
ILOAD 22
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/a/e
ASTORE 23
ALOAD 0
ALOAD 1
ALOAD 4
ALOAD 16
ALOAD 23
ILOAD 14
ILOAD 22
IADD 
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.b()I
IF_ICMPNE L9
ICONST_1 
GOTO L10
L9:
ICONST_0 
L10:
FLOAD 5
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/a/e;ZFLcom/monmmo/client/af/m;)V
GOTO L8
L11:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.e()Ljava/lang/String;
ASTORE 22
ALOAD 15
INVOKEINTERFACE java/util/List.isEmpty()Z
IFEQ L16
ALOAD 22
ASTORE 23
ALOAD 23
IFNONNULL P19
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.o()Z
IFEQ L12
LDC "Loading..."
GOTO L13
L12:
LDC "No achievements yet."
L13:
ASTORE 23
P19:
ALOAD 23
ASTORE 24
ALOAD 1
ALOAD 22
IFNULL L14
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.j()Lcom/badlogic/gdx/graphics/Color;
GOTO L15
L14:
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
L15:
ALOAD 24
CHECKCAST java/lang/String
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
FADD 
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_2 
FDIV 
FADD 
FLOAD 5
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L16:
FLOAD 5
LDC 0.75f
FMUL 
FSTORE 12
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L17
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.u()Lcom/monmmo/client/a/e;
IFNULL L17
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.u()Lcom/monmmo/client/a/e;
INVOKEVIRTUAL com/monmmo/client/a/e.n()Z
IFEQ X28
LDC "A claim  B back"
GOTO L18
X28:
LDC "B back  Left/Right art"
GOTO L18
L17:
LDC "A read"
L18:
ASTORE 11
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.d()Lcom/monmmo/client/af/m/a;
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.d()Lcom/monmmo/client/af/m/a;
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
FCONST_2 
FDIV 
FADD 
FSTORE 10
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.h()Ljava/lang/String;
IFNULL X27
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.h()Ljava/lang/String;
GOTO L24
X27:
ALOAD 22
IFNULL L19
ALOAD 15
INVOKEINTERFACE java/util/Collection.isEmpty()Z
IFNE L19
ALOAD 22
CHECKCAST java/lang/String
GOTO L24
L19:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.v()Ljava/lang/String;
L24:
ASTORE 23
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L25
ALOAD 1
ALOAD 11
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
LDC 8.0f
FADD 
FSTORE 24
ALOAD 1
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.h()Ljava/lang/String;
IFNULL X25
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
GOTO X26
X25:
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
X26:
ALOAD 1
ALOAD 23
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 24
FSUB 
LDC 4.0f
FSUB 
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.d()Lcom/monmmo/client/af/m/a;
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FCONST_2 
FADD 
FLOAD 10
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 1
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ALOAD 11
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.d()Lcom/monmmo/client/af/m/a;
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FCONST_2 
FSUB 
FLOAD 10
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
GOTO L34
L25:
ALOAD 15
INVOKEINTERFACE java/util/List.size()I
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.l()I
IADD 
ICONST_1 
ISUB 
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.l()I
IDIV 
ISTORE 24
ALOAD 15
INVOKEINTERFACE java/util/List.isEmpty()Z
IFEQ L26
ICONST_0 
GOTO L27
L26:
ILOAD 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.l()I
IDIV 
ICONST_1 
IADD 
L27:
ISTORE 25
ILOAD 25
ILOAD 24
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[ / ]
ASTORE 8
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.j()Lcom/monmmo/client/af/m/a;
ASTORE 26
ALOAD 26
IFNONNULL L28
LDC "Required value was null."
ASTORE 27
NEW java/lang/IllegalStateException
DUP 
ALOAD 27
INVOKEVIRTUAL java/lang/String.toString()Ljava/lang/String;
INVOKESPECIAL java/lang/IllegalStateException.<init>(Ljava/lang/String;)V
ATHROW 
L28:
ALOAD 26
ASTORE 27
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.k()Lcom/monmmo/client/af/m/a;
ASTORE 28
ALOAD 28
IFNONNULL L29
LDC "Required value was null."
ASTORE 29
NEW java/lang/IllegalStateException
DUP 
ALOAD 29
INVOKEVIRTUAL java/lang/String.toString()Ljava/lang/String;
INVOKESPECIAL java/lang/IllegalStateException.<init>(Ljava/lang/String;)V
ATHROW 
L29:
ALOAD 28
ASTORE 29
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 1
ALOAD 4
ALOAD 27
LDC "<"
FLOAD 5
ILOAD 14
IFLE L30
ICONST_1 
GOTO L31
L30:
ICONST_0 
L31:
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZ)V
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 1
ALOAD 4
ALOAD 29
LDC ">"
FLOAD 5
ILOAD 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.l()I
IADD 
ALOAD 15
INVOKEINTERFACE java/util/List.size()I
IF_ICMPGE L32
ICONST_1 
GOTO L33
L32:
ICONST_0 
L33:
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZ)V
ALOAD 1
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 8
CHECKCAST java/lang/String
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
FADD 
FLOAD 10
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 27
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
LDC 5.0f
FADD 
FSTORE 30
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 5.0f
FSUB 
FSTORE 31
FLOAD 31
FLOAD 30
FSUB 
ALOAD 1
ALOAD 8
CHECKCAST java/lang/String
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FSUB 
FCONST_2 
FDIV 
LDC 6.0f
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 32
ALOAD 1
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.h()Ljava/lang/String;
IFNULL X23
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
GOTO X24
X23:
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
X24:
ALOAD 1
ALOAD 23
FLOAD 32
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 30
FLOAD 10
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 1
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 11
FLOAD 32
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 31
FLOAD 10
FLOAD 12
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L34:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.u()Lcom/monmmo/client/a/e;
ASTORE 24
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L35
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.e()Lcom/monmmo/client/af/m/a;
GOTO L36
L35:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.g()Lcom/monmmo/client/af/m/a;
L36:
DUP 
ASTORE 9
ASTORE 25
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.f()Z
IFEQ X20
ALOAD 24
IFNULL X20
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.e()Lcom/monmmo/client/af/m/a;
IFNULL X20
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.m()Lcom/monmmo/client/a/i;
ASTORE 35
ALOAD 35
IFNULL X21
ALOAD 35
INVOKEVIRTUAL com/monmmo/client/a/i.a()Ljava/util/List;
ASTORE 36
ALOAD 36
IFNONNULL X22
X21:
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
ASTORE 36
X22:
ALOAD 0
ALOAD 1
ALOAD 4
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.e()Lcom/monmmo/client/af/m/a;
ALOAD 3
ALOAD 36
FLOAD 5
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/a/b;Ljava/util/List;FLcom/monmmo/client/af/m;)Lkotlin/Pair;
ASTORE 37
ALOAD 13
ACONST_NULL
ACONST_NULL
ACONST_NULL
ACONST_NULL
ACONST_NULL
ILOAD 14
ACONST_NULL
ACONST_NULL
ACONST_NULL
ACONST_NULL
ACONST_NULL
ICONST_0
ALOAD 37
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
ALOAD 37
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST java/util/List
SIPUSH 2527
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/c$a.a(Lcom/monmmo/client/af/c$a;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;ILcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;ILcom/monmmo/client/af/m/a;Ljava/util/List;ILjava/lang/Object;)Lcom/monmmo/client/af/c$a;
ARETURN
X20:
ALOAD 24
IFNULL L37
ALOAD 9
IFNULL L37
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ X0
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.l()Lcom/monmmo/client/a/a;
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/a/a;)I
ICONST_1
IF_ICMPLE X0
ALOAD 0
ALOAD 1
ALOAD 4
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
ALOAD 24
FLOAD 5
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 70.0f
FDIV
INVOKESTATIC java/lang/Math.min(FF)F
ALOAD 6
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.d()I
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.i()Z
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/a/e;FLcom/monmmo/client/af/m;IZZ)V
GOTO L37
X0:
ALOAD 0
ALOAD 1
ALOAD 4
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
ALOAD 24
FLOAD 5
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 70.0f
FDIV 
INVOKESTATIC java/lang/Math.min(FF)F
ALOAD 6
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.d()I
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
INVOKEVIRTUAL com/monmmo/client/af/c.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/a/e;FLcom/monmmo/client/af/m;IZ)V
FLOAD 5
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 70.0f
FDIV
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 34
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.m()Lcom/monmmo/client/a/i;
ASTORE 35
ALOAD 35
IFNULL X6
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.n()Z
IFEQ X1
LDC "Reward ready: "
GOTO X3
X1:
ALOAD 35
INVOKEVIRTUAL com/monmmo/client/a/i.b()Z
IFEQ X2
LDC "Claimed: "
GOTO X3
X2:
LDC "Reward: "
X3:
ALOAD 35
INVOKEVIRTUAL com/monmmo/client/a/i.c()Ljava/lang/String;
INVOKEVIRTUAL java/lang/String.concat(Ljava/lang/String;)Ljava/lang/String;
ASTORE 36
LDC 0.62f
FLOAD 34
LDC 0.7f
FMUL
INVOKESTATIC java/lang/Math.max(FF)F
FSTORE 37
ALOAD 1
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.n()Z
IFEQ X4
GETSTATIC com/monmmo/client/af/c.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
GOTO X5
X4:
GETSTATIC com/monmmo/client/af/c.DG_MUTED:Lcom/badlogic/gdx/graphics/Color;
X5:
ALOAD 1
ALOAD 36
LDC 210.0f
FLOAD 34
FMUL
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.3f
FMUL
INVOKESTATIC java/lang/Math.min(FF)F
FLOAD 37
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
LDC 12.0f
FLOAD 34
FMUL
FSUB
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 6.0f
FLOAD 34
FMUL
FSUB
FLOAD 37
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
X6:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L37
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.n()Z
IFEQ L37
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 1
ALOAD 4
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
ALOAD 1
FLOAD 34
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 1
FLOAD 34
LDC 0.8f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/af/m/a;FF)Lcom/monmmo/client/af/m/a;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.i()Z
IFEQ X7
LDC "CLAIMING..."
GOTO X9
X7:
ALOAD 35
IFNULL X8
ALOAD 35
INVOKEVIRTUAL com/monmmo/client/a/i.a()Ljava/util/List;
INVOKEINTERFACE java/util/List.isEmpty()Z
IFNE X8
LDC "PICK A PACK"
GOTO X9
X8:
LDC "CLAIM"
X9:
FLOAD 34
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.i()Z
IFEQ X10
ICONST_0
GOTO X11
X10:
ICONST_1
X11:
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/bt;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZ)V
L37:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L38
ALOAD 24
IFNULL L38
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.l()Lcom/monmmo/client/a/a;
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/a/a;)I
ICONST_1 
IF_ICMPLE L38
ALOAD 9
IFNULL L38
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
ALOAD 1
FLOAD 5
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 70.0f
FDIV 
INVOKESTATIC java/lang/Math.min(FF)F
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/af/m/a;FZ)Lkotlin/Pair;
GOTO L39
L38:
ACONST_NULL 
L39:
ASTORE 26
ACONST_NULL
ASTORE 33
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ X12
ALOAD 24
IFNULL X12
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/a/e.n()Z
IFEQ X12
ALOAD 9
IFNULL X12
GETSTATIC com/monmmo/client/af/b.a:Lcom/monmmo/client/af/b;
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
ALOAD 1
FLOAD 5
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 70.0f
FDIV
INVOKESTATIC java/lang/Math.min(FF)F
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 1
FLOAD 5
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 70.0f
FDIV
INVOKESTATIC java/lang/Math.min(FF)F
LDC 0.8f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
INVOKEVIRTUAL com/monmmo/client/af/b.a(Lcom/monmmo/client/af/m/a;FF)Lcom/monmmo/client/af/m/a;
ASTORE 33
X12:
NEW com/monmmo/client/af/c$a
DUP 
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.a()Ljava/util/List;
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.b()Ljava/util/List;
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.c()Ljava/util/List;
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.d()Lcom/monmmo/client/af/m/a;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L40
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.e()Lcom/monmmo/client/af/m/a;
GOTO L41
L40:
ACONST_NULL 
L41:
ILOAD 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.g()Lcom/monmmo/client/af/m/a;
ALOAD 26
IFNULL L42
ALOAD 26
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
GOTO L43
L42:
ACONST_NULL 
L43:
ALOAD 26
IFNULL L44
ALOAD 26
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m/a
GOTO L45
L44:
ACONST_NULL 
L45:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L46
ACONST_NULL 
GOTO L47
L46:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.j()Lcom/monmmo/client/af/m/a;
L47:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/a/b.c()Z
IFEQ L48
ACONST_NULL 
GOTO L49
L48:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.k()Lcom/monmmo/client/af/m/a;
L49:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/c$a.l()I
ALOAD 33
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
INVOKESPECIAL com/monmmo/client/af/c$a.<init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;ILcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/m/a;ILcom/monmmo/client/af/m/a;Ljava/util/List;)V
ARETURN 
