ALOAD 0
GETFIELD com/monmmo/client/af/t.f:Z
IFNE L0
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/t.u:Lcom/monmmo/client/af/m/a;
RETURN 
L0:
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
INVOKEVIRTUAL com/monmmo/client/ah/bu.n()Ljava/util/List;
ASTORE 17
ALOAD 0
ALOAD 17
INVOKEVIRTUAL com/monmmo/client/af/t.a(Ljava/util/List;)I
ISTORE 18
ALOAD 0
GETFIELD com/monmmo/client/af/t.n:Lcom/monmmo/client/af/l;
ASTORE 19
ALOAD 19
IFNONNULL L3
NEW com/monmmo/client/af/l
DUP 
ALOAD 3
INVOKESPECIAL com/monmmo/client/af/l.<init>(Lcom/badlogic/gdx/graphics/g2d/BitmapFont;)V
DUP 
ASTORE 16
ASTORE 15
ICONST_0 
ISTORE 20
ALOAD 0
ALOAD 15
CHECKCAST com/monmmo/client/af/l
PUTFIELD com/monmmo/client/af/t.n:Lcom/monmmo/client/af/l;
ALOAD 0
ALOAD 15
CHECKCAST com/monmmo/client/af/l
ALOAD 0
GETFIELD com/monmmo/client/af/t.m:Z
IFEQ L1
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/t.q()Lcom/monmmo/client/af/i/p;
GOTO L2
L1:
ALOAD 0
GETFIELD com/monmmo/client/af/t.j:Lcom/monmmo/client/af/i/p;
L2:
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/i/p;)V
ALOAD 16
CHECKCAST com/monmmo/client/af/l
ASTORE 19
L3:
ALOAD 19
ASTORE 20
ALOAD 20
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/g2d/BitmapFont;)Z
POP 
ALOAD 20
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 21
ALOAD 0
ALOAD 4
GETFIELD com/badlogic/gdx/graphics/OrthographicCamera.viewportWidth:F
PUTFIELD com/monmmo/client/af/t.F:F
ALOAD 0
ALOAD 4
GETFIELD com/badlogic/gdx/graphics/OrthographicCamera.viewportHeight:F
PUTFIELD com/monmmo/client/af/t.G:F
ALOAD 0
FLOAD 21
PUTFIELD com/monmmo/client/af/t.H:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.D:Lcom/monmmo/client/af/ck$c$a;
ASTORE 22
ALOAD 22
IFNONNULL L4
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
INVOKEVIRTUAL com/monmmo/client/af/ck$c.b(FF)Lcom/monmmo/client/af/ck$c$a;
ASTORE 22
ALOAD 0
GETFIELD com/monmmo/client/af/t.chatSizeLoaded:Z
IFNE L4
ALOAD 0
ICONST_1 
PUTFIELD com/monmmo/client/af/t.chatSizeLoaded:Z
LDC "chat"
INVOKESTATIC com/monmmo/client/af/h/HudLayout.getWidth(Ljava/lang/String;)F
FSTORE 23
LDC "chat"
INVOKESTATIC com/monmmo/client/af/h/HudLayout.getHeight(Ljava/lang/String;)F
FSTORE 24
FLOAD 23
LDC 40.0f
FCMPL 
IFLE L4
FLOAD 24
FCONST_1 
FCMPL 
IFLT L4
ALOAD 22
ALOAD 22
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a()F
ALOAD 22
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.b()F
FLOAD 23
FLOAD 24
INVOKESTATIC java/lang/Math.round(F)I
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a(FFFI)Lcom/monmmo/client/af/ck$c$a;
ASTORE 22
ALOAD 0
ALOAD 22
PUTFIELD com/monmmo/client/af/t.D:Lcom/monmmo/client/af/ck$c$a;
L4:
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 22
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Lcom/monmmo/client/af/ck$c$a;FFF)Lcom/monmmo/client/af/ck$c$a;
ASTORE 16
ALOAD 0
GETFIELD com/monmmo/client/af/t.D:Lcom/monmmo/client/af/ck$c$a;
IFNONNULL P6
ALOAD 0
GETFIELD com/monmmo/client/af/t.s:Lcom/monmmo/client/af/h/fa$b;
IFNULL P6
ALOAD 0
GETFIELD com/monmmo/client/af/t.t:Lcom/monmmo/client/af/m/a;
IFNONNULL P6
ALOAD 0
GETFIELD com/monmmo/client/af/t.s:Lcom/monmmo/client/af/h/fa$b;
NEW com/monmmo/client/af/m/a
DUP 
FCONST_0 
FCONST_0 
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
INVOKEVIRTUAL com/monmmo/client/af/h/fa$b.a(Lcom/monmmo/client/af/m/a;)Lcom/monmmo/client/af/m/a;
ASTORE 23
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a()F
FSUB 
LDC 8.0f
FSUB 
FSTORE 24
FLOAD 24
LDC 200.0f
FCMPL 
IFLT P5
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.c()F
FLOAD 24
FCMPL 
IFLE P5
NEW com/monmmo/client/af/ck$c$a
DUP 
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a()F
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.b()F
FLOAD 24
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
INVOKESPECIAL com/monmmo/client/af/ck$c$a.<init>(FFFI)V
ASTORE 16
GOTO P6
P5:
FLOAD 24
LDC 200.0f
FCMPG 
IFGE P6
ALOAD 23
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_0 
FCMPL 
IFLE P6
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a()F
LDC 52.0f
FCMPG 
IFGE P6
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.c()F
LDC 220.0f
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
LDC 62.0f
FSUB 
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 25
NEW com/monmmo/client/af/ck$c$a
DUP 
LDC 52.0f
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.b()F
FLOAD 25
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
ICONST_4 
INVOKESTATIC java/lang/Math.min(II)I
INVOKESPECIAL com/monmmo/client/af/ck$c$a.<init>(FFFI)V
ASTORE 16
P6:
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
FLOAD 21
ICONST_1 
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Lcom/monmmo/client/af/ck$c$a;FZ)Lcom/monmmo/client/af/m/a;
ASTORE 15
ALOAD 0
GETFIELD com/monmmo/client/af/t.t:Lcom/monmmo/client/af/m/a;
ASTORE 23
ALOAD 23
IFNULL L5
ALOAD 23
ASTORE 24
ICONST_0 
ISTORE 14
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 15
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
INVOKESTATIC java/lang/Math.min(FF)F
ALOAD 15
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
INVOKESTATIC java/lang/Math.min(FF)F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 13
GOTO L6
L5:
GETSTATIC com/monmmo/client/af/h/fa.a:Lcom/monmmo/client/af/h/fa;
ALOAD 15
CHECKCAST com/monmmo/client/af/m/a
ALOAD 0
GETFIELD com/monmmo/client/af/t.s:Lcom/monmmo/client/af/h/fa$b;
NEW com/monmmo/client/af/m/a
DUP 
FCONST_0 
FCONST_0 
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
GETSTATIC com/monmmo/client/af/h/ds.a:Lcom/monmmo/client/af/h/ds$a;
INVOKEVIRTUAL com/monmmo/client/af/h/ds$a.a()Lcom/monmmo/client/af/h/ds;
ICONST_1 
ACONST_NULL 
BIPUSH 32
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/fa.a(Lcom/monmmo/client/af/h/fa;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/fa$b;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;ZLjava/util/List;ILjava/lang/Object;)Lcom/monmmo/client/af/m/a;
ASTORE 13
ALOAD 13
IFNONNULL L6
ALOAD 15
ASTORE 13
L6:
ALOAD 13
CHECKCAST com/monmmo/client/af/m/a
ASTORE 24
ALOAD 0
GETFIELD com/monmmo/client/af/t.s:Lcom/monmmo/client/af/h/fa$b;
IFNONNULL L7
ALOAD 0
GETFIELD com/monmmo/client/af/t.t:Lcom/monmmo/client/af/m/a;
IFNONNULL L7
ALOAD 16
GOTO L8
L7:
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 16
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
ALOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 16.0f
FSUB 
FLOAD 21
FDIV 
F2I 
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ICONST_1 
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Z)I
ISUB 
INVOKESTATIC java/lang/Math.min(II)I
ICONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a(FFFI)Lcom/monmmo/client/af/ck$c$a;
L8:
DUP 
ASTORE 12
ASTORE 25
ALOAD 0
GETFIELD com/monmmo/client/af/t.s:Lcom/monmmo/client/af/h/fa$b;
IFNONNULL L9
ALOAD 0
GETFIELD com/monmmo/client/af/t.t:Lcom/monmmo/client/af/m/a;
IFNULL L11
L9:
ALOAD 0
GETFIELD com/monmmo/client/af/t.L:Lcom/monmmo/client/af/t$DragMode;
GETSTATIC com/monmmo/client/af/t$DragMode.c:Lcom/monmmo/client/af/t$DragMode;
IF_ACMPEQ L10
ALOAD 0
GETFIELD com/monmmo/client/af/t.L:Lcom/monmmo/client/af/t$DragMode;
GETSTATIC com/monmmo/client/af/t$DragMode.d:Lcom/monmmo/client/af/t$DragMode;
IF_ACMPNE L11
L10:
ALOAD 0
GETSTATIC com/monmmo/client/af/t$DragMode.a:Lcom/monmmo/client/af/t$DragMode;
PUTFIELD com/monmmo/client/af/t.L:Lcom/monmmo/client/af/t$DragMode;
L11:
ALOAD 12
CHECKCAST com/monmmo/client/af/ck$c$a
ASTORE 26
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 26
FLOAD 21
ALOAD 0
GETFIELD com/monmmo/client/af/t.e:Z
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Lcom/monmmo/client/af/ck$c$a;FZ)Lcom/monmmo/client/af/m/a;
ASTORE 27
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
INVOKESTATIC com/monmmo/client/af/h/HudLayout.viewportScale(FF)F
FSTORE 28
FLOAD 28
LDC 0.99f
FCMPG 
IFGE P14
ALOAD 0
GETFIELD com/monmmo/client/af/t.L:Lcom/monmmo/client/af/t$DragMode;
GETSTATIC com/monmmo/client/af/t$DragMode.a:Lcom/monmmo/client/af/t$DragMode;
IF_ACMPNE P14
ALOAD 27
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 28
FMUL 
LDC 180.0f
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
LDC 0.46f
FMUL 
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 29
ALOAD 27
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 28
FMUL 
LDC 96.0f
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
LDC 0.34f
FMUL 
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 30
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 27
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 27
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 29
FLOAD 30
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 27
P14:
LDC "chat"
ALOAD 27
ALOAD 0
GETFIELD com/monmmo/client/af/t.F:F
ALOAD 0
GETFIELD com/monmmo/client/af/t.G:F
INVOKESTATIC com/monmmo/client/af/h/HudLayout.place(Ljava/lang/String;Lcom/monmmo/client/af/m/a;FF)Lcom/monmmo/client/af/m/a;
ASTORE 29
ALOAD 26
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 26
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.a(FFFI)Lcom/monmmo/client/af/ck$c$a;
ASTORE 12
ALOAD 0
ALOAD 12
CHECKCAST com/monmmo/client/af/ck$c$a
PUTFIELD com/monmmo/client/af/t.E:Lcom/monmmo/client/af/ck$c$a;
ALOAD 0
GETFIELD com/monmmo/client/af/t.j:Lcom/monmmo/client/af/i/p;
ASTORE 30
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/i/p.f()Lcom/monmmo/client/af/i/h;
ASTORE 31
ALOAD 31
IFNULL L13
ALOAD 31
ASTORE 11
ICONST_0 
ISTORE 10
ALOAD 0
GETFIELD com/monmmo/client/af/t.k:Lcom/monmmo/client/af/i/k;
ASTORE 32
ALOAD 32
IFNONNULL L12
NEW com/monmmo/client/af/i/k
DUP 
LDC "chat box"
INVOKESPECIAL com/monmmo/client/af/i/k.<init>(Ljava/lang/String;)V
ASTORE 33
ALOAD 0
ALOAD 33
PUTFIELD com/monmmo/client/af/t.k:Lcom/monmmo/client/af/i/k;
ALOAD 33
ASTORE 32
L12:
ALOAD 32
ASTORE 33
ALOAD 33
ALOAD 2
ALOAD 4
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 11
CHECKCAST com/monmmo/client/af/i/h
INVOKEVIRTUAL com/monmmo/client/af/i/k.a(Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;FFFFLcom/monmmo/client/af/i/h;)Z
ISTORE 8
GOTO L14
L13:
ICONST_0 
ISTORE 8
L14:
ILOAD 8
ISTORE 32
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/i/p.f()Lcom/monmmo/client/af/i/h;
IFNULL L15
ILOAD 32
IFNE L15
ICONST_1 
GOTO L16
L15:
ICONST_0 
L16:
DUP 
ISTORE 14
ISTORE 33
ILOAD 14
ALOAD 0
GETFIELD com/monmmo/client/af/t.m:Z
IF_ICMPEQ L21
ALOAD 0
ILOAD 14
PUTFIELD com/monmmo/client/af/t.m:Z
ALOAD 0
GETFIELD com/monmmo/client/af/t.h:Lcom/monmmo/client/af/bt;
ILOAD 14
IFEQ L17
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/t.q()Lcom/monmmo/client/af/i/p;
GOTO L18
L17:
ALOAD 30
L18:
INVOKEVIRTUAL com/monmmo/client/af/i/p.a()Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.a(Lcom/monmmo/client/af/bt;)V
ALOAD 0
ALOAD 20
ILOAD 14
IFEQ L19
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/t.q()Lcom/monmmo/client/af/i/p;
GOTO L20
L19:
ALOAD 30
L20:
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/i/p;)V
L21:
ILOAD 14
IFEQ L22
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/t.q()Lcom/monmmo/client/af/i/p;
GOTO L23
L22:
ALOAD 30
L23:
ASTORE 34
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.082f
LDC 0.098f
LDC 0.18f
LDC 0.9f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ASTORE 35
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.475f
LDC 0.498f
LDC 0.627f
LDC 0.85f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ASTORE 36
ALOAD 20
ALOAD 35
ALOAD 36
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 12.0f
LDC 1.3f
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/t.h:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ASTORE 37
ALOAD 0
GETFIELD com/monmmo/client/af/t.h:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ASTORE 11
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/t.b()Z
ISTORE 10
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/ck$c.c(Lcom/monmmo/client/af/m/a;)F
FSTORE 38
ALOAD 0
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 29
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Lcom/monmmo/client/af/m/a;F)Lcom/monmmo/client/af/m/a;
DUP 
ASTORE 9
CHECKCAST com/monmmo/client/af/m/a
PUTFIELD com/monmmo/client/af/t.v:Lcom/monmmo/client/af/m/a;
ALOAD 0
ALOAD 20
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
ILOAD 10
ALOAD 37
ALOAD 11
CHECKCAST com/badlogic/gdx/graphics/Color
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;ZLcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;)V
ALOAD 20
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.475f
LDC 0.498f
LDC 0.627f
LDC 0.25f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
FADD 
ALOAD 9
CHECKCAST com/monmmo/client/af/m/a
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFF)V
ALOAD 0
ALOAD 20
ALOAD 29
ALOAD 37
ALOAD 11
CHECKCAST com/badlogic/gdx/graphics/Color
ILOAD 10
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;Z)V
ALOAD 0
ALOAD 17
ILOAD 18
ALOAD 12
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
FLOAD 38
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/t.a(Ljava/util/List;IIFLcom/monmmo/client/af/l;)Lcom/monmmo/client/af/t$d;
ASTORE 39
ALOAD 0
ALOAD 39
INVOKEVIRTUAL com/monmmo/client/af/t$d.b()I
ICONST_1 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
PUTFIELD com/monmmo/client/af/t.K:I
ALOAD 0
GETFIELD com/monmmo/client/af/t.B:Ljava/util/ArrayList;
INVOKEVIRTUAL java/util/ArrayList.clear()V
ALOAD 0
GETFIELD com/monmmo/client/af/t.C:Ljava/util/ArrayList;
INVOKEVIRTUAL java/util/ArrayList.clear()V
ICONST_1 
ISTORE 40
ALOAD 39
INVOKEVIRTUAL com/monmmo/client/af/t$d.a()Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 41
L27:
ALOAD 41
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L32
ALOAD 41
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 42
ALOAD 42
CHECKCAST com/monmmo/client/af/t$e
ASTORE 43
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 8.0f
FSUB 
ILOAD 40
I2F 
FLOAD 21
FMUL 
FSUB 
FSTORE 44
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 8.0f
FADD 
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.f()F
FADD 
FSTORE 45
ALOAD 0
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.a()Lcom/monmmo/client/ah/bu$b;
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/ah/bu$b;)Z
ISTORE 46
ALOAD 0
ALOAD 20
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.b()Ljava/lang/String;
FLOAD 38
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.f()F
FSUB 
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Ljava/lang/String;F)Ljava/lang/String;
ASTORE 7
ALOAD 0
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.a()Lcom/monmmo/client/ah/bu$b;
ILOAD 10
ALOAD 37
ILOAD 46
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/ah/bu$b;ZLcom/badlogic/gdx/graphics/Color;Z)Lcom/badlogic/gdx/graphics/Color;
ASTORE 6
ILOAD 46
IFEQ L28
GETSTATIC com/monmmo/client/af/cu.a:Lcom/monmmo/client/af/cu;
ALOAD 20
ALOAD 6
CHECKCAST com/badlogic/gdx/graphics/Color
ALOAD 7
FLOAD 45
FLOAD 44
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/cu.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
GOTO L29
L28:
ALOAD 20
ALOAD 6
CHECKCAST com/badlogic/gdx/graphics/Color
ALOAD 7
FLOAD 45
FLOAD 44
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L29:
ALOAD 0
GETFIELD com/monmmo/client/af/t.C:Ljava/util/ArrayList;
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 8.0f
FADD 
FLOAD 44
FLOAD 21
FSUB 
FLOAD 38
FLOAD 21
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.d()Ljava/lang/String;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP 
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.g()Z
IFEQ P31
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.e()Lcom/monmmo/client/ah/qm;
IFNULL L31
ALOAD 0
ALOAD 20
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.e()Lcom/monmmo/client/ah/qm;
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 8.0f
FADD 
FLOAD 44
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/ah/qm;FFF)V
L31:
ALOAD 0
ALOAD 20
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.a()Lcom/monmmo/client/ah/bu$b;
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.c()Ljava/lang/String;
FLOAD 45
FLOAD 44
FLOAD 21
FLOAD 38
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/t$e.f()F
FSUB 
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/ah/bu$b;Ljava/lang/String;FFFF)Lkotlin/Pair;
ASTORE 47
ALOAD 47
IFNULL P31
ALOAD 0
GETFIELD com/monmmo/client/af/t.B:Ljava/util/ArrayList;
ALOAD 47
INVOKEVIRTUAL java/util/ArrayList.add(Ljava/lang/Object;)Z
POP 
P31:
IINC 40 1
GOTO L27
L32:
ILOAD 18
ICONST_1 
IADD 
ALOAD 39
INVOKEVIRTUAL com/monmmo/client/af/t$d.b()I
ISUB 
ICONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 41
ALOAD 17
INVOKEINTERFACE java/util/List.size()I
ICONST_1 
ISUB 
ILOAD 18
ISUB 
ICONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 42
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 29
FLOAD 21
ALOAD 12
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Lcom/monmmo/client/af/m/a;FI)Lcom/monmmo/client/af/m/a;
ASTORE 43
ILOAD 41
ILOAD 42
IADD 
IFLE L37
ALOAD 20
ILOAD 10
IFEQ L35
GETSTATIC com/monmmo/client/af/t.aa:Lcom/badlogic/gdx/graphics/Color;
GOTO L36
L35:
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.165f
LDC 0.188f
LDC 0.29f
LDC 0.65f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
L36:
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 43
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 43
ILOAD 41
ALOAD 0
GETFIELD com/monmmo/client/af/t.K:I
ILOAD 42
INVOKEVIRTUAL com/monmmo/client/af/ck$c.a(Lcom/monmmo/client/af/m/a;III)Lcom/monmmo/client/af/m/a;
ASTORE 44
ALOAD 20
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.741f
LDC 0.604f
FCONST_1 
LDC 0.85f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 44
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 44
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 44
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 44
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
ALOAD 44
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
ALOAD 0
ALOAD 43
PUTFIELD com/monmmo/client/af/t.z:Lcom/monmmo/client/af/m/a;
ALOAD 0
ALOAD 44
PUTFIELD com/monmmo/client/af/t.A:Lcom/monmmo/client/af/m/a;
GOTO L38
L37:
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/t.z:Lcom/monmmo/client/af/m/a;
ALOAD 0
ACONST_NULL 
PUTFIELD com/monmmo/client/af/t.A:Lcom/monmmo/client/af/m/a;
L38:
ICONST_1 
ALOAD 12
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
IADD 
ISTORE 40
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 8.0f
FSUB 
ILOAD 40
I2F 
FLOAD 21
FMUL 
FSUB 
FSTORE 44
GETSTATIC com/monmmo/client/af/ck$c.a:Lcom/monmmo/client/af/ck$c;
ALOAD 29
FLOAD 21
ALOAD 12
CHECKCAST com/monmmo/client/af/ck$c$a
INVOKEVIRTUAL com/monmmo/client/af/ck$c$a.d()I
INVOKEVIRTUAL com/monmmo/client/af/ck$c.b(Lcom/monmmo/client/af/m/a;FI)Lcom/monmmo/client/af/m/a;
ASTORE 45
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/t.x()Ljava/lang/String;
ASTORE 7
ALOAD 0
ILOAD 41
ILOAD 42
INVOKEVIRTUAL com/monmmo/client/af/t.a(II)Ljava/lang/String;
ASTORE 6
ALOAD 0
ALOAD 7
ALOAD 0
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
INVOKEVIRTUAL com/monmmo/client/ah/bu.c()Ljava/util/List;
INVOKEINTERFACE java/util/List.size()I
ALOAD 17
INVOKEINTERFACE java/util/List.size()I
ISUB 
INVOKEVIRTUAL com/monmmo/client/af/t.c(I)Ljava/lang/String;
ALOAD 6
CHECKCAST java/lang/String
INVOKEVIRTUAL com/monmmo/client/af/t.a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
ASTORE 5
ALOAD 0
ALOAD 20
ALOAD 5
FLOAD 38
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Ljava/lang/String;F)Ljava/lang/String;
ASTORE 46
ALOAD 0
ALOAD 20
ALOAD 45
ALOAD 5
ALOAD 46
ALOAD 7
ALOAD 6
CHECKCAST java/lang/String
INVOKEVIRTUAL com/monmmo/client/af/t.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
ALOAD 20
GETSTATIC com/monmmo/client/af/s.a:Lcom/monmmo/client/af/s;
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
INVOKEVIRTUAL com/monmmo/client/ah/bu.f()Lcom/monmmo/client/ah/bw;
ILOAD 10
ALOAD 37
INVOKEVIRTUAL com/monmmo/client/af/s.a(Lcom/monmmo/client/ah/bw;ZLcom/badlogic/gdx/graphics/Color;)Lcom/badlogic/gdx/graphics/Color;
ALOAD 46
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 8.0f
FADD 
FLOAD 44
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
IINC 40 1
ALOAD 0
GETFIELD com/monmmo/client/af/t.e:Z
IFEQ L39
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 8.0f
FSUB 
ILOAD 40
I2F 
FLOAD 21
FMUL 
FSUB 
FSTORE 47
FLOAD 21
LDC 6.0f
FADD 
FSTORE 48
FLOAD 47
FLOAD 21
FSUB 
LDC 3.0f
FSUB 
FSTORE 49
ALOAD 20
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.055f
LDC 0.067f
LDC 0.133f
LDC 0.92f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.741f
LDC 0.604f
FCONST_1 
LDC 0.9f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
FADD 
FLOAD 49
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
FSUB 
LDC 20.0f
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FLOAD 48
LDC 8.0f
LDC 1.2f
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/t.c:Lcom/monmmo/client/ah/bu;
INVOKEDYNAMIC invoke()Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/t.lambda$a$2(Ljava/lang/Object;)Ljava/lang/Object; (6), (Ljava/lang/Object;)Ljava/lang/Object;]
INVOKEVIRTUAL com/monmmo/client/ah/bu.b(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;
ALOAD 0
GETFIELD com/monmmo/client/af/t.g:Ljava/lang/StringBuilder;
INVOKESTATIC java/lang/String.valueOf(Ljava/lang/Object;)Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;[> ]
ASTORE 50
ALOAD 20
ALOAD 37
ALOAD 0
ALOAD 20
ALOAD 50
FLOAD 38
LDC 8.0f
FSUB 
INVOKEVIRTUAL com/monmmo/client/af/t.b(Lcom/monmmo/client/af/l;Ljava/lang/String;F)Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[_]
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 12.0f
FADD 
FLOAD 47
FCONST_1 
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
L39:
ALOAD 0
ALOAD 29
PUTFIELD com/monmmo/client/af/t.u:Lcom/monmmo/client/af/m/a;
ALOAD 20
LDC "chat"
INVOKESTATIC com/monmmo/client/af/h/HudLayout.drawControls(Lcom/monmmo/client/af/l;Ljava/lang/String;)V
ALOAD 20
ALOAD 1
ALOAD 2
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/OrthographicCamera;)V
RETURN 
