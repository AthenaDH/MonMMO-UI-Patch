package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.z.l;
import kotlin.jvm.functions.Function2;

/**
 * Plays the battle animation (front strip, shiny strip with the Better Shiny aura) in the Summary.
 *
 * bu (Summary) already asks the battle assets for an animation frame, but only draws it when the
 * frame is exactly the size of the still picture. Animated strips (Moving Battlers, Better Shiny)
 * use cropped cells of other sizes, so the Summary always fell back to the still.
 *
 * bu cannot be recompiled, so build/patch_mon_marks.py swaps two calls in bu.a(l, de$a, jd):
 *   this.k.invoke(mon, time)        -> SummarySprite.frame(k, mon, time)
 *   l.a(still, x, y, w, h)          -> SummarySprite.draw(l, still, x, y, w, h)
 * frame() keeps the animation frame and returns null, so bu takes its still branch, and draw()
 * paints the frame in the still's place: same scale, centred, standing on the same baseline,
 * shrunk only if it would leave the sprite box. No frame (eggs, animations off, no strip): the
 * still is drawn as before.
 */
public final class SummarySprite {
    private static TextureRegion pending;

    private SummarySprite() {
    }

    public static Object frame(Function2 source, Object mon, Object time) {
        pending = null;
        Object r = source.invoke(mon, time);
        if (r instanceof TextureRegion) {
            TextureRegion region = (TextureRegion) r;
            if (region.getRegionWidth() > 0 && region.getRegionHeight() > 0) {
                pending = region;
            }
        }
        return null;
    }

    public static void draw(l batch, Texture still, float x, float y, float w, float h) {
        TextureRegion region = pending;
        pending = null;
        if (region == null || still == null || still.getWidth() <= 0 || still.getHeight() <= 0) {
            batch.a(still, x, y, w, h);
            return;
        }
        int rw = region.getRegionWidth();
        int rh = region.getRegionHeight();
        float scale = w / (float) still.getWidth();
        // The Summary's sprite box is 220x164 and the still fills its height, so a taller frame
        // is shrunk to the still's height and a wider one to the box width.
        float maxW = Math.max(w, h * 220f / 164f);
        scale = Math.min(scale, Math.min(h / rh, maxW / rw));
        float dw = rw * scale;
        float dh = rh * scale;
        batch.a(region, x + (w - dw) / 2f, y, dw, dh);
    }
}
