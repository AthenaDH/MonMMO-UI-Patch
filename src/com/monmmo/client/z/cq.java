/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.am;
import com.monmmo.client.z.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class cq {
    private static final a a = new a(null);
    private final String b;
    private final int c;
    private final StringBuilder d;

    public cq(String string, int n2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.b = string;
        this.c = n2;
        this.d = new StringBuilder();
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        String string = this.d.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"");
        return string;
    }

    public final void a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.d.setLength(0);
        this.d.append(StringsKt.take((String)string, (int)this.c));
    }

    public final boolean c() {
        return ((CharSequence)this.d).length() == 0;
    }

    public final boolean a(char c2) {
        if (Intrinsics.compare((int)c2, (int)32) < 0 || c2 == '\u007f') {
            return false;
        }
        if (this.d.length() >= this.c) {
            return false;
        }
        this.d.append(c2);
        return true;
    }

    public final boolean d() {
        if (((CharSequence)this.d).length() == 0) {
            return false;
        }
        this.d.setLength(this.d.length() - 1);
        return true;
    }

    public final void e() {
        this.d.setLength(0);
    }

    public final void a(l l2, w w2, float f2, float f3, float f4, float f5, boolean bl2, float f6, String string) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)w2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        l2.a(bl2 ? new Color(0.741f, 0.604f, 1.0f, 1.0f) : new Color(0.78f, 0.82f, 0.92f, 0.92f), this.b, f2, f3 + f5 - 4.0f, 1.0f);
        float f7 = f2 + f6;
        float f8 = RangesKt.coerceAtLeast((float)(f4 - f6), (float)20.0f);
        l2.a(
            new Color(0.055f, 0.071f, 0.137f, 0.94f),
            bl2 ? new Color(0.741f, 0.604f, 1.0f, 0.92f) : new Color(0.475f, 0.498f, 0.627f, 0.65f),
            f7, f3, f8, f5, 7.0f, bl2 ? 1.4f : 1.0f
        );
        String string2 = this.b();
        String string3 = bl2 ? "_" : "";
        Color color = ((CharSequence)string2).length() == 0 && !bl2 ? new Color(0.58f, 0.63f, 0.75f, 0.82f) : new Color(0.95f, 0.96f, 0.99f, 1.0f);
        String string4 = ((CharSequence)string2).length() == 0 && !bl2 ? string : string2;
        float f9 = f8 - 12.0f;
        Object object = string4;
        if (l2.a((String)object + string3, 1.0f) > f9) {
            int n2;
            for (n2 = 0; n2 < ((String)object).length() - 1 && l2.a("..." + StringsKt.drop((String)object, (int)n2) + string3, 1.0f) > f9; ++n2) {
            }
            object = "..." + StringsKt.drop((String)object, (int)n2);
        }
        l2.a(color, (String)object + string3, f7 + 6.0f, f3 + f5 - 4.0f, 1.0f);
    }

    public static /* synthetic */ void a(cq cq2, l l2, w w2, float f2, float f3, float f4, float f5, boolean bl2, float f6, String string, int n2, Object object) {
        if ((n2 & 0x80) != 0) {
            f6 = 58.0f;
        }
        if ((n2 & 0x100) != 0) {
            string = "";
        }
        cq2.a(l2, w2, f2, f3, f4, f5, bl2, f6, string);
    }

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

