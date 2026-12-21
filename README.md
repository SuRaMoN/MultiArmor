# MultiArmor

Een Fabric-mod voor Minecraft 26.2 waarmee je met alledaagse items speciale, glimmende harnassen én gereedschappen kunt maken en upgraden.

## Bouwen

```bash
./gradlew build
```

De client/server-jar komt in `build/libs/multiarmor-<versie>.jar` (zie `mod_version` in `gradle.properties`). Kopieer die naar de `mods`-map van je Fabric-installatie (Fabric Loader 0.19.3+, Fabric API 0.155.2+26.2, Java 25).

Om direct te bouwen én te publiceren naar je lokale `.minecraft/mods`-map (oude versie wordt automatisch verwijderd):

```bash
./gradlew publishToMods
```

Om lokaal te testen in een dev-omgeving:

```bash
./gradlew runClient
```

## Wat zit erin

1. **MultiArmor Ingot** — crafted uit 1 `iron_ingot` + 1 `gold_ingot` + 1 `diamond` (shapeless).
2. **MultiArmor harnas & gereedschap** (helm, borstplaat, beenkappen, laarzen, zwaard, pikhouweel, bijl, schop, schoffel) — gecraft met MultiArmor Ingots (en sticks voor gereedschap) in de normale patronen.
3. **Thema-upgrades** — leg een MultiArmor-onderdeel (harnas óf gereedschap) samen met een "trigger"-item in het crafting-grid om het te upgraden:
   - 🔥 **Fire**: + `flint_and_steel` → geeft **Fire Resistance** zolang je een harnasstuk draagt.
   - 🌋 **Lava**: + `lava_bucket` → geeft **Fire Resistance**, en **Strength** bij een volledige harnasset.
   - ❄️ **Ice**: + `water_bucket` → geeft **Water Breathing**.
   - 💚 **Emerald**: + `emerald` → geeft **Luck**, en **Absorption** bij een volledige harnasset.
   - 🪨 **Bedrock**: + `bedrock` → geeft **Resistance** zolang je een harnasstuk draagt, en **Health Boost** bij een volledige harnasset. Het sterkste thema, met de hoogste duurzaamheid en pantserwaarde.

Elk thema heeft zowel een volledig harnas (4 stuks) als een volledige gereedschapsset (5 stuks). Alle items hebben een ingebouwde glimmende (enchant-glint) uitstraling, ook zonder enchantments.

## Zelf uitbreiden met nieuwe thema's

Alle assets (textures, models, recipes, tags, lang) worden gegenereerd door één script:

```bash
python3 scripts/generate_assets.py
```

Om een nieuw thema toe te voegen:
1. Voeg een nieuwe entry toe aan de `SETS`-dictionary in `scripts/generate_assets.py` (kleuren + `trigger`-item).
2. Voeg de bijbehorende `ArmorMaterial` toe in [ModArmorMaterials.java](src/main/java/com/multiarmor/item/armor/ModArmorMaterials.java) en (optioneel) een `ToolMaterial` in [ModToolMaterials.java](src/main/java/com/multiarmor/item/tool/ModToolMaterials.java).
3. Voeg de item-ResourceKeys toe in [ModItemIds.java](src/main/java/com/multiarmor/item/ModItemIds.java) en registreer de items in [ModItems.java](src/main/java/com/multiarmor/item/ModItems.java) (harnas) en [ModTools.java](src/main/java/com/multiarmor/item/tool/ModTools.java) (gereedschap).
4. (Optioneel) Voeg set-bonus effecten toe in [ArmorSetEffects.java](src/main/java/com/multiarmor/effect/ArmorSetEffects.java).
5. Run het script opnieuw en bouw/publiceer met `./gradlew publishToMods`.

## Versiegeschiedenis

- **1.2.2** — Betere, herkenbaardere item-iconen voor alle harnassen en gereedschappen (duidelijkere silhouetten, nette richtingsgevoelige shading in plaats van willekeurige sparkles) en een rustigere diagonale glans op de gedragen harnas-textures.
- **1.2.1** — Bugfix: bijl, schop en schoffel misten hun `tool`-component (mijnsnelheid/enchantability/repair) omdat de `.axe()`/`.shovel()`/`.hoe()` builder niet werd aangeroepen op `Item.Properties` — nu gefixt voor alle thema's.
- **1.2.0** — Bedrock Armor & Bedrock Tools toegevoegd (sterkste thema, trigger: `minecraft:bedrock`).
- **1.1.0** — Gereedschap toegevoegd (zwaard, pikhouweel, bijl, schop, schoffel) voor alle thema's.
- **1.0.0** — Eerste versie: MultiArmor + Fire/Lava/Ice/Emerald harnassen.

