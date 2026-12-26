ALOAD 0
ICONST_0 
PUTFIELD com/monmmo/client/af/h/aj.aK:I
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/cj.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;)V
GETSTATIC com/monmmo/client/af/h/bo.a:Lcom/monmmo/client/af/h/bo;
ALOAD 2
LDC 8.0f
FLOAD 4
FMUL 
INVOKEVIRTUAL com/monmmo/client/af/h/bo.b(Lcom/monmmo/client/af/m/a;F)Lcom/monmmo/client/af/m/a;
ASTORE 5
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_0 
FCMPG 
IFLE L0
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FCONST_0 
FCMPG 
IFGT L1
L0:
RETURN 
L1:
ALOAD 0
INVOKEVIRTUAL com/monmmo/client/af/h/aj.ak()Lcom/monmmo/client/ah/lm;
ASTORE 6
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.H()F
FSTORE 7
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FCONST_2 
FDIV 
FADD 
FSTORE 8
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FSTORE 9
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.i:Lcom/monmmo/client/af/h/dx;
DUP 
IFNULL L3
INVOKEVIRTUAL com/monmmo/client/af/h/dx.a()Z
ICONST_1 
IF_ICMPNE L2
ICONST_1 
GOTO L4
L2:
ICONST_0 
GOTO L4
L3:
POP 
ICONST_0 
L4:
IFEQ L5
ALOAD 6
IFNULL L5
ICONST_1 
GOTO L6
L5:
ICONST_0 
L6:
ISTORE 10
ILOAD 10
IFEQ L9
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 10.0f
FLOAD 4
FMUL 
FADD 
FSTORE 11
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 11
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 12
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 12
ALOAD 0
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/aj.b(Lcom/monmmo/client/ah/lm;)Z
IFEQ L7
LDC "Close summary"
GOTO L8
L7:
LDC "Summary"
L8:
FLOAD 7
ALOAD 0
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/aj.b(Lcom/monmmo/client/ah/lm;)Z
ICONST_0 
ALOAD 0
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/aj;)Lkotlin/jvm/functions/Function0;[()Ljava/lang/Object;, com/monmmo/client/af/h/aj.w(Lcom/monmmo/client/af/h/aj;)Lkotlin/Unit; (6), ()Lkotlin/Unit;]
BIPUSH 64
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;FZZLkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
LDC 6.0f
FLOAD 4
FMUL 
FADD 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
ALOAD 12
INVOKEVIRTUAL com/monmmo/client/af/m/a.e()F
FSUB 
LDC 6.0f
FLOAD 4
FMUL 
FSUB 
FCONST_0 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 5
L9:
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/af/h/ds.G()F
FSTORE 11
ALOAD 1
FLOAD 11
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FCONST_2 
FLOAD 4
FMUL 
FADD 
FSTORE 12
NOP 
ALOAD 6
IFNONNULL L10
LDC "--"
GOTO L12
L10:
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L11
LDC "Egg"
GOTO L12
L11:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.a(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
L12:
ASTORE 13
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 1
ALOAD 13
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 11
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 8
FLOAD 9
FLOAD 12
ALOAD 1
FLOAD 11
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FSUB 
FCONST_2 
FDIV 
FSUB 
FLOAD 11
ACONST_NULL 
BIPUSH 32
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/h/cj;Lcom/monmmo/client/af/l;Ljava/lang/String;FFFLcom/badlogic/gdx/graphics/Color;ILjava/lang/Object;)V
FLOAD 9
FLOAD 12
LDC 4.0f
FLOAD 4
FMUL 
FADD 
FSUB 
FSTORE 9
GETSTATIC com/monmmo/client/af/h/gb.a:Lcom/monmmo/client/af/h/gb;
FLOAD 9
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FSUB 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 0.8f
FMUL 
LDC 190.0f
FLOAD 4
FMUL 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 0.38f
FMUL 
INVOKESTATIC java/lang/Math.min(FF)F
INVOKESTATIC java/lang/Math.min(FF)F
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/gb.b(FFFF)Lcom/monmmo/client/af/h/gb$a;
ASTORE 14
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/h/gb$a.a()F
FCONST_1 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(FF)F
FSTORE 15
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 9
FLOAD 15
FSUB 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 15
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 16
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;)V
ALOAD 6
IFNULL L21
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L13
ACONST_NULL 
GOTO L14
L13:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.k:Lkotlin/jvm/functions/Function1;
ALOAD 6
INVOKEINTERFACE kotlin/jvm/functions/Function1.invoke(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/Texture
L14:
ASTORE 17
ALOAD 17
DUP 
IFNONNULL L15
POP 
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.o()Z
INVOKEVIRTUAL com/monmmo/client/af/m.a(IZ)Lcom/badlogic/gdx/graphics/Texture;
L15:
ASTORE 18
ALOAD 18
IFNULL L21
ALOAD 17
IFNULL L16
GETSTATIC com/monmmo/client/af/h/fn.a:Lcom/monmmo/client/af/h/fn;
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 10.0f
FSUB 
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 10.0f
FSUB 
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
ICONST_0 
BIPUSH 16
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/fn.a(Lcom/monmmo/client/af/h/fn;FFIIZILjava/lang/Object;)F
GOTO L17
L16:
GETSTATIC com/monmmo/client/af/h/fn.a:Lcom/monmmo/client/af/h/fn;
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 10.0f
FSUB 
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
LDC 10.0f
FSUB 
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
INVOKEVIRTUAL com/monmmo/client/af/h/fn.a(FFII)F
L17:
FSTORE 19
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
I2F 
FLOAD 19
FMUL 
FSTORE 20
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
I2F 
FLOAD 19
FMUL 
FSTORE 21
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 20
FSUB 
FCONST_2 
FDIV 
FADD 
FSTORE 22
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.d()F
FLOAD 21
FSUB 
FCONST_2 
FDIV 
FADD 
FSTORE 23
ALOAD 17
IFNULL L18
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.l:Lkotlin/jvm/functions/Function2;
ALOAD 6
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.n:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.longValue()J
LDC 3600000l
LREM 
L2F 
LDC 1000.0f
FDIV 
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
INVOKEINTERFACE kotlin/jvm/functions/Function2.invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/g2d/TextureRegion
GOTO L19
L18:
ACONST_NULL 
L19:
ASTORE 24
ALOAD 24
IFNULL L20
ALOAD 24
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionWidth()I
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
IF_ICMPNE L20
ALOAD 24
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionHeight()I
ALOAD 18
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
IF_ICMPNE L20
ALOAD 1
ALOAD 24
FLOAD 22
FLOAD 23
FLOAD 20
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;FFFF)V
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/ah/lm;)Z
IFEQ L21
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 1
ALOAD 24
FLOAD 22
FLOAD 23
FLOAD 20
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/g2d/TextureRegion;FFFF)V
GOTO L21
L20:
ALOAD 1
ALOAD 18
FLOAD 22
FLOAD 23
FLOAD 20
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/ah/lm;)Z
IFEQ L21
GETSTATIC com/monmmo/client/af/h/gl.a:Lcom/monmmo/client/af/h/gl;
ALOAD 1
ALOAD 18
FLOAD 22
FLOAD 23
FLOAD 20
FLOAD 21
INVOKEVIRTUAL com/monmmo/client/af/h/gl.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Texture;FFFF)V
L21:
FLOAD 9
FLOAD 15
LDC 6.0f
FLOAD 4
FMUL 
FADD 
FSUB 
FSTORE 9
ALOAD 6
IFNONNULL L22
ALOAD 1
LDC "Hover a Pokemon to see it here"
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ASTORE 17
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
ALOAD 17
FLOAD 8
ALOAD 1
ALOAD 17
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FCONST_2 
FDIV 
FSUB 
FLOAD 9
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FSUB 
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
RETURN 
L22:
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
LDC 4.0f
FLOAD 4
FMUL 
FADD 
FSTORE 17
NEW java/util/ArrayList
DUP 
INVOKESPECIAL java/util/ArrayList.<init>()V
ASTORE 18
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L30
ALOAD 18
CHECKCAST java/util/Collection
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.g()I
INVOKEDYNAMIC makeConcatWithConstants(I)Ljava/lang/String;[Lv. ]
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.e()Ljava/lang/String;
CHECKCAST java/lang/CharSequence
INVOKEINTERFACE java/lang/CharSequence.length()I
IFLE L23
ICONST_1 
GOTO L24
L23:
ICONST_0 
L24:
IFEQ L25
ALOAD 18
CHECKCAST java/util/Collection
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
INVOKEVIRTUAL com/monmmo/client/af/m.b(I)Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[  ]
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L25:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.c(Lcom/monmmo/client/ah/lm;)I
TABLESWITCH 0..1 L28 L26 L27
L26:
ALOAD 18
CHECKCAST java/util/Collection
LDC "  M"
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.n()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L28
L27:
ALOAD 18
CHECKCAST java/util/Collection
LDC "  F"
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.o()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L28:
GETSTATIC com/monmmo/client/af/h/fm.a:Lcom/monmmo/client/af/h/fm;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/fm.a(Lcom/monmmo/client/ah/lm;)Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 19
L29:
ALOAD 19
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L31
ALOAD 19
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/h/fm$a
ASTORE 20
ALOAD 18
CHECKCAST java/util/Collection
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/fm$a.b()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(Ljava/lang/String;)Ljava/lang/String;[  ]
GETSTATIC com/monmmo/client/af/h/fm.a:Lcom/monmmo/client/af/h/fm;
ALOAD 20
INVOKEVIRTUAL com/monmmo/client/af/h/fm.a(Lcom/monmmo/client/af/h/fm$a;)Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
GOTO L29
L30:
ALOAD 18
CHECKCAST java/util/Collection
LDC "It has not hatched yet"
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKEINTERFACE java/util/Collection.add(Ljava/lang/Object;)Z
POP 
L31:
FLOAD 8
ALOAD 18
CHECKCAST java/lang/Iterable
ASTORE 20
FSTORE 38
DCONST_0 
DSTORE 21
ALOAD 20
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 23
L32:
ALOAD 23
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L33
ALOAD 23
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
ASTORE 24
DLOAD 21
ALOAD 24
CHECKCAST kotlin/Pair
ASTORE 25
DSTORE 39
ICONST_0 
ISTORE 26
ALOAD 1
ALOAD 25
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST java/lang/String
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
F2D 
DSTORE 41
DLOAD 39
DLOAD 41
DADD 
DSTORE 21
GOTO L32
L33:
DLOAD 21
DSTORE 39
FLOAD 38
DLOAD 39
D2F 
FCONST_2 
FDIV 
FSUB 
FSTORE 19
FLOAD 9
FLOAD 17
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FSUB 
FCONST_2 
FDIV 
FSUB 
FSTORE 20
ALOAD 18
INVOKEVIRTUAL java/util/ArrayList.iterator()Ljava/util/Iterator;
DUP 
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
ASTORE 21
L34:
ALOAD 21
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L35
ALOAD 21
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
DUP 
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
CHECKCAST kotlin/Pair
ASTORE 22
ALOAD 22
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 23
ALOAD 22
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/Color
ASTORE 24
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 24
ALOAD 23
FLOAD 19
FLOAD 20
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 19
ALOAD 1
ALOAD 23
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
FADD 
FSTORE 19
GOTO L34
L35:
FLOAD 9
FLOAD 17
FCONST_2 
FLOAD 4
FMUL 
FADD 
FSUB 
FSTORE 9
ALOAD 0
ALOAD 1
ALOAD 6
ALOAD 5
ALOAD 16
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
FADD 
LDC 10.0f
FLOAD 4
FMUL 
FADD 
FLOAD 7
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/aj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/ah/lm;Lcom/monmmo/client/af/m/a;FFF)V
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFEQ L36
RETURN 
L36:
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/m.b(Lcom/monmmo/client/ah/lm;)Lcom/monmmo/client/ah/ju;
ASTORE 21
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.q:Lcom/monmmo/client/af/h/go;
DUP 
IFNULL L39
ALOAD 6
ALOAD 21
IFNULL L37
ICONST_1 
GOTO L38
L37:
ICONST_0 
L38:
INVOKEVIRTUAL com/monmmo/client/af/h/go.a(Lcom/monmmo/client/ah/lm;Z)V
GETSTATIC kotlin/Unit.INSTANCE:Lkotlin/Unit;
GOTO L40
L39:
POP 
ACONST_NULL 
L40:
POP 
ALOAD 21
DUP 
IFNULL L44
INVOKEVIRTUAL com/monmmo/client/ah/ju.d()Ljava/lang/String;
DUP 
IFNULL L44
ASTORE 24
ALOAD 24
ASTORE 25
ICONST_0 
ISTORE 26
ALOAD 25
CHECKCAST java/lang/CharSequence
INVOKESTATIC kotlin/text/StringsKt.isBlank(Ljava/lang/CharSequence;)Z
IFNE L41
ICONST_1 
GOTO L42
L41:
ICONST_0 
L42:
NOP 
IFEQ L43
ALOAD 24
GOTO L45
L43:
ACONST_NULL 
GOTO L45
L44:
POP 
ACONST_NULL 
L45:
ASTORE 22
BIPUSH 6
ANEWARRAY kotlin/Pair
ASTORE 24
ALOAD 24
ICONST_0 
LDC "Stats:"
ALOAD 0
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/af/h/aj.g(Lcom/monmmo/client/ah/lm;)Ljava/lang/String;
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 24
ICONST_1 
LDC "IVs:"
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.n()[I
LDC "/"
CHECKCAST java/lang/CharSequence
ACONST_NULL 
ACONST_NULL 
ICONST_0 
ACONST_NULL 
ACONST_NULL 
BIPUSH 62
ACONST_NULL 
INVOKESTATIC kotlin/collections/ArraysKt.joinToString$default([ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 24
ICONST_2 
LDC "EVs:"
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.m()[I
LDC "/"
CHECKCAST java/lang/CharSequence
ACONST_NULL 
ACONST_NULL 
ICONST_0 
ACONST_NULL 
ACONST_NULL 
BIPUSH 62
ACONST_NULL 
INVOKESTATIC kotlin/collections/ArraysKt.joinToString$default([ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 24
ICONST_3 
LDC "Nature:"
GETSTATIC com/monmmo/client/af/m.a:Lcom/monmmo/client/af/m$a;
INVOKEVIRTUAL com/monmmo/client/af/m$a.c()Ljava/util/List;
ASTORE 25
ALOAD 21
DUP 
IFNULL L46
INVOKEVIRTUAL com/monmmo/client/ah/ju.b()I
GOTO L47
L46:
POP 
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.v()I
L47:
ISTORE 26
ICONST_0 
ILOAD 26
IF_ICMPGT L49
ILOAD 26
ALOAD 25
INVOKEINTERFACE java/util/List.size()I
IF_ICMPGE L48
ICONST_1 
GOTO L50
L48:
ICONST_0 
GOTO L50
L49:
ICONST_0 
L50:
IFEQ L51
ALOAD 25
ILOAD 26
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
GOTO L52
L51:
ILOAD 26
ISTORE 27
ASTORE 40
ISTORE 39
ASTORE 38
ICONST_0 
ISTORE 28
LDC "?"
ASTORE 41
ALOAD 38
ILOAD 39
ALOAD 40
ALOAD 41
NOP 
L52:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 24
ICONST_4 
LDC "Ability:"
ALOAD 22
DUP 
IFNONNULL L53
POP 
LDC "--"
L53:
ALOAD 21
DUP 
IFNULL L55
INVOKEVIRTUAL com/monmmo/client/ah/ju.e()Z
ICONST_1 
IF_ICMPNE L54
ICONST_1 
GOTO L56
L54:
ICONST_0 
GOTO L56
L55:
POP 
ICONST_0 
L56:
IFEQ L57
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.m()Lcom/badlogic/gdx/graphics/Color;
GOTO L58
L57:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
L58:
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 24
ICONST_5 
LDC "Item Held:"
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
IFEQ L59
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
INVOKEVIRTUAL com/monmmo/client/af/m.g(I)Ljava/lang/String;
GOTO L60
L59:
LDC "None"
L60:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 24
INVOKESTATIC kotlin/collections/CollectionsKt.listOf([Ljava/lang/Object;)Ljava/util/List;
ASTORE 23
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(F)F
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/h/gb$a.b()F
FADD 
FSTORE 24
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/h/gb$a.c()F
FSTORE 25
ALOAD 1
LDC "Item Held:"
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;F)F
LDC 14.0f
FLOAD 4
FMUL 
FADD 
FSTORE 26
ALOAD 23
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 27
L61:
ALOAD 27
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L68
ALOAD 27
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST kotlin/Pair
ASTORE 28
ALOAD 28
INVOKEVIRTUAL kotlin/Pair.component1()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 29
ALOAD 28
INVOKEVIRTUAL kotlin/Pair.component2()Ljava/lang/Object;
CHECKCAST kotlin/Pair
ASTORE 30
FLOAD 9
FLOAD 24
FSUB 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCMPG 
IFGE L62
RETURN 
L62:
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 9
FLOAD 24
FSUB 
FLOAD 26
FLOAD 24
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 31
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
ALOAD 31
ALOAD 29
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;Ljava/lang/String;F)V
FCONST_0 
FSTORE 32
ALOAD 31
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
LDC 6.0f
FLOAD 4
FMUL 
FADD 
FSTORE 32
ALOAD 29
LDC "Item Held:"
INVOKESTATIC kotlin/jvm/internal/Intrinsics.areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z
IFEQ L65
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
IFEQ L65
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.j()I
INVOKEVIRTUAL com/monmmo/client/af/m.m(I)Lcom/badlogic/gdx/graphics/Texture;
DUP 
IFNULL L63
ASTORE 35
ICONST_0 
ISTORE 36
FLOAD 24
LDC 4.0f
FSUB 
FSTORE 37
ALOAD 1
ALOAD 35
FLOAD 32
ALOAD 31
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCONST_2 
FADD 
FLOAD 37
FLOAD 37
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
FLOAD 32
FLOAD 37
LDC 4.0f
FLOAD 4
FMUL 
FADD 
FADD 
FSTORE 32
NOP 
GETSTATIC kotlin/Unit.INSTANCE:Lkotlin/Unit;
POP 
GETSTATIC kotlin/Unit.INSTANCE:Lkotlin/Unit;
GOTO L64
L63:
POP 
ACONST_NULL 
L64:
POP 
L65:
ALOAD 31
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 24
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
FCONST_2 
FDIV 
FADD 
FSTORE 33
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 30
INVOKEVIRTUAL kotlin/Pair.getSecond()Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/Color
ALOAD 1
ALOAD 30
INVOKEVIRTUAL kotlin/Pair.getFirst()Ljava/lang/Object;
CHECKCAST java/lang/String
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 32
FSUB 
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 32
FLOAD 33
FLOAD 7
ALOAD 29
INVOKESTATIC com/monmmo/darkglass/PcIvColors.draw(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;FFFLjava/lang/String;)V
FLOAD 9
FLOAD 24
FLOAD 25
FADD 
FSUB 
FSTORE 9
GOTO L61
L68:
FLOAD 9
LDC 4.0f
FLOAD 4
FMUL 
FSUB 
FSTORE 9
ALOAD 6
INVOKEVIRTUAL com/monmmo/client/ah/lm.l()Ljava/util/List;
CHECKCAST java/lang/Iterable
ICONST_4 
INVOKESTATIC kotlin/collections/CollectionsKt.take(Ljava/lang/Iterable;I)Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 27
L69:
ALOAD 27
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L78
ALOAD 27
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/lm$b
ASTORE 28
FLOAD 9
FLOAD 24
FSUB 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FCMPG 
IFGE L70
RETURN 
L70:
NEW com/monmmo/client/af/m/a
DUP 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
FLOAD 9
FLOAD 24
FSUB 
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 24
INVOKESPECIAL com/monmmo/client/af/m/a.<init>(FFFF)V
ASTORE 29
GETSTATIC com/monmmo/client/af/h/ck.a:Lcom/monmmo/client/af/h/ck;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.u:Lcom/monmmo/client/af/h/bc;
FCONST_0 
FCONST_0 
FCONST_0 
LDC 0.22f
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(FFFF)Lcom/badlogic/gdx/graphics/Color;
ALOAD 29
LDC 3.0f
ICONST_0 
ICONST_0 
BIPUSH 48
ACONST_NULL 
INVOKESTATIC com/monmmo/client/af/h/ck.a(Lcom/monmmo/client/af/h/ck;Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Lcom/monmmo/client/af/m/a;FZZILjava/lang/Object;)V
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 4.0f
FLOAD 4
FMUL 
FADD 
FSTORE 30
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
INVOKEVIRTUAL com/monmmo/client/af/m.b()Ljava/util/Map;
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
INVOKEINTERFACE java/util/Map.get(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/monmmo/client/af/m$c
DUP 
IFNULL L71
INVOKEVIRTUAL com/monmmo/client/af/m$c.c()Ljava/lang/String;
GOTO L72
L71:
POP 
ACONST_NULL 
L72:
ASTORE 31
ALOAD 31
DUP 
IFNULL L73
ASTORE 34
ICONST_0 
ISTORE 35
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.d:Lcom/monmmo/client/af/m;
ALOAD 34
GETSTATIC java/util/Locale.ROOT:Ljava/util/Locale;
INVOKEVIRTUAL java/lang/String.toLowerCase(Ljava/util/Locale;)Ljava/lang/String;
DUP 
LDC ""
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
INVOKEVIRTUAL com/monmmo/client/af/m.c(Ljava/lang/String;)Lcom/badlogic/gdx/graphics/Texture;
GOTO L74
L73:
POP 
ACONST_NULL 
L74:
ASTORE 32
ALOAD 32
IFNULL L75
FLOAD 24
LDC 6.0f
FSUB 
FSTORE 33
FLOAD 33
ALOAD 32
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
I2F 
FMUL 
ALOAD 32
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
ICONST_1 
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
I2F 
FDIV 
FSTORE 34
ALOAD 1
ALOAD 32
FLOAD 30
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
LDC 3.0f
FADD 
FLOAD 34
FLOAD 33
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Texture;FFFF)V
FLOAD 30
FLOAD 34
LDC 6.0f
FLOAD 4
FMUL 
FADD 
FADD 
FSTORE 30
L75:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
ALOAD 1
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
IFNE L76
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.k()Lcom/badlogic/gdx/graphics/Color;
GOTO L77
L76:
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.j()Lcom/badlogic/gdx/graphics/Color;
L77:
ALOAD 1
ALOAD 0
ALOAD 28
INVOKEVIRTUAL com/monmmo/client/ah/lm$b.a()I
INVOKEVIRTUAL com/monmmo/client/af/h/aj.l(I)Ljava/lang/String;
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.f()F
FLOAD 30
FSUB 
LDC 4.0f
FLOAD 4
FMUL 
FSUB 
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
FLOAD 30
ALOAD 29
INVOKEVIRTUAL com/monmmo/client/af/m/a.b()F
FLOAD 24
ALOAD 1
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/l.b(F)F
FADD 
FCONST_2 
FDIV 
FADD 
FLOAD 7
INVOKEVIRTUAL com/monmmo/client/af/h/cj.a(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 9
FLOAD 24
FLOAD 25
FADD 
FSUB 
FSTORE 9
ALOAD 0
GETFIELD com/monmmo/client/af/h/aj.aK:I
ISTORE 33
ALOAD 0
ILOAD 33
ICONST_1 
IADD 
PUTFIELD com/monmmo/client/af/h/aj.aK:I
GOTO L69
L78:
RETURN 
