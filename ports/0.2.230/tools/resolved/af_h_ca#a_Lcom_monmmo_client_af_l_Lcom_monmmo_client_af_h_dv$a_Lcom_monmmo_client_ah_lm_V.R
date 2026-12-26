ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.j:Lkotlin/jvm/functions/Function1;
ALOAD 3
INVOKEINTERFACE kotlin/jvm/functions/Function1.invoke(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/Texture
ASTORE 4
ALOAD 4
DUP
IFNONNULL L0
POP
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.c:Lcom/monmmo/client/af/m;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.o()Z
INVOKEVIRTUAL com/monmmo/client/af/m.a(IZ)Lcom/badlogic/gdx/graphics/Texture;
DUP
IFNONNULL L0
POP
RETURN
L0:
ASTORE 5
LDC 220.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSTORE 6
LDC 164.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSTORE 7
ALOAD 4
IFNULL L1
GETSTATIC com/monmmo/client/af/h/fn.a:Lcom/monmmo/client/af/h/fn;
FLOAD 6
FLOAD 7
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/fn.a(FFIIZ)F
GOTO L2
L1:
GETSTATIC com/monmmo/client/af/h/fn.a:Lcom/monmmo/client/af/h/fn;
FLOAD 6
FLOAD 7
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
INVOKEVIRTUAL com/monmmo/client/af/h/fn.a(FFII)F
L2:
FSTORE 8
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
I2F
FLOAD 8
FMUL
FSTORE 9
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
I2F
FLOAD 8
FMUL
FSTORE 10
ALOAD 2
LDC 389.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
FLOAD 9
FCONST_2
FDIV
FSUB
FSTORE 11
ALOAD 2
LDC 224.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b(F)F
FSTORE 12
ALOAD 4
IFNULL L3
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.q()Z
IFNE L3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.k:Lkotlin/jvm/functions/Function2;
ALOAD 3
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.i:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.longValue()J
LDC 3600000l
LREM
L2F
LDC 1000.0f
FDIV
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
INVOKESTATIC com/monmmo/client/af/h/SummarySprite.frame(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST com/badlogic/gdx/graphics/g2d/TextureRegion
GOTO L4
L3:
ACONST_NULL
L4:
ASTORE 13
ALOAD 13
IFNULL L5
ALOAD 13
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionWidth()I
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getWidth()I
IF_ICMPNE L5
ALOAD 13
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionHeight()I
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
IF_ICMPNE L5
ICONST_1
GOTO L6
L5:
ICONST_0
L6:
ISTORE 14
ILOAD 14
IFEQ L7
ALOAD 1
ALOAD 13
DUP
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNull(Ljava/lang/Object;)V
FLOAD 11
FLOAD 12
FLOAD 9
FLOAD 10
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;FFFF)V
GOTO L8
L7:
ALOAD 1
ALOAD 5
FLOAD 11
FLOAD 12
FLOAD 9
FLOAD 10
INVOKESTATIC com/monmmo/client/af/h/SummarySprite.draw(Lcom/monmmo/client/af/l;Lcom/badlogic/gdx/graphics/Texture;FFFF)V
L8:
GETSTATIC com/monmmo/client/af/b/cy.a:Lcom/monmmo/client/af/b/cy;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.s()Z
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.d()I
INVOKEVIRTUAL com/monmmo/client/af/b/cy.a(ZI)Z
IFEQ L11
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.i:Lkotlin/jvm/functions/Function0;
INVOKEINTERFACE kotlin/jvm/functions/Function0.invoke()Ljava/lang/Object;
CHECKCAST java/lang/Number
INVOKEVIRTUAL java/lang/Number.longValue()J
LDC 600000l
LREM
L2F
LDC 1000.0f
FDIV
FSTORE 15
FLOAD 10
ILOAD 14
IFEQ L9
ALOAD 13
DUP
INVOKESTATIC kotlin/jvm/internal/Intrinsics.checkNotNull(Ljava/lang/Object;)V
INVOKEVIRTUAL com/badlogic/gdx/graphics/g2d/TextureRegion.getRegionHeight()I
GOTO L10
L9:
ALOAD 5
INVOKEVIRTUAL com/badlogic/gdx/graphics/Texture.getHeight()I
L10:
ICONST_1
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
I2F
FDIV
FSTORE 16
ALOAD 1
ALOAD 0
FLOAD 11
FLOAD 12
FLOAD 10
FLOAD 16
FLOAD 15
ILOAD 14
ALOAD 13
FLOAD 9
ALOAD 5
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;FFFFFZLcom/badlogic/gdx/graphics/g2d/TextureRegion;FLcom/badlogic/gdx/graphics/Texture;)Lkotlin/jvm/functions/Function1;[(Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;FFFFFZLcom/badlogic/gdx/graphics/g2d/TextureRegion;FLcom/badlogic/gdx/graphics/Texture;Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;)Lkotlin/Unit; (6), (Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;)Lkotlin/Unit;]
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lkotlin/jvm/functions/Function1;)V
L11:
RETURN
