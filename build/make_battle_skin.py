"""Draw the Dark Glass battle skin art into assets/battle-skin/.

The PNGs replace same-named files of the client's built-in `skins/testmmo/` battle skin
(the patch jar is ahead of the client jar on the classpath). Every nine-patch here is
32x32 with 10 px splits, matching `slab.split*` in darkglass.properties.

Run: python build/make_battle_skin.py   (needs Pillow)
"""
from pathlib import Path
from PIL import Image, ImageDraw

OUT = Path(__file__).resolve().parent.parent / "assets" / "battle-skin"
SS = 4  # supersampling factor for smooth corners


def hex_rgba(h, a=1.0):
    h = h.lstrip("#")
    return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), int(round(a * 255)))


def lerp(c1, c2, t):
    return tuple(int(round(c1[i] + (c2[i] - c1[i]) * t)) for i in range(4))


def plate(size, radius, top, bottom, border, border_w=1, highlight=None, notch=None):
    """Rounded plate with a vertical gradient fill, a border and an optional inner top highlight."""
    w, h = size
    W, H, R = w * SS, h * SS, radius * SS
    mask = Image.new("L", (W, H), 0)
    ImageDraw.Draw(mask).rounded_rectangle((0, 0, W - 1, H - 1), R, fill=255)
    inner = Image.new("L", (W, H), 0)
    bw = border_w * SS
    ImageDraw.Draw(inner).rounded_rectangle((bw, bw, W - 1 - bw, H - 1 - bw), max(R - bw, 0), fill=255)
    grad = Image.new("RGBA", (W, H))
    gd = ImageDraw.Draw(grad)
    for y in range(H):
        gd.line((0, y, W, y), fill=lerp(top, bottom, y / max(H - 1, 1)))
    img = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    img.paste(Image.new("RGBA", (W, H), border), (0, 0), mask)
    img.paste(grad, (0, 0), inner)
    if highlight:
        hl = Image.new("L", (W, H), 0)
        ImageDraw.Draw(hl).rounded_rectangle((bw, bw, W - 1 - bw, bw + SS * 2), max(R - bw, 0), fill=255)
        hl = Image.composite(hl, Image.new("L", (W, H), 0), inner)
        over = Image.new("RGBA", (W, H), highlight)
        img = Image.composite(Image.alpha_composite(img, over), img, hl)
    return img.resize((w, h), Image.LANCZOS)


def save(img, name):
    OUT.mkdir(parents=True, exist_ok=True)
    img.save(OUT / f"{name}.png")


NAVY_TOP = hex_rgba("1C2244", 0.92)
NAVY_BOT = hex_rgba("10142A", 0.92)
BORDER = hex_rgba("5D6488", 0.95)
SHEEN = hex_rgba("FFFFFF", 0.07)


def main():
    # Glass plates: HP boxes, the bottom strip, the move info panel.
    save(plate((32, 32), 8, NAVY_TOP, NAVY_BOT, BORDER, 1, SHEEN), "glass-plate")
    save(plate((32, 32), 8, hex_rgba("161B36", 0.95), hex_rgba("0C1022", 0.96), hex_rgba("6A71A0", 0.95), 1, SHEEN), "panel-glass")
    # Command / move slabs.
    save(plate((32, 32), 7, hex_rgba("1B2140", 0.94), hex_rgba("121631", 0.94), hex_rgba("4E5580"), 1, SHEEN), "button")
    save(plate((32, 32), 7, hex_rgba("15182C", 0.75), hex_rgba("101326", 0.75), hex_rgba("2E3352"), 1), "button-disabled")
    hover = [("242A4E", "8B92C0"), ("262D53", "9AA1CC"), ("282F57", "A6ADD6"), ("262D53", "9AA1CC")]
    for i, (fill, edge) in enumerate(hover):
        save(plate((32, 32), 7, hex_rgba(fill, 0.95), hex_rgba("161A36", 0.95), hex_rgba(edge), 1, SHEEN), f"button-hover-{i}")
    # Selected: violet glass with the gold rim from the mockups (two frames for a slow shimmer).
    save(plate((32, 32), 7, hex_rgba("43357F", 0.96), hex_rgba("2B2360", 0.96), hex_rgba("E9C46A"), 2, hex_rgba("FFFFFF", 0.10)), "button-selected-0")
    save(plate((32, 32), 7, hex_rgba("4A3B8A", 0.96), hex_rgba("2F2766", 0.96), hex_rgba("F2D27E"), 2, hex_rgba("FFFFFF", 0.12)), "button-selected-1")
    # Type pill: white, tinted by the move's type colour in code.
    save(plate((32, 16), 5, hex_rgba("FFFFFF", 0.80), hex_rgba("E6E6E6", 0.80), hex_rgba("FFFFFF", 0.95), 1), "type-pill")
    # Effectiveness reads as coloured text in the mockup: no plate behind it.
    save(Image.new("RGBA", (4, 4), (0, 0, 0, 0)), "eff-plate")
    # HP rail track (tinted dark in code) and the B glyph disc for Back.
    save(plate((16, 6), 3, hex_rgba("FFFFFF"), hex_rgba("FFFFFF"), hex_rgba("FFFFFF"), 1), "rail-hp")
    disc = Image.new("RGBA", (12 * SS, 12 * SS), (0, 0, 0, 0))
    ImageDraw.Draw(disc).ellipse((0, 0, 12 * SS - 1, 12 * SS - 1), fill=hex_rgba("E8EAF4"))
    save(disc.resize((12, 12), Image.LANCZOS), "back-glyph")
    # Status chip and stat-stage chips keep the series colours, on rounded glass.
    save(plate((26, 11), 4, hex_rgba("D86230"), hex_rgba("B44E24"), hex_rgba("F0A070"), 1), "chip-orangered")
    save(plate((26, 11), 4, hex_rgba("3E9E4C"), hex_rgba("2F7E3B"), hex_rgba("7FD08A"), 1), "chip-green")
    save(plate((26, 11), 4, hex_rgba("4878D8"), hex_rgba("3560B8"), hex_rgba("90B0F0"), 1), "chip-blue")
    save(plate((26, 11), 4, hex_rgba("8058C8"), hex_rgba("6444A8"), hex_rgba("B89AF0"), 1), "chip-purple")
    icons()


def icons():
    """16x16 command icons, drawn at 4x and reduced: sword, bag, ball, shoe."""
    S = 16 * SS
    def canvas():
        return Image.new("RGBA", (S, S), (0, 0, 0, 0))
    u = SS  # one icon pixel

    # Fight: two crossed swords.
    img = canvas(); d = ImageDraw.Draw(img)
    for flip in (False, True):
        pts = [(3, 3), (12, 12)] if not flip else [(13, 3), (4, 12)]
        (x0, y0), (x1, y1) = pts
        d.line((x0 * u, y0 * u, x1 * u, y1 * u), fill=hex_rgba("1A1D2E"), width=int(3.2 * u))
        d.line((x0 * u, y0 * u, x1 * u, y1 * u), fill=hex_rgba("DDE3F0"), width=int(1.8 * u))
        gx, gy = (x1, y1)
        d.line(((gx - 2) * u, (gy + (2 if not flip else 2)) * u, (gx + 2) * u, (gy - 2) * u) if not flip else ((gx - 2) * u, (gy - 2) * u, (gx + 2) * u, (gy + 2) * u), fill=hex_rgba("C9A24A"), width=int(1.6 * u))
        d.ellipse(((gx + (1 if not flip else -2)) * u, (gy + (1 if not flip else 1)) * u, (gx + (2.6 if not flip else -0.4)) * u, (gy + 2.6) * u), fill=hex_rgba("8C5A2B"))
    save(img.resize((16, 16), Image.LANCZOS), "cmd-fight")

    # Bag: tan backpack with a flap and buckle.
    img = canvas(); d = ImageDraw.Draw(img)
    d.rounded_rectangle((5 * u, 1.5 * u, 11 * u, 5 * u), 1.5 * u, outline=hex_rgba("5A3A1E"), width=int(1.2 * u))
    d.rounded_rectangle((2.5 * u, 4 * u, 13.5 * u, 14.5 * u), 3 * u, fill=hex_rgba("C8893F"), outline=hex_rgba("5A3A1E"), width=int(1 * u))
    d.rounded_rectangle((3.5 * u, 4.5 * u, 12.5 * u, 8.5 * u), 2 * u, fill=hex_rgba("A86E30"), outline=hex_rgba("5A3A1E"), width=int(0.8 * u))
    d.rectangle((7.2 * u, 7.5 * u, 8.8 * u, 9.8 * u), fill=hex_rgba("E9C46A"))
    d.rounded_rectangle((4.5 * u, 10 * u, 11.5 * u, 13.5 * u), 1.5 * u, outline=hex_rgba("7A4E24"), width=int(0.8 * u))
    save(img.resize((16, 16), Image.LANCZOS), "cmd-bag")

    # Pokemon: a capture ball.
    img = canvas(); d = ImageDraw.Draw(img)
    d.pieslice((1.5 * u, 1.5 * u, 14.5 * u, 14.5 * u), 180, 360, fill=hex_rgba("E2453C"))
    d.pieslice((1.5 * u, 1.5 * u, 14.5 * u, 14.5 * u), 0, 180, fill=hex_rgba("F2F2F6"))
    d.ellipse((1.5 * u, 1.5 * u, 14.5 * u, 14.5 * u), outline=hex_rgba("1A1D2E"), width=int(1.1 * u))
    d.line((1.5 * u, 8 * u, 14.5 * u, 8 * u), fill=hex_rgba("1A1D2E"), width=int(1.3 * u))
    d.ellipse((5.6 * u, 5.6 * u, 10.4 * u, 10.4 * u), fill=hex_rgba("1A1D2E"))
    d.ellipse((6.6 * u, 6.6 * u, 9.4 * u, 9.4 * u), fill=hex_rgba("F2F2F6"))
    d.arc((3 * u, 3 * u, 13 * u, 13 * u), 200, 250, fill=hex_rgba("FFFFFF", 0.6), width=int(1 * u))
    save(img.resize((16, 16), Image.LANCZOS), "cmd-pokemon")

    # Run: a blue running shoe.
    img = canvas(); d = ImageDraw.Draw(img)
    d.polygon([(2 * u, 11 * u), (5 * u, 5 * u), (8 * u, 5.5 * u), (9 * u, 8 * u), (14 * u, 10 * u), (14 * u, 12.5 * u), (2 * u, 12.5 * u)], fill=hex_rgba("4A8FE8"), outline=hex_rgba("1A2E5A"))
    d.rectangle((2 * u, 12.2 * u, 14 * u, 13.8 * u), fill=hex_rgba("F2F2F6"), outline=hex_rgba("1A2E5A"))
    for k in range(3):
        d.line(((5.5 + k * 1.3) * u, (7 + k * 0.6) * u, (7 + k * 1.3) * u, (6.4 + k * 0.6) * u), fill=hex_rgba("FFFFFF"), width=int(0.8 * u))
    for k in range(3):
        d.line((0.2 * u, (6 + k * 2) * u, (2.2 + k * 0.4) * u, (6 + k * 2) * u), fill=hex_rgba("9FC4F5", 0.8), width=int(0.8 * u))
    save(img.resize((16, 16), Image.LANCZOS), "cmd-run")


if __name__ == "__main__":
    main()
    print("battle skin art ->", OUT)
