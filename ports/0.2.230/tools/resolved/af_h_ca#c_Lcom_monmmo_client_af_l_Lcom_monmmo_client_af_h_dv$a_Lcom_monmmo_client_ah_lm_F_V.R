ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.r:Lkotlin/jvm/functions/Function1;
ALOAD 3
INVOKEVIRTUAL com/monmmo/client/ah/lm.a()J
INVOKESTATIC java/lang/Long.valueOf(J)Ljava/lang/Long;
INVOKEINTERFACE kotlin/jvm/functions/Function1.invoke(Ljava/lang/Object;)Ljava/lang/Object;
CHECKCAST java/util/List
ASTORE 5
ALOAD 0
ALOAD 1
ALOAD 2
ALOAD 0
ICONST_0
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
LDC "Ribbons:"
GETSTATIC com/monmmo/client/ah/ka.a:Lcom/monmmo/client/ah/ka$c;
ALOAD 5
INVOKEVIRTUAL com/monmmo/client/ah/ka$c.c(Ljava/util/List;)Ljava/lang/String;
FLOAD 4
ACONST_NULL
ACONST_NULL
SIPUSH 192
ACONST_NULL
INVOKESTATIC com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/dv$a;FLjava/lang/String;Ljava/lang/String;FLcom/badlogic/gdx/graphics/Color;Ljava/lang/String;ILjava/lang/Object;)Lcom/monmmo/client/af/m/a;
POP
ALOAD 5
IFNONNULL L2
GETSTATIC com/monmmo/client/af/h/ca.aq:Ljava/util/List;
CHECKCAST java/lang/Iterable
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 6
ICONST_0
ISTORE 7
L0:
ALOAD 6
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L1
ILOAD 7
ISTORE 8
ILOAD 7
ICONST_1
IADD
ISTORE 7
ALOAD 6
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 9
ALOAD 2
LDC 20.0f
ALOAD 0
ICONST_1
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
ILOAD 8
I2F
LDC 21.0f
FMUL
FADD
LDC 215.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 10
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 9
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 0
ALOAD 1
ALOAD 10
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
GOTO L0
L1:
RETURN
L2:
ALOAD 5
INVOKEINTERFACE java/util/List.isEmpty()Z
IFEQ L3
RETURN
L3:
ALOAD 0
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.s:I
ICONST_0
ALOAD 5
INVOKEINTERFACE java/util/List.size()I
ICONST_1
ISUB
INVOKESTATIC kotlin/ranges/RangesKt.coerceIn(III)I
PUTFIELD com/monmmo/client/af/h/ca.s:I
ICONST_5
ISTORE 6
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.s:I
ILOAD 6
ISUB
ICONST_1
IADD
ICONST_0
INVOKESTATIC kotlin/ranges/RangesKt.coerceAtLeast(II)I
ISTORE 7
ALOAD 5
CHECKCAST java/lang/Iterable
ILOAD 7
INVOKESTATIC kotlin/collections/CollectionsKt.drop(Ljava/lang/Iterable;I)Ljava/util/List;
CHECKCAST java/lang/Iterable
ILOAD 6
INVOKESTATIC kotlin/collections/CollectionsKt.take(Ljava/lang/Iterable;I)Ljava/util/List;
CHECKCAST java/lang/Iterable
INVOKEINTERFACE java/lang/Iterable.iterator()Ljava/util/Iterator;
ASTORE 8
ICONST_0
ISTORE 9
L4:
ALOAD 8
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L9
ILOAD 9
ISTORE 10
ILOAD 9
ICONST_1
IADD
ISTORE 9
ALOAD 8
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/ka$d
ASTORE 11
ILOAD 7
ILOAD 10
IADD
ISTORE 12
ALOAD 0
ICONST_1
ILOAD 10
IADD
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
FSTORE 13
ALOAD 2
LDC 20.0f
FLOAD 13
LDC 215.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 14
ILOAD 12
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.s:I
IF_ICMPNE L5
ICONST_1
GOTO L6
L5:
ICONST_0
L6:
ISTORE 15
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 14
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;Lcom/monmmo/client/af/m/a;F)V
ALOAD 1
ILOAD 15
IFEQ L7
GETSTATIC com/monmmo/client/af/h/cj.a:Lcom/monmmo/client/af/h/cj;
INVOKEVIRTUAL com/monmmo/client/af/h/cj.h()Lcom/badlogic/gdx/graphics/Color;
GOTO L8
L7:
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
L8:
ALOAD 1
ALOAD 11
INVOKEVIRTUAL com/monmmo/client/ah/ka$d.a()Ljava/lang/String;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
LDC 12.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FSUB
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 14
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 6.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 0
ALOAD 1
ALOAD 14
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 14
ALOAD 0
ILOAD 12
INVOKEDYNAMIC invoke(Lcom/monmmo/client/af/h/ca;I)Lkotlin/jvm/functions/Function2;[(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/h/ca;IFF)Z (6), (Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Boolean;]
INVOKEVIRTUAL com/monmmo/client/af/h/bc.a(Lcom/monmmo/client/af/m/a;Lkotlin/jvm/functions/Function2;)V
GOTO L4
L9:
ALOAD 5
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.s:I
INVOKEINTERFACE java/util/List.get(I)Ljava/lang/Object;
CHECKCAST com/monmmo/client/ah/ka$d
ASTORE 8
ALOAD 0
ICONST_1
ILOAD 6
IADD
INVOKEVIRTUAL com/monmmo/client/af/h/ca.d(I)F
LDC 4.0f
FADD
FSTORE 9
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.S:Lcom/monmmo/client/af/h/bc;
ALOAD 2
LDC 24.5f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(F)F
ALOAD 2
FLOAD 9
LDC 10.5f
FADD
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b(F)F
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
INVOKEVIRTUAL com/monmmo/client/af/h/dv.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/h/bc;FFF)V
ALOAD 2
LDC 34.0f
FLOAD 9
LDC 201.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 10
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 0
GETFIELD com/monmmo/client/af/h/ca.s:I
ICONST_1
IADD
ALOAD 5
INVOKEINTERFACE java/util/List.size()I
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/ah/ka$d.c()Ljava/lang/String;
INVOKEDYNAMIC makeConcatWithConstants(IILjava/lang/String;)Ljava/lang/String;[/  ]
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 10
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
ALOAD 0
ALOAD 1
ALOAD 10
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 9
LDC 26.0f
FADD
FSTORE 9
ALOAD 8
INVOKEVIRTUAL com/monmmo/client/ah/ka$d.b()Ljava/util/List;
INVOKEINTERFACE java/util/List.iterator()Ljava/util/Iterator;
ASTORE 11
L10:
ALOAD 11
INVOKEINTERFACE java/util/Iterator.hasNext()Z
IFEQ L11
ALOAD 11
INVOKEINTERFACE java/util/Iterator.next()Ljava/lang/Object;
CHECKCAST java/lang/String
ASTORE 12
FLOAD 9
LDC 21.0f
FADD
LDC 310.0f
FCMPL
IFGT L11
ALOAD 2
LDC 20.0f
FLOAD 9
LDC 215.0f
LDC 21.0f
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.a(FFFF)Lcom/monmmo/client/af/m/a;
ASTORE 13
ALOAD 1
GETSTATIC com/monmmo/client/af/h/dv.a:Lcom/monmmo/client/af/h/dv;
INVOKEVIRTUAL com/monmmo/client/af/h/dv.b()Lcom/badlogic/gdx/graphics/Color;
ALOAD 1
ALOAD 12
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.c()F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Ljava/lang/String;FF)Ljava/lang/String;
ALOAD 13
INVOKEVIRTUAL com/monmmo/client/af/m/a.a()F
LDC 14.0f
ALOAD 2
INVOKEVIRTUAL com/monmmo/client/af/h/dv$a.b()F
FMUL
FADD
ALOAD 0
ALOAD 1
ALOAD 13
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/h/ca.a(Lcom/monmmo/client/af/l;Lcom/monmmo/client/af/m/a;F)F
FLOAD 4
INVOKEVIRTUAL com/monmmo/client/af/l.a(Lcom/badlogic/gdx/graphics/Color;Ljava/lang/String;FFF)V
FLOAD 9
LDC 21.0f
FADD
FSTORE 9
GOTO L10
L11:
RETURN
