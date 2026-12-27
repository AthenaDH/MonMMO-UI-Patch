ALOAD 0
GETFIELD com/monmmo/client/af/h/q.n:Lcom/monmmo/client/af/h/at;
INVOKEVIRTUAL com/monmmo/client/af/h/at.a()Z
IFEQ Z0
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 6
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/q.Q:I
ALOAD 0
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
PUTFIELD com/monmmo/client/af/h/q.R:Ljava/util/List;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FCMPG
IFLT N0
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
LDC 4.0f
FMUL
FCMPG
IFGE N1
N0:
RETURN
N1:
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 4.0f
FSUB
FCONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 7
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
NEW com/monmmo/client/af/m/a
DUP
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2
FADD
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 7
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FSTORE 8
NEW kotlin/jvm/internal/Ref$FloatRef
DUP
INVOKESPECIAL kotlin/jvm/internal/Ref$FloatRef.<init>()V
ASTORE 9
ALOAD 9
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
PUTFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.b:Lcom/monmmo/client/ah/dc;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.I()I
INVOKEVIRTUAL com/monmmo/client/ah/dc.c(I)Z
ISTORE 10
ILOAD 10
IFEQ N2
LDC "Caught"
GOTO N4
N2:
ILOAD 3
IFEQ N3
LDC "Seen"
GOTO N4
N3:
LDC "Unknown"
N4:
ASTORE 11
ALOAD 1
ALOAD 11
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
LDC 1.5f
FMUL
FADD
ALOAD 2
ALOAD 9
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/internal/Ref$FloatRef;)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 12
ALOAD 1
ILOAD 10
IFEQ N5
GETSTATIC com/monmmo/client/af/h/q.X:Lcom/badlogic/gdx/graphics/Color;
GOTO N6
N5:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 5
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.m()F
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/h/ds;F)Lcom/badlogic/gdx/graphics/Color;
N6:
ALOAD 9
GETFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2
FADD
FLOAD 12
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
ALOAD 1
ALOAD 11
FLOAD 12
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 13
ALOAD 1
ILOAD 10
IFEQ N7
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
GOTO N8
N7:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.d:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
N8:
ALOAD 13
ALOAD 9
GETFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
FLOAD 12
FCONST_2
FDIV
FADD
FLOAD 8
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 9
ALOAD 9
GETFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
FLOAD 12
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
FCONST_2
FDIV
FADD
FADD
PUTFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
ALOAD 0
ICONST_1
PUTFIELD com/monmmo/client/af/h/q.Q:I
NEW java/util/ArrayList
DUP
INVOKESPECIAL java/util/ArrayList.<init>()V
ASTORE 14
ALOAD 13
ALOAD 11
INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z
IFEQ N9
ALOAD 14
CHECKCAST java/util/Collection
ALOAD 11
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP
N9:
ALOAD 4
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 15
N10:
ALOAD 15
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ N16
ALOAD 15
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 16
ALOAD 2
ALOAD 9
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/internal/Ref$FloatRef;)F
FLOAD 7
FCMPG
IFLT N16
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.Q:I
ISTORE 17
ALOAD 0
ILOAD 17
ICONST_1
IADD
PUTFIELD com/monmmo/client/af/h/q.Q:I
ALOAD 16
ASTORE 18
ALOAD 18
CHECKCAST java/lang/CharSequence
INVOKEINTERFACE java/lang/CharSequence.length()I
IFLE N11
ICONST_1
GOTO N12
N11:
ICONST_0
N12:
IFEQ N13
ALOAD 18
ICONST_0
INVOKEVIRTUAL java/lang/String.charAt(I)C
ISTORE 19
ICONST_0
ISTORE 20
ILOAD 19
INVOKESTATIC java/lang/Character.toUpperCase(C)C
NOP
ISTORE 19
ALOAD 18
ASTORE 20
ICONST_1
ISTORE 21
ALOAD 20
ILOAD 21
INVOKEVIRTUAL java/lang/String.substring(I)Ljava/lang/String;
DUP
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ASTORE 20
NEW java/lang/StringBuilder
DUP
INVOKESPECIAL java/lang/StringBuilder.<init>()V
ILOAD 19
INVOKEVIRTUAL java/lang/StringBuilder.append(C)Ljava/lang/StringBuilder;
ALOAD 20
INVOKEVIRTUAL java/lang/StringBuilder.append(Ljava/lang/String;)Ljava/lang/StringBuilder;
INVOKEVIRTUAL java/lang/StringBuilder.toString()Ljava/lang/String;
GOTO N14
N13:
ALOAD 18
N14:
ASTORE 17
ALOAD 1
ALOAD 17
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
LDC 1.5f
FMUL
FADD
ALOAD 2
ALOAD 9
INVOKESTATIC com/monmmo/client/af/h/q.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/internal/Ref$FloatRef;)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 18
GETSTATIC com/monmmo/client/af/e/e.a:Lcom/monmmo/client/af/e/e;
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/e/e.a(Ljava/lang/String;)Lcom/monmmo/client/af/h/gi;
ASTORE 19
GETSTATIC com/monmmo/client/af/e/e.a:Lcom/monmmo/client/af/e/e;
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/e/e.b(Ljava/lang/String;)Lcom/monmmo/client/af/h/gi;
ASTORE 20
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/gi.a()F
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/gi.b()F
ALOAD 19
INVOKEVIRTUAL com/monmmo/client/af/h/gi.c()F
LDC 0.85f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 9
GETFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2
FADD
FLOAD 18
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Color;FFFF)V
ALOAD 1
ALOAD 17
FLOAD 18
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 21
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.s:Lcom/monmmo/client/af/h/bc;
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/gi.a()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/gi.b()F
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/gi.c()F
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 21
ALOAD 9
GETFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
FLOAD 18
FCONST_2
FDIV
FADD
FLOAD 8
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 21
ALOAD 17
INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z
IFEQ N15
ALOAD 14
CHECKCAST java/util/Collection
ALOAD 17
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP
N15:
ALOAD 9
ALOAD 9
GETFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
FLOAD 18
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
FCONST_2
FDIV
FADD
FADD
PUTFIELD kotlin/jvm/internal/Ref$FloatRef.element:F
GOTO N10
N16:
ALOAD 0
ALOAD 14
CHECKCAST java/util/List
PUTFIELD com/monmmo/client/af/h/q.R:Ljava/util/List;
RETURN
Z0:
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 6
ALOAD 0
ICONST_0
PUTFIELD com/monmmo/client/af/h/q.Q:I
ALOAD 0
INVOKESTATIC kotlin/collections/CollectionsKt.emptyList()Ljava/util/List;
PUTFIELD com/monmmo/client/af/h/q.R:Ljava/util/List;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FCMPG
IFLT P0
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
LDC 4.0f
FMUL
FCMPG
IFGE P1
P0:
RETURN
P1:
ALOAD 0
GETFIELD com/monmmo/client/af/h/q.b:Lcom/monmmo/client/ah/dc;
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/q.I()I
INVOKEVIRTUAL com/monmmo/client/ah/dc.c(I)Z
ISTORE 7
ILOAD 7
IFEQ P2
LDC "CAUGHT"
GOTO P4
P2:
ILOAD 3
IFEQ P3
LDC "SEEN"
GOTO P4
P3:
LDC "UNKNOWN"
P4:
ASTORE 8
ALOAD 0
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/q.c(Lcom/monmmo/client/af/h/ds;)F
FSTORE 9
LDC 8.0f
FLOAD 9
FMUL
FSTORE 10
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 0.92f
FMUL
FSTORE 11
ILOAD 7
IFNE P5
ILOAD 3
IFEQ P5
ICONST_1
GOTO P6
P5:
ICONST_0
P6:
ISTORE 12
ALOAD 1
ALOAD 8
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FLOAD 10
FCONST_2
FMUL
FADD
ILOAD 12
IFEQ P7
FLOAD 11
LDC 5.0f
FLOAD 9
FMUL
FADD
GOTO P8
P7:
FCONST_0
P8:
FADD
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 13
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 4.0f
FSUB
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
LDC 0.55f
FMUL
FADD
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 14
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FCONST_2
FSUB
FLOAD 14
FSUB
FSTORE 15
ALOAD 1
ILOAD 7
IFEQ P9
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_FILL:Lcom/badlogic/gdx/graphics/Color;
GOTO P10
P9:
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_SOFT:Lcom/badlogic/gdx/graphics/Color;
P10:
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 15
FLOAD 13
FLOAD 14
FLOAD 14
LDC 0.34f
FMUL
LDC 1.1f
FLOAD 9
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 10
FADD
FSTORE 16
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
NEW com/monmmo/client/af/m/a
DUP
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 15
FLOAD 13
FLOAD 14
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FSTORE 17
ILOAD 12
IFEQ P11
ALOAD 1
FLOAD 16
FLOAD 11
LDC 0.5f
FMUL
FADD
FLOAD 15
FLOAD 14
LDC 0.5f
FMUL
FADD
FLOAD 11
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC com/monmmo/client/af/h/q.dgEye(Lcom/monmmo/client/af/l;FFFLcom/badlogic/gdx/graphics/Color;)V
FLOAD 16
FLOAD 11
LDC 5.0f
FLOAD 9
FMUL
FADD
FADD
FSTORE 16
P11:
ALOAD 1
ILOAD 7
IFEQ P12
GETSTATIC com/badlogic/gdx/graphics/Color.WHITE:Lcom/badlogic/gdx/graphics/Color;
GOTO P13
P12:
GETSTATIC com/monmmo/client/af/h/q.DG_ACCENT_BRIGHT:Lcom/badlogic/gdx/graphics/Color;
P13:
ALOAD 8
FLOAD 16
FLOAD 17
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
ICONST_1
PUTFIELD com/monmmo/client/af/h/q.Q:I
ALOAD 0
ALOAD 8
INVOKESTATIC kotlin/collections/CollectionsKt.listOf(Ljava/lang/Object;)Ljava/util/List;
PUTFIELD com/monmmo/client/af/h/q.R:Ljava/util/List;
RETURN
