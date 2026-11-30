# Gold-Ripened block textures

The 28 PNGs in `src/main/resources/assets/wildways/textures/block/gold_ripened/` cover wheat (8 stages), carrots (4), potatoes (4), beetroots (4), sweet berry bushes (4), and straight and attached stems for melons and pumpkins (2 each). Fruit blocks and item textures are separate and unchanged by this asset set.

## Sprite layout

- Export RGBA PNGs at 16 × 32 pixels with binary transparency. Keep rows 0–7 empty; rows 8–31 hold up to 24 pixels of foliage. The power-of-two canvas supports the existing mipmap levels.
- Anchor each plant at the bottom of its sprite. Earlier stages have shorter silhouettes. Keep individual leaves, branches and wheat heads small rather than scaling the vanilla image vertically.
- Match each species' vanilla block-texture palette. Straight and attached melon/pumpkin stems remain grayscale because the block models apply the vanilla stem tint.
- The shared crop/cross templates use vertical UVs 4–16. Stem growth templates reveal the top 3, 6, 9, …, 24 plant pixels so each age shows the pointed tip. On fruit attachment, the model uses the bottom eight pixels of the stalk and a continuous bent sprite. Its left edge meets the neighboring fruit below the top of the fruit.
- These textures only apply to `wildways_quality=1` block states. Ordinary plants continue to use vanilla assets.

## Regenerating the sprites

Run `python tools/generate_gold_ripened_textures.py <client-jar>` from the repository root with Pillow installed. Supply a Minecraft 26.3 client JAR containing the vanilla block textures. Use `--output <directory>` to generate a comparison set elsewhere.

The generator reads the original sprite for each age. It draws additional shoots behind the vanilla plants, places grain and leaf clusters at their native pixel size, and takes every color from the corresponding source sprite. Attached stems use the vanilla elbow and extend its rooted section to reach the side of the fruit.
