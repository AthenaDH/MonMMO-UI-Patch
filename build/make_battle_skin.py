"""Draw the Dark Glass battle skin art into assets/battle-skin/.

The PNGs replace same-named files of the client's built-in `skins/testmmo/` battle skin
(the patch jar is ahead of the client jar on the classpath). Every nine-patch here is
32x32 with 10 px splits, matching `slab.split*` in darkglass.properties.

Run: python build/make_battle_skin.py   (needs Pillow)
"""
from pathlib import Path
from PIL import Image, ImageDraw, ImageFilter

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
    star()
    status_icons()


ICON_U = 24      # canvas px per icon-design px (the designs are on a 16-unit grid)
ICON_OUT = 64    # cmd-* size: drawn with Linear filtering, so they stay crisp when scaled
HD_OUT = 256     # hd-* size: the big bag / ball art in the bag and party headers


def save_icon(img, name):
    save(img.resize((ICON_OUT, ICON_OUT), Image.LANCZOS), name)
    if name in ("cmd-bag", "cmd-pokemon"):
        save(img.resize((HD_OUT, HD_OUT), Image.LANCZOS), "hd-" + name[4:])


# ---- bag art -----------------------------------------------------------------
def _hx(h, a=255):
    h = h.lstrip('#'); return (int(h[0:2],16), int(h[2:4],16), int(h[4:6],16), a)

def _vgrad(size, box, top, bot, radius):
    W, H = size
    g = Image.new('RGBA', size, (0,0,0,0)); d = ImageDraw.Draw(g)
    x0,y0,x1,y1 = box
    for y in range(int(y0), int(y1)+1):
        t = (y-y0)/max(1,(y1-y0))
        c = tuple(int(top[i]+(bot[i]-top[i])*t) for i in range(4))
        d.line((x0,y,x1,y), fill=c)
    m = Image.new('L', size, 0); ImageDraw.Draw(m).rounded_rectangle(box, radius, fill=255)
    out = Image.new('RGBA', size, (0,0,0,0)); out.paste(g, (0,0), m); return out

def bag_art(S=1024):
    u = S/32.0
    img = Image.new('RGBA', (S,S), (0,0,0,0))
    ink = _hx('140F2A')
    # soft drop shadow
    sh = Image.new('RGBA', (S,S), (0,0,0,0))
    ImageDraw.Draw(sh).ellipse((7*u, 27.2*u, 25*u, 30.4*u), fill=(0,0,0,110))
    img.alpha_composite(sh.filter(ImageFilter.GaussianBlur(u*0.8)))
    d = ImageDraw.Draw(img)
    # top handle
    d.rounded_rectangle((11*u, 2*u, 21*u, 9*u), 3.4*u, outline=ink, width=int(2.2*u))
    d.rounded_rectangle((11.6*u, 2.6*u, 20.4*u, 8.4*u), 2.9*u, outline=_hx('E9C46A'), width=int(1.0*u))
    # side pockets
    for x0 in (3.2*u, 24.0*u):
        box = (x0, 14*u, x0+4.8*u, 25.5*u)
        d.rounded_rectangle(box, 2*u, fill=ink)
        img.alpha_composite(_vgrad((S,S), (box[0]+0.6*u, box[1]+0.6*u, box[2]-0.6*u, box[3]-0.6*u), _hx('5B49A8'), _hx('3A2E78'), 1.6*u))
        d = ImageDraw.Draw(img)
    # body
    body = (5.6*u, 7*u, 26.4*u, 28.2*u)
    d.rounded_rectangle(body, 6*u, fill=ink)
    img.alpha_composite(_vgrad((S,S), (body[0]+0.8*u, body[1]+0.8*u, body[2]-0.8*u, body[3]-0.8*u), _hx('6E59C8'), _hx('3B2F7E'), 5.3*u))
    d = ImageDraw.Draw(img)
    # front pocket
    pk = (9*u, 18.4*u, 23*u, 25.6*u)
    d.rounded_rectangle(pk, 2.6*u, fill=ink)
    img.alpha_composite(_vgrad((S,S), (pk[0]+0.6*u, pk[1]+0.6*u, pk[2]-0.6*u, pk[3]-0.6*u), _hx('4C3D97'), _hx('33296C'), 2.1*u))
    d = ImageDraw.Draw(img)
    d.line((10.4*u, 20.4*u, 21.6*u, 20.4*u), fill=_hx('E9C46A', 200), width=int(0.5*u))  # stitched zip line
    # flap
    fl = (6.6*u, 8*u, 25.4*u, 16.6*u)
    d.rounded_rectangle(fl, 5*u, fill=ink)
    img.alpha_composite(_vgrad((S,S), (fl[0]+0.7*u, fl[1]+0.7*u, fl[2]-0.7*u, fl[3]-0.7*u), _hx('8A75E0'), _hx('5845A8'), 4.4*u))
    d = ImageDraw.Draw(img)
    # gold rim on flap edge
    d.rounded_rectangle((7.4*u, 8.8*u, 24.6*u, 15.8*u), 4.3*u, outline=_hx('E9C46A', 150), width=int(0.45*u))
    # strap + clasp
    d.rounded_rectangle((14.4*u, 13*u, 17.6*u, 19.8*u), 1.0*u, fill=ink)
    d.rounded_rectangle((14.9*u, 13.3*u, 17.1*u, 19.3*u), 0.7*u, fill=_hx('2A2160'))
    d.rounded_rectangle((13.2*u, 15.4*u, 18.8*u, 19.6*u), 1.3*u, fill=ink)
    img.alpha_composite(_vgrad((S,S), (13.8*u, 16.0*u, 18.2*u, 19.0*u), _hx('FFE59A'), _hx('C9962F'), 0.9*u))
    d = ImageDraw.Draw(img)
    d.ellipse((15.3*u, 16.9*u, 16.7*u, 18.3*u), fill=ink)
    # glass sheen on flap and body
    sheen = Image.new('RGBA', (S,S), (0,0,0,0)); sd = ImageDraw.Draw(sheen)
    sd.rounded_rectangle((8.4*u, 9.2*u, 18*u, 10.6*u), 0.7*u, fill=(255,255,255,70))
    sd.rounded_rectangle((7.4*u, 18*u, 8.4*u, 25*u), 0.5*u, fill=(255,255,255,45))
    img.alpha_composite(sheen.filter(ImageFilter.GaussianBlur(u*0.25)))
    return img


def status_icons():
    """64 px status glyphs (white-rimmed, drawn on the coloured status pill)."""
    import math
    S = 64 * SS
    def canvas():
        return Image.new("RGBA", (S, S), (0, 0, 0, 0))
    u = S / 16.0
    ink = hex_rgba("1A1408")
    # burn: flame
    img = canvas(); d = ImageDraw.Draw(img)
    outer = [(8, 1), (11.5, 6), (13, 10), (11.5, 14), (8, 15.2), (4.5, 14), (3, 10), (4.5, 6.5), (6, 8.5)]
    d.polygon([(x * u, y * u) for x, y in outer], fill=hex_rgba("FFF4E0"))
    inner = [(8, 3.2), (10.6, 7), (11.6, 10.2), (10.4, 13.2), (8, 14), (5.6, 13.2), (4.4, 10.4), (5.4, 8), (6.4, 9.6)]
    d.polygon([(x * u, y * u) for x, y in inner], fill=hex_rgba("FF7A2E"))
    core = [(8, 8), (9.6, 10.4), (9.6, 12.4), (8, 13.2), (6.4, 12.4), (6.4, 10.6)]
    d.polygon([(x * u, y * u) for x, y in core], fill=hex_rgba("FFD34A"))
    save(img.resize((64, 64), Image.LANCZOS), "status-brn")
    # freeze: snowflake
    img = canvas(); d = ImageDraw.Draw(img)
    c = 8 * u
    for k in range(3):
        a = k * math.pi / 3
        dx, dy = math.cos(a) * 6.4 * u, math.sin(a) * 6.4 * u
        d.line((c - dx, c - dy, c + dx, c + dy), fill=hex_rgba("FFFFFF"), width=int(1.5 * u))
        for sgn in (-1, 1):
            bx, by = c + sgn * dx * 0.62, c + sgn * dy * 0.62
            for t in (-1, 1):
                b = a + t * math.pi / 4 + (math.pi if sgn < 0 else 0)
                d.line((bx, by, bx + math.cos(b) * 2.2 * u, by + math.sin(b) * 2.2 * u), fill=hex_rgba("FFFFFF"), width=int(1.1 * u))
    d.ellipse((c - 1.4 * u, c - 1.4 * u, c + 1.4 * u, c + 1.4 * u), fill=hex_rgba("CFF2FF"))
    save(img.resize((64, 64), Image.LANCZOS), "status-frz")
    # sleep: z z Z
    img = canvas(); d = ImageDraw.Draw(img)
    for (x, y, sz) in ((0.8, 9.4, 5.2), (7.2, 5.4, 3.8), (12.0, 2.0, 2.8)):
        w = int(max(1, 1.1 * u * sz / 5))
        pts = [(x * u, y * u), ((x + sz) * u, y * u), (x * u, (y + sz) * u), ((x + sz) * u, (y + sz) * u)]
        d.line(pts, fill=hex_rgba("FFFFFF"), width=w, joint="curve")
    save(img.resize((64, 64), Image.LANCZOS), "status-slp")
    # paralysis: lightning bolt
    img = canvas(); d = ImageDraw.Draw(img)
    bolt = [(9.5, 0.8), (3.5, 9), (7.6, 9), (6, 15.2), (12.6, 6.4), (8.4, 6.4), (10.6, 0.8)]
    d.polygon([(x * u, y * u) for x, y in bolt], fill=hex_rgba("2A2108"))
    bolt2 = [(9.2, 2), (4.8, 8.2), (8.6, 8.2), (7.2, 13.4), (11.4, 7.2), (7.6, 7.2), (9.9, 2)]
    d.polygon([(x * u, y * u) for x, y in bolt2], fill=hex_rgba("FFFFFF"))
    save(img.resize((64, 64), Image.LANCZOS), "status-par")
    # poison: droplet with bubbles; toxic: skull-ish droplet with a dark core
    for name, core in (("status-psn", None), ("status-tox", "4A1A6A")):
        img = canvas(); d = ImageDraw.Draw(img)
        d.polygon([(8 * u, 1.2 * u), (12.6 * u, 8.6 * u), (3.4 * u, 8.6 * u)], fill=hex_rgba("FFFFFF"))
        d.ellipse((3.2 * u, 5.4 * u, 12.8 * u, 15 * u), fill=hex_rgba("FFFFFF"))
        if core:
            d.ellipse((5 * u, 8 * u, 7.4 * u, 10.6 * u), fill=hex_rgba(core))
            d.ellipse((8.6 * u, 8 * u, 11 * u, 10.6 * u), fill=hex_rgba(core))
            d.rectangle((6.4 * u, 12 * u, 9.6 * u, 13 * u), fill=hex_rgba(core))
        else:
            d.ellipse((5.2 * u, 9 * u, 7.6 * u, 11.4 * u), fill=hex_rgba("E9D6FF"))
        save(img.resize((64, 64), Image.LANCZOS), name)


def star():
    """Gold five-point star (shiny marker), with a dark rim so it reads on glass."""
    import math
    S = 64 * SS
    img = Image.new("RGBA", (S, S), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    def pts(r_out, r_in):
        c = S / 2
        out = []
        for k in range(10):
            r = r_out if k % 2 == 0 else r_in
            a = -math.pi / 2 + k * math.pi / 5
            out.append((c + r * math.cos(a), c + 2 * SS + r * math.sin(a)))
        return out
    d.polygon(pts(S * 0.48, S * 0.21), fill=hex_rgba("1A1408"))
    d.polygon(pts(S * 0.42, S * 0.18), fill=hex_rgba("F2C14E"))
    d.polygon(pts(S * 0.30, S * 0.12), fill=hex_rgba("FFE08A"))
    save(img.resize((64, 64), Image.LANCZOS), "star")


def icons():
    """Command icons on a 16-unit grid, drawn large and reduced: sword, bag, ball, shoe."""
    u = ICON_U  # one design unit
    S = 16 * u
    def canvas():
        return Image.new("RGBA", (S, S), (0, 0, 0, 0))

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
    save_icon(img, "cmd-fight")

    # Bag: Dark Glass backpack (violet body, gold handle and clasp), see bag_art().
    img = bag_art()
    save_icon(img, "cmd-bag")

    # Pokemon: a capture ball.
    img = canvas(); d = ImageDraw.Draw(img)
    d.pieslice((1.5 * u, 1.5 * u, 14.5 * u, 14.5 * u), 180, 360, fill=hex_rgba("E2453C"))
    d.pieslice((1.5 * u, 1.5 * u, 14.5 * u, 14.5 * u), 0, 180, fill=hex_rgba("F2F2F6"))
    d.ellipse((1.5 * u, 1.5 * u, 14.5 * u, 14.5 * u), outline=hex_rgba("1A1D2E"), width=int(1.1 * u))
    d.line((1.5 * u, 8 * u, 14.5 * u, 8 * u), fill=hex_rgba("1A1D2E"), width=int(1.3 * u))
    d.ellipse((5.6 * u, 5.6 * u, 10.4 * u, 10.4 * u), fill=hex_rgba("1A1D2E"))
    d.ellipse((6.6 * u, 6.6 * u, 9.4 * u, 9.4 * u), fill=hex_rgba("F2F2F6"))
    d.arc((3 * u, 3 * u, 13 * u, 13 * u), 200, 250, fill=hex_rgba("FFFFFF", 0.6), width=int(1 * u))
    save_icon(img, "cmd-pokemon")

    # Run: a blue running shoe.
    img = canvas(); d = ImageDraw.Draw(img)
    d.polygon([(2 * u, 11 * u), (5 * u, 5 * u), (8 * u, 5.5 * u), (9 * u, 8 * u), (14 * u, 10 * u), (14 * u, 12.5 * u), (2 * u, 12.5 * u)], fill=hex_rgba("4A8FE8"), outline=hex_rgba("1A2E5A"))
    d.rectangle((2 * u, 12.2 * u, 14 * u, 13.8 * u), fill=hex_rgba("F2F2F6"), outline=hex_rgba("1A2E5A"))
    for k in range(3):
        d.line(((5.5 + k * 1.3) * u, (7 + k * 0.6) * u, (7 + k * 1.3) * u, (6.4 + k * 0.6) * u), fill=hex_rgba("FFFFFF"), width=int(0.8 * u))
    for k in range(3):
        d.line((0.2 * u, (6 + k * 2) * u, (2.2 + k * 0.4) * u, (6 + k * 2) * u), fill=hex_rgba("9FC4F5", 0.8), width=int(0.8 * u))
    save_icon(img, "cmd-run")


if __name__ == "__main__":
    main()
    print("battle skin art ->", OUT)
