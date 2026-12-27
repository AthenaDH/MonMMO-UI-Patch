NEW com/monmmo/client/af/t$b
DUP 
ACONST_NULL 
INVOKESPECIAL com/monmmo/client/af/t$b.<init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
PUTSTATIC com/monmmo/client/af/t.a:Lcom/monmmo/client/af/t$b;
ICONST_4 
ANEWARRAY java/lang/Integer
ASTORE 0
ALOAD 0
ICONST_0 
BIPUSH 48
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
AASTORE 
ALOAD 0
ICONST_1 
BIPUSH 76
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
AASTORE 
ALOAD 0
ICONST_2 
BIPUSH 66
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
AASTORE 
ALOAD 0
ICONST_3 
SIPUSH 160
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
AASTORE 
ALOAD 0
INVOKESTATIC kotlin/collections/SetsKt.setOf([Ljava/lang/Object;)Ljava/util/Set;
PUTSTATIC com/monmmo/client/af/t.U:Ljava/util/Set;
ICONST_2 
ANEWARRAY java/lang/Integer
ASTORE 0
ALOAD 0
ICONST_0 
BIPUSH 66
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
AASTORE 
ALOAD 0
ICONST_1 
SIPUSH 160
INVOKESTATIC java/lang/Integer.valueOf(I)Ljava/lang/Integer;
AASTORE 
ALOAD 0
INVOKESTATIC kotlin/collections/SetsKt.setOf([Ljava/lang/Object;)Ljava/util/Set;
PUTSTATIC com/monmmo/client/af/t.V:Ljava/util/Set;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.58f
LDC 0.42f
LDC 0.03f
FCONST_1 
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.W:Lcom/badlogic/gdx/graphics/Color;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.98f
LDC 0.84f
LDC 0.42f
FCONST_1 
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.X:Lcom/badlogic/gdx/graphics/Color;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.42f
LDC 0.45f
LDC 0.5f
FCONST_1 
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.Y:Lcom/badlogic/gdx/graphics/Color;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.62f
LDC 0.66f
LDC 0.72f
FCONST_1 
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.Z:Lcom/badlogic/gdx/graphics/Color;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.16f
LDC 0.2f
LDC 0.28f
LDC 0.22f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.aa:Lcom/badlogic/gdx/graphics/Color;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.88f
LDC 0.9f
LDC 0.94f
LDC 0.2f
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.ab:Lcom/badlogic/gdx/graphics/Color;
ICONST_4 
ANEWARRAY java/lang/String
ASTORE 0
ALOAD 0
ICONST_0 
LDC "/w"
AASTORE 
ALOAD 0
ICONST_1 
LDC "/whisper"
AASTORE 
ALOAD 0
ICONST_2 
LDC "/msg"
AASTORE 
ALOAD 0
ICONST_3 
LDC "/tell"
AASTORE 
ALOAD 0
INVOKESTATIC kotlin/collections/SetsKt.setOf([Ljava/lang/Object;)Ljava/util/Set;
PUTSTATIC com/monmmo/client/af/t.ac:Ljava/util/Set;
ICONST_2 
ANEWARRAY java/lang/String
ASTORE 0
ALOAD 0
ICONST_0 
LDC "/r"
AASTORE 
ALOAD 0
ICONST_1 
LDC "/reply"
AASTORE 
ALOAD 0
INVOKESTATIC kotlin/collections/SetsKt.setOf([Ljava/lang/Object;)Ljava/util/Set;
PUTSTATIC com/monmmo/client/af/t.ad:Ljava/util/Set;
ICONST_4 
ANEWARRAY java/lang/String
ASTORE 0
ALOAD 0
ICONST_0 
LDC "/admin gui"
AASTORE 
ALOAD 0
ICONST_1 
LDC "/admin panel"
AASTORE 
ALOAD 0
ICONST_2 
LDC "/admin menu"
AASTORE 
ALOAD 0
ICONST_3 
LDC "/admin console"
AASTORE 
ALOAD 0
INVOKESTATIC kotlin/collections/SetsKt.setOf([Ljava/lang/Object;)Ljava/util/Set;
PUTSTATIC com/monmmo/client/af/t.ae:Ljava/util/Set;
BIPUSH 7
ANEWARRAY kotlin/Pair
ASTORE 0
ALOAD 0
ICONST_0 
LDC "/player"
LDC "player"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
ICONST_1 
LDC "/beta"
LDC "beta"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
ICONST_2 
LDC "/artist"
LDC "artist"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
ICONST_3 
LDC "/cm"
LDC "cm"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
ICONST_4 
LDC "/global"
LDC "global"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
ICONST_5 
LDC "/gm"
LDC "gm"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
BIPUSH 6
LDC "/admin"
LDC "admin"
INVOKESTATIC kotlin/TuplesKt.to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
AASTORE 
ALOAD 0
INVOKESTATIC kotlin/collections/MapsKt.linkedMapOf([Lkotlin/Pair;)Ljava/util/LinkedHashMap;
CHECKCAST java/util/Map
PUTSTATIC com/monmmo/client/af/t.af:Ljava/util/Map;
NEW kotlin/text/Regex
DUP 
LDC "\\s+"
INVOKESPECIAL kotlin/text/Regex.<init>(Ljava/lang/String;)V
PUTSTATIC com/monmmo/client/af/t.ag:Lkotlin/text/Regex;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.52f
LDC 0.16f
LDC 0.16f
FCONST_1 
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.ah:Lcom/badlogic/gdx/graphics/Color;
NEW com/badlogic/gdx/graphics/Color
DUP 
LDC 0.98f
LDC 0.62f
LDC 0.56f
FCONST_1 
INVOKESPECIAL com/badlogic/gdx/graphics/Color.<init>(FFFF)V
PUTSTATIC com/monmmo/client/af/t.ai:Lcom/badlogic/gdx/graphics/Color;
RETURN 
