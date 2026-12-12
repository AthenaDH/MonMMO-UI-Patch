package com.monmmo.client.z.b;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import java.util.HashMap;
import java.util.Map;

/**
 * Dark Glass art for the battle screens that do not go through the battle skin reader
 * (the bag and party pickers). Loads the same PNGs the patch ships under skins/testmmo/,
 * once, from the classpath; every nine-patch there is 32x32 with 10 px corners.
 */
public final class DarkGlassArt {
    public static final Color INK = Color.valueOf("FFFFFF");
    public static final Color DIM = Color.valueOf("B8BEDA");
    public static final Color FAINT = Color.valueOf("7E85A8");
    public static final Color GOLD = Color.valueOf("E9C46A");
    public static final Color ACCENT = Color.valueOf("BD9AFF");
    public static final Color MINT = Color.valueOf("6CEEAA");
    public static final Color EDGE = Color.valueOf("5D6488");
    public static final Color TRACK = Color.valueOf("0B0E1E");
    public static final Color SHADOW = Color.valueOf("05070F");
    public static final Color HP_GREEN = Color.valueOf("3EE06A");
    public static final Color HP_ORANGE = Color.valueOf("F2B33D");
    public static final Color HP_RED = Color.valueOf("F0503C");
    public static final Color MALE = Color.valueOf("6FA8FF");
    public static final Color FEMALE = Color.valueOf("FF6F9A");

    private static final String DIR = "skins/testmmo/";
    private static final Map<String, Texture> TEXTURES = new HashMap<>();
    private static final Map<String, NinePatch> PATCHES = new HashMap<>();

    private DarkGlassArt() {
    }

    public static Texture texture(String name) {
        if (TEXTURES.containsKey(name)) {
            return TEXTURES.get(name);
        }
        Texture t = null;
        try {
            if (Gdx.files != null && Gdx.files.classpath(DIR + name + ".png").exists()) {
                t = new Texture(Gdx.files.classpath(DIR + name + ".png"));
                t.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            }
        } catch (Throwable ignored) {
            t = null;
        }
        TEXTURES.put(name, t);
        return t;
    }

    /** Any classpath PNG (e.g. the client's own ui/types/smooth/ground.png), cached; null if absent. */
    public static Texture textureAt(String path) {
        String key = "@" + path;
        if (TEXTURES.containsKey(key)) {
            return TEXTURES.get(key);
        }
        Texture t = null;
        try {
            if (Gdx.files != null && Gdx.files.classpath(path).exists()) {
                t = new Texture(Gdx.files.classpath(path));
                t.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            }
        } catch (Throwable ignored) {
            t = null;
        }
        TEXTURES.put(key, t);
        return t;
    }

    /** The client's type logo (a 2:1 badge with the type's name), or null for an unknown type. */
    public static Texture typeBadge(String type) {
        if (type == null) {
            return null;
        }
        String k = type.trim().toLowerCase(java.util.Locale.ROOT);
        if (k.length() == 0) {
            return null;
        }
        return textureAt("ui/types/smooth/" + k + ".png");
    }

    /** Strips the client's shiny marker ("Name *") off a name; returns null when there is none. */
    public static String unshiny(String name) {
        if (name == null) {
            return null;
        }
        String t = name.trim();
        if (t.endsWith("*")) {
            return t.substring(0, t.length() - 1).trim();
        }
        return null;
    }

    public static NinePatch patch(String name) {
        if (PATCHES.containsKey(name)) {
            return PATCHES.get(name);
        }
        Texture t = texture(name);
        NinePatch np = t == null ? null : new NinePatch(new TextureRegion(t), 10, 10, 10, 10);
        PATCHES.put(name, np);
        return np;
    }

    /** Draws a glass nine-patch; corners are `scale` texture px per art px. Falls back to a flat fill. */
    public static void plate(SpriteBatch batch, Texture white, String name, float x, float y, float w, float h, float scale) {
        NinePatch np = patch(name);
        if (np == null) {
            fill(batch, white, Color.valueOf("10142A"), 0.92f, x, y, w, h);
            outline(batch, white, EDGE, 0.9f, x, y, w, h, Math.max(1.0f, scale));
            return;
        }
        float s = Math.max(0.2f, Math.min(scale, Math.min(w, h) / 20.0f));
        np.scale(s, s);
        np.draw(batch, x, y, w, h);
        np.scale(1.0f / s, 1.0f / s);
    }

    public static void fill(SpriteBatch batch, Texture white, Color c, float alpha, float x, float y, float w, float h) {
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        batch.setColor(c.r, c.g, c.b, c.a * alpha);
        batch.draw(white, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    public static void outline(SpriteBatch batch, Texture white, Color c, float alpha, float x, float y, float w, float h, float t) {
        fill(batch, white, c, alpha, x, y, w, t);
        fill(batch, white, c, alpha, x, y + h - t, w, t);
        fill(batch, white, c, alpha, x, y, t, h);
        fill(batch, white, c, alpha, x + w - t, y, t, h);
    }

    /** A flat HP-style bar: dark track, hairline rim, fill with a soft sheen. */
    public static void bar(SpriteBatch batch, Texture white, float x, float y, float w, float h, float frac, Color fillColor, float px) {
        x = Math.round(x);
        y = Math.round(y);
        w = Math.round(w);
        h = Math.max(2.0f, Math.round(h));
        fill(batch, white, TRACK, 0.95f, x, y, w, h);
        outline(batch, white, EDGE, 0.45f, x, y, w, h, px);
        float fw = Math.round((w - 2.0f * px) * Math.max(0.0f, Math.min(1.0f, frac)));
        if (fw <= 0.0f) {
            return;
        }
        fill(batch, white, fillColor, 1.0f, x + px, y + px, fw, h - 2.0f * px);
        float sheen = Math.max(1.0f, Math.round((h - 2.0f * px) * 0.4f));
        fill(batch, white, Color.WHITE, 0.22f, x + px, y + h - px - sheen, fw, sheen);
    }

    /** Status colours shared by the HP-plate badges and the party cards. */
    public static Color statusColor(String code) {
        switch (code == null ? "" : code.trim().toUpperCase(java.util.Locale.ROOT)) {
            case "BRN": return Color.valueOf("E8642C");
            case "FRZ": return Color.valueOf("3FA8DC");
            case "SLP": return Color.valueOf("7C8299");
            case "PAR": return Color.valueOf("D9A81E");
            case "PSN": return Color.valueOf("9B4FC4");
            case "TOX": return Color.valueOf("6B2496");
            case "FNT": return Color.valueOf("B83A3A");
            default: return Color.valueOf("76787E");
        }
    }

    public static Color hpColor(float frac) {
        return frac > 0.5f ? HP_GREEN : (frac > 0.2f ? HP_ORANGE : HP_RED);
    }

    /** Solid right-pointing triangle (the gold cursor), centred vertically on cy, tip at tipX. */
    public static void cursor(SpriteBatch batch, Texture white, float tipX, float cy, float size) {
        int rows = Math.max(5, Math.round(size)) | 1;
        int half = rows / 2;
        float w = Math.max(3.0f, Math.round(size * 0.6f));
        for (int i = 0; i < rows; i++) {
            float k = 1.0f - Math.abs(i - half) / (float)(half + 1);
            float rw = Math.max(1.0f, Math.round(w * k));
            fill(batch, white, SHADOW, 0.8f, tipX - w - 1.0f, Math.round(cy - half + i) - 1.0f, rw + 2.0f, 3.0f);
        }
        for (int i = 0; i < rows; i++) {
            float k = 1.0f - Math.abs(i - half) / (float)(half + 1);
            float rw = Math.max(1.0f, Math.round(w * k));
            fill(batch, white, GOLD, 1.0f, tipX - w, Math.round(cy - half + i), rw, 1.0f);
        }
    }

    /** A small solid triangle pointing left (dir < 0) or right (dir > 0), centred on (cx, cy). */
    public static void arrow(SpriteBatch batch, Texture white, Color c, float cx, float cy, float size, int dir) {
        int rows = Math.max(5, Math.round(size)) | 1;
        int half = rows / 2;
        float w = Math.max(3.0f, Math.round(size * 0.55f));
        for (int i = 0; i < rows; i++) {
            float k = 1.0f - Math.abs(i - half) / (float)(half + 1);
            float rw = Math.max(1.0f, Math.round(w * k));
            float x = dir > 0 ? cx - w / 2.0f : cx + w / 2.0f - rw;
            fill(batch, white, c, 1.0f, Math.round(x), Math.round(cy - half + i), rw, 1.0f);
        }
    }

    public static void icon(SpriteBatch batch, Texture tex, float x, float y, float w, float h, float alpha) {
        if (tex == null) {
            return;
        }
        batch.setColor(1.0f, 1.0f, 1.0f, alpha);
        batch.draw(tex, Math.round(x), Math.round(y), w, h);
        batch.setColor(Color.WHITE);
    }
}
