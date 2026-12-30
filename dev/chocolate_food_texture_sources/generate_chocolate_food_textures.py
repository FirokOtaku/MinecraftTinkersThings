#!/usr/bin/env python3
"""从灰度源图生成巧克力食物相关的静态贴图。

用法（项目任意目录）:
  python3 dev/chocolate_food_texture_sources/generate_chocolate_food_textures.py

- 焦糖苹果: 直接输出修改后的焦糖苹果源图。
- 巧克力苹果: 以焦糖苹果的灰度图为基础, 按亮度着成巧克力棕色, 果柄保留原版苹果的颜色。
- 巧克力棒: 以焦糖棒的灰度图为基础, 木棍部分保留原色, 上端糖果着成巧克力棕色。
- 巧克力焦糖块: 以焦糖块的灰度图为基础, 着成巧克力焦糖色。
- 夹心面包: 在原版面包上按 sandwich_filling_mask.png 画出一条夹心及向外渗出的小液滴, 夹心颜色随流体不同。
输出写到 src/main/resources/assets/tiths/textures/{blocks,items}/ 以及 blocks/、items/ 副本。
"""
from pathlib import Path
from PIL import Image

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[1]
RES = ROOT / "src/main/resources/assets/tiths"

CHOCOLATE = 0x6B3A1E          # 巧克力涂层的基准棕色
CHOCOLATE_CARAMEL = 0x9E5524   # 与流体颜色一致

WOOD = {31: (40, 30, 11), 56: (73, 54, 21), 80: (104, 78, 30), 106: (137, 103, 39)}

FILLINGS = {
    "caramel": 0xC9853A,
    "caramel_milk": 0xE8C878,
    "cocoa_milk": 0xE09560,
    "cocoa": 0xD2691E,
    "chocolate_caramel": CHOCOLATE_CARAMEL,
    "chocolate_caramel_milk": 0xCC8E58,
}


def rgb(c):
    return ((c >> 16) & 255, (c >> 8) & 255, c & 255)


def clamp(v):
    return max(0, min(255, int(round(v))))


def tint(lum, color, ref):
    scale = lum / ref
    return tuple(clamp(c * scale) for c in rgb(color))


def save(img, *rels):
    for rel in rels:
        out = RES / rel
        out.parent.mkdir(parents=True, exist_ok=True)
        img.save(out)
        print(out.relative_to(ROOT))


def caramel_apple():
    out = Image.open(HERE / "caramel_apple.png").convert("RGBA")
    save(out, "textures/items/caramel_apple.png", "items/caramel_apple.png")
    return out


def chocolate_apple():
    gray = Image.open(HERE / "caramel_apple_gray.png").convert("LA")
    apple = Image.open(HERE / "apple.png").convert("RGBA")
    caramel = Image.open(HERE / "caramel_apple.png").convert("RGBA")
    out = Image.new("RGBA", gray.size, (0, 0, 0, 0))
    for y in range(16):
        for x in range(16):
            lum, a = gray.getpixel((x, y))
            if not a:
                continue
            ar, ag, ab, aa = apple.getpixel((x, y))
            # 原版苹果的果柄是棕色 (红分量低), 果身是红色。
            stem = aa and (ar, ag, ab) in {(0x77, 0x34, 0x0D), (0x44, 0x1E, 0x07), (0x30, 0x15, 0x04), (0x54, 0x24, 0x09)}
            if stem:
                out.putpixel((x, y), (ar, ag, ab, 255))
                continue
            out.putpixel((x, y), (*tint(lum, CHOCOLATE, 120.0), a))
    save(out, "textures/items/chocolate_apple.png", "items/chocolate_apple.png")
    return out


def chocolate_stick():
    gray = Image.open(HERE / "caramel_stick_gray.png").convert("LA")
    caramel = Image.open(HERE / "caramel_stick.png").convert("RGBA")
    wood_colors = set(WOOD.values())
    out = Image.new("RGBA", gray.size, (0, 0, 0, 0))
    for y in range(16):
        for x in range(16):
            lum, a = gray.getpixel((x, y))
            if not a:
                continue
            if caramel.getpixel((x, y))[:3] in wood_colors:
                out.putpixel((x, y), (*caramel.getpixel((x, y))[:3], a))
            else:
                out.putpixel((x, y), (*tint(lum, CHOCOLATE, 145.0), a))
    save(out, "textures/items/chocolate_stick.png", "items/chocolate_stick.png")
    return out


def chocolate_caramel_block():
    gray = Image.open(HERE / "block_caramel_gray.png").convert("LA")
    out = Image.new("RGBA", gray.size)
    vals = [gray.getpixel((x, y))[0] for y in range(16) for x in range(16)]
    ref = sorted(vals)[len(vals) // 2]
    for y in range(16):
        for x in range(16):
            lum, a = gray.getpixel((x, y))
            out.putpixel((x, y), (*tint(lum, CHOCOLATE_CARAMEL, ref), 255))
    save(out, "textures/blocks/block_chocolate_caramel.png", "blocks/block_chocolate_caramel.png")
    return out


def sandwich(vid, color):
    bread = Image.open(HERE / "bread.png").convert("RGBA")
    mask = Image.open(HERE / "sandwich_filling_mask.png").convert("L")
    out = bread.copy()
    cr, cg, cb = rgb(color)
    for y in range(16):
        for x in range(16):
            if mask.getpixel((x, y)) < 128:
                continue
            # 夹心中间亮、两侧靠面包处暗, 形成夹层感
            s = x + y
            if not 15 <= s <= 17:
                # 从夹心向外渗出的小液滴，保持与夹心相同的色调
                f = 0.88 if s < 15 else 1.0
                out.putpixel((x, y), (clamp(cr * f), clamp(cg * f), clamp(cb * f), 255))
                continue
            if s == 16:
                f = 1.12
            elif s == 15:
                f = 0.78
            else:
                f = 0.92
            edge = x in (2, 3, 11, 12)
            if edge:
                f *= 0.85
            out.putpixel((x, y), (clamp(cr * f), clamp(cg * f), clamp(cb * f), 255))
    name = f"sandwich_bread_{vid}"
    save(out, f"textures/items/{name}.png", f"items/{name}.png")
    return out


def main():
    caramel_apple()
    chocolate_apple()
    chocolate_stick()
    chocolate_caramel_block()
    for vid, color in FILLINGS.items():
        sandwich(vid, color)


if __name__ == "__main__":
    main()
