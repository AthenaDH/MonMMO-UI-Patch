ALOAD 0
GETFIELD com/monmmo/client/af/dl.i:Lcom/badlogic/gdx/graphics/OrthographicCamera;
DUP 
IFNONNULL L0
POP 
ACONST_NULL 
ARETURN 
L0:
ASTORE 3
ILOAD 1
I2F 
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
ALOAD 3
GETFIELD com/badlogic/gdx/graphics/OrthographicCamera.viewportHeight:F
ILOAD 2
I2F 
FSUB 
INVOKESTATIC java/lang/Float.valueOf(F)Ljava/lang/Float;
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
ARETURN 
