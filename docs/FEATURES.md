# Current Features

This page describes gameplay features currently present in WildWays. Planned work remains in [ROADMAP.md](ROADMAP.md).

## Equipment and creative inventory

- Gold progression modifies the existing Minecraft Golden Sword, Pickaxe, Axe, Shovel and Hoe rather than registering an extra equipment set. The vanilla tools have 400 durability, mining speed 7 on their effective blocks (between iron and diamond), the gold progression tier's damage/attack speed, and enchantability 20. Gold Refinement produces those vanilla items, which can be refined into Diamond or Volcanite; repairs still use Gold Ingots. The vanilla Golden Spear and gold armor also retain their existing Wildways adjustments.
- Both equipment tabs group by material, including the vanilla equipment. After Iron, the order is Quartz, Amethyst, Gold, Diamond, Volcanite, Netherite. Tools use shovel/pickaxe/axe/hoe groups. Combat keeps each material's sword, spear, axe and complete helmet/chestplate/leggings/boots set together, followed by general combat items. Refinement templates appear in Ingredients immediately before the Netherite Upgrade template.
- Refinement tooltips name the compatible input equipment and state that no extra material is needed and the refinement is consumed. At the Smithing Table, the addition slot stays empty and has no misleading material icon. Quartz, Amethyst and Gold refine Iron; Diamond and Volcanite refine Quartz, Amethyst or Gold equipment.
- Diamond equipment made with the vanilla patterns has standard durability and agility. Equipment made from Quartz keeps 25% more durability through Diamond or Volcanite and Netherite. Equipment made from Amethyst keeps its mobility and speed bonuses.
- The Gold-to-Diamond route reaches vanilla Diamond and Netherite protection and tool strength. Each reduction for missing Gold heritage or upgrading Volcanite to Netherite costs 0.5 armor toughness per piece, 0.5 mining speed on effective blocks, and 10% base attack damage for tools other than swords, axes and hoes.
- Stone, Copper and Iron axes deal 7, 7.5 and 8 damage. Without Gold heritage, Diamond swords and axes deal 6.5 and 8.5, Volcanite deals 6 and 8, and Netherite upgraded from Volcanite deals 6.5 and 8.5. With Gold heritage, Volcanite swords and axes deal 6.5 and 8.5.
- Quartz, Amethyst and Gold tools have iron-tier harvest requirements. Copper pickaxes, axes, shovels, hoes and swords have 50 durability. Copper pickaxes, axes, shovels and hoes get vanilla Gold mining speed (12) on their effective blocks. Copper swords use the vanilla sword rules, including their cobweb and bamboo speeds.
- Hoes deal 1 base attack damage across all materials and heritage paths.
- Full Gold sets give 18 armor points. Full Iron sets give 15. Both have zero toughness. Gold heritage on worn armor counts as Gold armor for ordinary Piglin neutrality. Vanilla chest loot keeps each rolled Gold armor piece or tool at a 50% rate. Natural Gold armor rolls on mobs are halved. Piglins, Piglin Brutes and Zombified Piglins receive the Copper equivalent of a rolled Gold weapon half the time. Full Volcanite sets give 19 armor points, including 3 from the boots. Volcanite sets have 4 toughness with Gold heritage and 2 without it. Diamond sets have 8 or 6 toughness respectively. The Netherite sets reach 12 or 10 toughness via Diamond and 10 or 8 via Volcanite. Volcanite armor adds 0.20 blocks of interaction reach per piece and held Volcanite tools add 0.25. Both bonuses carry over to Netherite. Each Amethyst armor piece adds 0.003 to movement speed, including on upgraded pieces with Amethyst heritage.
- Amethyst tools and tools with Amethyst heritage have a base mining speed of 1.5 on ineffective blocks. Efficiency applies to effective blocks as usual.
- All five refinement templates use their supplied custom item sprites. Quartz, Amethyst and Volcanite armor inventory icons overlay the vanilla trim sprites for all eleven vanilla trim materials. Untrimmed armor keeps its normal icon; as in vanilla, the icon indicates trim material color while the worn armor displays the actual trim pattern.

- Armorers, toolsmiths and weaponsmiths sell Amethyst equivalents of their diamond equipment offers. They use the original enchantment rolls and charge 75% of the original emerald base price, including the enchantment surcharge, rounded to the nearest emerald. Existing offers keep their enchantments and stock when converted. Master toolsmiths and weaponsmiths offer the equipment alongside their guaranteed books.

## Exploration and information

- Holding a vanilla compass displays block coordinates and one of the eight cardinal or intercardinal directions in the action bar.
- Holding a clock displays the current overworld day.
- Wandering Trader spawn attempts run 1.5 times as often. Newly generated villages get a 50% chance to start with a Wandering Trader at the town center if there is a safe spot.
- Wandering Traders roll one exploration offer with one use. They choose evenly between a Biome Compass for 20 emeralds and a random explorer map for 12–20 emeralds. If the map search finds no target, they offer the compass. Right-click with a blank compass to select a biome in the current dimension. A successful search permanently binds that compass to the located position. The needle points there, and the action bar displays the current biome and the selected biome.
- Holding a Light Sensor displays the local raw light level. It is crafted with a daylight detector at the top centre, redstone at the centre, copper at the bottom centre, iron ingots in the four corners, and planks at the middle left and right. Its top, sides, and bottom use distinct textures.
- Quarantine Grounds can generate in selected taiga biomes. Their terrain-aware pieces follow local ground, their placed Endermites persist, and hospital-house weathering can convert regular spruce logs into correctly orientated stripped spruce logs.
- Explorer maps connect abandoned camps, mineshafts, spawner dungeons, Trail Ruins, igloos, Pillager Outposts, jungle and desert pyramids, swamp huts, and Ancient Cities. See [structure map sources and testing](TESTING.md#structure-maps).

## Fishing

- Reel in when the bobber dips to start a five-second minigame. Follow the horizontal target with the mouse. Time in green adds full points, yellow adds half, and time outside adds zero. The displayed catch chance averages performance so far, showing 100% for continuous green and 50% for continuous yellow. The final chance uses the full round. Escape or either Shift key lets the catch go. Fish take about 25% less time to bite, averaging 15 seconds without Lure under a clear, unobstructed sky. The reaction window is about 50% longer.
- Craft one bait with a fishing rod to load 16 charges. The output carries the original rod's components. Its tooltip shows the bait and remaining charges. Each bite uses a charge and retains that charge's effect until the catch is resolved. Reeling in early costs zero bait. A new bait reloads the rod or replaces the loaded type.
- Beetroot Dough (wheat and beetroot) shifts up to five percentage points from junk to fish. Its rich fish have gold sparkles and grant 30% more saturation. They restore 1½ hunger icons for raw cod or salmon, 1 for tropical fish, 3½ for cooked cod, and 4 for cooked salmon. Pufferfish are ordinary catches. Candied Bait (spider eye and sugar) gives a three-second round at the normal target speed, makes both target zones 50% wider, and halves the chance of junk. Amethyst Blinker (copper ingot and amethyst shard) doubles the treasure chance in open water. Each bait has a distinct sprite on the rod. The category odds account for Luck of the Sea.

## Farming

- The hoe used to till a plot sets its natural crop growth multiplier. Wood, stone and copper give 0.7×, 0.8× and 0.9×. Iron and existing plots give 1×. Quartz, amethyst and gold give 1.2×, diamond and Volcanite give 1.4×, and netherite gives 1.6×. A different hoe can retill a plot.
- Sniffers find torchflower seeds, pitcher pods and horsetail with equal chances. Torchflowers can be planted and grow in darkness. Ripe torchflowers and potted torchflowers emit light level 9. Pitcher crops and directly placed pitcher plants irrigate a 7 × 7 square of farmland centred one block below the plant.
- Use an empty composter with torchflowers, torchflower seeds, pitcher plants, pitcher pods or horsetail to make compost. These inputs can share a batch. Ordinary compostable inputs make bone meal in a separate batch. Till compost with a hoe to make compost farmland, which uses the same growth multipliers and improves selected harvests. Ripe pitcher crops on compost drop exactly two pods.
- Supported crops next to a mature torchflower or pitcher crop have a 2.5% chance to yield Gold-Ripened planting stock when their last growth step comes from a random tick or bee pollination, or 4% on compost farmland. Planting that stock produces taller crops that keep their level on harvest, including when ripened with bone meal. Gold-Ripened items have a gold tooltip marker and use the same sparkles as rich fish. They stack together. Recipes keep the level when all ingredients that can have a level are Gold-Ripened. Mixed levels still craft the ordinary result.

## Volcanite prototype

- Volcanite is a Nether alternative to diamond equipment. Its ore generates vertically in basalt in newly generated Basalt Deltas, can be placed along any axis like Basalt, and uses separate Volcanite side and end textures. It drops Raw Volcanite, which is processed in a furnace or blast furnace.
- Raw and refined Volcanite each pack into a matching storage block in a 3×3 grid; each block unpacks into nine items and requires an iron-tier pickaxe.
- Six weapons/tools and four armor pieces use Volcanite's progression values, are obtained through Smithing Table refinements, are repaired with refined Volcanite when enchanted with Mending, and can be upgraded to Netherite.
- Bastion Bridge, Hoglin Stable, and Other chests each have a 5% chance for 1-2 refined Volcanite; Treasure chests have a 15% chance. Ore generation rates remain provisional. See [prototype details and testing](VOLCANITE.md).
- Volcanite Ingots also work as an armor-trim material with all eighteen vanilla patterns. A coral-red palette distinguishes the trim from Redstone; Volcanite armor automatically uses a brighter contrast palette. Both worn armor and all 41 vanilla/Wildways armor inventory icons support it, including dyed leather and the Turtle Shell. The two eight-color palette PNGs under `assets/wildways/textures/palettes/trim/` are AI-designed and generated with code; existing vanilla pattern textures are reused. The trim does not grant Volcanite equipment attributes.

## Enchanting prototype

- Enchanted books come from exploration, mobs, trading, fishing, archaeology and crafting. See [Book sources](BOOK_SOURCES.md). General random books remain in temples, Strongholds and Trial Chambers. Specific books come from themed locations and actions, including spawner-dependent dungeon chests and Ocean Monument supply chests.
- Quarantine Grounds' Endermite Nest contains one common enchanted book and a guaranteed Lost Eye.

- Enchanting Tables use a reusable enchanted recipe book, one lapis and a rune that selects the enchantment level. A higher rune can substitute for the matching one without raising the level, bookshelf requirement or XP price above the enchantment's maximum. Mending, Silk Touch, Channeling and Multishot require at least a Golden Rune and cost three levels.
- One universal catalyst halves XP costs, rounded up, for every rune tier and lasts four uses. Books have no displayed levels and cannot be used in an anvil.
- Mending lets one repair material fully restore an item for XP equal to its highest enchantment level, with the four valuable single-level enchantments counting as at least level three; XP orbs no longer repair items. Netherite gear also accepts one Netherite Scrap. Renaming is free. Same-item anvil combinations remain available, with linear prior-work growth and no forty-level cap.
- Librarians buy paper and sell ordinary Bookshelves at novice level. Apprentices sell either a Copper or Iron Rune. Journeymen buy ink sacs and writable books and sell Chiseled Bookshelves for 5 emeralds. Experts sell a Golden Rune for 30 emeralds. Masters sell an Attunement book and a regional enchanted book tied to their villager type. All five runes and the catalyst are craftable. The Volcanite Rune has Shulker Shell and Echo Shard variants using refined Volcanite. See [recipes, rules and test steps](ENCHANTING.md).
- The Eye of Enchanting requires an Attunement book, at least a Copper Rune and one lapis at the new table.

## Spears and material progression

- Quartz and Amethyst Spears refine an Iron Spear at the Smithing Table using the matching refinement template. The vanilla Golden Spear follows the Gold Refinement path and now has 400 durability, 3.5 total jab damage, 1.0 attacks per second and charged-attack values between iron and diamond.
- Quartz Spears have 700 durability and iron-tier attacks. Amethyst Spears have 250 durability and +0.2 attacks per second over iron (about 1.253 attacks per second), with a shorter stab animation.
- Any Quartz, Amethyst or Golden Spear can be refined into Diamond or Volcanite. Diamond and Volcanite Spears upgrade to Netherite with the vanilla template and Netherite Ingot. Upgrades preserve names and enchantments; the existing Amethyst heritage system also preserves the attack-speed bonus on later spear tiers.
- Volcanite Spears have 1,400 durability, 3.7 total jab damage, diamond-style charged attacks and an extra 0.25 blocks of attack reach (4.75 survival / 6.75 creative). Their minimum range remains two blocks. They also inherit Volcanite's block-reach and dropped-item explosion-resistance traits.
- All new spears support vanilla spear attacks, Lunge and normal weapon/durability enchantments, and repair with their matching material. Netherite Spears also accept Netherite Scrap in the Mending anvil path.
- Quartz, Amethyst and Volcanite Spears use the supplied custom textures, with separate inventory and held models: a 16x16 `<material>_spear.png` and a 32x32 `<material>_spear_in_hand.png` under `assets/wildways/textures/item/`. Quartz and Amethyst armor use the supplied custom inventory icons and worn textures for humanoid, leggings and baby layers.

## Fletching Table and arrows

- The Fletching Table has a dedicated crafting screen with a feather placeholder and a result slot. Feather, stick, and flint craft five arrows; one arrow and four glowstone dust craft two spectral arrows.
- Arrow conversion recipes create 1–8 tipped arrows from regular or splash potions, or 1–64 from lingering potions. Turtle scutes convert up to 8 arrows, phantom membranes up to 8, and TNT up to 4.
- Turtle Arrows have 50% increased base damage.
- Range Arrows fly 50% faster while retaining normal arrow damage.
- Explosive Arrows create a small block-breaking explosion with reduced entity damage and respect normal mob-griefing behaviour.

## Endermites and building

- Endermites no longer use vanilla's fixed despawn timer. Quarantine Grounds generate on a 46-chunk grid in new terrain, and their template-spawned Endermites persist. The optional secret nest contains a Lost Eye, five to eight supply rolls, and a 50% chance of one common enchanted book.
- Endermites drop Endermite Shells, which support the Unease brewing path and Endermite-themed recipes.
- Four Endermite Bricks are crafted from four Stone Bricks and one Endermite Shell. They are available as full blocks, slabs, stairs, and walls, with stonecutter recipes for each shape.
- The Endermite Nest is crafted from eight Endermite Shells surrounding a chest. It is a waterloggable, portable twelve-slot container with a static side texture and a distinct open top. Its [three editable textures](ENDERMITE_NEST_TEXTURES.md) are each 12 x 12 pixels. Picking up an Endermite Shell unlocks the recipe. A comparator reads the nest's fullness. A stack of Eyes of Ender transforms at once after about ten minutes on average. All WildWays portal eyes and their intermediate forms stack to 64.

## End progression

- End Portal Frames generate empty and no longer accept vanilla Eyes of Ender.
- Opening an End Portal requires any twelve of the fourteen WildWays portal eye types. Each eye in the ring must be different.
- Left-clicking a filled End Portal Frame returns its stored eye and closes its portal if it was already open.
- Eyes are found through snowy villages, igloos, Trail Ruins archaeology, Piglin Brutes, Creakings, crafting, enchanting, Evokers, active Conduits, and Endermite Nests. Each of the two Jungle Pyramid chests independently has a 50% chance to contain one Eye of the Tiger. Each trap dispenser independently loads one arrow type: Arrows of Poison, Turtle Arrows, or Explosive Arrows, with equal odds.
- The Eye of Ice is guaranteed in igloo chests and has a 10% chance in snowy-village house chests. Piglin Brutes have a one-in-three chance to drop the Eye of the Brute, and each Creaking has a 5% chance to drop one Eye of the Creaking when successfully hit, limited to one eye per Creaking.
- The Eye of Storm is crafted with an Eye of Ender in the centre, Breeze Rods in the corners, and Wind Charges on the remaining sides. The Eye of Darkness uses an Eye of Ender with four Echo Shards; the Eye of Enchanting uses an Eye of Ender with four Amethyst Shards in the corners and four Lapis Lazuli on the sides, then must be enchanted before it can activate an End Portal Frame.
- The Lost Eye is found through common Trail Ruins suspicious-gravel archaeology with a 2/47 chance or in the secret bunker chest at Quarantine Grounds. An Eye of Ender in range of an active Conduit transforms into an Eye of Water when it is in water or rain. Dropping an Eye of Ender near an available Evoker transforms it into an Eye of the Illagers after a short casting warm-up.
- The Eye of Brewing chain is performed in a Brewing Stand: Eye of Ender with Nether Wart, Awkward Eye with Phantom Membrane, then Thick Eye with a Ghast Tear.
- Drop an Eye of Ender into the first four water source blocks above Potent Sulfur to obtain an Eye of Sulfur. Craft an Eye of Volcanite with an Eye of Ender in the centre and four Volcanite Ingots directly above, below, left, and right. Drop it into fire to create the portal-ready Attuned Eye of Volcanite.
- WildWays crafting recipes unlock on finding one matching main material. Enchanted-book conversions unlock with their specific source book or a themed secondary material. See [Recipe book](RECIPE_BOOK.md) for the complete unlock rules and checks.

## Wither skulls

- A newly generated Ancient City has a one-in-three chance to replace one of its placed Skeleton Skulls with a Sculk-Covered Wither Skull. The city needs to generate a piece containing a Skeleton Skull for the replacement to happen.
- A Treasure Bastion replaces exactly one Gold Block in the central treasure room with a Gold-Adorned Wither Skull. Bridge, Hoglin Stables and Housing bastions roll a 12.5% chance for each eligible Gold Block and keep at most two replacements per bastion. The 16 Gold Blocks in the bridge piece are excluded.
- On the usual soul sand or soul soil T, place one regular Wither Skeleton Skull and one of each variant in any order. Three regular Wither Skeleton Skulls also summon the Wither.
- Both variants use the vanilla Wither Skeleton texture by default. Custom skull textures can be added under `assets/wildways/textures/entity/skull/` as `sculk_covered_wither_skull.png` and `gold_adorned_wither_skull.png`.

## Wither combat

- The Wither's spawn explosion can break Obsidian and Crying Obsidian when mob griefing is enabled. If its head is inside a Wither-immune or unbreakable block, the blast can originate lower in its body to reach the blocks underneath. Bedrock, Reinforced Deepslate and End Portal blocks are protected.
- Above half health, the Wither announces its dive with a low sound and blue flames for 0.75 seconds. It creates a TNT-strength explosion on impact, then stays low for one second with a distinctive groan. The impact explosion follows the mob griefing rule for block damage.

## Potions and effects

- Normal, splash, and lingering potions stack to eight.
- Brewing an Awkward Potion with an Endermite Shell creates Potion of Unease; glowstone upgrades it to Strong Unease. Unease lasts three minutes and has a 10% Endermite-spawn chance when the affected player breaks a solid block; Strong Unease lasts 90 seconds and has a 20% chance. Uneasy creepers use the same chance for each solid block damaged by their explosions.
- Popped Chorus Fruit upgrades selected strong or long vanilla potions into Supreme variants: Swiftness, Leaping, Strength, Healing, Regeneration, Fire Resistance, Water Breathing, Night Vision, Invisibility, and Slow Falling. The same ingredient produces Fatal Slowness, Harming, Poison, and Weakness variants from their corresponding vanilla potions. Every custom potion tier is available as a regular, splash, lingering, and tipped potion.

| Upgrade | Effects |
| --- | --- |
| Supreme Swiftness / Leaping | Speed IV or Jump Boost IV for 30 seconds; Hunger II for 30 seconds |
| Supreme Strength | Strength III for 30 seconds; Blindness I for 10 seconds |
| Supreme Healing | Instant Health III; Slowness II for 30 seconds |
| Supreme Regeneration | Regeneration III for 20 seconds; Weakness I for 30 seconds |
| Supreme Fire Resistance | Special fire resistance for 8 minutes; Hunger II for 30 seconds |
| Supreme Water Breathing | Water Breathing for 8 minutes; Conduit Power for 60 seconds; Nausea I for 10 seconds |
| Supreme Night Vision | Special night vision and Glowing I for 3 minutes; Nausea I for 10 seconds |
| Supreme Invisibility | Special invisibility for 8 minutes; Blindness I for 30 seconds |
| Supreme Slow Falling | Special slow falling for 4 minutes; Levitation I for 10 seconds |
| Fatal Slowness | Slowness V for 30 seconds; Invisibility I for 10 seconds |
| Fatal Harming | Instant Damage III; Speed II for 30 seconds |
| Fatal Poison | Poison III for 10 seconds; Strength I for 30 seconds |
| Fatal Weakness | Weakness III and Resistance I for 30 seconds |

- Special Supreme effects add behaviour beyond their potion entries: fire resistance immediately extinguishes the user, prevents fire damage, and increases lava-swimming speed; night vision makes nearby living entities glow within 15 blocks; invisibility has no particles and halves normal visibility; slow falling prevents fall damage and slightly accelerates mid-air movement.

## Redstone and utility blocks

- The Light Sensor outputs a redstone signal from 0 to 15 based on the raw light level directly above it and updates once per second.
