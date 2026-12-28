[🇧🇷 **Português**](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/README.md)

# XML Tools and Parsers - Aion Classic 5.0

This directory contains utility scripts and pipelines for extracting, synchronizing, and converting data between the raw official Aion Classic 5.0 client files and the Java emulator (`game-server` and `EMULADOR FINAL`).

---

## 1. `parse_quests_50.py` - Quest 5.0 Extraction and Integration Pipeline

### Overview
An automated script responsible for extracting 100% of the quests from the Aion Classic 5.0 client, generating or updating the static quest database (`quest_data.xml`), creating map-specific quest scripts (`quest_script_data/*.xml`), implementing Java handlers for all campaign quests (`category="MISSION"`), validating against the official XSD schemas, and automatically synchronizing the two server instances.

### Source Files (5.0 Client)
- `Data/Quest/quest.xml`: Definitions of all 6,124 client quests (level, race, class, rewards, required items, etc.).
- `Strings/strings/client_strings_quest.xml` and related files: Human-readable quest titles and descriptions.
- `Data/Items/client_items.xml`: Mapping of item names to their corresponding `item_id`.
- `Data/Npc/client_npcs.xml`: Mapping of NPC and monster names to their respective `npc_id` and actual names.
- `quest_monster.csv` and `quest_script_monster.csv`: Mapping of associated drops and hunt monsters.

### Generated / Updated Destination Files
1. **`quest_data.xml`**:
   - Location: `data/static_data/quest_data/quest_data.xml`
   - Contains 9,465 quests (6,124 official 5.0 quests updated or added + 3,341 preserved server quests).
   - Follows 100% of the tag sequence required by `quest_data.xsd`:
     `collect_items` -> `inventory_items` -> `rewards` -> `bonus` -> `extended_rewards` -> `quest_drop` -> `quest_kill` -> `start_conditions` -> `class_permitted` -> `gender_permitted` -> `quest_work_items` -> `[class]_selectable_reward`.
   - Converts text `combineskill` values to `xs:int` as required by `QuestService.java` (`any` -> `-1`, `weaponsmith` -> `40002`, `armorsmith` -> `40003`, etc.).
   - Converts title strings (`light_title45`, `dark_title27`) to `xs:int`.

2. **Zone Scripts (`quest_script_data/*.xml`)**:
   - `telos.xml`: 18 quests (Telos / Revenant starting area)
   - `tiamaranta_mesa.xml`: 146 quests (Tiamaranta's Eye / Mesa)
   - `laphsaran.xml`: 131 quests (Laphsaran)
   - `teva.xml`: 58 quests (Teva)
   - `apheta_beluslan.xml`: 16 quests (Apheta Beluslan)
   - `dranium_battlefield.xml`: 10 quests (Dranium Battlefield)
   - `dokkaebi_realm.xml`: 10 quests (Dokkaebi Realm)
   - `balic_treasury.xml`: 36 quests (Balic Treasury)
   - Validated 100% against `quest_script_data.xsd`.

3. **Java Campaign Quest Handlers (`data/handlers/quest/**/*.java`)**:
   - 190 Java classes generated in the `_<id><CamelCaseName>.java` format, extending `AbstractQuestHandler`.
   - Comments for each registered NPC indicating its ID and actual name (`// <id>: <nome_npc>`).
   - Overrides of `register()`, `onDialogEvent()`, `onKillEvent()`, `onEnterWorldEvent()`, and `onLevelChangedEvent()`.
   - Compilation validated 100% with `javac` and zero errors.

### How to Run
```bash
python parse_quests_50.py
```

---

## 2. `extract_50_spawns_and_walkers.py` - Spawn and Walker Extraction for 5.0

### Overview
Extracts NPC and monster positioning data (fixed spawns and patrol routes/walkers) from raw 5.0 client map data and converts it to the emulator's static data architecture.

### Source Files (5.0 Client)
- Levels/maps in `Levels/`: Entity placement, quest, and route files (`Mission.xml`, `mission.xml`, `Objects.xml`, AI route waypoints).

### Generated / Updated Destination Files
1. **NPC and Instance Spawns**:
   - `data/static_data/spawns/Npcs/...`: Spawns organized by open-world zones (e.g., `telos`, `laphsaran`, `tiamaranta_mesa`).
   - `data/static_data/spawns/Instances/...`: Instance and battlefield spawns.
   - Each spawn includes comments with the NPC's actual name (`<!-- <nome_npc> -->`).
2. **Patrol Routes (`npc_walker/walker_data.xml`)**:
   - Contains all nodes (`routes` -> `route` -> `points` -> `point`) with `x`, `y`, `z` coordinates, wait time (`rest_time`), and speed.
   - Referenced in the corresponding spawns through the `walker_id` attribute.

### How to Run
```bash
python extract_50_spawns_and_walkers.py
```

---

## 3. Automatic Synchronization

Both scripts perform automatic two-way synchronization/mirroring between:
- Emulator source code: `Código Fonte - Source Code/game-server`
- Final server: `Emulador Compilado - Compiled Emulator (For Use)/GameServer`

This keeps both instances in parity when the parsers are changed or rerun.
