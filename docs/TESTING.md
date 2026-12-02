# Testing

WildWays is a Fabric mod targeting Minecraft 26.3 and Java 25. Use the Gradle wrapper for all checks.

## Required Tools

- JDK 25
- Windows: `gradlew.bat`
- Fabric/Loom dependencies resolved through Gradle

Check the local Java version with:

```powershell
java -version
javac -version
```

## Build Check

Run from the project root:

```powershell
.\gradlew.bat build
```

This should compile the mod, process resources, validate mixins through Loom tasks, and produce jars under `build/libs/`.

## Server Integration Tests

Run `.\gradlew.bat runGameTest` for the Fabric test server. This uses a separate test mod and run directory. The test classes are excluded from the distributable mod JAR. Tests cover enchanting and anvil transactions, librarian offers, compost batches, crop drops and level-two recipes. Compilation alone does not validate gameplay behavior or mixin invocation targets.

### Farming playtest

- Plant a torchflower seed on farmland in an enclosed dark room and let it grow without bone meal. The mature flower should light up the room.
- Fill one composter with ordinary seeds and another with torchflower seeds, pitcher pods and other Sniffer plants. Try inserting the other type by hand and with a hopper. The finished batches should yield bone meal and compost respectively.
- Plant horsetail (`/give @s wildways:horsetail`) and compare its four sprites at ages 0–3. As with beetroot, one dose of bone meal can advance it by at most one age. Harvest one before age 3 and another at age 3 on compost farmland. The early harvest should return one horsetail, and the mature harvest should give two to four before Fortune. Add horsetail to an empty composter until it gains a layer and finish the batch with other Sniffer plants to collect compost.
- Till dirt and compost with different hoes and compare crops in equally lit, watered rows. Verify that a planted pitcher pod and a pitcher plant placed on dirt both hydrate nearby farmland up to three horizontal blocks away when their supports are level with the farmland. Check that mature and potted torchflowers emit light.
- Grow several rows of crops directly beside mature torchflowers or pitcher crops. Harvest them until a level-two seed appears, then replant and check that the next harvest keeps the level. Craft bread from three level-two wheat, then replace one with normal wheat. Try the same distinction in an automated Crafter.
- Let one row next to a mature torchflower ripen naturally and finish another with bone meal. Only the naturally ripened row can yield the first Gold-Ripened seeds. Plant one of those seeds, ripen it with bone meal and check that its harvest is Gold-Ripened.
- Harvest a ripe pitcher crop on compost with and without Fortune and count two pods in either case. Grow a melon from level-two seeds on compost, harvest the fruit with Silk Touch and check that the placed block, slices and crafted seeds retain level two.
- Compare ordinary and Gold-Ripened wheat, carrots, potatoes, beetroots and sweet berry bushes at every age. The Gold-Ripened foliage should develop extra leaves and stems, reach approximately 1.5 blocks when mature, and have crisp pixels without stretched leaves. Grow Gold-Ripened melon and pumpkin stems through all eight ages, then let them attach fruit in each horizontal direction. Check that the stalk stays planted and the bent stem connects toward the fruit. Compare the gold item sparkles with rich fish. The placed melon and pumpkin blocks should retain their vanilla appearance.

Use these commands to give yourself Gold-Ripened planting stock. For crops that double as food, set the food component to the same values as the harvest so the stacks can merge.

```mcfunction
/give @s minecraft:wheat_seeds[wildways:level_two_crop={}] 16
/give @s minecraft:beetroot_seeds[wildways:level_two_crop={}] 16
/give @s minecraft:melon_seeds[wildways:level_two_crop={}] 16
/give @s minecraft:pumpkin_seeds[wildways:level_two_crop={}] 16
/give @s minecraft:carrot[wildways:level_two_crop={},minecraft:food={nutrition:4,saturation:5.0}] 16
/give @s minecraft:potato[wildways:level_two_crop={},minecraft:food={nutrition:2,saturation:1.0}] 16
/give @s minecraft:sweet_berries[wildways:level_two_crop={},minecraft:food={nutrition:3,saturation:1.0}] 16
```

Gold-Ripened world models live in `assets/wildways/models/block/gold_ripened/` and use the 28 custom PNGs in `assets/wildways/textures/block/gold_ripened/`. The sprites are 16 × 32 pixels: the top eight rows are transparent padding, and the bottom 24 rows provide the plant area. Full-height models map vertical UVs 4–16 onto 24 model units, preserving the original pixel density. Younger melon and pumpkin stems sample a tip-aligned three-pixel increment per age from their shared straight-stem sprite. Attached stems use a separate bent sprite. See [Gold-Ripened texture notes](GOLD_RIPENED_TEXTURES.md) for asset provenance and editing conventions.

## Structure Maps

Use a default Overworld with structures enabled. Vanilla abandoned camps generate in new terrain. Previously unopened containers can use the updated loot tables after upgrading a world.

| Destination | In-game check |
| --- | --- |
| Mineshaft | Open a spawner-dungeon chest (25% when a target is found) or the secret chest in a vanilla abandoned camp (vanilla loot). |
| Spawner dungeon | Load chunks around a dungeon, then check unopened abandoned camp chests or mineshaft chest minecarts in the same area. Each has a 25% roll and needs a known dungeon within 1,024 blocks. Check the marker against the spawner's X and Z coordinates. |
| Trail Ruins | Open an anchor chest in Quarantine Grounds (1 in 3 when a target is found). |
| Igloo | Open unopened snowy village house chests (30% when a target is found). |
| Pillager Outpost | Kill the banner captain of a newly spawned patrol with an outpost in the area. Compare it with an ordinary patrol member and a captain spawned at an outpost. |
| Jungle Pyramid and Swamp Hut | Fish in open water in a jungle biome or a regular swamp and complete the minigame. Approximately one in seven treasure catches in each eligible biome becomes its map when the search succeeds. Check with and without bait. |
| Desert Pyramid | Brush suspicious sand at a desert well near a pyramid (25% per block when a target is found). Protection books have a separate 10% chance. |
| Ancient City | Open Trial Chambers supply chests (25% when a target is found). |

Hold each map to see its marker, then clone it with an empty map in a crafting grid. For a repeatable loot check near a target, run `/loot give @s loot minecraft:chests/trial_chambers/supply` or substitute another chest's loot-table ID.

## Client Smoke Test

For gameplay or client-visible changes, run:

```powershell
.\gradlew.bat runClient
```

Suggested smoke checks:

- Minecraft starts without crashing.
- The WildWays mod appears in the loaded mod list.
- A new single-player world can be created.
- The changed feature behaves as expected in survival-like conditions.
- Logs do not show mixin, registry, or missing-resource errors.

### Current Feature Checks

#### Quest guide

1. Join a new world and check for a WildWays Quest Book in your inventory and its recipe in a crafting table's recipe book. Rejoin, then die and respawn. Each player receives one starter copy on their first join, including when they first join an existing world after installing WildWays.
2. Drop the book and craft a replacement. Put a book in the center, four iron ingots in the corners and any four leaf blocks on the remaining sides. Mix leaf types to verify that the recipe accepts them.
3. Open the book and choose Tails of a Parasite. Kill an Endermite before visiting Quarantine Grounds and check that its branch turns green independently. Use `/locate structure wildways:quarantine_grounds` to find naturally generated grounds and walk inside. Reopen the book and check the discovery quest.
4. Collect a shell and craft both an Endermite Nest and Endermite Bricks. Pack an item in a placed nest, break it and collect it to complete Packed Nest. In a placed nest, leave an Eye of Ender until it transforms, then take out the result to complete Endermite Eye. Reopen the guide to inspect each link.
5. Brew and remove a regular Potion of Unease from the brewing stand. Reopen the book and check that the parasite quest is complete. Upgrade it with glowstone dust and take the stronger potion to complete Level II in Brewing. Save and reopen the world to check persistence. With a second player, verify that the same book opens their own progress.

Quest links only describe the suggested order. Add a quest to `QuestGuide.GROUPS`, use its `parent` for the visual connection and provide its title and description in the language files. Use a displayless advancement in `data/wildways/advancement/quests` for new criteria, or point to an existing advancement. Each requirement group counts as one step.

Open The Story of a Collector and hover over each eye for its name. Collect the unprepared and prepared Volcanite and Enchanting eyes separately. Collect the Awkward, Thick and Brewing eyes one at a time. Check that each stage has its own quest. Put the Quest Book in a chest and click a completed quest's chat message to open it. Look for the Eye of the Tiger in an unopened Jungle Pyramid chest and brush common suspicious gravel in Trail Ruins for the Lost Eye. Carry eleven different eyes and then add a twelfth in a Shulker Box or Endermite Nest. Reopen the guide to check the collection quest. Fill an End Portal with twelve different portal-ready eyes and confirm the portal quest completes for the player who inserts the final eye.

In a disposable world, use `/locate structure minecraft:jungle_pyramid` to find fresh temples. Open both chests in several temples and check that each can contain one Eye of the Tiger alongside normal loot. In creative mode, fly over the tripwires and open both dispensers. Each dispenser should contain only one of the three special arrow types. Switch to survival and trip a wire to verify the trap fires its loaded arrow type.

In Brewing, stack eight identical potions in one inventory slot. Brew Strength II and Slowness IV with glowstone, then use popped chorus fruit to make Supreme Strength and Fatal Slowness. Drink the Supreme potion and throw the Fatal potion at a mob. At the Fletching Table, take eight tipped arrows made with a regular or splash potion and a separate batch of 64 made with a lingering potion. Reopen the guide after each action to check the corresponding node.

In Equipment, break stone with a copper pickaxe, then craft a Gold Refinement and use it on an iron tool at a Smithing Table. The refinement and upgrade quests should complete at their respective crafting steps. Hit a mob with an amethyst tool and equip all four pieces of amethyst armor. At a Fletching Table, take an arrow made with a turtle scute, phantom membrane or TNT and verify that the matching branch and the general arrow quest are complete.

In Legends of the Lost Arts, craft a rune and use it with lapis and an enchanted book at the enchanting table. Craft a catalyst with a Sculk Catalyst and loose Lapis Lazuli, then use it for an enchantment that would normally cost at least two levels. Apply Efficiency V to a pickaxe using a Volcanite Rune and twenty bookshelves. On the repair branch, obtain an item with Mending and take its repaired result from the anvil after adding a matching repair material. Reopen the guide after taking each result.

#### Other checks

- Cast a fishing rod into water and reel in when the bobber dips. Follow the target and watch the projected catch chance. Continuous green shows 100% from the start, continuous yellow shows 50%, and outside shows 0%. Briefly leave green for yellow, then follow green again and confirm the chance recovers toward 100%. Try this with an ordinary rod and Candied Bait. Confirm the screen closes after five seconds, or three with Candied Bait, and that Escape or either Shift key lets the catch go. Compare several casts with vanilla to check the shorter wait and longer reaction window. Check that successful catches still produce loot, XP and rod wear.
- Craft each bait and combine it with an enchanted, damaged fishing rod. Check the different rod sprites before and after casting. Reel in early and check that the tooltip still reads 16 charges. Wait for a bite and check that it reads 15, including after letting the bite expire or cancelling the round. Confirm that the three-second Candied Bait round uses the wider zones and moves at the same speed as a normal round. Catch fish with Beetroot Dough and compare their sprites and restored hunger with ordinary fish before and after cooking. Check that pufferfish from that bait are ordinary. Compare Amethyst Blinker catches in open water and a confined pond.
- Restart the client for the new Volcanite trim registry entry and ingot component. At a Smithing Table, place an armor-trim template on the left, armor in the middle and one `wildways:volcanite` ingot on the right. Confirm that the preview, result tooltip and inventory icon show Volcanite Material, and that the worn armor uses the selected pattern. Compare Iron, Diamond, Netherite, Quartz, Amethyst, colored Leather armor and Turtle Shells; compare different patterns including Sentry, Silence, Flow and Bolt.
- Compare Redstone and Volcanite trims side by side. Volcanite should have lighter coral/rose highlights. On Volcanite armor, verify the automatically selected red/rose contrast variant in both the inventory and worn layers (including leggings). Existing trims must retain their original colors, and names, enchantments, damage and leather dye must survive trimming. Reapplying an identical material/pattern must give no result. Automated `VolcaniteTrimGameTests` cover all eighteen vanilla patterns, all 41 armor items and the palette ID.

- Reload resources with F3+T. In Ingredients, verify that the five refinement templates have their custom sprites. At a Smithing Table, apply trims to Quartz, Amethyst and Volcanite helmets, chestplates, leggings and boots. Verify that the preview/result and inventory icons show the trim material color, untrimmed copies retain their base sprites, and worn armor retains the selected pattern. Try each of the eleven vanilla trim materials, including Resin; changing the pattern with the same material should keep the same inventory overlay, as in vanilla.

- Reopen the creative inventory after restarting the client. Both equipment tabs must group by material. Tools use shovel/pickaxe/axe/hoe order; Combat must show each material's sword, spear, axe and complete helmet/chestplate/leggings/boots set together, including vanilla equipment. Quartz and Amethyst follow Iron; Volcanite follows Diamond. Refinement templates appear in Ingredients beside the Netherite Upgrade template.
- Hover each refinement and check that it names the correct input tier and says that the refinement is consumed without extra materials. Insert it into a Smithing Table: the middle-slot hint should name the compatible equipment, and the right slot should have no ghost material icon and instruct the player to leave it empty.
- Search for gold tools: only the vanilla Golden Sword/Pickaxe/Axe/Shovel/Hoe should appear, with 400 durability and the updated combat/mining stats. Refine an Iron tool with Gold Refinement and verify that its advanced tooltip shows a `minecraft:golden_*` ID; then refine it into Diamond or Volcanite. Test a gold tool obtained from loot or a trade as well. No separate `wildways:gold_*` tool items should be registered.
- On Normal difficulty in the Nether, approach a neutral Piglin without armor, with ordinary Gold armor, and with one upgraded piece carrying Gold heritage. Compare with the same piece upgraded from Quartz and test with fresh Piglins in each case. Equip a full set of Gold armor and check `/attribute @s minecraft:armor get` for 18 points. Take off the chestplate and check for 10. Re-equipping it should return the value to 18. Refine Quartz, Amethyst and Gold chestplates into Volcanite and then Netherite. Check the Quartz durability and Amethyst movement bonuses at both tiers. The Gold versions should have 0.5 more toughness per piece than the Quartz and Amethyst versions.
- Mine dirt and stone in survival with an Amethyst pickaxe and a pickaxe upgraded from Amethyst. Compare each with and without Efficiency V. The enchantment should make stone faster and leave dirt at the Amethyst mining speed.
- Mine Diamond Ore and Volcanite Ore with Quartz, Amethyst and Gold pickaxes. All three should yield the ore's drops and leave Obsidian without a drop. Compare Copper tools on suitable and unsuitable blocks, such as a pickaxe on stone versus dirt. The suitable block should mine at vanilla Gold speed. Hold an unenchanted hoe, including one with heritage, and check `/attribute @s minecraft:attack_damage get` for 1 damage.

- Open the trade screen of an expert or master armorer, toolsmith and weaponsmith. Check that their equipment offers sell the Amethyst equivalents and display enchantments. The toolsmith's journeyman Amethyst Hoe is unenchanted and has a base price of 3 emeralds. On an older save, check that a previously unlocked diamond offer keeps its enchantments and stock and uses 75% of its previous emerald base price, rounded to the nearest emerald. Master toolsmiths and weaponsmiths should have both their enchanted equipment and their book.
- Give yourself `/give @s wildways:quartz_spear`, `/give @s wildways:amethyst_spear`, `/give @s wildways:volcanite_spear` and `/give @s minecraft:golden_spear`. Compare their tooltips with Iron and Diamond Spears: Quartz has 700 durability, Amethyst attacks about 0.2 times per second faster than iron, Gold has 400 durability and stats between iron and diamond, and Volcanite has 1,400 durability.
- In survival, compare jabs and held charged attacks on a stationary target. Volcanite reaches 4.75 blocks instead of 4.5, with the same two-block minimum range; Amethyst's jab recovers sooner. Compare range from the same position and avoid moving targets when checking the reach boundary. Check both custom inventory icons and held spear textures/animations for Quartz, Amethyst and Volcanite.
- Craft a Diamond Chestplate and Spear using their vanilla patterns. Compare them to Diamond gear made from Quartz, Amethyst and Gold. Quartz should show 25% more durability with advanced tooltips (F3+H). Amethyst should increase movement speed with the chestplate equipped and attack speed with the spear held. Only the Gold path should match vanilla toughness and attack damage. Upgrade each to Netherite and compare it to the matching Volcanite upgrade. Each Volcanite upgrade should have lower toughness or attack damage and retain its reach bonus.
- At a Smithing Table, refine Iron Spears into Quartz, Amethyst and Gold, then try each of those with Volcanite Refinement. Upgrade Volcanite to Netherite with a Netherite Upgrade template and ingot. Confirm that enchantments and names survive, and that upgraded Amethyst spears retain their speed bonus once. Gold Spears are acquired through Gold Refinement.
- Apply Lunge, Sharpness, Unbreaking and Mending at the enchanting table. Damage each spear and repair it with its matching material in an anvil; Netherite Spears should also accept a Netherite Scrap when enchanted with Mending. Automated `SpearGameTests` cover components, enchantment tags, the complete smithing routes and Amethyst heritage.

- Follow the [Volcanite prototype checks](VOLCANITE.md) for basalt-only, vertically oriented ore generation (including visible air-exposed ore in fresh Basalt Deltas), Basalt-style placement along all three axes, mining tiers, Fortune/Silk Touch, smelting, Volcanite equipment and repairs, Netherite upgrades, and 5%/15% Bastion loot chances.
- Follow the [Enchanting prototype checks](ENCHANTING.md) for the seven rune/catalyst recipes, reusable books, the universal catalyst, shelves, Attunement, Mending, anvil costs and librarian trades. Rune 5 must use refined Volcanite, not copper stairs or Raw Volcanite. Follow the [book-source checks](BOOK_SOURCES.md) for the new exploration, mob, trade and crafting sources.
- Close and reopen an Enchanting Table and an anvil with inputs inside, reload the world, then break each workstation. Check that the inputs persist, render outside the block and drop exactly once when it is broken.

- Hold a compass and verify that the action bar shows `X`, `Y`, `Z`, and the current cardinal or intercardinal direction.
- Hold the clock and Light Sensor in turn and verify their action-bar information.
- Open the offers of several Wandering Traders (use `/summon minecraft:wandering_trader` for a quick check). Each trader should offer either one Biome Compass for 20 emeralds or one filled explorer map for 12–20 emeralds. Reopen the trade screen before buying to check that the offer and price stay fixed, then buy it and check that it stays sold out. Check a journeyman Librarian, including one from an older save. It should buy ink sacs, and any Biome Compass offer should be gone. Check that the old map-and-iron recipe is absent. Hold the compass and right-click to select a biome, then confirm. Turn around and check that the needle follows the target and the action bar shows both biomes. Verify the target survives a relog and cannot be changed. Try an old stack of blank compasses to confirm only one is bound.
- Compare the blank and bound Biome Compass in the hotbar and in hand. The blank compass uses the standard Biome Compass texture. The bound compass uses the custom sprites with a red needle. Turn through a full circle away from the target and check that the needle tracks its direction in the correct order.
- Find several villages in newly generated chunks. Some should have one trader near the town center when first generated. Revisit a village after the trader leaves and check that the village itself does not produce a replacement.
- Open a Fletching Table. Verify the title and feather placeholder, then place a feather, stick, and flint to receive five arrows. Confirm that no placeholder is shown for the stick, flint, or result slots. Test each special-arrow conversion recipe. A Turtle Scute and a Phantom Membrane should each convert at most eight arrows per craft.
- Test Turtle, Range, and Explosive Arrows in a safe world to verify their increased damage, faster flight, and small explosion respectively.
- Open an Endermite Nest with contents and verify its inventory, comparator output, and portable contents. Verify Endermite Brick recipes and shapes.
- Brew Unease and Strong Unease, then test their Endermite-spawning behaviour while mining or around an affected creeper. Check representative Supreme and Fatal potion upgrades with Popped Chorus Fruit.
- In a new area, locate Quarantine Grounds with `/locate structure wildways:quarantine_grounds`. Open several previously unopened containers of each type. Look for supplies and an occasional Trail Ruins Map in the anchor, iron armor in graves, food and bottles in hospital houses, and enchanted iron tools or swords in ruins.
- Generate or locate a new Quarantine Grounds on Normal difficulty. Leave the structure area and return to check that its Endermites remain present and that weathered spruce logs in the hospital houses become stripped spruce logs without changing their horizontal or vertical orientation. Check that an unopened secret nest contains 5–8 supply rolls and up to one common enchanted book, with no Lost Eye. Leave an Eye of Ender in the nest and collect it after it becomes the Eye of the Endermite.
- Place a Light Sensor below changing light levels and verify that its redstone output follows the light above it.
- Locate a newly generated Stronghold and verify that all twelve End Portal Frames are empty. Confirm that a vanilla Eye of Ender cannot be inserted.
- Insert twelve different WildWays eyes in any order, leaving out any two types. Confirm that a duplicate and an unenchanted Eye of Enchanting are rejected, that the portal remains closed at eleven eyes, and that the twelfth opens it. Try including both new eyes and leaving out the Eye of the Tiger and Eye of Enchanting.
- Left-click a filled frame and verify that the exact eye is returned. If the portal was open, verify that the portal blocks disappear and that reinserting the eye opens it again.
- Verify the acquisition paths: guaranteed Eye of Ice in an igloo, roughly 10% in snowy-village chests, roughly one-third Piglin Brute drops, 2/47 Lost Eye weight in common Trail Ruins suspicious gravel, and 5% per accepted Creaking hit with no more than one drop per Creaking.
- Drop an Eye of Ender in water within range of an active Conduit. Check for converging runes and the Conduit chime as the eye changes. Bubbles should continue rising from the spot for about one and a half seconds, even after pickup.
- Drop an Eye of Ender near an idle Evoker. Watch for purple wisps during the warmup and a trail of magic from the Evoker to the eye as the spell completes.
- Drop an Eye of Ender into water directly above Potent Sulfur. Look for sulfur bubbles and a geyser at the water surface shortly after the eye changes. Repeat in ordinary water as a control.
- Craft an Eye of Volcanite by placing four Volcanite Ingots on the sides of a central Eye of Ender. Drop it into fire with two blocks of clearance. Watch for two flame spirals around the eye as it rises, then a flare, smoke, and a firecharge sound as it becomes attuned. Repeat with soul fire for blue flames. Verify that only the attuned form can be inserted.
- Leave Eyes of Ender in separate Endermite Nest slots, including one stack of 64. Verify that each slot transforms at a separate time, averaging about ten minutes, and that the full stack of converted eyes can be removed intact. Opening and closing the nest should never spawn an Endermite.
- Craft the Storm, Darkness, and Eye of Enchanting paths. Brew Eye of Ender + Nether Wart into Awkward Eye, Awkward Eye + Phantom Membrane into Thick Eye, and Thick Eye + Ghast Tear into Eye of Brewing. Enchant the Eye of Enchanting at an Enchanting Table and verify that it receives Attunement and can then be inserted.
- Follow the [recipe-book discovery checks](RECIPE_BOOK.md): a single main material must discover the corresponding recipe, and each enchanted-book conversion must accept either its specific source book or its secondary material independently. An unrelated enchanted book must not discover it. Also verify the new Flame ingredients and both Volcanite cooking times and XP rewards.

### Wither skulls

- In a fresh world, visit newly generated Ancient Cities and Bastion Remnants. Check Skeleton Skull decorations in the cities. In a Treasure Bastion, look for a skull among the central treasure room's Gold Blocks. Check that a Bridge Bastion keeps the 16 Gold Blocks on the bridge and that Bridge, Hoglin Stables and Housing bastions contain at most two replacement skulls each.
- In Survival, break a replacement skull and confirm it drops the matching item. Place it on the floor and on the side of a block, then save and reload the world.
- Use `/give @s wildways:sculk_covered_wither_skull` and `/give @s wildways:gold_adorned_wither_skull` to test the mixed ritual. On a soul sand or soul soil T, try each skull type in the middle with the other two on either side. Summon with three regular skulls as a control.

### Wither combat

- With mob griefing enabled, summon a Wither over an obsidian floor and under a bedrock ceiling low enough for its head to intersect the bedrock. The spawn explosion should break the floor underneath the Wither and leave the ceiling intact. Repeat with mob griefing disabled and verify the blast leaves the blocks intact.
- In an open arena on Normal difficulty, keep a Wither above half health and let it gain height. Move away from the blue flames as soon as you hear the warning. The warning should last 0.75 seconds. Look for the impact explosion, then listen for the Wither's groan during the one-second melee window. Bring the Wither below half health and check that it starts no further dives.

## Dedicated Server Check

For common-code or progression changes, run a server check when feasible:

```powershell
.\gradlew.bat runServer
```

Verify that no client-only classes are loaded on the server.

## Data Generation

The project enables Fabric data generation. When generated resources are introduced, run the appropriate Gradle datagen task and review generated files before committing them.

## Manual Balance Notes

Progression changes need playtesting, not only compilation. When testing a feature, record:

- The intended gameplay problem.
- The route a player is expected to take.
- Any boring or repetitive behavior the change may accidentally encourage.
- Whether the change affects multiplayer pacing.
