LDC 10.0f
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.e()F
INVOKESTATIC java/lang/Math.max(FF)F
FSTORE 5
ALOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 6
FLOAD 5
LDC 1.2f
FMUL
FSTORE 7
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.43f
FMUL
LDC 150.0f
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 11.0f
FMUL
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 8
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 5
FSUB
FCONST_2
FDIV
FSTORE 9
NEW com/monmmo/client/af/m/a
DUP
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 8
FSUB
FLOAD 9
FLOAD 8
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 10
NEW com/monmmo/client/af/m/a
DUP
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 5
FADD
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 9
FLOAD 8
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 11
ALOAD 0
ALOAD 1
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgCard(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
ALOAD 0
ALOAD 1
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgCard(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
FLOAD 8
LDC 0.34f
FMUL
FLOAD 9
LDC 0.25f
FMUL
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 12
NEW com/monmmo/client/af/m/a
DUP
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
FSUB
FLOAD 12
FSUB
FLOAD 12
FLOAD 12
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 13
ALOAD 0
ALOAD 1
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgCard(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgPortrait()Lcom/badlogic/gdx/graphics/g2d/TextureRegion;
ASTORE 14
ALOAD 14
IFNULL P0
FLOAD 12
LDC 8.0f
FSUB
ALOAD 14
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionWidth()I
I2F
FDIV
FLOAD 12
LDC 8.0f
FSUB
ALOAD 14
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionHeight()I
I2F
FDIV
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 15
ALOAD 1
ALOAD 14
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 12
ALOAD 14
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionWidth()I
I2F
FLOAD 15
FMUL
FSUB
FCONST_2
FDIV
FADD
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 12
ALOAD 14
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionHeight()I
I2F
FLOAD 15
FMUL
FSUB
FCONST_2
FDIV
FADD
ALOAD 14
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionWidth()I
I2F
FLOAD 15
FMUL
ALOAD 14
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionHeight()I
I2F
FLOAD 15
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;FFFF)V
P0:
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 7
FADD
FSTORE 15
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.a()Ljava/lang/String;
GETSTATIC java/util/Locale.ROOT:Ljava/util/Locale;
INVOKEVIRTUAL java/lang/String.toUpperCase(Ljava/util/Locale;)Ljava/lang/String;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 15
FSUB
FLOAD 7
FSUB
FLOAD 6
LDC 1.15f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 15
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 0.5f
FMUL
FSUB
FLOAD 6
LDC 1.15f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.d()I
ICONST_1
IF_ICMPNE L0
LDC "Female ♀"
GOTO L1
L0:
LDC "Male ♂"
L1:
ASTORE 16
ALOAD 1
ALOAD 16
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
LDC 12.0f
FADD
FSTORE 17
ALOAD 1
NEW com/badlogic/gdx/graphics/Color
DUP
LDC 0.13f
LDC 0.22f
LDC 0.39f
LDC 0.9f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
NEW com/badlogic/gdx/graphics/Color
DUP
LDC 0.28f
LDC 0.39f
LDC 0.6f
LDC 0.9f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
FLOAD 15
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2
FADD
FLOAD 17
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 7.0f
FADD
LDC 4.0f
FCONST_1
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Lcom/badlogic/gdx/graphics/Color;FFFFFF)V
ALOAD 1
NEW com/badlogic/gdx/graphics/Color
DUP
LDC 0.62f
LDC 0.74f
LDC 0.98f
FCONST_1
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 16
FLOAD 15
LDC 6.0f
FADD
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FADD
LDC 4.0f
FADD
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/ed.c()Ljava/util/List;
ASTORE 18
NEW java/util/ArrayList
DUP
INVOKESPECIAL java/util/ArrayList.<init>()V
ASTORE 19
ALOAD 19
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.c()I
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
INVOKEINTERFACE java/util/List.add(Ljava/lang/Object;)Z
POP
ICONST_0
ISTORE 20
P3:
ILOAD 20
ICONST_5
IF_ICMPGE L2
ILOAD 20
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.c()I
IF_ICMPNE P4
GOTO P5
P4:
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
ILOAD 20
INVOKEVIRTUAL com/monmmo/client/af/m/an.h(I)Ljava/util/List;
GETSTATIC java/lang/Boolean.TRUE:Ljava/lang/Boolean;
INVOKEINTERFACE java/util/List.contains(Ljava/lang/Object;)Z
IFEQ P5
ALOAD 19
ILOAD 20
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
INVOKEINTERFACE java/util/List.add(Ljava/lang/Object;)Z
POP
P5:
IINC 20 1
GOTO P3
L2:
ICONST_0
ISTORE 20
ICONST_0
ISTORE 21
ICONST_0
ISTORE 22
ALOAD 19
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 23
L3:
ALOAD 23
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ P13
ALOAD 23
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/lang/Integer
INVOKEVIRTUAL java/lang/Integer.intValue()I
ISTORE 24
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
ILOAD 24
INVOKEVIRTUAL com/monmmo/client/af/m/an.h(I)Ljava/util/List;
ASTORE 25
ILOAD 24
ICONST_4
IF_ICMPNE P8
BIPUSH 8
ALOAD 25
INVOKEINTERFACE java/util/List.size()I
INVOKESTATIC java/lang/Math.min(II)I
GOTO P9
P8:
ALOAD 25
INVOKEINTERFACE java/util/List.size()I
P9:
ISTORE 26
ILOAD 21
ILOAD 26
IADD
ISTORE 21
ILOAD 22
ICONST_1
ILOAD 26
BIPUSH 7
IADD
BIPUSH 8
IDIV
INVOKESTATIC java/lang/Math.max(II)I
IADD
ISTORE 22
ICONST_0
ISTORE 27
P10:
ILOAD 27
ILOAD 26
IF_ICMPGE P12
GETSTATIC java/lang/Boolean.TRUE:Ljava/lang/Boolean;
ALOAD 25
ILOAD 27
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
INVOKEVIRTUAL java/lang/Boolean.equals(Ljava/lang/Object;)Z
IFEQ P11
IINC 20 1
P11:
IINC 27 1
GOTO P10
P12:
GOTO L3
P13:
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 12
FSUB
LDC 2.5f
FLOAD 7
FMUL
FSUB
LDC 3.0f
FDIV
FSTORE 23
ICONST_0
ISTORE 24
P14:
ILOAD 24
ICONST_3
IF_ICMPGE L4
ALOAD 18
ILOAD 24
ICONST_1
IADD
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/ed$c
ASTORE 25
ALOAD 0
ALOAD 1
ALOAD 10
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/ed$c.a()Ljava/lang/String;
ALOAD 25
INVOKEVIRTUAL com/monmmo/client/af/h/ed$c.b()Ljava/lang/String;
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 7
FSUB
ILOAD 24
I2F
FLOAD 23
FMUL
FSUB
FLOAD 23
FLOAD 6
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgRecord(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Ljava/lang/String;FFFF)V
IINC 24 1
GOTO P14
L4:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
LDC "RECORDS"
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
FSUB
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.g:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Boolean
INVOKEVIRTUAL java/lang/Boolean.booleanValue()Z
IFEQ N90
ALOAD 1
LDC "CALENDAR >"
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
LDC 16.0f
FADD
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.6f
FMUL
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 60
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 10.0f
FADD
FSTORE 61
NEW com/monmmo/client/af/m/a
DUP
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 7
FSUB
FLOAD 60
FSUB
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
FSUB
LDC 5.0f
FADD
FLOAD 61
FSUB
FLOAD 60
FLOAD 61
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 62
GETSTATIC com/monmmo/client/af/h/ej.a:Lcom/monmmo/client/af/h/ej;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.o:Lcom/monmmo/client/af/h/bc;
ALOAD 62
ALOAD 4
ICONST_0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ej.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Lcom/monmmo/client/af/h/ds;ZZ)V
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
LDC "CALENDAR >"
FLOAD 60
LDC 6.0f
FSUB
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 62
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 60
FCONST_2
FDIV
FADD
GETSTATIC com/monmmo/client/af/h/eb.a:Lcom/monmmo/client/af/h/eb;
ALOAD 1
ALOAD 62
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/eb.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.o:Lcom/monmmo/client/af/h/bc;
ALOAD 62
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ed;)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ed.a(Lcom/monmmo/client/af/h/ed;FF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
N90:
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 7
LDC 3.0f
FMUL
FSUB
LDC 4.0f
FDIV
FSTORE 24
ICONST_4
ANEWARRAY java/lang/String
DUP
ICONST_0
LDC "Pokedex"
AASTORE
DUP
ICONST_1
LDC "Badges Earned"
AASTORE
DUP
ICONST_2
LDC "Level Cap"
AASTORE
DUP
ICONST_3
LDC "Time Played"
AASTORE
ASTORE 25
ICONST_4
ANEWARRAY java/lang/String
DUP
ICONST_0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.c:Lcom/monmmo/client/ah/dc;
INVOKEVIRTUAL com/monmmo/client/ah/dc.d()I
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.c:Lcom/monmmo/client/ah/dc;
INVOKEVIRTUAL com/monmmo/client/ah/dc.e()I
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[ Seen  /   Caught]
AASTORE
DUP
ICONST_1
ILOAD 20
ILOAD 21
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[ / ]
AASTORE
DUP
ICONST_2
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.o()Ljava/lang/String;
AASTORE
DUP
ICONST_3
GETSTATIC com/monmmo/client/af/m/an.a:Lcom/monmmo/client/af/m/an$a;
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
INVOKEVIRTUAL com/monmmo/client/af/m/an.j()J
INVOKEVIRTUAL com/monmmo/client/af/m/an$a.a(J)Ljava/lang/String;
AASTORE
ASTORE 26
ICONST_0
ISTORE 27
L5:
ILOAD 27
ICONST_4
IF_ICMPGE P17
ALOAD 0
ALOAD 1
ALOAD 11
ALOAD 25
ILOAD 27
AALOAD
ALOAD 26
ILOAD 27
AALOAD
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
LDC 2.5f
FMUL
FSUB
ILOAD 27
I2F
FLOAD 24
FMUL
FSUB
FLOAD 24
FLOAD 6
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgRecord(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;Ljava/lang/String;Ljava/lang/String;FFFF)V
IINC 27 1
GOTO L5
P17:
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
LDC 2.5f
FMUL
FSUB
FLOAD 24
LDC 0.45f
FMUL
FSUB
FSTORE 27
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 7
FCONST_2
FMUL
FSUB
FSTORE 28
ALOAD 1
NEW com/badlogic/gdx/graphics/Color
DUP
LDC 0.2f
LDC 0.22f
LDC 0.36f
FCONST_1
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
FLOAD 27
FLOAD 28
LDC 4.0f
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
FCONST_1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.c:Lcom/monmmo/client/ah/dc;
INVOKEVIRTUAL com/monmmo/client/ah/dc.d()I
I2F
ICONST_1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.d:Lcom/monmmo/client/af/m;
INVOKEVIRTUAL com/monmmo/client/af/m.c()Ljava/util/Map;
INVOKEINTERFACE java/util/Map.size()I
INVOKESTATIC java/lang/Math.max(II)I
I2F
FDIV
INVOKESTATIC java/lang/Math.min(FF)F
FSTORE 29
FLOAD 29
FCONST_0
FCMPL
IFLE P18
ALOAD 1
NEW com/badlogic/gdx/graphics/Color
DUP
LDC 0.38f
LDC 0.4f
LDC 0.63f
FCONST_1
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
FLOAD 27
FLOAD 28
FLOAD 29
FMUL
LDC 4.0f
FCONST_2
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
P18:
NEW com/monmmo/client/af/m/a
DUP
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_1
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 8
FSUB
FLOAD 5
FSUB
INVOKESTATIC java/lang/Math.max(FF)F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 30
ALOAD 0
ALOAD 1
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgCard(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
LDC 0.5f
LDC 0.5f
INVOKESTATIC java/lang/System.currentTimeMillis()J
LDC 2400l
LREM
L2D
LDC 2.0d
DMUL
LDC 3.141592653589793d
DMUL
LDC 2400.0d
DDIV
INVOKESTATIC java/lang/Math.sin(D)D
D2F
FMUL
FADD
FSTORE 31
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ILOAD 20
ILOAD 21
INVOKEDYNAMIC makeConcatWithConstants(II)Ljava/lang/String;[LEAGUE BADGES  -   /  EARNED]
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
FSUB
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 1
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 32
FCONST_1
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 7
FCONST_2
FMUL
FSUB
FLOAD 32
FSUB
ALOAD 19
INVOKEINTERFACE java/util/List.size()I
I2F
FLOAD 32
FLOAD 5
FADD
FMUL
FSUB
FLOAD 7
FSUB
ICONST_1
ILOAD 22
INVOKESTATIC java/lang/Math.max(II)I
I2F
FDIV
INVOKESTATIC java/lang/Math.max(FF)F
FSTORE 33
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FLOAD 7
FCONST_2
FMUL
FSUB
FLOAD 32
FSUB
FSTORE 34
ICONST_0
ISTORE 35
P19:
ILOAD 35
ALOAD 19
INVOKEINTERFACE java/util/List.size()I
IF_ICMPGE L8
ALOAD 19
ILOAD 35
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST java/lang/Integer
INVOKEVIRTUAL java/lang/Integer.intValue()I
ISTORE 36
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.b:Lcom/monmmo/client/af/m/an;
ILOAD 36
INVOKEVIRTUAL com/monmmo/client/af/m/an.h(I)Ljava/util/List;
ASTORE 37
ILOAD 36
ICONST_4
IF_ICMPNE P20
ALOAD 37
INVOKEINTERFACE java/util/List.size()I
BIPUSH 8
IF_ICMPLE P20
ALOAD 37
ICONST_0
BIPUSH 8
INVOKEINTERFACE java/util/List.subList(II)Ljava/util/List;
ASTORE 37
P20:
ICONST_0
ISTORE 38
ALOAD 37
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 39
P21:
ALOAD 39
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ P23
ALOAD 39
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 40
GETSTATIC java/lang/Boolean.TRUE:Ljava/lang/Boolean;
ALOAD 40
INVOKEVIRTUAL java/lang/Boolean.equals(Ljava/lang/Object;)Z
IFEQ P22
IINC 38 1
P22:
GOTO P21
P23:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.g()Lcom/badlogic/gdx/graphics/Color;
GETSTATIC com/monmmo/client/ah/ac.a:Lcom/monmmo/client/ah/ac$a;
ILOAD 36
INVOKEVIRTUAL com/monmmo/client/ah/ac$a.a(I)Ljava/lang/String;
ILOAD 38
ALOAD 37
INVOKEINTERFACE java/util/List.size()I
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;II)Ljava/lang/String;[ League ( /  Earned)]
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
FLOAD 34
FLOAD 6
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 34
FLOAD 32
FLOAD 5
FADD
FSUB
FSTORE 34
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 7
FCONST_2
FMUL
FSUB
LDC 8.0f
FDIV
FSTORE 39
ICONST_1
ALOAD 37
INVOKEINTERFACE java/util/List.size()I
BIPUSH 7
IADD
BIPUSH 8
IDIV
INVOKESTATIC java/lang/Math.max(II)I
ISTORE 40
FCONST_1
FLOAD 33
FLOAD 5
LDC 0.6f
FMUL
FSUB
INVOKESTATIC java/lang/Math.max(FF)F
FSTORE 41
ICONST_5
ANEWARRAY [Ljava/lang/String;
DUP
ICONST_0
BIPUSH 8
ANEWARRAY java/lang/String
DUP
ICONST_0
LDC "Boulder"
AASTORE
DUP
ICONST_1
LDC "Cascade"
AASTORE
DUP
ICONST_2
LDC "Thunder"
AASTORE
DUP
ICONST_3
LDC "Rainbow"
AASTORE
DUP
ICONST_4
LDC "Soul"
AASTORE
DUP
ICONST_5
LDC "Marsh"
AASTORE
DUP
BIPUSH 6
LDC "Volcano"
AASTORE
DUP
BIPUSH 7
LDC "Earth"
AASTORE
AASTORE
DUP
ICONST_1
BIPUSH 8
ANEWARRAY java/lang/String
DUP
ICONST_0
LDC "Stone"
AASTORE
DUP
ICONST_1
LDC "Knuckle"
AASTORE
DUP
ICONST_2
LDC "Dynamo"
AASTORE
DUP
ICONST_3
LDC "Heat"
AASTORE
DUP
ICONST_4
LDC "Balance"
AASTORE
DUP
ICONST_5
LDC "Feather"
AASTORE
DUP
BIPUSH 6
LDC "Mind"
AASTORE
DUP
BIPUSH 7
LDC "Rain"
AASTORE
AASTORE
DUP
ICONST_2
BIPUSH 8
ANEWARRAY java/lang/String
DUP
ICONST_0
LDC "Trio"
AASTORE
DUP
ICONST_1
LDC "Basic"
AASTORE
DUP
ICONST_2
LDC "Insect"
AASTORE
DUP
ICONST_3
LDC "Bolt"
AASTORE
DUP
ICONST_4
LDC "Quake"
AASTORE
DUP
ICONST_5
LDC "Jet"
AASTORE
DUP
BIPUSH 6
LDC "Freeze"
AASTORE
DUP
BIPUSH 7
LDC "Legend"
AASTORE
AASTORE
DUP
ICONST_3
BIPUSH 8
ANEWARRAY java/lang/String
DUP
ICONST_0
LDC "Coal"
AASTORE
DUP
ICONST_1
LDC "Forest"
AASTORE
DUP
ICONST_2
LDC "Cobble"
AASTORE
DUP
ICONST_3
LDC "Fen"
AASTORE
DUP
ICONST_4
LDC "Relic"
AASTORE
DUP
ICONST_5
LDC "Mine"
AASTORE
DUP
BIPUSH 6
LDC "Icicle"
AASTORE
DUP
BIPUSH 7
LDC "Beacon"
AASTORE
AASTORE
DUP
ICONST_4
BIPUSH 8
ANEWARRAY java/lang/String
DUP
ICONST_0
LDC "Zephyr"
AASTORE
DUP
ICONST_1
LDC "Hive"
AASTORE
DUP
ICONST_2
LDC "Plain"
AASTORE
DUP
ICONST_3
LDC "Fog"
AASTORE
DUP
ICONST_4
LDC "Storm"
AASTORE
DUP
ICONST_5
LDC "Mineral"
AASTORE
DUP
BIPUSH 6
LDC "Glacier"
AASTORE
DUP
BIPUSH 7
LDC "Rising"
AASTORE
AASTORE
ASTORE 42
ICONST_0
ISTORE 43
P24:
ILOAD 43
ILOAD 40
IF_ICMPGE L7
FLOAD 34
ILOAD 43
ICONST_1
IADD
I2F
FLOAD 33
FMUL
FSUB
FSTORE 44
ICONST_0
ISTORE 45
P25:
ILOAD 45
BIPUSH 8
IF_ICMPGE L6
ILOAD 43
BIPUSH 8
IMUL
ILOAD 45
IADD
ISTORE 46
ILOAD 46
ALOAD 37
INVOKEINTERFACE java/util/List.size()I
IF_ICMPLT P26
GOTO L6
P26:
NEW com/monmmo/client/af/m/a
DUP
ALOAD 30
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 7
FADD
ILOAD 45
I2F
FLOAD 39
FMUL
FADD
FLOAD 44
FLOAD 33
FLOAD 41
FSUB
LDC 0.5f
FMUL
FADD
FLOAD 39
FLOAD 5
LDC 0.5f
FMUL
FSUB
FLOAD 41
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 47
ALOAD 0
ALOAD 1
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/h/ed.dgCard(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.d:Lcom/monmmo/client/af/m;
ILOAD 36
ILOAD 46
INVOKEVIRTUAL com/monmmo/client/af/m.b(II)Lcom/badlogic/gdx/graphics/Texture;
ASTORE 48
ALOAD 48
IFNULL P32
FLOAD 6
LDC 0.72f
FMUL
FSTORE 49
ALOAD 1
FLOAD 49
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSTORE 50
FCONST_1
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 10.0f
FSUB
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 50
FSUB
LDC 10.0f
FSUB
INVOKESTATIC java/lang/Math.min(FF)F
INVOKESTATIC java/lang/Math.max(FF)F
FSTORE 51
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 51
FSUB
FCONST_2
FDIV
FADD
FSTORE 52
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 50
FADD
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 50
FSUB
FLOAD 51
FSUB
FCONST_2
FDIV
FADD
FSTORE 53
GETSTATIC java/lang/Boolean.TRUE:Ljava/lang/Boolean;
ALOAD 37
ILOAD 46
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
INVOKEVIRTUAL java/lang/Boolean.equals(Ljava/lang/Object;)Z
IFEQ P27
FLOAD 52
FLOAD 51
LDC 0.5f
FMUL
FADD
FSTORE 54
FLOAD 53
FLOAD 51
LDC 0.5f
FMUL
FADD
FSTORE 55
FLOAD 51
LDC 1.16f
LDC 0.12f
FLOAD 31
FMUL
FADD
FMUL
FSTORE 56
ALOAD 1
NEW com/badlogic/gdx/graphics/Color
DUP
LDC 0.58f
LDC 0.47f
FCONST_1
LDC 0.13f
LDC 0.18f
FLOAD 31
FMUL
FADD
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
FLOAD 54
FLOAD 56
LDC 0.5f
FMUL
FSUB
FLOAD 55
FLOAD 56
LDC 0.5f
FMUL
FSUB
FLOAD 56
FLOAD 56
FLOAD 56
LDC 0.5f
FMUL
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;FFFFF)V
FLOAD 51
FCONST_1
LDC 0.035f
FLOAD 31
FMUL
FADD
FMUL
FSTORE 57
ALOAD 1
ALOAD 48
FLOAD 54
FLOAD 57
LDC 0.5f
FMUL
FSUB
FLOAD 55
FLOAD 57
LDC 0.5f
FMUL
FSUB
FLOAD 57
FLOAD 57
INVOKEVIRTUAL com/monmmo/client/af/l.b(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GOTO P28
P27:
ALOAD 0
ALOAD 1
ALOAD 48
FLOAD 52
FLOAD 53
FLOAD 51
INVOKEVIRTUAL com/monmmo/client/af/h/ed.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Texture;FFF)V
P28:
ILOAD 36
ICONST_4
IF_ICMPNE P29
ILOAD 46
BIPUSH 8
IF_ICMPLT P29
ILOAD 46
BIPUSH 8
ISUB
ALOAD 42
ICONST_0
AALOAD
ARRAYLENGTH
IF_ICMPGE P29
ALOAD 42
ICONST_0
AALOAD
ILOAD 46
BIPUSH 8
ISUB
AALOAD
ASTORE 54
GOTO P31
P29:
ILOAD 36
IFLT P30
ILOAD 36
ALOAD 42
ARRAYLENGTH
IF_ICMPGE P30
ILOAD 46
ALOAD 42
ILOAD 36
AALOAD
ARRAYLENGTH
IF_ICMPGE P30
ALOAD 42
ILOAD 36
AALOAD
ILOAD 46
AALOAD
ASTORE 54
GOTO P31
P30:
ILOAD 46
ICONST_1
IADD
INVOKESTATIC java/lang/String.valueOf(I)Ljava/lang/String;
ASTORE 54
P31:
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ed.e:Lcom/monmmo/client/af/bt;
INVOKEVIRTUAL com/monmmo/client/af/bt.h()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 54
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 4.0f
FSUB
FLOAD 49
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2
FDIV
FADD
ALOAD 47
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 50
FADD
LDC 3.0f
FADD
FLOAD 49
INVOKEVIRTUAL com/monmmo/client/af/l.c(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
P32:
IINC 45 1
GOTO P25
L6:
IINC 43 1
GOTO P24
L7:
FLOAD 34
ILOAD 40
I2F
FLOAD 33
FMUL
FSUB
FSTORE 34
IINC 35 1
GOTO P19
L8:
RETURN
