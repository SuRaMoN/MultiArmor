#!/usr/bin/env python3
"""Generates all textures and JSON assets/data for the MultiArmor mod.

Run with: python3 scripts/generate_assets.py
Safe to re-run - it always overwrites the generated files.
"""
import json
import os

from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ASSETS = os.path.join(ROOT, "src", "main", "resources", "assets", "multiarmor")
DATA = os.path.join(ROOT, "src", "main", "resources", "data")
MC_ID = "minecraft"
MOD_ID = "multiarmor"

PIECES = ["helmet", "chestplate", "leggings", "boots"]
ARMOR_TAG_BY_PIECE = {
    "helmet": "head_armor",
    "chestplate": "chest_armor",
    "leggings": "leg_armor",
    "boots": "foot_armor",
}

# name -> (base color, outline color, highlight color, trigger item, repair tag name)
SETS = {
    "multiarmor": {
        "base": (120, 120, 155),
        "outline": (55, 55, 85),
        "highlight": (210, 210, 235),
        "display": "MultiArmor",
    },
    "fire": {
        "base": (235, 95, 20),
        "outline": (110, 35, 10),
        "highlight": (255, 205, 90),
        "display": "Fire Armor",
        "trigger": "minecraft:flint_and_steel",
    },
    "lava": {
        "base": (175, 35, 12),
        "outline": (35, 8, 6),
        "highlight": (255, 165, 40),
        "display": "Lava Armor",
        "trigger": "minecraft:lava_bucket",
    },
    "ice": {
        "base": (110, 195, 250),
        "outline": (25, 85, 135),
        "highlight": (230, 250, 255),
        "display": "Ice Armor",
        "trigger": "minecraft:water_bucket",
    },
    "emerald": {
        "base": (25, 200, 120),
        "outline": (10, 85, 50),
        "highlight": (175, 255, 210),
        "display": "Emerald Armor",
        "trigger": "minecraft:emerald",
    },
}

DISPLAY_NAMES = {
    "helmet": "Helmet",
    "chestplate": "Chestplate",
    "leggings": "Leggings",
    "boots": "Boots",
}

# --- 16x16 icon silhouettes (list of (x, y) filled pixels) ---------------

def rect(x0, x1, y0, y1):
    return [(x, y) for y in range(y0, y1 + 1) for x in range(x0, x1 + 1)]


SILHOUETTES = {
    "helmet": (
        rect(5, 10, 2, 2)
        + rect(4, 11, 3, 4)
        + rect(4, 5, 5, 7)
        + rect(10, 11, 5, 7)
        + rect(4, 11, 7, 8)
    ),
    "chestplate": (
        rect(5, 10, 2, 2)
        + rect(3, 12, 3, 12)
        + rect(1, 2, 4, 9)
        + rect(13, 14, 4, 9)
    ),
    "leggings": (
        rect(4, 11, 2, 6)
        + rect(4, 6, 7, 13)
        + rect(9, 11, 7, 13)
    ),
    "boots": (
        rect(4, 6, 7, 11)
        + rect(9, 11, 7, 11)
        + rect(3, 7, 12, 13)
        + rect(8, 12, 12, 13)
    ),
}


def build_icon(piece, base, outline, highlight):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    pixels = set(SILHOUETTES[piece])

    def is_filled(x, y):
        return (x, y) in pixels

    for (x, y) in pixels:
        px[x, y] = (*base, 255)

    # Outline: any filled pixel touching an empty/edge neighbour becomes the outline colour.
    outline_pixels = set()
    for (x, y) in pixels:
        for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            nx, ny = x + dx, y + dy
            if not (0 <= nx < 16 and 0 <= ny < 16) or not is_filled(nx, ny):
                outline_pixels.add((x, y))
                break
    for (x, y) in outline_pixels:
        px[x, y] = (*outline, 255)

    # A couple of highlight sparkle pixels near the top-left of the silhouette for shine.
    sparkle_candidates = sorted(p for p in pixels if p not in outline_pixels)
    for (x, y) in sparkle_candidates[:3]:
        px[x, y] = (*highlight, 255)

    return img


def build_ingot_icon(base, outline, highlight):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    pixels = set(rect(4, 11, 5, 10))
    for (x, y) in pixels:
        px[x, y] = (*base, 255)
    for (x, y) in pixels:
        touches_edge = False
        for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            if (x + dx, y + dy) not in pixels:
                touches_edge = True
                break
        if touches_edge:
            px[x, y] = (*outline, 255)
    for (x, y) in [(5, 6), (6, 6), (5, 7)]:
        px[x, y] = (*highlight, 255)
    return img


def build_equipment_texture(width, height, base, outline, highlight):
    img = Image.new("RGBA", (width, height), (0, 0, 0, 0))
    px = img.load()
    for y in range(height):
        # subtle vertical gradient: lighter near the top, darker towards the bottom
        t = y / max(1, height - 1)
        r = int(base[0] * (1 - 0.35 * t) + highlight[0] * 0.05)
        g = int(base[1] * (1 - 0.35 * t) + highlight[1] * 0.05)
        b = int(base[2] * (1 - 0.35 * t) + highlight[2] * 0.05)
        for x in range(width):
            px[x, y] = (min(r, 255), min(g, 255), min(b, 255), 255)

    # border outline
    for x in range(width):
        px[x, 0] = (*outline, 255)
        px[x, height - 1] = (*outline, 255)
    for y in range(height):
        px[0, y] = (*outline, 255)
        px[width - 1, y] = (*outline, 255)

    # sparkle highlight speckles for a shiny, enchanted look
    for i in range(0, width, 5):
        for j in range(0, height, 6):
            if (i + j) % 10 == 0:
                x, y = min(i + 2, width - 2), min(j + 2, height - 2)
                px[x, y] = (*highlight, 255)

    return img


def write_json(path, data):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as fh:
        json.dump(data, fh, indent=2)
        fh.write("\n")


def main():
    lang_en = {}
    lang_nl = {}

    # --- Textures -----------------------------------------------------
    for name, cfg in SETS.items():
        base, outline, highlight = cfg["base"], cfg["outline"], cfg["highlight"]

        if name == "multiarmor":
            ingot_icon = build_ingot_icon(base, outline, highlight)
            ingot_path = os.path.join(ASSETS, "textures", "item", "multiarmor_ingot.png")
            os.makedirs(os.path.dirname(ingot_path), exist_ok=True)
            ingot_icon.save(ingot_path)

        for piece in PIECES:
            icon = build_icon(piece, base, outline, highlight)
            item_name = "multiarmor" if name == "multiarmor" else name
            item_id = f"{item_name}_{piece}" if name == "multiarmor" else f"{name}_{piece}"
            icon_path = os.path.join(ASSETS, "textures", "item", f"{item_id}.png")
            os.makedirs(os.path.dirname(icon_path), exist_ok=True)
            icon.save(icon_path)

        humanoid = build_equipment_texture(64, 32, base, outline, highlight)
        humanoid_leggings = build_equipment_texture(64, 32, base, outline, highlight)
        humanoid_path = os.path.join(ASSETS, "textures", "entity", "equipment", "humanoid", f"{name}.png")
        leggings_path = os.path.join(ASSETS, "textures", "entity", "equipment", "humanoid_leggings", f"{name}.png")
        os.makedirs(os.path.dirname(humanoid_path), exist_ok=True)
        os.makedirs(os.path.dirname(leggings_path), exist_ok=True)
        humanoid.save(humanoid_path)
        humanoid_leggings.save(leggings_path)

        # --- Equipment model definition ---
        equipment_def = {
            "layers": {
                "humanoid": [{"texture": f"{MOD_ID}:{name}"}],
                "humanoid_leggings": [{"texture": f"{MOD_ID}:{name}"}],
            }
        }
        write_json(os.path.join(ASSETS, "equipment", f"{name}.json"), equipment_def)

    # icon.png for fabric.mod.json
    icon = build_equipment_texture(128, 128, SETS["multiarmor"]["base"], SETS["multiarmor"]["outline"], SETS["multiarmor"]["highlight"])
    icon.save(os.path.join(ASSETS, "icon.png"))

    # --- Item models + client items + lang -----------------------------
    for name, cfg in SETS.items():
        item_name_prefix = "multiarmor" if name == "multiarmor" else name
        for piece in PIECES:
            item_id = f"{item_name_prefix}_{piece}"

            model = {
                "parent": "minecraft:item/generated",
                "textures": {"layer0": f"{MOD_ID}:item/{item_id}"},
            }
            write_json(os.path.join(ASSETS, "models", "item", f"{item_id}.json"), model)

            client_item = {
                "model": {
                    "type": "minecraft:model",
                    "model": f"{MOD_ID}:item/{item_id}",
                }
            }
            write_json(os.path.join(ASSETS, "items", f"{item_id}.json"), client_item)

            display = f"{cfg['display']} {DISPLAY_NAMES[piece]}" if name != "multiarmor" else f"MultiArmor {DISPLAY_NAMES[piece]}"
            lang_en[f"item.{MOD_ID}.{item_id}"] = display

    # ingot
    ingot_model = {
        "parent": "minecraft:item/generated",
        "textures": {"layer0": f"{MOD_ID}:item/multiarmor_ingot"},
    }
    write_json(os.path.join(ASSETS, "models", "item", "multiarmor_ingot.json"), ingot_model)
    write_json(os.path.join(ASSETS, "items", "multiarmor_ingot.json"), {
        "model": {"type": "minecraft:model", "model": f"{MOD_ID}:item/multiarmor_ingot"}
    })
    lang_en[f"item.{MOD_ID}.multiarmor_ingot"] = "MultiArmor Ingot"

    lang_nl.update({
        f"item.{MOD_ID}.multiarmor_ingot": "MultiArmor Ingot",
        f"item.{MOD_ID}.multiarmor_helmet": "MultiArmor Helm",
        f"item.{MOD_ID}.multiarmor_chestplate": "MultiArmor Borstplaat",
        f"item.{MOD_ID}.multiarmor_leggings": "MultiArmor Beenkappen",
        f"item.{MOD_ID}.multiarmor_boots": "MultiArmor Laarzen",
        f"item.{MOD_ID}.fire_helmet": "Vuurhelm",
        f"item.{MOD_ID}.fire_chestplate": "Vuurborstplaat",
        f"item.{MOD_ID}.fire_leggings": "Vuurbeenkappen",
        f"item.{MOD_ID}.fire_boots": "Vuurlaarzen",
        f"item.{MOD_ID}.lava_helmet": "Lavahelm",
        f"item.{MOD_ID}.lava_chestplate": "Lavaborstplaat",
        f"item.{MOD_ID}.lava_leggings": "Lavabeenkappen",
        f"item.{MOD_ID}.lava_boots": "Lavalaarzen",
        f"item.{MOD_ID}.ice_helmet": "IJshelm",
        f"item.{MOD_ID}.ice_chestplate": "IJsborstplaat",
        f"item.{MOD_ID}.ice_leggings": "IJsbeenkappen",
        f"item.{MOD_ID}.ice_boots": "IJslaarzen",
        f"item.{MOD_ID}.emerald_helmet": "Smaragdhelm",
        f"item.{MOD_ID}.emerald_chestplate": "Smaragdborstplaat",
        f"item.{MOD_ID}.emerald_leggings": "Smaragdbeenkappen",
        f"item.{MOD_ID}.emerald_boots": "Smaragdlaarzen",
    })

    write_json(os.path.join(ASSETS, "lang", "en_us.json"), lang_en)
    write_json(os.path.join(ASSETS, "lang", "nl_nl.json"), lang_nl)

    # --- Recipes --------------------------------------------------------
    recipes_dir = os.path.join(DATA, MOD_ID, "recipe")

    write_json(os.path.join(recipes_dir, "multiarmor_ingot.json"), {
        "type": "minecraft:crafting_shapeless",
        "category": "misc",
        "ingredients": ["minecraft:iron_ingot", "minecraft:gold_ingot", "minecraft:diamond"],
        "result": {"id": f"{MOD_ID}:multiarmor_ingot"},
    })

    ARMOR_PATTERNS = {
        "helmet": (["XXX", "X X"]),
        "chestplate": (["X X", "XXX", "XXX"]),
        "leggings": (["XXX", "X X", "X X"]),
        "boots": (["X X", "X X"]),
    }
    for piece, pattern in ARMOR_PATTERNS.items():
        write_json(os.path.join(recipes_dir, f"multiarmor_{piece}.json"), {
            "type": "minecraft:crafting_shaped",
            "category": "equipment",
            "key": {"X": f"{MOD_ID}:multiarmor_ingot"},
            "pattern": pattern,
            "result": {"id": f"{MOD_ID}:multiarmor_{piece}"},
        })

    for name, cfg in SETS.items():
        if name == "multiarmor":
            continue
        trigger = cfg["trigger"]
        for piece in PIECES:
            write_json(os.path.join(recipes_dir, f"{name}_{piece}.json"), {
                "type": "minecraft:crafting_shapeless",
                "category": "equipment",
                "ingredients": [f"{MOD_ID}:multiarmor_{piece}", trigger],
                "result": {"id": f"{MOD_ID}:{name}_{piece}"},
            })

    # --- Tags -------------------------------------------------------------
    tags_dir = os.path.join(DATA, MC_ID, "tags", "item")
    for piece, tag_name in ARMOR_TAG_BY_PIECE.items():
        values = [f"{MOD_ID}:multiarmor_{piece}"] + [f"{MOD_ID}:{name}_{piece}" for name in SETS if name != "multiarmor"]
        write_json(os.path.join(tags_dir, f"{tag_name}.json"), {"replace": False, "values": values})

    repair_tags_dir = os.path.join(DATA, MOD_ID, "tags", "item")
    write_json(os.path.join(repair_tags_dir, "repairs_multiarmor.json"), {"values": ["multiarmor:multiarmor_ingot"]})
    write_json(os.path.join(repair_tags_dir, "repairs_fire_armor.json"), {"values": ["minecraft:flint_and_steel"]})
    write_json(os.path.join(repair_tags_dir, "repairs_lava_armor.json"), {"values": ["minecraft:lava_bucket"]})
    write_json(os.path.join(repair_tags_dir, "repairs_ice_armor.json"), {"values": ["minecraft:water_bucket"]})
    write_json(os.path.join(repair_tags_dir, "repairs_emerald_armor.json"), {"values": ["minecraft:emerald"]})

    print("Done generating MultiArmor assets.")


if __name__ == "__main__":
    main()
