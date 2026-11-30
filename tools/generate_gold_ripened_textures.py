"""Generate Gold-Ripened crop sprites from Minecraft's block textures (Pillow)."""

import argparse
from io import BytesIO
from pathlib import Path
from zipfile import ZipFile

from PIL import Image, ImageDraw


ROOT = Path(__file__).resolve().parents[1]
OUTPUT = ROOT / "src/main/resources/assets/wildways/textures/block/gold_ripened"
HEIGHTS = {
    "wheat": (4, 7, 10, 13, 16, 19, 22, 24),
    "carrots": (4, 8, 15, 23),
    "potatoes": (7, 12, 17, 24),
    "beetroots": (5, 8, 15, 22),
    "sweet_berry_bush": (11, 19, 21, 24),
}


class Plant:
    """Draw in block texels, with height zero at soil level."""

    def __init__(self, source):
        self.source = source
        self.image = Image.new("RGBA", (16, 32))
        self.draw = ImageDraw.Draw(self.image)
        self.colors = sorted(color for _, color in source.getcolors() if color[3])

    def ink(self, hex_color):
        rgb = bytes.fromhex(hex_color)
        return min(self.colors, key=lambda c: sum((a-b)**2 for a, b in zip(c, rgb)))

    def line(self, points, color):
        self.draw.line([(x, 31-h) for x, h in points], fill=color)

    def stamp(self, sprite, x, height):
        self.image.alpha_composite(sprite, (x, 32-height-sprite.height))

    def patch(self, box, x, height, mirror=False):
        sprite = self.source.crop(box)
        if mirror:
            sprite = sprite.transpose(Image.Transpose.FLIP_LEFT_RIGHT)
        self.stamp(sprite, x, height)


def wheat(plant, stage, height):
    # Back row of tillers. The vanilla stand forms the foreground, including
    # its feet, overlaps and shorter ears. The new ears retain native pixel size.
    top = plant.source.getbbox()[1]
    straw = plant.ink("8a8636" if stage >= 6 else "056a05")
    blade = plant.ink("a69553" if stage >= 6 else "088806")
    for root, tip, offset, lean in [(2, 1, 4, 1), (6, 6, 0, -1), (10, 11, 2, 1), (14, 14, 6, -1)]:
        end = max(1, height-1-offset)
        bend = (root, end//2)
        plant.line([(root, 0), bend, (tip, end)], straw)
        if end > 6:
            plant.line([(root, end//2), (root+2*lean, end//2+2), (root+2*lean, end//2+4)], blade)
        if stage >= 4:
            # Take the leading ear from this age's actual texture.
            apex = next(x for x in range(16) if plant.source.getpixel((x, top))[3])
            depth = min(5, end+1)
            plant.patch((apex-1, top, apex+2, top+depth), tip-1, end-depth+1, lean < 0)
        else:
            plant.line([(tip, max(0,end-1)), (tip+lean, end)], plant.ink("00ae19"))
    plant.stamp(plant.source, 0, 0)


# Small leaf motifs with a defined point of attachment. Each motif starts at
# the petiole and extends outward/upward. Digits select shadow, body and light.
LEAVES = {
    "carrots": ("1....", "110..", ".12.2", ".211.", "..1.."),
    "beetroots": ("1...", "012.", ".122", ".122", "..21"),
    "potatoes": ("1...", "112.", ".221"),
    "sweet_berry_bush": ("01..", "1121", ".221"),
}

# Upper leaves in left, centre and right shoot order, drawn from tip to base.
# The single pixel in the last row marks the attachment to the existing stem.
LEAF_TIPS = {
    "carrots": (
        ("..2.", "2.1.", ".11.", "..12", "...1"),
        ("....2.", "..2.1.", "...11.", ".2.012", "..110.", "..01..", "..1..."),
        ("...2.", ".2.1.", ".112.", "..1.2", ".011.", ".1..."),
    ),
    "beetroots": (
        (".22..", "2112.", ".1012", "..101", "...1."),
        ("..2..", ".212.", "21112", ".2011", "..101", "..01.", "..1.."),
        ("...22", "..211", ".2101", ".101.", "..1.."),
    ),
    "potatoes": (
        (".22..", "2112.", "..01.", "...1."),
        ("...22..", "..2112.", "...10..", "22.1.12", ".101110", "...1..."),
        ("..212", ".1101", ".1...", ".1..."),
    ),
}


def leaf(plant, kind, x, base, direction, size, colors):
    rows = LEAVES[kind]
    for dy, row in enumerate(rows[:size]):
        for dx, digit in enumerate(row):
            if digit != "." and dx < size:
                plant.draw.point((x+direction*dx, 31-base-dy), colors[int(digit)])


def foliage(plant, kind, stage, height):
    bush = kind == "sweet_berry_bush"
    colors = [plant.ink(c) for c in (("294b38", "295230", "487f4f") if bush
                                      else ("266325", "4a8f28", "55ab2d"))]
    # Shoots have distinct roots, branch heights and lean. Smaller plants put
    # out shorter leaflets; the tallest shoot carries its own terminal leaf.
    shoots = [(4, 3, 5, -1), (8, 8, 0, -1), (12, 11, 3, 1)]
    for index, (root, tip, lower, direction) in enumerate(shoots):
        end = max(1, height-1-lower)
        size = min(len(LEAVES[kind]), 2+stage, end+1)
        crown = LEAF_TIPS[kind][index] if kind in LEAF_TIPS and stage >= 2 else None
        joint = end - (len(crown) if crown else size) + 1
        middle = joint//2
        plant.line([(root, 0), (root, middle), (tip, joint)], colors[0])
        if crown:
            left = tip - crown[-1].index("1")
            for dy, row in enumerate(crown):
                for dx, digit in enumerate(row):
                    if digit != ".":
                        plant.draw.point((left+dx, 31-end+dy), colors[int(digit)])
        else:
            leaf(plant, kind, tip, joint, direction, size, colors)
        for k, side in [(middle, -direction), (max(0,joint-4), direction)]:
            if k < 2:
                continue
            trunk_x = root if k <= middle else round(root+(tip-root)*(k-middle)/(joint-middle))
            branch_x = trunk_x+side
            plant.line([(trunk_x, k), (branch_x, k+1)], colors[1])
            leaf(plant, kind, branch_x, k+1, side, max(2,size-1), colors)
    if bush and stage:
        # Native-sized clumps around branch joints soften the upper crown.
        plant.patch((6,0,10,3), 5, height-6, True)
        plant.patch((9,0,12,4), 10, height-8)
        if stage == 3:
            plant.patch((7,4,9,6), 7, height-6)
            plant.patch((7,4,9,6), 11, height-9, True)
    plant.stamp(plant.source, 0, 0)


def vine(plant, attached):
    if attached:
        # Keep the contact face and its elbow within the neighboring block's
        # 0..16 height interval. The model samples only columns 0..8.
        plant.patch((7,10,9,16), 7, 0)
        plant.patch((7,11,9,16), 7, 5)
        plant.patch((0,6,9,12), 0, 8)
    else:
        plant.stamp(plant.source, 0, 0)
        plant.line([(7,9), (8,13), (8,17), (7,19)], plant.ink("909090"))
        plant.line([(8,11), (9,14), (9,17)], plant.ink("727272"))
        plant.patch((5,5,9,9), 6, 14)
        plant.patch((6,1,9,7), 6, 18)


def generate(client_jar, destination):
    destination.mkdir(parents=True, exist_ok=True)
    with ZipFile(client_jar) as jar:
        def read(name):
            data = jar.read(f"assets/minecraft/textures/block/{name}.png")
            return Plant(Image.open(BytesIO(data)).convert("RGBA"))

        for kind, heights in HEIGHTS.items():
            for stage, height in enumerate(heights):
                name = f"{kind}_stage{stage}"
                plant = read(name)
                if kind == "wheat":
                    wheat(plant, stage, height)
                else:
                    foliage(plant, kind, stage, height)
                plant.image.save(destination / f"{name}.png")
        for kind in ("melon", "pumpkin"):
            for attached in (False, True):
                name = ("attached_" if attached else "") + kind + "_stem"
                plant = read(name)
                vine(plant, attached)
                plant.image.save(destination / f"{name}.png")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("client_jar", type=Path, help="Minecraft 26.3 client JAR containing the vanilla assets")
    parser.add_argument("--output", type=Path, default=OUTPUT)
    args = parser.parse_args()
    generate(args.client_jar, args.output)
