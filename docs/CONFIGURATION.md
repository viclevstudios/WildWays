# WildWays konfigurieren

WildWays erzeugt beim ersten Start `config/wildways.json` im Spielverzeichnis der Instanz. Die Standardwerte entsprechen dem bisherigen WildWays-Spielgefühl. Die Einstellungen werden einmal pro Minecraft-Prozess geladen. Starte nach Änderungen den Client oder den dedizierten Server neu.

Du kannst die erzeugte Datei bearbeiten oder nur die gewünschten Schlüssel eintragen. Fehlende Werte verwenden den Standard. WildWays ignoriert alte Schlüssel, die in der Übersicht fehlen. Für falsche Typen und Zahlen außerhalb des zulässigen Bereichs meldet WildWays den betroffenen Schlüssel im Log und verwendet dessen Standardwert. Eine unlesbare oder ungültige Datei bleibt zur Korrektur erhalten.

```json
{
  "fishing": {
    "minigame": false,
    "waitMultiplier": 1.0,
    "biteWindowMultiplier": 1.0
  },
  "endPortal": {
    "distinctEyes": false
  }
}
```

## Einzelspieler und Multiplayer

- Im Einzelspieler gilt die Datei der lokalen Installation für alle Welten.
- Auf einem dedizierten Server stehen die Gameplay-Werte in der Serverdatei. Den Abschnitt `client` stellen Spieler lokal ein.
- Für gemeinsame Itemwerte und clientseitig vorhergesagte Aktionen verteile die geänderten Werte von `equipment`, `volcanite.toolDurability`, `fletching.table`, den drei Ausgabemengen unter `fletching`, `farming.torchflowerLight`, `farming.torchflowerGrowsInDarkness`, `farming.snifferCompost`, `enchanting.bookshelfGaps`, `enchanting.freeAnvilRenames`, `enchanting.relaxedAnvilCosts`, `potions.stackSize`, `travel.boatWaterAcceleration` und `travel.elytraLastPointProtection` auch an die Clients. Diese Werte werden lokal eingelesen.
- Stapel und Ausrüstung behalten ihre gespeicherten Komponenten. Prüfe vorhandene Trankstapel vor dem Absenken des Stapellimits und stark beschädigte Ausrüstung vor dem Absenken ihrer maximalen Haltbarkeit.
- Weltgenerierungsoptionen wirken auf neu generierte Chunks. Ein Loot-Schalter ändert die betreffenden Würfe für noch nicht ausgepackte Beute. Bereits erzeugte Händlerangebote und platzierte Blöcke bleiben im Spielstand.

## Alle Optionen

### `features`

Jeder Schalter hat den Standardwert `true`. Setze ihn auf `false`, um das Feature für diese Installation abzuschalten. Standardmäßig bleiben alle Schalter aktiv.

| Schlüssel | Gesteuertes Feature |
| --- | --- |
| `quartzEquipment` | Quarz-Ausrüstung, Veredelung und zugehörige Rezepte |
| `amethystEquipment` | Amethyst-Ausrüstung, Veredelung, Händlerangebote und Geschenke |
| `goldRefinement` | Gold-Veredelung am Schmiedetisch |
| `diamondRefinement` | Diamant-Veredelung am Schmiedetisch |
| `volcanite` | Erz, Bastionsbeute, Verarbeitung, Ausrüstung und Lagerblöcke |
| `biomeCompass` | Händlerangebot, Biomsuche und Anzeige beim Halten |
| `explorerMaps` | WildWays-Karten als Beute und Handelsangebote |
| `quarantineGrounds` | Natürliche Generierung der Struktur in neuen Chunks |
| `lightSensor` | Rezept, Anzeige und Redstone-Signal |
| `fishingBait` | Köderrezepte, Laden der Angel, Köderverbrauch und Köderwirkung |
| `horsetail` | Schachtelhalm als Schnüfflerfund und Nutzpflanze. |
| `compost` | Neue Kompostchargen und das Anlegen von Kompostäckern |
| `goldRipening` | Natürliche Entstehung goldgereiften Saatguts |
| `runeEnchanting` | Runen, Katalysator, neuer Tisch, WildWays-Buchquellen und Materialreparatur. Schaltet den Vanilla-Verzauberungstisch und Vanilla-Mending wieder frei. |
| `specialArrows` | Spezialpfeile im Bogentisch, Tempelfallen und Spezialwirkung bereits vorhandener Pfeile |
| `endermiteShells` | Endermiten-Schalen als Drop. Nest, Ziegel und Unease benötigen die Schalen. |
| `endermiteNest` | Rezept, neue Platzierung, Endermiten-Spawns beim Öffnen und Augenumwandlung. Bestehende Nester bleiben zum Entnehmen ihres Inhalts zugänglich. |
| `endermiteBricks` | Rezepte und neue Platzierung der Ziegel und ihrer Varianten |
| `endProgression` | WildWays-Portalaugen, ihre Herstellung und Umwandlung sowie die Portalregeln. Vanilla-Enderaugen öffnen das Portal wieder. |
| `witherSkulls` | Generierung und gemischter Beschwörungsweg der Wither-Schädelvarianten |
| `unease` | Braurezepte und Unease-Effekt |
| `supremePotions` | Braurezepte und Wirkung für Supreme-Tränke |
| `fatalPotions` | Braurezepte und Wirkung für Fatal-Tränke |
| `workstationStorage` | Speichern von Eingaben im Amboss und im Runentisch. Beim Schließen gehen Eingaben zurück ins Inventar oder fallen zu Boden. |

### `client`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `compassHud` | `true` | Boolean | Zeigt Koordinaten und Blickrichtung beim Halten eines normalen Kompasses. | Client-HUD |
| `clockHud` | `true` | Boolean | Zeigt die Tagesnummer beim Halten einer Uhr. | Client-HUD |
| `lightSensorHud` | `true` | Boolean | Zeigt die Helligkeit beim Halten des Lichtsensors. | Client-HUD |

### `equipment`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `goldToolsAndSpear` | `true` | Boolean | Aktiviert die WildWays-Werte für Vanilla-Goldwerkzeuge und den Goldspeer. | Fabric-Itemkomponenten |
| `goldArmor` | `true` | Boolean | Aktiviert die Änderungen an Rüstungsschutz und Haltbarkeit von Vanilla-Goldrüstung. | ItemStack-Mixin |
| `copperTools` | `true` | Boolean | Aktiviert die schnellere Abbaugeschwindigkeit und angepasste Haltbarkeit der Vanilla-Kupferwerkzeuge. | ItemStack-Mixin |
| `quartzToolDurability` | `700` | `1`–`10000` | Haltbarkeit direkt registrierter Quarzwerkzeuge und Quarzspeere. | Item-Registrierung |
| `amethystToolDurability` | `250` | `1`–`10000` | Haltbarkeit direkt registrierter Amethystwerkzeuge und Amethystspeere. | Item-Registrierung |
| `quartzHeritageMultiplier` | `1.25` | `1`–`3` | Haltbarkeitsfaktor für Quarzerbe bei Diamant-, Volcanite- und Netherit-Veredelungen. | Smithing-Mixin und Ausrüstungskomponenten |

### `exploration`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `structureMapLoot` | `true` | Boolean | Schaltet die durch Fabric hinzugefügten Entdeckerkarten in Kisten, bei Plünderern, beim Angeln und in Wüstenbrunnen. | Fabric-Loot-Event |
| `traderExplorationOffers` | `true` | Boolean | Schaltet das Karten- oder Biomkompass-Angebot bei neuen Handelsangeboten. | Fabric-Handelsinteraktion |
| `villageTrader` | `true` | Boolean | Aktiviert den 50-%-Wurf für einen Händler im Zentrum neu generierter Dörfer. | Weltgenerierungs-Mixin |

### `fishing`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `minigame` | `true` | Boolean | Startet beim Biss das Minispiel. Bei `false` holt man den Fang direkt ein. Köder wirken weiter. | Fabric-Iteminteraktion |
| `waitMultiplier` | `0.75` | `0.25`–`4` | Multipliziert Warte- und Annäherungszeit. | Angel-Mixin |
| `biteWindowMultiplier` | `1.5` | `0.25`–`4` | Multipliziert das Zeitfenster zum Einholen nach dem Biss. | Angel-Mixin |
| `baitEffects` | `true` | Boolean | Aktiviert Verbrauch und Effekte geladener Köder. Bei `false` behält die Angel ihre Ladungen und Fänge werden ohne Köder gewertet. | Köderverbrauch am Server |

### `farming`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `hoeGrowthBonuses` | `true` | Boolean | Wendet die gespeicherten Wachstumsfaktoren der Hacken an. Bei `false` beträgt der Faktor für alle Böden 1. | Wachstums-Mixins |
| `goldRipeningChance` | `0.025` | `0`–`1` | Chance auf goldgereiftes Saatgut auf normalem Ackerboden neben einer reifen Schnüfflerpflanze. | Ernte-Logik im Random Tick und bei Bienen |
| `compostGoldRipeningChance` | `0.04` | `0`–`1` | Entsprechende Chance auf Kompostacker. Mit beiden Chancen auf `0` entsteht bei der natürlichen Reifung kein neues goldgereiftes Saatgut. | Ernte-Logik im Random Tick und bei Bienen |
| `pitcherIrrigation` | `true` | Boolean | Aktiviert die Bewässerung durch Kannenpflanzen. | Ackerboden-Mixin |
| `torchflowerGrowsInDarkness` | `true` | Boolean | Erlaubt Fackellilien, im Dunkeln zu wachsen und stehen zu bleiben. | Fackellilien-Mixin |
| `torchflowerLight` | `9` | `0`–`15` | Lichtstufe von reifen und eingetopften Fackellilien. | Blockzustand beim Start |
| `snifferCompost` | `true` | Boolean | Startet Sonderchargen im Komposter mit Schnüfflerpflanzen. Bereits begonnene Sonderchargen lassen sich abschließen. | Komposter-Mixins |

### `volcanite`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `oreGeneration` | `true` | Boolean | Fügt Volcanite-Erz zur natürlichen Generation in Basaltdeltas hinzu. | Fabric-Biommodifikation |
| `bastionLoot` | `true` | Boolean | Fügt Volcanite-Würfe zu den Vanilla-Bastionskisten hinzu. | Fabric-Loot-Event |
| `toolDurability` | `1400` | `1`–`10000` | Haltbarkeit direkt registrierter Volcanite-Werkzeuge und -Speere. | Item-Registrierung |

### `enchanting`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `shelvesPerTier` | `5` | `0`–`8` | Bücherregale pro Stufe über der ersten. `0` entfernt die Regal-Anforderung. | Servermenü mit synchronisierter Anzeige |
| `bookshelfGaps` | `true` | Boolean | Lässt auch Teilblöcke zwischen Regal und Verzauberungstisch zu. | Regal-Mixin |
| `catalystDiscount` | `0.5` | `0`–`1` | Anteil der gesparten XP-Stufen. Restkosten werden aufgerundet. Der Katalysator wird bei wirksamer Ersparnis beansprucht. | Servermenü mit synchronisierter Anzeige |
| `freeAnvilRenames` | `true` | Boolean | Entfernt die XP-Kosten für reine Umbenennungen und den Namensaufschlag beim Kombinieren. | Amboss-Mixin |
| `relaxedAnvilCosts` | `true` | Boolean | Verwendet lineare Vorarbeitskosten und entfernt das 40-Stufen-Limit. | Amboss-Mixin |
| `trialVaultBookLoot` | `true` | Boolean | Aktiviert die zusätzlichen Bücherwürfe in Trial-Chamber-Tresoren. | Fabric-Loot-Event |
| `bonusBookTrades` | `true` | Boolean | Fügt Wanderhändlern und bestimmten Meisterberufen zusätzliche Bücherangebote hinzu. Bereits erzeugte Angebote bleiben bestehen. | Fabric-Handelsinteraktion |
| `specialMobBookDrops` | `true` | Boolean | Schaltet die zusätzlichen Code-Drops von Büchern bei Zombies mit Speer, Ghasts und bei Überfällen. | Fabric-Loot-/Death-Events und Raid-Mixin |

### `fletching`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `table` | `true` | Boolean | Öffnet das WildWays-Menü am Bogentisch. | Fabric-Blockinteraktion |
| `regularArrowYield` | `5` | `1`–`64` | Anzahl normaler Pfeile je Satz Zutaten im Bogentisch. | Bogentisch-Menü |
| `tippedArrowLimit` | `8` | `1`–`64` | Maximale Anzahl getränkter Pfeile pro normalem oder Wurftrank. | Bogentisch-Menü |
| `lingeringArrowLimit` | `64` | `1`–`64` | Maximale Anzahl getränkter Pfeile pro Verweiltrank. | Bogentisch-Menü |
| `turtleDamageMultiplier` | `1.5` | `0.25`–`5` | Grundschadensfaktor für Schildkrötenpfeile. | Projektil |
| `rangeSpeedMultiplier` | `1.5` | `0.5`–`3` | Startgeschwindigkeitsfaktor für Reichweitenpfeile. Der Grundschaden wird weiterhin gegenläufig skaliert. | Projektil |
| `explosionPower` | `1.5` | `0`–`5` | Stärke der Explosion von Explosivpfeilen. Bei `0` treffen sie als normale Pfeile. | Projektil |

### `endermites`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `persistent` | `true` | Boolean | Entfernt den Vanilla-Despawn-Timer gewöhnlicher Endermiten. | Endermiten-Mixin |
| `nestSpawnChance` | `0.05` | `0`–`1` | Chance auf eine Endermite beim Öffnen eines geschlossenen Nests. | Blockentität |
| `nestEyeAverageTicks` | `12000` | `0`–`1200000` | Mittlere Wartezeit für die Augenumwandlung pro belegtem Slot und geladenem Nest in Ticks. `0` schaltet die Umwandlung aus. | Blockentität |

### `endPortal`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `distinctEyes` | `true` | Boolean | Verlangt zwölf verschiedene WildWays-Augen. Bei `false` dürfen sich die WildWays-Augen wiederholen. | Server-Interaktion und Ringprüfung |
| `creakingEyeChance` | `0.05` | `0`–`1` | Chance auf das Auge bei einem erfolgreichen Treffer auf einen Knarz. Je Knarz fällt höchstens ein Auge. | Knarz-Mixin |

### `wither`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `ancientCitySkulls` | `true` | Boolean | Aktiviert Sculk-Schädel in neuen Ancient Cities. | Struktur-Mixin |
| `bastionSkulls` | `true` | Boolean | Aktiviert goldverzierte Schädel in neuen Bastionen. | Struktur-Mixin |
| `dive` | `true` | Boolean | Aktiviert den Sturzangriff des Withers. | Kampf-Mixin |
| `enhancedSpawnExplosion` | `true` | Boolean | Aktiviert die WildWays-Spawnexplosion mit Obsidianbruch und angepasstem Explosionszentrum. | Kampf-Mixin |

### `potions`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `stackSize` | `8` | `1`–`64` | Stapelgröße normaler, Wurf- und Verweiltränke. `1` entspricht Vanilla. | Item-Konstruktor-Mixins |
| `uneaseSpawnChance` | `0.1` | `0`–`1` | Spawnchance pro geeignetem Block bei Unease I. Die Effektstufe multipliziert sie, maximal auf 100 %. | Fabric-Blockevent und Explosions-Mixin |

### `travel`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `boatWaterAcceleration` | `0.05` | `0.01`–`0.2` | Beschleunigung von Booten im Wasser. `0.04` entspricht Vanilla. | Boot-Mixin |
| `betterHorseBreeding` | `true` | Boolean | Garantiert beim Züchten Pferdewerte mindestens auf Höhe des Elterndurchschnitts. | Zucht-Mixin |
| `elytraLastPointProtection` | `true` | Boolean | Erhält den letzten Elytra-Haltbarkeitspunkt bis zur Landung und sperrt weiteren Raketenschub am Limit. | Elytra- und Feuerwerks-Mixins |
| `elytraRocketDamage` | `5` | `0`–`100` | Zusätzlicher Haltbarkeitsverlust je Raketenschub, begrenzt auf den vorletzten Punkt. | Feuerwerks-Mixin |

### `experience`

| Schlüssel | Standard | Bereich | Effekt | Umsetzung |
| --- | --- | --- | --- | --- |
| `survivalBonuses` | `true` | Boolean | Aktiviert zusätzliche XP für Überlebensaktionen und Ersterfolge. | Fabric-Events, XP-Logik und Fischerei-Mixin |
| `doubleAdvancements` | `true` | Boolean | Verdoppelt vorhandene XP-Belohnungen von Fortschritten. | Fortschritts-Mixin |
| `doubleExperienceBottles` | `true` | Boolean | Verdoppelt XP aus Erfahrungsfläschchen. | Erfahrungsfläschchen-Mixin |

## Was lässt sich abschalten?

Die Feature-Schalter steuern WildWays-Quellen, zugehörige Rezepte und die jeweilige Nutzung. Registrierte IDs bleiben für Spielstände erhalten. Bereits generierte Strukturen, Inventarinhalte und platzierte Blöcke bleiben in der Welt. An einem deaktivierten Nest kannst du gespeicherte Gegenstände weiterhin entnehmen. Brau- und Herstellungsrezepte aus zusätzlichen Datapacks können eigene Inhalte anbieten.

`fishing.minigame` und `fletching.table` schalten Minispiel und Bogentisch-Menü unabhängig von Ködern und Spezialpfeilen. `volcanite.oreGeneration`, `volcanite.bastionLoot`, `exploration.structureMapLoot` und `exploration.traderExplorationOffers` steuern einzelne Bezugsquellen innerhalb der entsprechenden Features.

Das Questbuch übernimmt die verfügbaren Quests vom Server. Es blendet leere Kapitel aus, zählt nur sichtbare Quests und verbindet verbleibende Aufgaben mit ihrem nächsten sichtbaren Vorgänger. Gespeicherter Questfortschritt bleibt beim Wiedereinschalten erhalten. Quest-XP stehen separat in `config/wildways-quests.json`. [Anleitung für Quest-XP](QUEST_GUIDE.md#xp-rewards)

Rune V benötigt Volcanite. Das Nest, Endermiten-Ziegel und Unease benötigen Schalen. Bei aktiviertem End-Umbau bleiben zwölf Rahmen erforderlich. Wenn durch andere Schalter weniger als zwölf Augentypen erhältlich sind, genügt bei der Vielfalt-Regel je ein Auge aller erhältlichen Typen und Wiederholungen für die übrigen Rahmen.

## Mod Menu

Mit Mod Menu für Minecraft 26.3 findest du den Einstellungsbildschirm unter **Mods → WildWays → Konfigurieren**. **Speichern** schreibt deine Änderungen in die lokale `config/wildways.json`. Der Bildschirm bleibt auch während eines Spiels erreichbar. Änderungen greifen nach einem Neustart. Ein dedizierter Server liest seine eigene Datei und übermittelt seine Feature-Schalter beim Beitritt. [Mod Menu für Minecraft 26.3](https://github.com/TerraformersMC/ModMenu/releases/tag/v21.0.1)

## Einstellungen per Datapack

Kopiere die gewünschte Datei aus den [eingebauten Spieldaten](../src/main/resources/data) in ein höher priorisiertes Welt-Datapack. Verwende denselben Pfad ab `data/`, damit Minecraft dieselbe ID überschreibt. Packe die Dateien je Welt in `<Welt>/datapacks/<Packname>/`. Teste Rezept-, Tag- und Loot-Änderungen mit `/reload`. Prüfe Änderungen an der Weltgenerierung nach einem Neustart in einer Testwelt oder in neuen Chunks.

Lege im Hauptordner des Packs diese `pack.mcmeta` für die Minecraft-Version aus dem Projekt ab. [Format der Pack-Metadaten](https://feedback.minecraft.net/hc/en-us/articles/39966147272589-Minecraft-Java-Edition-1-21-9-The-Copper-Age)

```json
{
  "pack": {
    "description": "WildWays world settings",
    "min_format": [121, 0],
    "max_format": [121, 0]
  }
}
```

| Feature | Dateipfad relativ zu `data/` und Änderung |
| --- | --- |
| Veredelungen, Speere und Reparaturmaterialien | `wildways/recipe/` und `minecraft/recipe/netherite_*_smithing.json` für Zutaten und Ergebnisse. `wildways/tags/item/` für Reparatur- und Basismaterialien. |
| Quarantänegelände | `wildways/tags/worldgen/biome/has_structure/quarantine_grounds.json` bestimmt die Biome. `wildways/worldgen/structure_set/quarantine_grounds.json` bestimmt Abstand und Platzierung. `wildways/worldgen/template_pool/` bestimmt die Gebäudemischung. |
| Entdeckerkarten und Lichtsensor | `wildways/recipe/light_sensor.json` für das Lichtsensor-Rezept. Struktur-Tags unter `wildways/tags/worldgen/structure/` bestimmen die benannten WildWays-Kartenziele. |
| Köder | `wildways/recipe/load_*.json` enthält `result.components["wildways:fishing_bait"].charges` mit zulässigen Werten von 1 bis 16. Die Rezepte für die Köder selbst liegen daneben. |
| Schnüffler, Schachtelhalm, Kompost und Ernte | `minecraft/loot_table/gameplay/sniffer_digging.json` für die drei Fundgewichte. Erntedrops unter `minecraft/loot_table/` und `wildways/loot_table/`. |
| Volcanite-Erz, Lagerblöcke und Verzierungen | `wildways/worldgen/placed_feature/ore_volcanite.json` und `wildways/worldgen/feature/ore_volcanite.json` für Dichte, Höhe und Basaltregel. `wildways/recipe/` für Verarbeitung und Lagerblöcke. `wildways/trim_material/volcanite.json` und `minecraft/tags/item/trim_materials.json` für das Trim-Material. |
| Verzauberte Bücher, Runen, Katalysator und Reparatur | `wildways/tags/enchantment/`, `wildways/recipe/`, `minecraft/loot_table/` und `minecraft/trade_set/librarian/` für Kriterien, Fundorte und Handel. `minecraft/enchantment/mending.json` bestimmt den Effekt von Mending beim Einsammeln von XP. Die Materialreparatur am Amboss ist eine eigene WildWays-Mechanik. |
| Amethyst-Handel | `minecraft/villager_trade/` und `minecraft/trade_set/` für neue Handelsdefinitionen. Die WildWays-Konvertierung betroffener Diamantangebote und der Preisfaktor greifen zusätzlich im Code. |
| Endermiten, Nest und Baublöcke | `minecraft/loot_table/entities/endermite.json` für Schalen. `wildways/recipe/endermite*.json` für Baublöcke und Nest. |
| End-Portal-Augen | `wildways/recipe/` und `wildways/recipe/brewing/` für herstell- und braubare Augen. `minecraft/loot_table/archaeology/trail_ruins_common.json` für das Lost Eye. Die Platzierungsregel steht in `endPortal.distinctEyes`. |
| Tränke | `wildways/recipe/brewing/` für Brauzutaten und Ergebnisse aller Varianten einschließlich Unease, Supreme und Fatal. Für andere Effekte kann ein Rezept einen Vanilla-Trank oder eigene `minecraft:potion_contents` als Ergebnis vorgeben. |
| Questbuch, Fortschritte und Rezeptbuch | `wildways/recipe/quest_book.json` für das Rezept. `wildways/advancement/` für Kriterien und Rezeptfreischaltungen. Titel, Beschreibungen und Modelle lassen sich per Ressourcenpaket ändern. [Questbuch anpassen](QUEST_GUIDE.md) |

Um die natürliche Generation des Quarantänegeländes nur für eine bestimmte Welt abzuschalten, überschreibe `data/wildways/tags/worldgen/biome/has_structure/quarantine_grounds.json` mit folgendem Inhalt. Damit hat die Struktur keine gültigen Biome für natürliche Starts.

```json
{
  "replace": true,
  "values": []
}
```

## Im Spiel prüfen

1. Setze `fishing.minigame` auf `false` und `fishing.baitEffects` auf `true`. Hole beim Biss ein. Die Angel liefert den Fang direkt und verbraucht beim Biss eine Köderladung. Stelle `baitEffects` auf `false` und wiederhole den Test mit einer geladenen Angel.
2. Setze `farming.snifferCompost` auf `false`. Fülle nach dem Neustart einen leeren Komposter mit Fackelliliensamen. Er sollte Knochenmehl liefern. Eine vor der Änderung begonnene Sondercharge sollte weiter Kompost liefern. Stelle `torchflowerLight` testweise auf `0` und prüfe Blüten im Dunkeln.
3. Setze `enchanting.shelvesPerTier` auf `0` und `enchanting.catalystDiscount` auf `1.0`. Verzaubere einen Gegenstand mit einer passenden Rune, einem Buch, Lapis und einem Katalysator. Das Menü sollte ohne Regale 0 XP anzeigen, und die Transaktion sollte eine Katalysatorladung verbrauchen.
4. Setze `endPortal.distinctEyes` auf `false`. Fülle einen vollständigen Ring mit zwölf Augen desselben WildWays-Typs. Bei `true` sollte das zweite identische Auge für denselben Ring abgelehnt werden.
5. Setze `fletching.regularArrowYield` auf `2`. Setze am Bogentisch Feder, Stock und Feuerstein ein und prüfe die Ausgabe. Wiederhole mit `fletching.table` auf `false` und prüfe, dass der Tisch weiter als Arbeitsplatz für einen Pfeilmacher dient.
6. Setze `experience.survivalBonuses` auf `false`. Tritt mit einem frischen Spieler bei und baue ein Erz ab. Prüfe, dass du das Starterbuch erhältst und beim Abbau nur die normalen Erz-XP anfallen.
7. Setze testweise beispielsweise `potions.stackSize` auf `0` und `client.compassHud` auf `false`. Nach einem Neustart sollte die Warnung zu `potions.stackSize` erscheinen, Tränke sollten bis acht stapeln und der Kompass sollte keine Koordinaten anzeigen.
8. Deaktiviere `features.biomeCompass`, `features.lightSensor` und `features.quarantineGrounds`. Prüfe nach dem Neustart neue Händlerangebote, das Kreativinventar, das Lichtsensor-Rezept, neue Chunks und die entsprechenden Questknoten.
9. Speichere dieselben Schalter im Mod-Menu-Bildschirm und öffne ihn erneut. Prüfe, dass die gewählten Werte geladen werden und nach einem Neustart in der Welt greifen.
