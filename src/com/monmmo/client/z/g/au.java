/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.utils.Clipboard
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Clipboard;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.cq;
import com.monmmo.client.z.g.av;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dr;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class au {
    public static final au a = new au();
    private static final Set b;

    private au() {
    }

    public final void a(l l2, aw aw2, a a2, cq cq2, av av2, bs bs2, db db2, String string, boolean bl2, Color color, Color color2) {
        float f2;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cq2, (String)"");
        Intrinsics.checkNotNullParameter((Object)av2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        boolean bl3 = av2.a(cq2);
        if (bl3) {
            this.a(cq2, av2);
        }
        if (!bl2) {
            dr.a.a(l2, aw2, a2, db2, bl3);
            if (!bl3) {
                dr.a.a(l2, aw2, a2, db2);
            } else {
                l2.a(new Color(0.0f, 0.0f, 0.0f, 0.0f), new Color(0.741f, 0.604f, 1.0f, 0.88f), a2.a(), a2.b(), a2.c(), a2.d(), 8.0f, 1.35f);
            }
        }
        a a3 = bh.a.a(a2, 12.0f);
        float f3 = dj.a.a(l2, a3, db2.G());
        float f4 = f2 = ((CharSequence)cq2.a()).length() == 0 ? 0.0f : l2.a(cq2.a(), db2.H()) + db2.e();
        if (f2 > 0.0f) {
            l2.a(bl3 ? bs2.i() : color2, cq2.a(), a3.a(), f3, db2.H());
        }
        float f5 = a3.a() + f2;
        float f6 = RangesKt.coerceAtLeast((float)(a3.f() - f5), (float)1.0f);
        String string2 = cq2.b();
        String string3 = bl3 ? "_" : "";
        String string4 = ((CharSequence)string2).length() == 0 && !bl3 ? string : string2;
        Color color3 = ((CharSequence)string2).length() == 0 && !bl3 ? color2 : color;
        String string5 = this.a(l2, string4 + string3, f6, db2.G());
        if (bl3 && av2.b() && ((CharSequence)string2).length() > 0) {
            l2.a(aw2.a(db2, db2.o()), f5, a2.b() + 1.0f, l2.a(StringsKt.removeSuffix((String)string5, (CharSequence)string3), db2.G()), RangesKt.coerceAtLeast(a2.d() - 2.0f, 1.0f), 4.0f);
        }
        l2.a(color3, string5, f5, f3, db2.G());
        aw2.a(a2, (arg_0, arg_1) -> au.a(av2, cq2, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
    }

    public static /* synthetic */ void a(au au2, l l2, aw aw2, a a2, cq cq2, av av2, bs bs2, db db2, String string, boolean bl2, Color color, Color color2, int n2, Object object) {
        if ((n2 & 0x80) != 0) {
            string = "";
        }
        if ((n2 & 0x100) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x200) != 0) {
            color = bs2.g();
        }
        if ((n2 & 0x400) != 0) {
            color2 = bs2.h();
        }
        au2.a(l2, aw2, a2, cq2, av2, bs2, db2, string, bl2, color, color2);
    }

    public final boolean a(int n2, av av2) {
        Intrinsics.checkNotNullParameter((Object)av2, (String)"");
        if (av2.a() == null) {
            return false;
        }
        switch (n2) {
            case 111: {
                av2.l();
                return true;
            }
            case 61: {
                return true;
            }
            default: {
                return this.b(n2, av2);
            }
        }
    }

    public final boolean b(int n2, av av2) {
        Intrinsics.checkNotNullParameter((Object)av2, (String)"");
        cq cq2 = av2.a();
        if (cq2 == null) {
            return false;
        }
        cq cq3 = cq2;
        av2.b(false);
        switch (n2) {
            case 67: {
                av2.a(n2, this.a(cq3, av2, av2.i()));
                return true;
            }
            case 112: {
                return av2.b() && this.b(cq3, av2);
            }
            case 29: {
                if (av2.i()) {
                    av2.b(true);
                    av2.a(!cq3.c());
                    return true;
                }
                return false;
            }
            case 31: {
                if (av2.i()) {
                    av2.b(true);
                    a.c(cq3, av2);
                    return true;
                }
                return false;
            }
            case 52: {
                if (av2.i()) {
                    av2.b(true);
                    if (a.c(cq3, av2)) {
                        a.b(cq3, av2);
                    }
                    return true;
                }
                return false;
            }
            case 50: {
                if (av2.i()) {
                    av2.b(true);
                    a.d(cq3, av2);
                    return true;
                }
                return false;
            }
            case 124: {
                if (av2.j()) {
                    av2.b(true);
                    a.d(cq3, av2);
                    return true;
                }
                return false;
            }
            default: {
                return false;
            }
        }
    }

    public final boolean a(char c2, av av2) {
        Intrinsics.checkNotNullParameter((Object)av2, (String)"");
        cq cq2 = av2.a();
        if (cq2 == null) {
            return false;
        }
        cq cq3 = cq2;
        if (av2.e()) {
            av2.b(false);
            return true;
        }
        if (Intrinsics.compare((int)c2, (int)32) < 0 || c2 == '\u007f') {
            return false;
        }
        if (av2.b()) {
            this.b(cq3, av2);
        }
        return cq3.a(c2);
    }

    public final void a(cq cq2, av av2) {
        Intrinsics.checkNotNullParameter((Object)cq2, (String)"");
        Intrinsics.checkNotNullParameter((Object)av2, (String)"");
        int n2 = av2.c();
        if (n2 == 0) {
            return;
        }
        if (!av2.a(cq2) || !((Boolean)av2.g().invoke((Object)n2)).booleanValue()) {
            av2.h();
            return;
        }
        long l2 = ((Number)av2.f().invoke()).longValue();
        int n3 = 0;
        while (l2 >= av2.d()) {
            boolean bl2;
            boolean bl3 = bl2 = n2 == 67 && this.a(cq2, av2, av2.i());
            if (!bl2) {
                av2.h();
                return;
            }
            av2.a(av2.d() + 33L);
            if (++n3 < 4) continue;
            av2.a(l2 + 33L);
            return;
        }
    }

    private final boolean a(cq cq2, av av2, boolean bl2) {
        int n2;
        if (av2.b()) {
            return this.b(cq2, av2);
        }
        if (!bl2) {
            return cq2.d();
        }
        String string = cq2.b();
        for (n2 = string.length(); n2 > 0 && string.charAt(n2 - 1) == ' '; --n2) {
        }
        while (n2 > 0 && string.charAt(n2 - 1) != ' ') {
            --n2;
        }
        if (n2 == string.length()) {
            return false;
        }
        String string2 = string.substring(0, n2);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
        cq2.a(string2);
        return true;
    }

    private final boolean b(cq cq2, av av2) {
        av2.a(false);
        if (cq2.c()) {
            return false;
        }
        cq2.e();
        return true;
    }

    private final boolean c(cq cq2, av av2) {
        Object object;
        String string = cq2.b();
        if (((CharSequence)string).length() == 0) {
            return false;
        }
        Clipboard clipboard = av2.k();
        if (clipboard == null) {
            return false;
        }
        Clipboard clipboard2 = clipboard;
        au au2 = this;
        try {
            clipboard2.setContents(string);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private final void d(cq cq2, av av2) {
        char c2;
        String string = null;
        try {
            Clipboard clipboard = av2.k();
            string = clipboard != null ? clipboard.getContents() : null;
        }
        catch (Throwable throwable) {
            string = null;
        }
        if (string == null || string.length() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(string.length());
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c4 = string.charAt(i2);
            sb.append(Intrinsics.compare((int)c4, (int)32) < 0 || c4 == '\u007f' ? ' ' : c4);
        }
        String trimmed = StringsKt.trim((CharSequence)sb.toString()).toString();
        if (((CharSequence)trimmed).length() == 0) {
            return;
        }
        if (av2.b()) {
            this.b(cq2, av2);
        }
        int n2 = trimmed.length();
        for (int i3 = 0; i3 < n2 && cq2.a(c2 = trimmed.charAt(i3)); ++i3) {
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a(int n2) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        if (29 <= n2) {
            if (n2 < 55) {
                return true;
            }
            bl4 = false;
        } else {
            bl4 = false;
        }
        if (bl4) return true;
        if (7 <= n2) {
            if (n2 < 17) {
                return true;
            }
            bl3 = false;
        } else {
            bl3 = false;
        }
        if (bl3) return true;
        if (144 <= n2) {
            if (n2 < 154) {
                return true;
            }
            bl2 = false;
        } else {
            bl2 = false;
        }
        if (bl2) return true;
        if (!b.contains(n2)) return false;
        return true;
    }

    private final String a(l l2, String string, float f2, float f3) {
        int n2;
        if (l2.a(string, f3) <= f2) {
            return string;
        }
        for (n2 = 0; n2 < string.length() - 1 && l2.a("..." + StringsKt.drop((String)string, (int)n2), f3) > f2; ++n2) {
        }
        return "..." + StringsKt.drop((String)string, (int)n2);
    }

    private static final boolean a(av av2, cq cq2, float f2, float f3) {
        av2.b(cq2);
        return true;
    }

    static {
        Object[] objectArray = new Integer[]{62, 55, 56, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 81, 17, 18, 243, 154, 155, 156, 157, 158, 159, 161, 162, 163, 240, 241};
        b = SetsKt.setOf((Object[])objectArray);
    }
}

