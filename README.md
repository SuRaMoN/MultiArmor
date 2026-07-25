# MultiArmor

Een Fabric-mod voor Minecraft 26.2 waarmee je met alledaagse items speciale, glimmende harnassen kunt maken en upgraden.

## Bouwen

```bash
./gradlew build
```

De client/server-jar komt in `build/libs/multiarmor-1.0.0.jar`. Kopieer die naar de `mods`-map van je Fabric-installatie (Fabric Loader 0.19.3+, Fabric API 0.155.2+26.2, Java 25).

Om lokaal te testen in een dev-omgeving:

```bash
./gradlew runClient
```

## Wat zit erin

1. **MultiArmor Ingot** — crafted uit 1 `iron_ingot` + 1 `gold_ingot` + 1 `diamond` (shapeless).
2. **MultiArmor harnas** (helm, borstplaat, beenkappen, laarzen) — gecraft met MultiArmor Ingots in de normale harnas-patronen.
3. **Thema-upgrades** — leg een MultiArmor-onderdeel samen met een "trigger"-item in het crafting-grid om het te upgraden:
   - 🔥 **Fire Armor**: + `flint_and_steel` → geeft **Fire Resistance** zolang je een stuk draagt.
   - 🌋 **Lava Armor**: + `lava_bucket` → geeft **Fire Resistance**, en **Strength** bij een volledige set.
   - ❄️ **Ice Armor**: + `water_bucket` → geeft **Water Breathing**.
   - 💚 **Emerald Armor**: + `emerald` → geeft **Luck**, en **Absorption** bij een volledige set.

Alle harnassen hebben een ingebouwde glimmende (enchant-glint) uitstraling, ook zonder enchantments.

## Zelf uitbreiden met nieuwe thema's

Alle assets (textures, models, recipes, tags, lang) worden gegenereerd door één script:

```bash
python3 scripts/generate_assets.py
```

Om een nieuw thema toe te voegen:
1. Voeg een nieuwe entry toe aan de `SETS`-dictionary in `scripts/generate_assets.py` (kleuren + `trigger`-item).
2. Voeg de bijbehorende `ArmorMaterial` toe in [ModArmorMaterials.java](src/main/java/com/multiarmor/item/armor/ModArmorMaterials.java).
3. Voeg de 4 item-ResourceKeys toe in [ModItemIds.java](src/main/java/com/multiarmor/item/ModItemIds.java) en registreer de items in [ModItems.java](src/main/java/com/multiarmor/item/ModItems.java).
4. (Optioneel) Voeg set-bonus effecten toe in [ArmorSetEffects.java](src/main/java/com/multiarmor/effect/ArmorSetEffects.java).
5. Run het script opnieuw en bouw met `./gradlew build`.
