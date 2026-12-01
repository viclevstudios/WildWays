"""Draw WildWays' four original 16 × 16 horsetail sprites with Pillow."""

from pathlib import Path

from PIL import Image, ImageDraw


OUTPUT = (
    Path(__file__).resolve().parents[1]
    / "src/main/resources/assets/wildways/textures/block"
)

DARK = "#2d4934"
GREEN = "#487442"
LEAF = "#678c4c"
LIGHT = "#8eaa5e"
NODE = "#3b5637"
CONE = "#977647"
CONE_LIGHT = "#c3a36a"

# Each shoot specifies its column, height, branch-node heights and cone.
# Shorter shoots sit behind the main shoot where their branches cross.
STAGES = (
    ((8, 4, (), False),),
    ((6, 4, (), False), (9, 7, (3,), False)),
    ((5, 6, (2,), False), (11, 8, (3, 5), False), (8, 11, (3, 6, 8), False)),
    ((4, 8, (2, 5), False), (11, 10, (3, 6), False), (8, 14, (3, 6, 9), True)),
)


def draw_shoot(draw, x, height, nodes, cone):
    tip = 16 - height
    for row in range(tip, 16):
        draw.point((x, row), fill=LIGHT if row <= tip+1 else LEAF)
        if row > tip:
            draw.point((x + 1, row), fill=DARK if row >= 14 else GREEN)

    for index, node in enumerate(nodes):
        row = 15 - node
        reach = 2 if node == nodes[-1] else 3
        left = min(x, reach + index % 2)
        right = min(14 - x, reach + (index + 1) % 2)
        # A whorl fans out from one joint, with darker needles behind.
        draw.line(((x, row), (x - 1, row), (x - left, row - 1)), fill=GREEN)
        draw.line(((x + 1, row), (x + 2, row), (x + 1 + right, row - 1)), fill=GREEN)
        draw.point((x - left, row - 1), fill=LEAF)
        draw.point((x + 1 + right, row - 1), fill=LEAF)
        if reach > 2:
            draw.line(((x, row), (x - 1, row + 1), (x - 2, row + 1)), fill=DARK)
            draw.point((x + 2, row + 1), fill=GREEN)
        draw.point((x, row), fill=NODE)
        draw.point((x + 1, row), fill=DARK)
        draw.point((x, row - 1), fill=LIGHT)

    if cone:
        draw.point((x, tip), fill=CONE)
        draw.point((x + 1, tip + 1), fill=CONE)
        draw.point((x, tip + 1), fill=CONE_LIGHT)
        draw.point((x, tip + 2), fill=CONE)
        draw.point((x, tip + 3), fill=NODE)


def generate():
    for age, shoots in enumerate(STAGES):
        image = Image.new("RGBA", (16, 16))
        draw = ImageDraw.Draw(image)
        for shoot in shoots:
            draw_shoot(draw, *shoot)
        image.save(OUTPUT / f"horsetail_stage{age}.png")


if __name__ == "__main__":
    generate()
