[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/Emulador%20Compilado%20-%20Compiled%20Emulator%20%28For%20Use%29/GameServer-BattleRoyale/README.md)

# Aion Classic 5.0 — GameServer Battle Royale (Compiled Emulator for Use)

> [!IMPORTANT]
> **Private Development Notice:** From this point onward, all development of the Battle Royale mode is private. The source directory (`Código Fonte - Source Code/game-server-battleroyale/`) and final-product directory (`Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/`) are ignored by the public repository and removed from active GitHub tracking; only this public `README.md` remains. No new changes, features, or updates to this server will be sent to the public GitHub repository (the initial restructured architecture remains only in earlier commit history).

> **Current Status:** Architectural restructuring is complete and was validated in a real startup (`Aion Classic - EMULADOR.exe`). Private development of the **Battle Royale** mode is ongoing.
> **Structural Baseline Scope:** A lean, isolated foundation prepared exclusively for development of the **Battle Royale** mode, initially using the **Tiamaranta Mesa (`800040000` / `LDF4b`)** map.

---

## 1. GameServer Battle Royale Purpose

The `game-server-battleroyale` module (GSID `3`, client port `7779`) is a specialized, independent, lean implementation of the Aion Classic 5.0 GameServer, designed exclusively to host the future **Battle Royale** game mode (a concept inspired by Fortnite, with Tiamaranta Mesa intended to serve as a lobby/preparation environment and instanced matches managed by the dedicated module).

At this foundational stage, its goal is to provide a server that is:

- Free of Aion's conventional PvE/MMO progression systems (quests, PvE instances, sieges, crafting, gathering, legions, NPC shops, conventional teleporters, world raids, auto-group);
- Controlled through centralized map activation in a `.properties` file (`config/main/world.properties`);
- Reduced in disk and RAM usage (only physical assets and spawns for the active **Tiamaranta Mesa** map are kept);
- Buildable, testable, and independently startable with the official launcher (`Aion Classic - EMULADOR.exe`), without affecting the other GameServers (`game-server-gameforge` and `game-server-remake`).

---

## 2. Differences from the Conventional Aion GameServer

| Aspect | Conventional GameServer | Battle Royale GameServer |
| :--- | :--- | :--- |
| **Purpose** | Full MMO/PvE/PvP/Siege progression | Lean foundation dedicated to Battle Royale |
| **Loaded maps** | All 151 maps defined in `world_maps.xml` | Only maps listed in `gameserver.world.enabled_maps` (initially **one map**: Tiamaranta Mesa `800040000`) |
| **Physical assets (`.geo`, `.nav`, `.dat`, spawns)** | All world maps (~1.1 GB+) | Tiamaranta Mesa only + shared `models.mesh` (~116 MB of map assets; ~247 MB in the clean final product) |
| **Quests and PvE instances** | Loaded (`data/handlers/quest`, `data/handlers/instance`) | Permanently removed |
| **Siege, Legion, Crafting, Gathering, NPC Shops** | Active and tied to the lifecycle | Permanently removed (code, XMLs, handlers, and initializers) |
| **Map XML filtering** | Loads all `static_data` | `XmlMerger` filters disabled-map files **before** opening, reading, hashing, or parsing them |
| **Heap use at boot** | High (multiple GB) | **276 MiB** on a cold boot (`-Xms1G -Xmx6G`), full startup in **15 s** |
| **Future development** | Mixed into generic packages | Isolated in the dedicated namespace `com.lostacademy.battle-royale` |

---

## 3. Overall Architecture

The server retains the essential Java 25 engine core (`commons` + the `gameserver` core) and reorganizes startup around three pillars:

1. **Isolated Launcher Orchestration (`Config/config.json`):** only `chat`, `login`, and `battleroyale` (GSID `3`, `-Xms1G -Xmx6G`) are enabled; `gameforge` and `remake` are disabled.
2. **Centralized Map Activation (`EnabledMapsManager`):** initialized in `GameServer.initUtilityServicesAndConfig()` immediately after `Config.load()`, before loading `DataManager`, `GeoService`, `NavService`, `NativePathData`, and `World`. It:
   - Reads `gameserver.world.enabled_maps` from `config/main/world.properties`;
   - Validates each identifier against the full `data/static_data/world_maps.xml` catalog;
   - Checks that required physical map files exist (`.geo`, `.png`, `models.mesh`, `.nav`, `*-path.dat`);
   - Aborts startup with an explicit error if an identifier is invalid or a required physical file is missing;
   - Logs all enabled maps and a summary of skipped maps.
3. **Pre-Read Filtering in `XmlMerger` and DataHolder Isolation:**
   - `XmlMerger` calls `EnabledMapsManager.shouldLoadXmlFile(File)` before opening, reading, hashing, or merging map-specific XMLs (`spawns`, `zones`, `npc_walker`, `npc_skills`). It also writes the `__enabled_maps_signature__` signature to `cache/static_data.xml.properties`, automatically invalidating the cache when `world.properties` changes;
   - Optional/disabled DataHolders (such as `StaticDoorData`, `HotspotData`, `Portal2Data`, `RiftData`, `WindstreamData`, `FlyRingData`, `RoadData`, `CuringObjectsData`, and `ChestData`) are initialized in `StaticData.afterUnmarshal()` as empty *null-safe* instances.

---

## 4. Directory Structure

```text
game-server-battleroyale/
├── pom.xml                                # Maven descriptor (Java 25, battleroyale profile)
├── assembly.xml                           # Distribution packaging (game-server-battleroyale.zip)
├── README.md                              # This documentation (source code)
├── config/
│   ├── logback.xml                        # Log setup (no dead craft/siege/auction appenders)
│   ├── administration/                    # Permissions and admin commands
│   ├── main/
│   │   ├── world.properties               # Central gameserver.world.enabled_maps property
│   │   └── ...                            # General settings (combat, geo, nav, rates, etc.)
│   └── network/                           # Network, GeoIP, and database.properties (primary priority)
├── data/
│   ├── geo/                               # models.mesh + 800040000.geo + 800040000.png
│   ├── nav/                               # 800040000.nav (Recast/Detour)
│   ├── native-path/                       # 800040000_ldf4b/ldf4b-path.dat
│   ├── handlers/                          # 193 retained handlers (admincommands, ai, chat, console, player, zone)
│   └── static_data/                       # Lean static-data catalog (Tiamaranta Mesa spawns only)
├── sql/                                   # SQL scripts and migrations for the aionclassic_gs3 database
├── src/
│   ├── com/aionemu/gameserver/            # GameServer core (network, entities, combat, movement, world)
│   └── com/lostacademy/
│       ├── battle-royale/.gitkeep         # Reserved for future Battle Royale modules
│       ├── nav/                           # NavMesh system (on-demand Recast/Detour)
│       ├── nativepath/                    # CryEngine path.dat reader
│       └── ...                            # Retained auxiliary engines (Eleanor, LostSocket, Dps_Meter)
└── test/                                  # 150 JUnit 5 unit tests (incl. EnabledMapsManagerTest and NullSafetyTest)
```

---

## 5. Removed Systems

The following conventional systems were **permanently removed** (Java classes, packages, registries, listeners, dynamic handlers, XML/XSD files, exclusive settings, and references):

- **Full Housing and Oriel/Pernon Villages system** (houses, studios, construction, decoration, furniture/house objects, house scripts, house auctions, rent/maintenance, studio stewards/signs/portals and villages `TownService`/`TownDAO`/`town_spawns`, `data/static_data/housing/`, `config/main/housing.properties`, packets `CM_HOUSE_*`/`SM_HOUSE_*`/`CM_PLACE_BID`/`SM_TOWNS_LIST`, appender `HOUSE_AUCTION_LOG`);
- **Conventional instance handlers** (`data/handlers/instance/` and `data/handlers/ai/instance/` — 304 instance AI handlers removed);
- **Quest handlers** (`data/handlers/quest/`, `data/handlers/ai/quests/`, and quest-only commands);
- **Quest system** (`quest_data`, `quest_script`, `QuestEngine`, `QuestService`, `QuestState`, `PlayerQuestList`, `PlayerQuestListDAO`, exclusive packets);
- **Conventional PvE Auto Group / Matchmaking** (`auto_group`, `AutoGroupService`, legacy PvP/PvE instances such as Arena/Harmony/Dredgion);
- **Gathering / Gatherables** (`gatherables`, `Gatherable`, `GatherableTemplate`, `GatherSkill`, gathering services and spawns);
- **Siege / Fortresses / Artifacts / Bases / Camps / Shields** (`siege`, `bases`, `shields`, `data/handlers/ai/siege/`, `SiegeService`, `BaseService`, `ShieldService`, appender `SIEGE_LOG`);
- **Conventional instance settings** (`instance_cooltimes`, `instance_exits`, `instance_bonusattrs`, `instance_buffs`);
- **Legions and Legion Dominion** (`legion`, `legion_dominion`, `LegionService`, `LegionDominionService`, DAOs, and exclusive packets);
- **Moro system** (`moros`, `MoroData`, `MoroService`);
- **Crafting, Recipes, and Craft Skills** (`recipes`, `RecipeData`, `CraftService`, `CraftSkillUpdateService`, `SielAnvil`, appender `CRAFT_LOG`);
- **World Raid** (`world_raid`, `WorldRaidService`);
- **NPC Shops** (`goodslists`, `npc_trade_list`, `TradeListData`, `GoodsListData`, exclusive NPC buy/sell packets);
- **Conventional NPC teleporters** (`teleport_location`, `npc_teleporter`, `TeleporterTemplate`).

### Categories Disabled in `static_data.xml` (Retained in Source Code)

These remain in source code for structural compatibility and possible future reuse, but are **not loaded** by `static_data.xml`:

- `portal_locs`, `portal_templates2`, `windstreams`, `fly_rings`, `roads`, `flypath_template`, `hotspot_template`;
- `rift_locations`, `staticdoor_templates`, `curing_objects`, `chest_templates`.

---

## 6. Retained Systems

The following core subsystems required by Aion Classic 5.0 and reusable by a future Battle Royale mode were kept intact:

- **Network and Authentication:** `NioServer`, Aion protocol (`GameConnectionFactoryImpl`, `AionConnection`, `CM_*`/`SM_*`), connections to `LoginServer` and `ChatServer`, `GeoIPFilterService`, `LocalWebServer` (Cloud Control API on port `17779`);
- **Generic Map and Instance Infrastructure:** `World`, `WorldMap`, `WorldMapInstance`, `WorldMapInstanceFactory`, `InstanceService`, `InstanceEngine`, `InstanceHandler`, `GeneralInstanceHandler`, `TeleportService.teleportTo(...)` — **essential** for future dynamic Battle Royale arenas/matches;
- **Entities, Players, and Combat:** `Player`, `Npc`, `VisibleObject`, `KnownList`, `PlayerController`, `CreatureController`, `AttackUtil`, `SkillEngine`, `EffectController`, `MotionData`, `PlayerInitialData`, `ItemData`, `NpcData`, `SkillData`, `SkillTreeData`, `TribeRelationsData`;
- **Movement, Collision, and Pathfinding:** `GeoService`, `GeoWorldLoader`, `NavService` (on-demand Recast/Detour), `PathDatService` / `NativePathData` (CryEngine `path.dat`), `ZoneService`, `SpawnEngine`, `AIEngine` (84 generic handlers retained);
- **Administration Infrastructure and Utilities:** `ChatProcessor` (107 commands retained), `ThreadPoolManager`, `IDFactory`, `CronService`, `DatabaseFactory` (in the `commons` module), `DatabaseSchemaService`, `HTMLCache`, `GameTimeService`, `ShutdownHook`.

---

## 7. Map Loading Behavior

1. `Config.load()` reads `config/main/world.properties` and populates `WorldConfig.ENABLED_MAPS`.
2. `EnabledMapsManager.getInstance().init()` parses `data/static_data/world_maps.xml` and indexes all 151 known maps by **numeric ID** (e.g. `800040000`), **normalized name** (e.g. `tiamaranta_mesa`), and **cName** (e.g. `ldf4b`).
3. For each token in `gameserver.world.enabled_maps`:
   - Validates that the map exists in the catalog. Otherwise, throws `GameServerError` with a clear message listing accepted formats;
   - Validates that required physical files are present on disk:
     - `data/geo/models.mesh` (shared mesh);
     - `data/geo/<mapId>.geo`;
     - `data/geo/<mapId>.png` (terrain/height map);
     - `data/nav/<mapId>.nav`;
     - `data/native-path/<mapId>_*/*.dat` (or `<mapId>/*.dat`).
   - If any required file is missing, **aborts startup** and lists the exact missing files — the server **never** silently starts with an incomplete map.
4. The server then logs the enabled maps and skipped maps.
5. While loading static data (`XmlMerger` -> `DataManager`), only XMLs belonging to enabled maps are read; `WorldMapsData`, `SpawnsData`, `ZoneData`, `MapWeatherData`, `GeoWorldLoader`, `NavData`, `NativePathData`, and `PathDatService` consult only `EnabledMapsManager` and completely ignore disabled maps.

---

## 8. `world.properties` Configuration

File: `config/main/world.properties`

```properties
# Central list of enabled maps (comma-separated).
# Accepts numeric ID (e.g. 800040000), normalized name (e.g. tiamaranta_mesa),
# or client cName (e.g. ldf4b) defined in data/static_data/world_maps.xml.
gameserver.world.enabled_maps = tiamaranta_mesa
```

**Required initial configuration:** `tiamaranta_mesa` only (`800040000`, `cName=LDF4b`).
All other 150 maps remain listed in `data/static_data/world_maps.xml`, but are disabled and not loaded.

---

## 9. Disable a Map

1. Open `config/main/world.properties`.
2. Remove the map identifier from `gameserver.world.enabled_maps` (keep at least one map enabled, such as `tiamaranta_mesa`).
3. Save the file and restart the GameServer.
4. `XmlMerger` detects the change in `__enabled_maps_signature__`, rebuilds `cache/static_data.xml` while skipping the disabled map's XMLs before reading them, and the map is no longer loaded.
5. *(Optional)* To free disk space, remove the disabled map's physical files from `data/geo/`, `data/nav/`, `data/native-path/`, and `data/static_data/spawns/`. **Never remove `data/geo/models.mesh`.**

---

## 10. Enable a New Map

1. Find the map in `data/static_data/world_maps.xml` and note its `id` (e.g. `210010000`), `name` (e.g. `Poeta` -> `poeta`), and `cName` (e.g. `lf1`).
2. Manually add all required physical files for the map (Section 11) and its desired spawn XMLs (Section 12).
3. Edit `config/main/world.properties` and add the map as a comma-separated value:
   ```properties
   gameserver.world.enabled_maps = tiamaranta_mesa, poeta
   ```
   *(Numeric IDs such as `800040000, 210010000` or cNames such as `ldf4b, lf1` are also accepted.)*
4. Restart the server and check the logs for confirmation from `EnabledMapsManager`, `XmlMerger`, `GeoWorldLoader`, and `World`.

---

## 11. Manually Add `.geo`, `.nav`, `.dat`, and Other Resources

When enabling a map with ID `<mapId>` and `cName` `<cname>`, copy its physical files to the following folders (in both the source tree and the published `GameServer-BattleRoyale` directory, unless republishing through a full build):

| File Type | Relative Destination | Required? | Notes |
| :--- | :--- | :---: | :--- |
| Shared meshes | `data/geo/models.mesh` | Yes | Shared by all maps — already present; never delete |
| Map geometry | `data/geo/<mapId>.geo` | Yes | Required for `GeoWorldLoader` collision/raycast |
| Terrain (height map) | `data/geo/<mapId>.png` | Yes | Required for terrain reading in `GeoWorldLoader` |
| Navigation mesh | `data/nav/<mapId>.nav` | Yes | Used on demand by `NavService` (Recast/Detour) |
| Native CryEngine data | `data/native-path/<mapId>_<cname>/<cname>-path.dat` | Yes | Used by `PathDatService` / `NativePathData` |
| Zones *(optional)* | `data/static_data/zones/<mapId>.xml` | No | Loaded automatically if present and the map is enabled |

---

## 12. Add Spawn XMLs for a New Map

1. Put the map's spawn XMLs in `data/static_data/spawns/Npcs/`, using the map ID as the filename prefix:
   ```text
   data/static_data/spawns/Npcs/<mapId>_<Map_Name>.xml
   ```
   Existing Tiamaranta Mesa examples:
   - `data/static_data/spawns/Npcs/800040000_Tiamaranta_Mesa.xml`
   - `data/static_data/spawns/Npcs/800040000_Tiamaranta_Mesa_Baus.xml`
2. Make sure `<spawn_map map_id="<mapId>">` exactly matches the map ID enabled in `world.properties`.
3. You do not need to edit `static_data.xml`. The `<import file="spawns" singleRootTag="true" />` directive automatically finds XMLs whose `<mapId>` is enabled in `EnabledMapsManager`, skipping disabled-map XMLs before reading them.

---

## 13. Validate That a Map's Files Are Complete

There are two validation methods:

1. **Automatic startup validation (`EnabledMapsManager`):** When the server starts, `EnabledMapsManager` checks all five physical requirements (`models.mesh`, `<mapId>.geo`, `<mapId>.png`, `<mapId>.nav`, and `data/native-path/<mapId>_*/*.dat`). If any file is missing, the process immediately aborts with `GameServerError` listing the exact missing path.
2. **Unit-test validation (`EnabledMapsManagerTest`):**
   ```powershell
   mvn -P battleroyale -pl game-server-battleroyale -Dtest=EnabledMapsManagerTest test
   ```
   Tests cover identifier resolution (ID, name, and cName), rejection of unknown identifiers, detection of missing physical files, multiple simultaneous maps, and pre-read XML-file filtering.

---

## 14. Build the GameServer

Requirements: **JDK 25** (`JAVA_HOME` set to JDK 25) and **Apache Maven 3.9+**.

From the `Código Fonte - Source Code/` root directory (one level above this directory):

1. **Build and install the shared `commons` module** (whenever `commons/` changes):
   ```powershell
   mvn -f pom.xml -pl commons clean install
   ```
2. **Build, run the full test suite, and package `game-server-battleroyale`:**
   ```powershell
   mvn -f pom.xml -P battleroyale -pl game-server-battleroyale clean package
   ```

Artifacts are written to `game-server-battleroyale/target/`:
- `game-server-battleroyale-LostAcademyGroup.jar`
- `game-server-battleroyale.zip` (complete package as defined in `assembly.xml`)

Results validated in the current delivery:
- `commons`: **13/13 tests passed** (`0` failures, `0` errors);
- `game-server-battleroyale`: **150/150 tests passed** (`0` failures, `0` errors, `3` external-client tests skipped because no local client was available).

---

## 15. Deploy a New Local Version

**This procedure is for local development only. Never publish Battle Royale files or releases to GitHub.** To deploy to `../Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/`:

1. **Always preserve** local settings in the deployed environment (`config/network/*`, `config/mygs.properties`, `sql/`). **Never** overwrite local credentials or save backups inside the deployed directory.
2. Copy the newly built JAR:
   - From `target/game-server-battleroyale-LostAcademyGroup.jar` -> to `../Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/libs/game-server-battleroyale-LostAcademyGroup.jar`.
   - If `commons` changed, also update `commons-LostAcademyGroup.jar` in the `libs/` folders of `GameServer-BattleRoyale`, `ChatServer`, and `LoginServer`.
3. If files under `config/main/`, `config/logback.xml`, `data/handlers/`, or `data/static_data/` changed:
   - Sync changed files while preserving local overrides;
   - Make sure **no** physical file (`.geo`, `.png`, `.nav`, `.dat`) or spawn XML for a disabled map is copied into the final product;
   - Remove `../Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/cache/` to force a clean `static_data.xml` rebuild and full XSD validation on the next boot.

---

## 16. Start the Server

Always start the server through the orchestrator executable in the final-product directory:

```text
../Emulador Compilado - Compiled Emulator (For Use)/Aion Classic - EMULADOR.exe
```

In `../Emulador Compilado - Compiled Emulator (For Use)/Config/config.json`, the environment is configured to start **only**:

1. **ChatServer** (`-Xms72m -Xmx72m`, client port `10241`, GS port `9021`);
2. **LoginServer** (`-Xms48m -Xmx48m`, client port `2106`, GS port `9014`);
3. **GameServer Battle Royale** (`-Xms1G -Xmx6G`, GSID `3`, client port `7779`, Cloud Control API `127.0.0.1:17779`).

`gameforge` (`GSID 1`, port `7777`) and `remake` (`GSID 2`, port `7778`) are disabled and **are not started**.

---

## 17. Monitoring Logs

| Component | Log File (relative to `../Emulador Compilado - Compiled Emulator (For Use)/`) | Contents |
| :--- | :--- | :--- |
| Orchestrator (Launcher) | `logs/YYYY-MM-DD.log` | Boot sequence, database validation, and port readiness |
| GameServer Battle Royale | `GameServer-BattleRoyale/log/server_console.log` | Full startup, map, spawn, memory, and network log |
| GameServer Battle Royale | `GameServer-BattleRoyale/log/server_warnings.log` | `WARN` entries only |
| GameServer Battle Royale | `GameServer-BattleRoyale/log/server_errors.log` | `ERROR` entries only (should remain empty: 0 bytes) |
| LoginServer | `LoginServer/log/server_console.log`, `server_warnings.log`, `server_errors.log` | Authentication and GSID 3 registration |
| ChatServer | `ChatServer/log/server_console.log`, `server_warnings.log`, `server_errors.log` | Chat service and GSID 3 registration |

---

## 18. Troubleshooting Startup

- **`Unknown map identifier '...' in gameserver.world.enabled_maps` error:** the token specified in `config/main/world.properties` does not exist in `data/static_data/world_maps.xml`. Check that the ID, name, or `cName` is correct.
- **`Cannot initialize GameServer Battle Royale because enabled map(s) are missing required physical files` error:** a map was enabled without all required files (`.geo`, `.png`, `models.mesh`, `.nav`, `*-path.dat`). Add the files listed in the error message (Section 11).
- **XSD validation failure in `cache/static_data.xml`:** check whether any manually edited XML violates its corresponding `.xsd`, delete `cache/`, and restart.
- **Database connection failure (`ERROR`):** check that both `config/network/database.properties` and `../Config/config.json` (the `databases.battleroyale` section) point to an accessible MySQL instance with the `aionclassic_gs3` database active.
- **Port `7779` or `17779` is already in use:** stop old `java.exe` / `Aion Classic - EMULADOR.exe` instances before restarting.

---

## 19. How the Database Connection Works

Database initialization is managed by `com.aionemu.commons.database.DatabaseFactory` (in the `commons` module), called through `DatabaseFactory.init("battleroyale")`:

1. **Attempt 1 (Primary):** reads `config/network/database.properties`. Before instantiating `HikariDataSource`, it performs a lightweight probe through `DriverManager.getConnection(...)`.
2. **Expected Fallback Flow (`WARN`, not `ERROR`):** if the primary source is unavailable (for example, `database.properties` uses the default `127.0.0.1:3306` while the actual MySQL instance is configured in `../Config/config.json`), attempt 1 is logged at **`WARN`** level—without triggering a false `ERROR` in `HikariPool`—and automatically falls back to `../Config/config.json` (`databases.battleroyale`).
3. **Attempt 2 (Fallback):** reads `../Config/config.json` with a pure Java JSON parser (`SimpleJsonParser`, eliminating `sun.misc.Unsafe` warnings on JDK 25), opens the `HikariDataSource`, and logs the source that actually connected at **`INFO`** level.
4. **Definitive Failure (`ERROR`):** if no fallback is configured or **both** sources fail, `DatabaseFactory` logs a complete **`ERROR`** with the detailed cause and stops startup to protect service integrity.

---

## 20. Adding Battle Royale Modules in the Future

All future Battle Royale mode development should be organized modularly under `src/com/lostacademy/battle-royale/` (and subpackages such as `match/`, `lobby/`, `zone/`, `loot/`, `ranking/`, and `config/`), integrating with the preserved core through:

- `WorldMapInstanceFactory` / `InstanceService` / `InstanceHandler` to create and isolate match arenas;
- `EnabledMapsManager` to add arena maps as needed;
- `TeleportService.teleportTo(...)` to transition between the lobby (Tiamaranta Mesa) and matches;
- Combat, death, and movement listeners in `PlayerController` and `World`, without reintroducing conventional PvE systems.

---

## 21. Purpose of the `com.lostacademy.battle-royale` Namespace

The `src/com/lostacademy/battle-royale/` directory (currently preserved with `.gitkeep`) is the **architectural space reserved exclusively for future Battle Royale domain logic**. Keeping it separate from the `com.aionemu.gameserver.*` core ensures:

- Low coupling between the Aion Classic 5.0 base engine and Battle Royale's proprietary rules;
- Easier maintenance, isolated unit testing, and incremental development;
- Prevention of cross-contamination with removed legacy systems.

---

## 22. Features Not Yet Implemented

In strict accordance with this phase's scope (pure architectural restructuring), **none** of the following mechanics have been implemented yet:

- Match management system (lifecycle, countdown, and shutdown);
- Matchmaking and entry queues;
- Functional preparation lobby in Tiamaranta Mesa;
- Safe zones (progressive safe areas);
- Gas waves / storm closure and damage outside the safe zone;
- Elimination system and survivor count;
- Battle Royale team / duo / squad system;
- Battle Royale-specific loot system (dynamic chests, airdrops, and match weapon/armor tables);
- End-of-match rewards;
- Battle Royale match rankings and statistics.


---

# 23. Complete Technical Documentation — New Battle Royale Combat Formula (Aion Classic 5.0)

> This technical documentation is integrated into the main `README.md` while fully preserving the preceding Sections 1–22. It describes, at a maintenance-engineering level, the combat formula exclusive to **Battle Royale** mode (`src/com/lostacademy/battle-royale/br/combat/`), isolated from the traditional MMORPG by the `DamageCalculator.isBattleRoyaleCombat(attacker, defender)` guard and configured through `config/main/battleroyale.properties` (`CombatConfig`).

---

## 23.1. How the Original System Worked (Aion Classic 5.0 MMORPG)

In the emulator's conventional core (`AttackUtil.java`, `StatFunctions.java`, `PlayerGameStats.java`, `HealEffectTemplate.java`, `ShieldEffect.java`):

- **Physical Attacks (`AttackUtil.calculatePhysAttackResult` + `StatFunctions.calculateAttackDamage`):**
  - Randomly rolled `Rnd(minDamage, maxDamage)` for the main-hand weapon, multiplied it by `Power / 100`, added the physical attack `bonus`, and added `0` to `hitCount - 1` random extra hits of `+10%` each (`amplifyDamageByAdditionalHitCount`).
  - Subtracted defense strictly linearly: `damage = damage - (PDef / 10)` (`AttackUtil.subtractDefense`), causing any attack below `PDef / 10` to collapse to `1` and allowing any very high burst to pass through with almost no percentage mitigation.
  - Critical multipliers varied aggressively by weapon (`Dagger 2.3x`, `Sword 2.2x`, `Mace 2.0x`, `Greatsword/Spear 1.8x`, `Bow/Staff 1.7x`), with no single-hit cap.
- **Magical Attacks (`StatFunctions.calculateMagicalSkillDamage`):**
  - Multiplied base damage linearly by `(1 + effMagicBoost / (Knowledge * 10))` with `MagicBoost` reaching `2900` (~`3.5x–3.9x` raw multiplier), followed by linear elemental defense `(1 - elemDef / denom)` and linear subtraction of `MDef / 10`.
- **MMORPG PvP and Equipment Modifiers:**
  - Applied `PVP_DAMAGE_RATIO = 0.51f`, then `1 + (PvpAttack - PvpDefense) / 1000` (with caps up to `+1000/-1000`, creating differences of `> 200%` between PvE and Abyss PvP items).
  - Enchantments `+1..+20` added direct attack to the base (`bonus=false`, rescaled by Power/Knowledge), along with exceed `+20` skills and `EnchantSynergyService`.
  - Weapon fusions (`ArmsfusionService`) added `+10%` of average damage + `+10%` Magic Boost + all manastones and modifiers from the secondary weapon.
  - Godstones could trigger explosive procs of up to `3,760` raw damage in a single hit.
  - Combat stats scaled with level (`1..79`) through `PlayerClass.createStatsTemplate(level)`.

---

## 23.2. Which Formulas Were Changed (Exclusively in the BR Context)

All interceptions take effect only when `CombatConfig.FORMULA_ENABLED = true` and at least one combatant is in an active match (`MatchManager.getInstance().isInMatch(...)`):

| Core Point | Original Method | New BR Implementation |
| :--- | :--- | :--- |
| Physical auto-attack | `AttackUtil.calculatePhysAttackResult` | `DamageCalculator.calculateAutoAttack(..., false, NONE)` |
| Magical auto-attack | `AttackUtil.calculateMagAttackResult` | `DamageCalculator.calculateAutoAttack(..., true, element)` |
| Instant skill damage | `AttackUtil.calculateSkillResult` | `DamageCalculator.calculateSkillEffect(...)` |
| DoTs (`SpellAttack`, `Bleed`, `Poison`) | `AttackUtil.calculateMagicalOverTimeSkillResult` | `DamageCalculator.calculateDotDamage(...)` |
| Healing (skills and potions) | `HealEffectTemplate.calculateHealValue` | `DamageCalculator.adjustHealValue(...)` |
| Absorption shields | `ShieldEffect.startEffect` | `DamageCalculator.adjustShieldPool(...)` |
| Base stats by level | `PlayerGameStats.updateStatsTemplate` | `BaseStatsNormalizer.getNakedMaxLevelTemplate(cls)` (fixed naked level `79`) |
| Fall damage upon landing from the Bus | `StatFunctions.calculateFallDamage` | Returns `0` during post-jump landing immunity |

---

## 23.3. Which Formulas Are Still Used

The following remain intact (both outside BR and as structural support inside BR):

- **Outside BR matches:** 100% of the original Aion Classic 5.0 pipeline remains unchanged.
- **Inside BR matches (reused):**
  - Range checks, line of sight (`GeoService.canSee`), attack speed (`ATTACK_SPEED`), and cast speed (`Skill.updateCastDurationAndSpeed`, maximum reduction of 75%);
  - Physical dodge checks (`StatFunctions.checkIsDodgedHit`), blocking (`checkIsBlockedHit`), parrying (`checkIsParriedHit`), and base magic resistance (`calculateMagicalResistRate`, PvP cap of 50%);
  - Control-effect application pipeline (`EffectTemplate.checkEffectResistRate`), shield observers (`AttackShieldObserver`—reflection, MP shield, protection), and `CreatureLifeStats` / `AggroList` management.

---

## 23.4. How the New Formula Works (Deterministic Overview)

The new formula (`br.combat.DamageCalculator`) was designed around five principles:

1. **Damage Determinism:** removes weapon `min/max` rolls, random `rnddmg`, and random `hitCount` *multi-hit*. Given the same combat state, the calculated damage is always identical.
2. **Asymptotic (Hyperbolic) Mitigation:** replaces linear `def / 10` subtraction with smooth curves $M(d) = \frac{d}{d + K}$, preventing zero damage or threshold collapses.
3. **Rarity and Progression Compression:** the difference between a `COMMON` and `MYTHIC` weapon is strictly limited to **`1.00x → 1.40x`** (`RaritySystem`).
4. **Controlled TTK and Anti-One-Shot:** the global PvP scale (`0.85`), critical compression (`1.15x..1.45x`), 14-class balance matrix (`ClassBalance`), and single-hit cap (**maximum 22% of the target's maximum HP per hit**) ensure tactical combat with a TTK between **~11s and ~36s**, without *one-shots*.
5. **Level Isolation:** the 15 BR levels never change combat stats; all players start with the exact naked level-79 stats for their class.

---

## 23.5. Physical Damage Calculation (`DamageCalculator.computePhysicalDamage`)

1. **Deterministic Weapon Power (`EquipmentStats`):**
   $$W = \max\!\left(45,\; \frac{\text{minDmg} + \text{maxDmg}}{2} \times 0.75 \times R_{\text{rarity}}\right) \times (1 + B_{\text{enchant}} + B_{\text{fusion}})$$
2. **Effective Attack (`AP`):**
   $$B_{\text{atk}} = \frac{(P_{\text{bonus}} \times 0.45 \times 0.45) \times 240}{(P_{\text{bonus}} \times 0.45 \times 0.45) + 240}$$
   $$\text{AP} = \max\!\left(10,\; W + B_{\text{atk}} + (\text{Power} - 100) \times 0.85\right)$$
3. **Raw Damage (`Raw`):**
   - **Auto-attack (main hand):** $\text{Raw} = \text{AP} \times 0.90$ (off-hand in *dual-wield* = deterministic `35%` of the main-hand final damage).
   - **Physical skill:** $\text{Raw} = (\text{AP} \times 1.05) + (\text{SkillBase} \times 0.78) + (\text{ActionBonus} \times 0.78)$.
4. **Finalization (`finalizeDamage`):**
   $$\text{FinalDamage} = \min\!\Big(\lfloor 0.22 \times \text{MaxHP}_{\text{target}} \rfloor,\; \max\!\big(1,\; \text{round}(\text{Raw} \times M_{\text{buff}} \times M_{\text{crit}} \times P_{\text{mit}} \times S_{\text{mode}} \times M_{\text{pvpGear}} \times C_{\text{atk}} \times C_{\text{def}})\big)\Big)$$
   where $S_{\text{mode}} = 0.85$ (PvP) or $1.15$ (PvE).

---

## 23.6. Magical Damage Calculation (`DamageCalculator.computeMagicalDamage`)

1. **Effective Asymptotic Magic Boost (no linear explosion):**
   $$\text{effMB} = \min\!\Big(1200,\; \max\!\big(0,\; (\text{MB}_{\text{caster}} - \text{MSup}_{\text{target}}) \times 0.45\big)\Big)$$
   $$F_{\text{magic}} = 1.0 + \frac{\text{effMB}}{\text{effMB} + 900.0}$$
   *(Absolute maximum: $1 + 1200/2100 \approx 1.571\times$, compared with up to $3.9\times$ in the MMORPG.)*
2. **Knowledge Factor (`Knowledge`):** $F_{\text{know}} = \text{clamp}(\text{Knowledge} / 100.0,\; 0.75,\; 1.30)$.
3. **Raw Damage (`Raw`):**
   - **Magical auto-attack:** $\text{Raw} = W \times 0.90 \times F_{\text{magic}} \times F_{\text{know}}$.
   - **Instant spell:** $\text{Raw} = (\text{SkillBase} \times 0.78 + W \times 0.35 + \text{ActionBonus} \times 0.35) \times F_{\text{magic}} \times F_{\text{know}}$.
4. Follows the same `finalizeDamage` pipeline with magical + elemental mitigation.

---

## 23.7. Critical System (`CriticalCalculator`)

- **Critical Chance:**
  $$P_{\text{crit}} = \text{clamp}\!\left(\frac{\text{Crit}_{\text{atk}} - \text{CritResist}_{\text{def}}}{1000.0} \times \frac{\text{skillProbMod}}{100},\; 0.05,\; 0.40\right)$$
  *(Always between **5%** and **40%**—never effectively 0% and never guaranteed 100% by inflated stats.)*
- **Critical Multiplier:**
  $$M_{\text{crit}} = \text{clamp}\!\left(1.30 + \Delta_{\text{weapon}} + \frac{\text{CritBoost} + \text{skillCritAdd}}{1000.0} - \frac{\text{Fortitude}}{1500.0},\; 1.15,\; 1.45\right)$$
  - Physical weapon deltas: Dagger `+0.10`, Sword/Bow `+0.07`, Mace/Greatsword/Spear `+0.05`, Staff `+0.03`, other `+0.02`, magical `+0.00`.
  - Even a dagger with the maximum bonus cannot exceed **`1.45x`** (compared with `2.3x+` in the MMORPG).

---

## 23.8. Mitigation System (`DefenseCalculator`)

- **Physical Mitigation:** $M_P = \min\!\left(0.55,\; \frac{P_{\text{eff}}}{P_{\text{eff}} + 2200}\right)$, where $P_{\text{eff}} = \text{PDef} \times R_{\text{armor}} \times (1 + E_{\text{armor}})$.
- **Magical Mitigation:** $M_M = \min\!\left(0.50,\; \frac{M_{\text{eff}}}{M_{\text{eff}} + 1800}\right)$.
- **Elemental Mitigation (elemental spells only):** $M_E = \min\!\left(0.25,\; \frac{\text{ElemDef}}{\text{ElemDef} + 1600}\right)$.
- **Shield Block (`BLOCK`):** deterministic `25%` reduction (limited by the shield's `reduceMax * 0.55`, with a `10%` floor).
- **Parry (`PARRY`):** deterministic `20%` reduction.
- **Global Mitigation Cap:** $P_{\text{mit}} = \max\!\big(0.35,\; (1 - M_{\text{prim}}) \times (1 - M_E) \times F_{\text{block/parry}}\big)$—no player can reach more than **65%** combined reduction.

---

## 23.9. How Equipment Affects Damage (`RaritySystem` & `EquipmentStats`)

| Rarity (`ItemQuality`) | Offensive Multiplier | Defensive Multiplier |
| :--- | :---: | :---: |
| `JUNK` | `0.94x` | `0.96x` |
| `COMMON` | `1.00x` | `1.00x` |
| `RARE` | `1.08x` | `1.06x` |
| `LEGEND` | `1.16x` | `1.12x` |
| `UNIQUE` | `1.24x` | `1.18x` |
| `EPIC` | `1.32x` | `1.24x` |
| `MYTHIC` | `1.40x` | `1.30x` |

- **Weapons:** define the deterministic weapon core $W$ from the midpoint `(min+max)/2`, compressed by `0.75 × R_offensive`.
- **Armor:** the average rarity and enchantment level of equipped pieces increases effective defense along the asymptotic curve.
- **Shields:** enable deterministic block reduction (`25%`), capped by `reduceMax * 0.55`.
- **Accessories:** their modifiers pass through the Python recalculator (`br_recalculator.py`) and the attack/critical/PvP soft caps in `ModifierAuditPolicy`.

---

## 23.10. Enchantment Handling (`ModifierAuditPolicy.computeEnchantBonus`)

- In the MMORPG, `+15/+20` enchantments and enchantment synergies produced explosive scaling.
- In Battle Royale:
  - Each enchantment level grants **`+1.0%`** (`br.combat.enchant_bonus_per_level = 0.01`).
  - The effective level is strictly capped at **`+10`** (`br.combat.enchant_max_effective_level = 10`, for a maximum of **`+10%`**). Enchantments from `+11` to `+20` have exactly the same effect as `+10`.
  - In the recalculated XML files (`tools/br_recalculator.py`), the attributes in `enchant_templates.xml` and `enchant_synergy.xml` are compressed by `0.35x`.

---

## 23.11. Consumable Handling (`ConsumableAdapter` & `LevelService`)

- **Carry limits:** controlled by the 15 BR levels in `experience_table.xml` (`potion_cap`: `5→25`, `scroll_cap`: `5→25`, `food_cap`: `3→12`, `candy_cap`: `1→6`).
- **Combat effectiveness:**
  - **Potions (`POTION`):** healing is scaled by **`0.65x`** (`br.combat.potion_heal_scale`) through `HealEffectTemplate` -> `DamageCalculator.adjustHealValue`, preventing unlimited healing under focused attacks.
  - **Food (`FOOD`):** modifiers are scaled by **`0.50x`** (`br.combat.food_stat_scale`).
  - **Scrolls (`SCROLL`):** modifiers are scaled by **`0.50x`** (`br.combat.scroll_stat_scale`); speed rates are capped at a safe maximum in the recalculator (`<= 25%`).
  - **Candies (`CANDY`):** transformation modifiers are scaled by **`0.35x`** (`br.combat.candy_stat_scale`), and visual height remains normalized in BR (`HeightNormalizer`), preventing hitbox advantages or excessive stats.

---

## 23.12. Manastone Handling (`ModifierAuditPolicy.compressBonusAttack`)

- Manastones remain equippable, but their offensive bonuses are compressed by `0.45 × 0.45`, then passed through the hyperbolic soft cap $\frac{240 s}{s + 240}$ (maximum asymptote of `+240` effective attack, even for extreme builds).
- In the Python recalculator (`br_recalculator.py`), all `462` manastones have their modifiers recalibrated idempotently (Attack `0.45x`, Magic Boost `0.35x`, Critical `0.50x`, HP `0.45x`).

---

## 23.13. Weapon Fusion Handling (`ModifierAuditPolicy.computeFusionBonus`)

- In the MMORPG, fusion (`ArmsfusionService`) added 10% of the secondary weapon's Attack/Magic Boost, all secondary modifiers, and secondary manastones.
- In Battle Royale, fusion is **converted into a fixed, capped bonus of `+5%`** (`br.combat.fusion_bonus_cap = 0.05`) to the primary weapon's deterministic power, preserving the system without creating double-damage disparities.

---

## 23.14. Skill Recalculation (`DamageCalculator` & `br_recalculator.py`)

- All active instant skills (`skillatk_instant`, `spellatk_instant`, `procatk_instant`, `delayedspellatk_instant`, `carvesignet`, `signetburst`) apply `0.78x` to their base damage value.
- Area skills with `shared="true"` retain proportional damage division by the number of targets hit.
- Passive skills (`wpnmastery`, `armormastery`, `shieldmastery`) remain valid, with their modifiers controlled by the attack/defense/buff caps.
- Godstones (`ItemGroup.GODSTONE`) are multiplied by **`0.35x`** and capped at an absolute maximum of **`320` damage** (`br.combat.godstone_max_damage = 320`).
- The `tools/br_recalculator.py` script processed all `12,532` skills (`4,393` modified in `data/static_data/battle_royale/recalculated/skills/skill_templates.xml`).

---

## 23.15. Damage over Time (DoT) Calculation (`DamageCalculator.calculateDotDamage`)

- `SpellAttackEffect`, `BleedEffect`, and `PoisonEffect` pass through `AttackUtil.calculateMagicalOverTimeSkillResult` -> `DamageCalculator.calculateDotDamage(...)`.
- They apply `br.combat.dot_tick_scale = 0.40` to base magical/physical damage, respect asymptotic mitigation, the global PvP scale (`0.48`), and the class matrix, providing sustained tactical pressure without passively eliminating targets in 3 seconds.

---

## 23.16. Buff and Debuff Handling (`ModifierAuditPolicy.clampBuffMultiplier`)

- All active/temporary skill and consumable buffs and debuffs are preserved to retain Aion's tactical identity.
- However, the net offensive damage multiplier is strictly bounded to **`[0.55x, 1.45x]`** (`br.combat.buff_net_min_multiplier` / `max_multiplier`), and combined defensive mitigation never exceeds **`65%`** (`br.combat.max_total_mitigation = 0.65`).
- Absorption shields (`ShieldEffect`) have their pool scaled by **`0.60x`** (`br.combat.shield_absorb_scale`), and class healing scales by **`0.65x × ClassBalance.healOutput`**, preventing endless stalemates in the final Safe Zone.

---

## 23.17. Class Balance (`ClassBalance`)

Calibrated directly against the actual naked level-79 stats of all **14 playable classes** in Classic 5.0:

| Class | Base HP (Naked Lv 79) | Damage Dealt (`damageDealt`) | Damage Taken (`damageTaken`) | Healing (`healOutput`) |
| :--- | ---: | :---: | ---: | ---: |
| **Templar** | `12,390` | `0.92x` | `1.00x` | `0.80x` |
| **Gladiator** | `11,917` | `0.96x` | `1.00x` | `0.85x` |
| **Brawler** | `11,917` | `0.96x` | `1.00x` | `0.85x` |
| **Revenant** | `11,312` | `0.97x` | `1.00x` | `0.85x` |
| **Soul Reaper** | `9,750` | `0.99x` | `0.99x` | `0.85x` |
| **Chanter** | `9,714` | `0.98x` | `0.99x` | `0.78x` |
| **Phoenix (Gunner)** | `9,714` | `0.99x` | `0.99x` | `0.85x` |
| **Assassin** | `9,696` | `1.00x` | `0.99x` | `0.85x` |
| **Cleric** | `8,651` | `0.95x` | `0.97x` | `0.72x` |
| **Luminess** | `8,587` | `0.98x` | `0.97x` | `0.76x` |
| **Bard** | `8,587` | `0.98x` | `0.97x` | `0.76x` |
| **Ranger** | `7,541` | `1.03x` | `0.94x` | `0.85x` |
| **Spiritmaster** | `7,513` | `1.00x` | `0.94x` | `0.80x` |
| **Sorcerer** | `6,977` | `1.02x` | `0.92x` | `0.80x` |

---

## 23.18. Full Numerical Examples

### Example A — Physical Skill: Gladiator (`UNIQUE +5`, Polearm `300–360`) vs. Assassin (`UNIQUE +5`, `PDef = 1500`)
1. Weapon midpoint: $(300 + 360) / 2 = 330$.
2. BR weapon power: $330 × 0.75 × 1.24 \text{ (Unique)} × (1 + 0.05 \text{ enchant}) = 322.25$.
3. Compressed attack bonus (`180` raw): $s = 180 × 0.45 × 0.45 = 36.45 \Rightarrow B_{\text{atk}} = \frac{36.45 × 240}{276.45} = 31.64$.
4. Power delta (`115`): $(115 - 100) × 0.85 = 12.75$.
5. Effective Attack: $\text{AP} = 322.25 + 31.64 + 12.75 = 366.64$.
6. Regular skill (`skillBase = 850`, `bonus = 100`): $\text{Raw} = (366.64 × 1.05) + (850 × 0.78) + (100 × 0.78) = 384.97 + 663.00 + 78.00 = 1125.97$.
7. Assassin mitigation: $P_{\text{eff}} = 1500 × 1.18 × 1.05 = 1858.5 \Rightarrow M_P = \frac{1858.5}{1858.5 + 2200} = 45.79\% \Rightarrow P_{\text{mit}} = 0.5421$.
8. PvP scale + Class Matrix: $1125.97 × 0.5421 × 0.85 × 0.96 \text{ (Glad)} × 0.99 \text{ (Sin)} = \mathbf{493\text{ damage}}$ (normal hit) or $493 × 1.35 = \mathbf{666\text{ damage}}$ (critical hit).

### Example B — Critical Instant Spell: Sorcerer (`UNIQUE +5`, `MB = 2200`, `Knowledge = 120`) vs. Templar (`MSup = 600`, `MDef = 1200`, `ElemDef = 100`)
1. `effMB`: $\min(1200, (2200 - 600) × 0.45) = 720 \Rightarrow F_{\text{magic}} = 1 + 720 / (720 + 900) = 1.4444$.
2. `F_know`: $120 / 100 = 1.20$.
3. Burst spell (`skillBase = 2200`, `bonus = 200`, `W = 322.25`): $\text{Raw} = (1716 + 112.79 + 70) × 1.4444 × 1.20 = 3291.2$.
4. Magical critical (`1.30x`): $3291.2 × 1.30 = 4278.6$.
5. Templar mitigation: $M_{\text{eff}} = 1200 × 1.18 × 1.05 = 1486.8 \Rightarrow M_M = 45.24\%$; $M_E = 100/1700 = 5.88\%$; $P_{\text{mit}} = 0.5476 × 0.9412 = 0.5154$.
6. PvP scale + Class Matrix: $4278.6 × 0.5154 × 0.85 × 1.02 × 1.00 = \mathbf{1,912\text{ damage}}$ (~`14.6%` of the Templar's `13,090` HP, strictly below the `22%` / `2,879` cap and far from a one-shot).

---

## 23.19. Combat Examples (Rotation and TTK Simulation)

In a balanced 1v1 fight (`UNIQUE +5` gear, any BR level):
- **Gladiator vs. Assassin (`HP ~10,396`):** 4 auto-attacks (~`150`), 5 regular skills (~`493`), and 1 heavy critical skill (~`1,150`) per 10-second cycle -> **DPS ~422, TTK ~24.6s** (vs. Sorcerer, `HP ~7,677`: **TTK ~14–16s**; vs. Templar, `HP ~13,090`: **TTK ~33–36s**), allowing tactical reactions, potion and shield use, movement, and positioning in the Safe Zone.
- **Sorcerer vs. Templar (`HP ~13,090`):** a rotation of 2 auto-attacks + 5 spells + 1 critical burst + 3 DoT ticks -> **TTK ~22–26s** without one-shots, keeping the Templar resilient on the front line while the Sorcerer maintains sustained pressure.

---

## 23.20. Changing Balance Parameters

All **46 parameters** of the combat formula are centralized under `# 6. Exclusive Battle Royale Combat Formula` in `config/main/battleroyale.properties` (`CombatConfig.java`):
- To speed up global PvP TTK: increase `br.combat.global_pvp_scale` (for example, `0.85` -> `0.95`).
- To reduce the impact of critical hits: adjust `br.combat.crit_base_multiplier` and `br.combat.crit_max_multiplier`.
- To adjust the anti-one-shot cap: change `br.combat.max_single_hit_hp_fraction` (default `0.22`).
- To recalculate static XML files in sync: edit or pass a `--config` file to `tools/br_recalculator.py`.
- After changing `battleroyale.properties`, restart the Battle Royale GameServer and rerun `Phase4CombatFormulaTest`.

---

## 23.21. Known Limitations

1. **Skills with `percent="true"` (fixed percentage damage scripted directly):** effects that directly remove HP outside `AttackUtil` (for example, custom AI scripts for special monsters) do not pass through the `DamageCalculator` pipeline unless they use `DamageEffect`.
2. **Passive modifiers shown in the client's status window (`SM_STATS_INFO`):** the native Aion 5.0 client displays raw inventory PAttack/MagicBoost values in the `P` screen, while the server applies deterministic compression during actual damage calculation (unless the XML files generated by `br_recalculator.py` are also applied in synchronized mode to the client package).
3. **Crowd-control effects (CC — Stun, Fear, Sleep):** retain native Classic 5.0 durations and resistances to preserve authentic class gameplay; future CC diminishing-return adjustments can be attached directly to `Effect.java`.

---

## 23.22. Running the Validation Tests

From the `Código Fonte - Source Code/` directory:

```powershell
# Run only the combat formula validation suite (determinism, DPS, TTK, mitigation, 14 classes)
mvn -f pom.xml -P battleroyale -pl game-server-battleroyale -Dtest=Phase4CombatFormulaTest test

# Run the complete Battle Royale + core test suite
mvn -f pom.xml -P battleroyale -pl game-server-battleroyale test
```

---

# 24. Persistent Corpses and Loot System (15 Items)

Implemented in `src/com/lostacademy/battle-royale/br/loot/` (`LootCategory`, `LootEntry`, `LootPrioritySelector`, `CorpseLootBox`, `LootManager`) and configured in section `# 7` of `config/main/battleroyale.properties` (`LootConfig`).

## 24.1. Persistent Corpse Rendering and MOB-Style Animation

- When a player dies during a BR match (`PlayerController.onDie`), the resurrection dialog (`SM_DIE`) is suppressed, and all `CM_REVIVE`, movement (`CM_MOVE`), attack (`CM_ATTACK`), and spell (`CM_CASTSPELL`) requests are blocked for the eliminated player.
- The character's body remains rendered on the ground (`CreatureState.DEAD`).
- At the exact death coordinates (`x, y, z, heading`), `LootManager` creates a **neutral Loot Proxy NPC** (`br.loot.corpse_proxy_npc_id = 206248`, `ai=noaction`, `tribe=USEALL`) in a dead state with the loot glow (`SM_LOOT_STATUS.LOOT_ENABLE`). It fully reuses the native 5.0 MOB-loot client flow (`START_LOOT`/`END_LOOT`, the `DlgLooting` window via `SM_LOOT_ITEMLIST`, collection via `CM_LOOT_ITEM`, and the glow when entering the field of view via `DropService.see`).

## 24.2. Priority Hierarchy (11 Categories) and Overflow Strategy (> 15 Items)

All valid items (equipped and inventory items, excluding Kinah and quest items) are deterministically ordered by:
`Category (1..11) ASC → Rarity DESC → Enchantment DESC → Item Level DESC → Quantity DESC → ItemID ASC`:

1. **Equipped** at the time of death (`EQUIPPED`)
2. **Weapons** (`WEAPON`)
3. **Armor** (`ARMOR`)
4. **Shields** (`SHIELD`)
5. **Accessories** (`ACCESSORY`)
6. **Generic consumables** (`CONSUMABLE`)
7. **Potions** (`POTION`)
8. **Scrolls** (`SCROLL`)
9. **Foods** (`FOOD`)
10. **Candies** (`CANDY`)
11. **Other valid items** (`OTHER_VALID`)

**Overflow strategy (`br.loot.overflow_strategy`):** excess items beyond the 15 displayed are never silently discarded. They are logged for audit (`visible`, `overflow`, `total`) and handled according to the configured policy:

- `PRIORITY_TOP_15` *(default)*: makes only the 15 highest-priority items available for collection, records excess items in the audit log, and closes and cleans up the corpse once all 15 slots are empty.
- `ROLLING_WINDOW_15`: keeps at most 15 slots visible at a time in the `DlgLooting` window, promoting the next highest-priority item from the overflow queue as slots are collected.

## 24.3. Anti-Duplication, Cleanup, and Game Modes

- Each `CorpseLootBox` has an exclusive session lock (`tryOpen`/`releaseLooter`) and a per-slot `ReentrantLock` plus `AtomicLong`/`AtomicBoolean` (`claimSlot`), preventing duplication even under simultaneous concurrent requests in Solo, Duo, Trio, or Squad.
- Loot collection respects the BR-level consumable limit (`LevelService.getRemainingConsumableCapacity`) and performs an exact rollback if the looting player's inventory is full.
- When emptied (or when `br.loot.corpse_max_lifetime_seconds` expires or the match ends), the proxy is removed, and the dead player's body is cleaned up and returned to the lobby.

---

# 25. Safe Zone, Identity, Serial Killer, Anti-Zerg, Victory, and Manual Configuration

## 25.1. Dynamic 40-Minute Safe Zone and Client Integration (`version.dll` + `LostSocket`)

- **Configurable phases (`br.storm.phases.spec`):** 8 progressive phases (1,935 seconds total, within 2,400 seconds / 40 minutes), validated against the playable bounds, NavMesh, and elevation (`z > water_level + 8m`) of Tiamaranta Mesa (`800040000`).
- **Dynamic generation:** each match generates distinct random initial, intermediate, and final centers (never fixed, never in the ocean or outside the geometry).
- **5.0 client (`version.dll` -> `battleroyale_hud.h`):** connects asynchronously over RFC 6455 WebSocket to `LostSocket` (port `2132`, token `LostAcademyGroup`) and renders directly in DirectX 9:
  - The current Safe Zone, with closure interpolated frame by frame;
  - The **next Safe Zone as a dashed outline** plus a dashed direction line;
  - The Battle Bus route and marker on the **Minimap** and **Full Map (`M` / `F10`)**;
  - A pulsing purple Storm vignette and Fortnite-style HUD panel (phase, timers, alive players, personal kills, squad kills, and central banner).
  - It remains **100% dormant** outside BR matches (no impact on the GameForge and Remake servers).

## 25.2. Solo/Group States, Anonymization, and Height Normalization

- `Player.isSoloBR()` / `Player.GroupBR()` / `Player.isInBR()` centralize the `isEnemyFrom`, `isAggroIconTo`, and `isInSameTeam` checks for combat, skills, healing, buffs, and visibility.
- **Anonymization (`IdentityManager`):** in Solo, all opponents receive random codenames that remain consistent during the match (`Shadow-418`, `Valkyrie-703`); in Duo/Trio/Squad, teammates see real names and enemies remain masked in `SM_PLAYER_INFO` (name, title, note, rank), with `CM_VIEW_PLAYER_DETAILS` and `CM_CHAT_MESSAGE_WHISPER` blocked.
- **Height normalization (`HeightNormalizer`):** applies Lost Academy's exact uniform proportions and `height = 1.20f` in `SM_PLAYER_INFO`, without ever changing the character's persisted appearance outside BR.

## 25.3. Serial Killer and Anti-Zerg (Parameters, Criteria, and Limitations)

- **Serial Killer (`SerialKillerManager`):** ported from `InstanceSerialKiller` + `SerialKillerShoutIds` (IDs `1501365..1501483`), with reset window `br.serialkiller.reset_window_seconds = 90`, minimum `br.serialkiller.min_streak = 2`, automatic reset on death/match end, and announcements using masked codenames only.
- **Anti-Zerg (`AntiZergManager`):** ported from `PvpService_AntiZerg` with dynamic `instanceId` and team-aware behavior:
  - **Solo:** activates with `>= 3` distinct attackers within `12s` (`br.antizerg.solo_attacker_threshold`).
  - **Duo / Trio / Squad:** never penalizes teammates; activates only when `>= 2` hostile teams focus the same victim simultaneously (`br.antizerg.cross_team_threshold`), or when the number of attackers exceeds the mode limit (Duo `>= 3`, Trio `>= 4`, Squad `>= 5`).
  - **Effect:** grants the victim a damage-taken reduction (`35%`) and applies an offensive penalty to the zerg attackers (`-25%`) for `12s` (`br.antizerg.protection_duration_seconds`).
  - **Known limitations:** counts distinct attackers recorded by `DamageCalculator` within the sliding window; indirect damage from the Storm or MOBs is not included in the zerg count.

## 25.4. Victory Condition (`VictoryManager`)

- **Solo:** the last surviving player wins (`LAST_PLAYER_STANDING`).
- **Duo / Trio / Squad:** the last surviving team wins (`LAST_TEAM_STANDING`).
- **Exceptional cases:** simultaneous deaths or a total disconnect end the match in `NO_SURVIVORS_DRAW`, immediately stop combat (`MatchState.ENDING`), record `MatchSummary`, clean up bodies/proxies/instances, and return players to the lobby.

## 25.5. Manual Lobby Ship and Registration NPC Settings

The Lobby Ship coordinates and registration NPC are active and configured in `config/main/battleroyale.properties`:

```properties
# 1. Exact spawn coordinates on the Lobby Ship for new BR characters
br.lobby.spawn.override.enable = true
br.lobby.spawn.map_id = 800040000
br.lobby.spawn.x = 1546.9
br.lobby.spawn.y = 363.2
br.lobby.spawn.z = 413
br.lobby.spawn.heading = 36

# 2. Registration NPC ID on the Lobby Ship (automatically invokes RegistrationNpcBridge on interaction)
br.lobby.registration.npc_id = 801743
```

---

# 26. Complete Audit of Removed and Disabled Systems and Post-Launch Improvements

This section documents **everything** that was **removed** or **permanently disabled** in the Battle Royale GameServer (`game-server-battleroyale`), as well as entry optimizations, anti-abuse safeguards, the database-backed native **AION Look (`SHIFT+R -> SHOP`)** store, and Lobby Ship rules.

## 26.1. Complete Matrix — Everything Removed or Disabled

### A. Systems Permanently Removed During the Architectural Restructuring (Code, XMLs, Handlers, and Configs)

- **Housing and Villages (Oriel / Pernon):** houses, studios, construction, decoration, furniture, house scripts, auctions, rent/maintenance, butlers/portals, `TownService`/`TownDAO`/`town_spawns`, `housing.properties`, `CM_HOUSE_*`/`SM_HOUSE_*`/`CM_PLACE_BID`/`SM_TOWNS_LIST`.
- **Quests:** `data/handlers/quest/`, `data/handlers/ai/quests/`, `QuestEngine`, `QuestService`, `QuestState`, `PlayerQuestList`, `PlayerQuestListDAO`, `quest_data`, `quest_script`.
- **Conventional PvE Instances and Auto-Group:** `data/handlers/instance/`, `data/handlers/ai/instance/` (304 handlers removed), `AutoGroupService`, `instance_cooltimes`, `instance_exits`, `instance_bonusattrs`, `instance_buffs`.
- **Sieges, Fortresses, Artifacts, Bases, Camps, and Shields:** `SiegeService`, `BaseService`, `ShieldService`, `data/handlers/ai/siege/`, `siege`/`bases`/`shields` XMLs, and the `SIEGE_LOG` appender.
- **Crafting, Recipes, Craft Skills, and Siel's Anvil:** `CraftService`, `CraftSkillUpdateService`, `RecipeData`, `recipes`, `SielAnvil`, and the `CRAFT_LOG` appender.
- **Gathering:** `Gatherable`, `GatherableTemplate`, `GatherSkill`, gathering spawns, and gathering services.
- **Legions and Legion Dominion (structural removal plus complete residual blocking):** `LegionService`, `LegionDominionService`, Legion DAOs/packets, and NPC dialogue actions (`CREATE_LEGION`, `DISPERSE_LEGION`, `RECREATE_LEGION`, `OPEN_LEGION_WAREHOUSE`, `LEGION_LEVELUP`, `LEGION_CREATE_EMBLEM`, `LEGION_CHANGE_EMBLEM`).
- **World Raid, Moro System, NPC Shops, and Conventional Teleporters:** `WorldRaidService`, `MoroService`/`MoroData`, `TradeListData`/`GoodsListData`, `TeleporterTemplate`/`npc_teleporter`.
- **150 Conventional Maps:** disabled in `config/main/world.properties` (`gameserver.world.enabled_maps = tiamaranta_mesa`), leaving only `800040000` (Tiamaranta Mesa / `LDF4b`).

### B. The 13 Systems Disabled in Battle Royale Mode (A–M) + Item and UI Restrictions

All control keys are defined in `br.config.RestrictionsConfig` (`config/main/battleroyale.properties`):

| Code | Disabled / Restricted System | Where It Is Blocked (Server and/or Client) | Config (`battleroyale.properties`) |
| :---: | :--- | :--- | :--- |
| **A** | **Legion Creation and Management** | `DialogService.onDialogSelect` blocks creation, disbanding, recreation, warehouse, level-up, and Legion emblem actions; `LegionService` was also structurally removed. | `br.restrictions.disable_legion = true` |
| **B** | **Whispers (Private Messages)** | `CM_CHAT_MESSAGE_WHISPER` is silently discarded when the packet is received. | `br.restrictions.disable_whisper = true` |
| **C** | **Manual Group / Alliance** | `CM_INVITE_TO_GROUP`, `CM_FIND_GROUP`, and `CM_PLAYER_STATUS_INFO` are blocked for regular players. Only the internal Battle Royale matchmaking service (`PartyBuilder`) creates and manages groups (Duo/Trio/Squad). | `br.restrictions.disable_manual_group = true` |
| **D** | **Trade (Exchanges and Private Stores)** | `CM_EXCHANGE_REQUEST`, `CM_PRIVATE_STORE`, `PrivateStoreService`, and `PlayerRestrictions.canTrade` are permanently blocked. | `br.restrictions.disable_trade = true` |
| **E** | **View Other Players' Details** | `CM_VIEW_PLAYER_DETAILS` and `CM_RANKING_PLAYER_DETAIL` are blocked for any target other than the player themself. | `br.restrictions.disable_view_details = true` |
| **F** | **Follow Another Player (`/follow` and Menu)** | Native client block via `version.dll` (`br_restrictions_fix.h`: hooks in `StartFollowEntity` `0x16E0A0` and `ExecuteAutoAction` `0x8FDCD0` block `"follow"`/`"follow_target"` only when connected to the BR GameServer). | `br.restrictions.disable_follow = true` |
| **G** | **Broker and GlobalTrade (Auctions)** | `BrokerService` is not initialized in `GameServer.java`; `GlobalTradeService` is disabled; `DialogService` blocks `OPEN_VENDOR`; all 8 `CM_BROKER_*` packets (`LIST`, `BUY`, `REGISTER`, `REGISTERED`, `CANCEL`, `SETTLE_LIST`, `SETTLE_ACCOUNT`, `SEARCH`) are blocked. | `br.restrictions.disable_broker = true` |
| **H** | **Flight Restriction (100% Free Flight)** | `WorldMapTemplate.isFlightAllowed()` always returns `true`, `Player.isInsideZoneType(FLY)` always returns `true`, and `FlyController`/`PlayerLifeStats`/`PlayerController` provide unlimited flight with no zone restriction or fatal flight-time consumption; `version.dll` (`br_restrictions_fix.h`) enables the CryConsole CVar `g_freefly = 1` upon entering the BR server. | `br.restrictions.free_fly_everywhere = true` |
| **I** | **Kinah Gains** | `Storage.increaseKinah` and `ItemService` permanently block any increase in Kinah (the only controlled exceptions are the initial `10,000,000` Kinah when creating a character via `player_initial_data.xml`, and internal transfers within storage). | `br.restrictions.disable_kinah_gain = true` |
| **J** | **Friends and Online Player Search** | `CM_FRIEND_ADD`, `CM_FRIEND_DEL`, `CM_FRIEND_SET_MEMO`, `CM_FRIEND_STATUS`, `CM_SHOW_FRIENDLIST`, `CM_PLAYER_SEARCH`, and `CM_FIND_GROUP` are blocked. | `br.restrictions.disable_friends_and_search = true` |
| **K** | **Xform (Deity / Abyss Transformations)** | `TransformEffect.applyEffect` permanently rejects `TransformType.AVATAR` transformations (Deity / Xform). | `br.restrictions.disable_xform = true` |
| **L** | **Title Attributes (Titles Are Cosmetic Only)** | `TitleTemplate.getModifiers()` always returns an empty list (`Collections.emptyList()`), `TitleList.addEffect` never applies title stats, and `CM_BONUS_TITLE` is disabled. Titles remain visible as decoration only. | `br.restrictions.disable_title_attributes = true` |
| **M** | **Entire Chat System** | `GameServer.java` does not initialize `ChatServer`; `CM_CHAT_AUTH`, `CM_CHAT_GROUP_INFO`, `CM_CHAT_PLAYER_INFO`, `CM_MEGAPHONE`, `CM_CHAT_MESSAGE_WHISPER`, and `PlayerRestrictions.canChat` block **all** chat channels (Normal, Shout, Group, Alliance, Trade, LFG, Region, Whisper, Megaphone), while preserving only `.br` commands (players) and `//` commands (administrators). | `br.restrictions.disable_all_chat = true` |
| **N** | **Aion Today (`DlgDevaSchedule` / External URL)** | Completely removed on the client via `version.dll` (`aion_today_fix.h`): blocks `DlgDevaSchedule::OnInit` (`0x1FDE60`), `DlgDevaSchedule::OnOpen` (`0x2047E0`), and `DlgDevaSchedule::NavigateUrl` (`0x204B10`), preventing it from opening at login or from the menu and preventing navigation to external URLs. | Active in `version.dll` |
| **O** | **Enchanting Above `+15` and Tempering** | **Java code:** `ItemTemplate.getMaxEnchantLevel()` is limited to `<= 15`; `getMaxEnchantBonus()` and `getMaxAuthorize()` always return `0`; `Item.setEnchantLevel()` is clamped to `[0..15]`; `EnchantService`, `ClassicEnchantService`, `EnchantItemAction`, and `CM_MANASTONE` reject any enchantment above `+15` and permanently reject **Tempering**. **Static XMLs:** `item_templates.xml` (3,332 `can_exceed_enchant` attributes removed, 673 `max_tampering`/`max_authorize` values set to zero, `max_enchant_bonus` set to zero) and `enchant_templates.xml` (216 entries with `level > 15` removed). | `br.restrictions.max_enchant_level = 15`<br>`br.restrictions.disable_tempering = true` |

---

## 26.2. Fix for the ~30-Second Stall When Entering the World ("Start")

**Root causes identified:**
1. **`BattlePassService.sendAllInfo(player)`** ran synchronously on the `PlayerEnterWorldService` thread, performing queries and sending large amounts of data during the entry handshake;
2. **`InventoryDAO.loadStorage` / `PlayerService.getPlayer`** performed heavy synchronous loading before the initial response to the client;
3. **`LocalWebServer`** and blocking synchronization added extra latency during session startup;
4. **`version.dll` (`battleroyale_hud.h`)** maintained a WebSocket handshake without a 15-second Ping keepalive.

**Fixes applied:**
- Optimized the `PlayerEnterWorldService`, `PlayerService`, `InventoryDAO`, and `BattlePassService` flow (lean/asynchronous loading that does not block the transition from the character selection screen to the world);
- Added a Ping keepalive every 15 seconds to the WebSocket in `battleroyale_hud.h`;
- Result: instant transition after clicking **Start** (`< 200 ms`).

---

## 26.3. Automatic Deletion of Accounts Inactive for > 30 Days (Battle Royale Only)

- **`config/main/cleaning.properties`:** enabled (`gameserver.cleaning.enable = true`, `gameserver.cleaning.min_account_inactivity = 30`, `gameserver.cleaning.max_level = 80`), with a safeguard in `DatabaseCleaningService.toMaxExp` to cover any level without an XP-table limit exception.
- **`br.account.InactiveAccountCleaner`:** scheduled automatically in `br.Engine` (at startup and then every 6 hours):
  - Removes characters and data inactive for more than `30` days from `aionclassic_gs3`;
  - Removes the corresponding account from `aionclassic_ls` **only** if it is a regular player account (`access_level = 0`), inactive for more than `30` days, and has **zero** characters in the `aionclassic_gs` (GameForge) and `aionclassic_gs2` (Remake) databases, ensuring complete isolation of the other servers.

---

## 26.4. Auto-Create Limit (Max. 3 Accounts / 24h per IP, MAC, HDD, and Machine ID)

- **Client telemetry collection (`version.dll` -> `hwid_collector.h` + `ip_fix.cpp`):** collects `MachineGuid` (Windows Registry), physical MAC address, disk/volume serial, SMBIOS UUID and motherboard serial, CPUID, and Windows `ProductId`; generates the SHA-256 `machine_id` hash and sends it to the `LoginServer` on port `2107` before authentication.
- **Telemetry and enforcement server (`login-server`):**
  - `HardwareTelemetryServer` listens on `0.0.0.0:2107` (`loginserver.security.hwid.enable = true`, `loginserver.security.hwid.port = 2107`);
  - `AccountCreationLogDAO` stores the `account_creation_log` table in `aionclassic_ls` with `ip`, `mac_address`, `hdd_serial`, `machine_id`, `smbios_uuid`, and `created_at`;
  - `AccountCreationGuard` and `AccountController` strictly enforce `loginserver.accounts.autocreate.max_per_day = 3` over the last 24 hours for any matching IP, MAC, HDD, or Machine ID when `autocreate = true`.

---

## 26.5. AION Look (`SHIFT+R -> SHOP`) Fully Database-Backed + 12-Hour Rotation

Native implementation inspired by the database-backed model (`patch-aionlook`), **with no external URL dependency**:

- **Database (`aionclassic_gs3` -> `sql/aionlook_br_shop.sql`):**
  - The `aionlook_shop` and `aionlook_shop_rotation` tables (created and populated with **27,293 valid, usable items** generated by `tools/build_aionlook_shop_catalog.py` from actual Classic 5.0 templates):
    - **Skins / Remodels (`SKIN`, cat `1`):** `25,030` items (prices `200..1100` Quna) — displays **15 per 12-hour cycle**;
    - **Stigmas (`STIGMA`, cat `2`):** `1,203` items (prices `50..120` Quna) — filtered by player class;
    - **Candies (`CANDY`, cat `3`):** `531` items (`150` Quna) — displays **5 per 12-hour cycle**;
    - **Pets (`PET`, cat `3`):** `179` items (`350` Quna; only adoptable cards present in `pets.xml`) — displays **5 per 12-hour cycle**;
    - **Foods (`FOOD`, cat `4`):** `223` items (prices `25..40` Quna);
    - **Scrolls (`SCROLL`, cat `4`):** `127` items (prices `20..35` Quna).
- **Strict race, gender, and class filter (`AionLookShopService.getActiveCatalogFor`):**
  - A **male Elyos** player sees only `ELYOS`/`ALL` and `MALE`/`ALL` items (and stigmas/weapons/skins usable by their class), never receiving incompatible or unusable items.
- **12-hour rotation service (`AionLookShopService`):**
  - Calculates the deterministic `12h` cycle persisted in `aionlook_shop_rotation`, automatically rotates the Skin (`15`), Candy (`5`), and Pet (`5`) batches, and updates all online players in real time via `SM_AIONLOOK_SHOP_LIST` (`0x1E2` / wire `0x272`).
- **Native client integration (`version.dll` -> `aionlook_shop_fix.h`):**
  - Intercepts `SM_AIONLOOK_SHOP_LIST` (`0x272`), natively populates the tab maps for `AION Look [SHIFT+R -> SHOP]` (hooks in `BuildTabs` `0x315ED0`, `ApparelSlot7` `0x3174D0`, `OtherSlot7` `0x317010`, `FindGoodsById` `0x8EE450`, and `NP_Purchase` `0xA54530`), and sends purchases/updates via `CM_AIONLOOK_SHOP_BUY` (`0x490`) and `CM_AIONLOOK_SHOP_REQUEST` (`0x493`), deducting Quna and delivering the item directly to inventory.

---

## 26.6. Admin Solo Test Match, Starting Economy, and Lobby Ship Sanctuary

- **Admin solo-match prompt (`MatchmakingService.registerOrPromptAdmin`):**
  - When registering for Battle Royale (through NPC `801743` or the `.br` command), administrators (`accessLevel > 0`) receive a confirmation window (`SM_QUESTION_WINDOW 1300564`): **"Would you like to start a solo match now?"**
  - **Confirm (Yes):** immediately starts a solo test match (`MatchManager.createAdminSoloTestMatch`) with only the administrator. It does not end prematurely with a one-player victory, so the admin can freely test the Safe Zone, Bus, Loot, Combat, and HUD.
  - **Decline (No):** registers the administrator in the standard matchmaking queue.
- **Initial balance and Quna match rewards:**
  - `data/static_data/player_initial_data.xml`: `<initial_quna>5000</initial_quna>` is configured (applied by `AccountQunaDAO.initIfAbsent` when a character is created), along with `10,000,000` Kinah (`10kk`, item `182400001`) for all 14 starting classes.
  - `br.victory.MatchRewardCalculator`: at the end of each BR match, rewards each participant in **Quna** based on performance (participation base + elimination bonus + placement bonus + survival bonus).
- **Peaceful sanctuary on the Lobby Ship (`LobbyService.isOnLobbyShip`):**
  - On the Lobby Ship (`800040000` at `1546.9, 363.2, 413`), **all players** (Elyos and Asmodians, same or opposing races) are treated as peaceful allies by `Player.isEnemyFrom`, `Player.isAggroIconTo`, `PlayerRestrictions.canAttack`, `DuelService.onDuelRequest`, and `SM_PLAYER_INFO`; attacking or challenging another player to a duel on the ship is impossible.

---

# 27. Deep Structural Review (11 Production Fixes, `version.dll/battle-royale/` Modularization, and Multi-Server Isolation)

All the fixes below ensure **100% reversible isolation on the client (`version.dll` and ENG/BRA PAKs)**: the **GameForge** and **Remake** servers continue rendering their native UI/HUD and behavior intact in both languages (`-lang:ENG` and `-lang:BRA`).

1. **Ephemeral Item Lifecycle and Loadout Snapshot (`BrLoadoutSnapshotManager`, `Player`, `InventoryDAO`, `ItemStoneListDAO`):**
   - `player_initial_data.xml`: all 112 consumables (potions, scrolls, and power shards) were removed, leaving only starting equipment + `10kk` Kinah + `5000` Quna.
   - Explicit match states in `Player` (`setInLobby`, `enterBrMode` -> `inBR`, `inSoloBR`, `inDuoBR`, `inTrioBR`, `inSquadBR`, `inGroupBR`): captures a complete snapshot before teleporting, suppresses persistence of match items/stones in the database, and restores the exact pre-match equipment on exit, match end, or disconnect.
2. **Complete Cube Unlock and Level 1 Access (`RestrictionsConfig`, `skill_tree.xml`, `item_templates.xml`, `StigmaService`, `Equipment`):**
   - `br.character.unlock_all_cubes = true`, `br.character.unlock_all_stigmas_lv1 = true`, `br.character.allow_all_items_lv1 = true`; all 26,372 skills in `skill_tree.xml` and items in `item_templates.xml` were adjusted to `level="1"` and Lv1 `restrict`.
3. **GameServer-Authoritative Stats Before Acquisition and Bidirectional ENG/BRA Localization (`BrTemplateSyncService`, `SM_BR_TEMPLATE_SYNC 0x1E3/0x273`, `CM_BR_CLIENT_INFO 0x3E3/0x491`, `CM_BR_ITEM_QUERY 0x3E4/0x49E`, `BrL10n`):**
   - `version.dll` (`battle-royale/sync/br_template_sync.h`) synchronizes `CItemDesc` and `StringTable` directly in BR memory, with automatic backup/restoration during `SM_ENTER_WORLD_CHECK` (`0x123`).
   - `-lang:ENG` clients display `name_en` only; `-lang:BRA` clients display `name_pt` only.
4. **Complete AION Look Restructuring (`SHIFT+R -> SHOP`, 5 Tabs, Free Appearance/Gender Changes with 5h Cooldown):**
   - SQL catalog (`sql/aionlook_br_shop.sql`) rebuilt with **2,139 items, all verified in `Data/Items/items.pak`**:
     - `cat=1` **Skins** (`516` cosmetic outfits/wings/shields with 0 stats -> ensures all `15/15` always render);
     - `cat=2` **Stigmas** (`501` for all 13 classes in a 4-column grid with filters at the top);
     - `cat=3` **Candies** (`518`, rotation 5/12h);
     - `cat=4` **Pets** (`179`, rotation 5/12h);
     - `cat=5` **Foods & Scrolls** (`425`, with filters at the top).
   - Removed the `Home`, `Class/Faction Change`, `Aion Shop`, `Bulk Purchase`, and purple `+` buttons; Quna updates immediately via `UpdateMoneyText`; `Modify Appearance` and `Change Gender` are free with a persisted **5-hour** cooldown (`AppearanceCooldownDAO` -> `br_appearance_cooldown` table).
5. **Cleanup of 22+ HUD/UI Systems (`Data_UI_001.pak` ENG, `z_Patch001.pak` BRA, `battle-royale/hud/br_ui_cleanup.h`, `battle-royale/restrictions/br_packet_suppress.h`, `CM_BR_DISABLED_FEATURE`):**
   - Complete `version.dll` modularization under `src/AionVersionDll/battle-royale/{hud,shop,restrictions,sync}/`.
   - Client packet suppression and defense in depth on the GS (including disabling lazy loading of `BrokerService` and `GlobalTradeService`, and blocking `Aion Today` only in BR).
6. **NPC Registration Portal `801743` and Cross-Race AutoGroup (`BrAutoGroupService`, `SM_AUTO_GROUP 0x79`, `CM_AUTO_GROUP 0x1AB`, `RegistrationNpcBridge`):**
   - Renamed to **"Battle Royale"** / **"Lost Academy Group"** (`race="NPC"`).
   - Dedicated `<HtmlPage name="select6">` (`2716`) added to `dialogs/IDDokkaebi/iddokkaebi_entrance.html` (ENG and BRA), preserving all original pages for GameForge/Remake, with `Solo`, `Duplas`/`Duo`, `Trio`, `Grupo Cheio`/`Full Squad`, and `Cancelar Fila`/`Cancel Queue` buttons.
   - Automatic `PlayerGroup` formation (`TeamType.AUTO_GROUP`) **ignores race** (Elyos + Asmodians together), with a clean confirmation via `STR_MSG_INSTANCE_REGISTER_SUCCESS` + native AutoGroup icon. The `"Central de Pareamento Battle Royale"` Survey and chat spam were completely removed.
7. **`SpawnsData` Fix (`spawns/Npcs/New`) and Migration of `800040000_Tiamaranta_Mesa.xml`:**
   - `SpawnsData.saveSpawn()` now always writes in English ASCII format (`WorldMap.getNameEn()`), has a `<mapId>_*.xml` prefix fallback, and uses deterministic ordering in `XmlUtil.listFiles` / `SpawnsData.afterUnmarshal`, ensuring deletions and new spawns in `New/` take precedence at startup.
8. **Transparent Lobby HUD, Ping/Online, and Complete Chat Blocking (`LobbyHudService`, `SM_BR_LOBBY_HUD 0x1E4/0x27C`, `battleroyale_hud.h`, `br_ui_cleanup.h`):**
   - When `player.isInLobby() == true`, renders a transparent, borderless panel at the center-right showing the live state of all 4 queues, and `PING: XX MS | ONLINE: N` at the bottom center, with actual RTT silently echoed via `CM_BR_CLIENT_INFO`.
   - `DlgChatInput` (`0xAC`) is blocked and `maxLen` (`+0x3D4`) is set to zero in BR (restored to `0x400` on other servers).
9. **100% Clean Logs (`AIEngine`, `PlayerNpcFactionsDAO`, `SurveyService`, opcodes `0x014C`/`0x01BF`):**
   - Fixed `PlayerNpcFactionsDAO` NPEs and unknown packets `0x014C`/`0x01BF`; missing-AI fallbacks are now silently logged as `aggressive` at `log.debug`.
