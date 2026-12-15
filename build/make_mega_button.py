"""Turn the two Mega Evolution GIFs into the battle skin's sprite sheets.

usage: python build/make_mega_button.py [gif_dir] [out_dir]

Writes mega-idle.png (Mega Not Active.gif) and mega-active.png (Mega Activated.gif): each GIF
frame is cropped to the button and its two arcs, the dark backdrop is keyed to transparent, and
the frames are laid out left-to-right, top-to-bottom in a COLS-wide grid (see mega.* keys in
darkglass.properties).
"""
import math
import sys
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parent.parent
GIF_DIR = Path(sys.argv[1]) if len(sys.argv) > 1 else ROOT / "Mega Evol Battle Animation"
OUT_DIR = Path(sys.argv[2]) if len(sys.argv) > 2 else ROOT / "assets" / "battle-skin"

CROP = (130, 20, 510, 360)      # button + arcs inside the 640x360 frame
CENTER = (320 - CROP[0], 185 - CROP[1])
DISK_R = 128                     # the button's outer ring, always opaque
OUTER_R = 240                    # nothing past this radius (kills the backdrop's HUD lines)
FRAME_W = 190                    # output frame size (keeps the crop's aspect)
COLS = 6


def key_frame(im: Image.Image) -> Image.Image:
    im = im.convert("RGB").crop(CROP)
    w, h = im.size
    px = im.load()
    out = Image.new("RGBA", (w, h))
    op = out.load()
    cx, cy = CENTER
    for y in range(h):
        for x in range(w):
            r, g, b = px[x, y]
            d = math.hypot(x - cx, y - cy)
            if d <= DISK_R:
                a = 1.0
            else:
                lum = max(r, g, b)
                a = min(max((lum - 48) / 52.0, 0.0), 1.0)
                if d > DISK_R and d < DISK_R + 6:
                    a = max(a, 1.0 - (d - DISK_R) / 6.0)
                if d > OUTER_R - 20:
                    a *= max(0.0, (OUTER_R - d) / 20.0)
            op[x, y] = (r, g, b, int(round(a * 255)))
    return out


def sheet(gif: Path, out: Path) -> None:
    src = Image.open(gif)
    n = src.n_frames
    fw = FRAME_W
    fh = round(FRAME_W * (CROP[3] - CROP[1]) / (CROP[2] - CROP[0]))
    rows = (n + COLS - 1) // COLS
    canvas = Image.new("RGBA", (COLS * fw, rows * fh), (0, 0, 0, 0))
    for i in range(n):
        src.seek(i)
        f = key_frame(src).resize((fw, fh), Image.LANCZOS)
        canvas.paste(f, ((i % COLS) * fw, (i // COLS) * fh))
    canvas.save(out, optimize=True)
    print(f"{out.name}: {n} frames, {fw}x{fh} each, {COLS}x{rows} grid, {src.info.get('duration')} ms/frame")


if __name__ == "__main__":
    sheet(GIF_DIR / "Mega Not Active.gif", OUT_DIR / "mega-idle.png")
    sheet(GIF_DIR / "Mega Activated.gif", OUT_DIR / "mega-active.png")
