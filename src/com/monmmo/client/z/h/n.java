/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.ArraysKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.h;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.h.g;
import com.monmmo.client.z.h.o;
import com.monmmo.client.z.w;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public enum n {
    b("glass", "Liquid Glass"),
    c("dark", "Dark"),
    d("classic", "Classic Light"),
    e("dppt", "DPPt chrome");

    public static final a a = new a(null);
    private final String f;
    private final String g;
    private static final n h = c;
    private static final g i = new g(0.86f, 6.5f, 1.42f, 0.28f, 0.12f, new Color(0.082f, 0.098f, 0.180f, 0.78f), 0.16f, 0.08f);
    private static final /* synthetic */ EnumEntries k = EnumEntriesKt.enumEntries((Enum[])n.values());

    private n(String f, String g) {
        this.f = f;
        this.g = g;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.g;
    }

    public final o a(w w2) {
        Intrinsics.checkNotNullParameter((Object)w2, (String)"");
        boolean bl = w2.b();
        if (this == c || this == b) {
            bs bs0 = new bs();
            String[] keys = new String[]{"accent", "error", "hp-green-light", "hp-yellow-light", "hp-red-light", "hp-green-dark", "hp-yellow-dark", "hp-red-dark", "badge-off"};
            bs0.a(n.a(bl, w2, keys));
            bs0.a().set(0.082f, 0.098f, 0.180f, 0.90f);
            bs0.b().set(0.475f, 0.498f, 0.627f, 0.88f);
            bs0.c().set(0.110f, 0.129f, 0.235f, 0.92f);
            bs0.d().set(0.243f, 0.192f, 0.408f, 0.96f);
            bs0.e().set(0.094f, 0.114f, 0.212f, 0.88f);
            bs0.f().set(0.243f, 0.192f, 0.408f, 0.96f);
            bs0.g().set(0.961f, 0.949f, 1.000f, 1.0f);
            bs0.h().set(0.788f, 0.796f, 0.918f, 1.0f);
            bs0.i().set(0.741f, 0.604f, 1.000f, 1.0f);
            bs0.j().set(0.976f, 0.502f, 0.576f, 1.0f);
            bs0.m().set(0.424f, 0.933f, 0.655f, 1.0f);
            bs0.n().set(0.953f, 0.773f, 0.388f, 1.0f);
            bs0.o().set(0.976f, 0.502f, 0.576f, 1.0f);
            bs0.w().set(0.133f, 0.153f, 0.267f, 0.95f);
            bs0.x().set(0.475f, 0.498f, 0.627f, 1.0f);
            bs0.u().set(bs0.i());
            bs0.l().set(0.165f, 0.188f, 0.290f, 0.92f);
            if (this == c) {
                return new o(this, bs0, new Color(0.055f, 0.067f, 0.125f, 0.72f), true, bl, new Color(0.475f, 0.498f, 0.627f, 0.88f), null, true);
            }
            bs0.e().set(0.094f, 0.114f, 0.212f, 0.58f);
            bs0.f().set(0.243f, 0.192f, 0.408f, 0.88f);
            bs0.l().set(0.165f, 0.188f, 0.290f, 0.62f);
            bs0.a().set(0.082f, 0.098f, 0.180f, bl ? 0.24f : 0.68f);
            return new o(this, bs0, new Color(0.055f, 0.067f, 0.125f, 0.52f), false, bl, new Color(0.475f, 0.498f, 0.627f, 0.55f), i, true);
        }
        if (this == d) {
            bs bs0 = new bs();
            if (bl) {
                bs0.a(arg_0 -> n.a(w2, (String)arg_0));
            }
            return new o(this, bs0, new Color(0.02f, 0.03f, 0.05f, 0.72f), true, bl, new Color(1.0f, 1.0f, 1.0f, 1.0f), null, false);
        }
        if (this == e) {
            bs bs0 = new bs();
            if (bl) {
                bs0.a(arg_0 -> n.b(w2, (String)arg_0));
                Color v1 = w2.d("message-interior");
                if (v1 != null) {
                    bs0.a().set(v1.r, v1.g, v1.b, 1.0f);
                }
                Color v2 = w2.d("message-ink");
                if (v2 != null) {
                    bs0.g().set(v2.r, v2.g, v2.b, 1.0f);
                    bs0.h().set(v2.r * 0.65f + 0.35f, v2.g * 0.65f + 0.35f, v2.b * 0.65f + 0.35f, 1.0f);
                }
                Color v3 = w2.d("frame-outline");
                if (v3 != null) {
                    bs0.i().set(v3.r, v3.g, v3.b, 1.0f);
                }
            }
            return new o(this, bs0, new Color(0.02f, 0.03f, 0.05f, 0.28f), true, bl, new Color(1.0f, 1.0f, 1.0f, 1.0f), null, false);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static EnumEntries c() {
        return k;
    }

    public static final n d() {
        return h;
    }

    public static final g e() {
        return i;
    }

    private static final Color a(boolean bl, Set set, w w2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return bl && set.contains(string) ? w2.d(string) : null;
    }

    private static final Color a(w w2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return w2.d(string);
    }

    private static final Color b(w w2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return w2.d(string);
    }

    private static final Function1 a(boolean bl, w w2, String ... stringArray) {
        Set set = ArraysKt.toSet((Object[])stringArray);
        return arg_0 -> n.a(bl, set, w2, (String)arg_0);
    }

    public static final class a {
        private a() {
        }

        public final n a() {
            return n.h;
        }

        public final g b() {
            return n.i;
        }

        public final n a(String string) {
            Object v1;
            block3: {
                String string2 = string;
                if (string2 == null || (string2 = ((Object)StringsKt.trim((CharSequence)string2)).toString()) == null) {
                    return null;
                }
                String string3 = string2;
                if (((CharSequence)string3).length() == 0) {
                    return null;
                }
                Iterable iterable = (Iterable)n.c();
                for (Object t : iterable) {
                    n n2 = (n)((Object)t);
                    if (!(StringsKt.equals((String)n2.a(), (String)string3, (boolean)true) || StringsKt.equals((String)n2.name(), (String)string3, (boolean)true))) continue;
                    v1 = t;
                    break block3;
                }
                v1 = null;
            }
            return (n)v1;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
