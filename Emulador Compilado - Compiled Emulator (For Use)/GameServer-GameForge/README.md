[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/Emulador%20Compilado%20-%20Compiled%20Emulator%20%28For%20Use%29/GameServer-GameForge/README.md)

# GameServer GameForge (GSID 1) — Aion Classic 5.0 EU

This directory contains the Java 25 LTS source code for **GameServer GameForge**, the mode intended to reproduce the **official European Aion Classic 5.0 experience (Gameforge)** with 1:1 fidelity.

> [!NOTE]
> The implementation details, reverse-engineering conclusions, audit results, and test results below are historical records. This document alone does not establish their current status.

---

## 1. Identification and Runtime Parameters

| Parameter | Configured value |
| :--- | :--- |
| **Identifier (GSID)** | `1` |
| **Game port (TCP)** | `7777` |
| **Telemetry / management port** | `2130` |
| **Database schema** | `aionclassic_gs` (`68` base tables in `sql/aion_gs.sql` + `13` migration/rollback scripts + SQLite HA mirror with `80` tables) |
| **Distribution directory** | `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge` |
| **JVM memory allocation** | `-Xms1G -Xmx4G` |

---

## 2. Non-Negotiable Architectural Isolation Rules

> [!CAUTION]
> **MANDATORY AND NON-NEGOTIABLE RULES:**
> 1. **Absolute isolation:** This GameServer is 100% autonomous and independent of `game-server-remake` and `game-server-battleroyale`.
> 2. **Mandatory prior validation:** Before changing or reading code in this directory, explicitly verify that the requested intervention concerns the GameForge server.
> 3. **No cross-reference:** NEVER try to solve a problem in this GameServer by consulting other GameServers' files unless the user expressly requests it.
> 4. **Ask the user:** If in doubt or if the user has not specified the target server, ALWAYS ask before reading or changing any file.
> 5. **Completion audit:** At the end of a task, confirm that you did not change or delete files from other GameServers without authorization.
> 6. **1:1 official fidelity:** Every fix or implementation for this instance must be validated against the **official Gameforge server**, with evidence from **Ghidra** (x64 binaries in `bin64`), **Wireshark** (official `.pcap` captures), and in-game screenshots.

---

## 3. Implemented Systems and Recent Updates

### 3.1. Fast Login (~30s Freeze Fix)

- Parallel DAO loading in `PlayerService.getPlayer()` and a single batch query (`InventoryDAO.loadAllPlayerStorages`) for all character storage locations.
- Batched Daeva Pass initialization and persistence (`PlayerBattlePassDAO` JDBC batch, `<15 ms`), eliminating the approximately 30-second freeze after clicking **Start**.

### 3.2. Automatic Inactive Account Cleanup and Anti-Abuse Protection

- `InactiveAccountCleaner`: schedules daily automatic removal of accounts inactive for more than **30 days** (`config/main/cleaning.properties`: `gameserver.cleaning.min_account_inactivity = 30`, `max_level = 80`).
- `AccountCreationGuard` + `HardwareTelemetryServer` in the shared `LoginServer`: limits automatic account creation to **3 accounts/day** per IP, MAC, disk serial number, and MachineID.

### 3.3. Global FreeFly, Initial Balance, and Appearance/Gender Editing

- **FreeFly** enabled globally (`config/main/custom.properties`: `gameserver.freefly.enable = true`).
- **Initial balance** in `data/static_data/player_initial_data.xml`: **10,000,000 Kinah** (`182400001`) + **1,000 Quna** (`<initial_quna>1000</initial_quna>`).
- **Free appearance and gender editing** with a **five-hour** cooldown persisted in the database (`AppearanceCooldownDAO`, `gameserver.appearance.free_edit.enable = true`, `gameserver.appearance.cooldown_hours = 5`).

### 3.4. Dynamic Localization (`-lang:ENG` / `-lang:BRA`) and `SpawnsData` Fix

- `ClientL10n` + `ClientTemplateSyncService` (`CM_BR_CLIENT_INFO` / `SM_BR_TEMPLATE_SYNC`): automatically respects the active client language (`ENG` or `BRA`) when displaying item and NPC names.
- `SpawnsData`: fixes the `spawns/Npcs/New/` directory by always writing canonical English ASCII names (`WorldMap.getNameEn()`), with a `<mapId>_*.xml` prefix fallback and deterministic load order.

### 3.5. Unified AION Look DB Shop and AION Today Removal

- `AionLookShopService` (`sql/aionlook_shop.sql`, **1,640 items** cleaned and reported as 100% verified against `Data/Items/items.pak` in five tabs: Skins, Stigmas, Candies, Pets, Foods & Scrolls), with automatic rotation every **12h** (`15` skins, `15` candies, `15` pets per cycle), single-item delivery (`item_count = 1`), strict race/gender filtering (`race_permitted` + `gender_permitted` from the client), and exclusion of items containing `test`, `teste`, `event`, `evento`, `special`, or `especial`, or with legion/NPC restrictions.
- **Modify Appearance** and **Change Gender** buttons enabled on any map or location (no Sanctum/Pandaemonium requirement), the `HOME` tab and `AION Shop` button hidden immediately on opening, and a live 12-hour rotation countdown displayed in full (ENG/BRA).
- `LocalWebServer` returns **HTTP 204** for `/today` (AION Today permanently removed from client and server).

### 3.6. Fully Database-Driven Daeva Pass (Unlocked from Level 1)

- Full schema in `sql/daeva_pass.sql` (`daeva_pass_seasons`, `daeva_pass_missions`, `daeva_pass_rewards`): **3 active passes** (`2027` with 40 levels, `42004` with 35 levels, `32002` with 45 levels), **45 missions** (**5 daily + 5 weekly + 5 monthly/seasonal** per pass, including objectives in Reshanta, Tiamaranta Mesa, Silentera, Inggison, Gelkmaros, Apheta Beluslan, and Teva), and **120 reward levels** scaled in **Kinah + Quna**.
- Definitive registration of `CM_BATTLE_PASS_REWARD` (`0x018F`) in `AionPacketHandlerFactory` and chunked bilingual synchronization below **6 KB/packet** via `SM_DAEVAPASS_SYNC` (`0x1E5` / wire `0x27D`) and `S_CREATE_ACHIEVEMENT_EVENT`, avoiding overflow of the client's 8192-byte buffer.
- Live tracking integrated into `NpcController` (monster kills and fast kills), `PlayerController` (player kills, kill streaks, and time windows), `Storage` (Kinah spending), `QunaService` (Quna spending), and an online-time ticker (`ONLINE_MINUTES`).

### 3.7. Complete `AccountPassport` Removal and `onEnterWorld` / `onLeaveWorld` Hardening

- Complete removal of the legacy 4.8 `AccountPassport` / `AtreianPassport` system (`AccountPassportsDAO`, `AtreianPassportService`, `AtreianPassportData`, `Passport`, `PassportsList`, `AttendType`, `CM_ATREIAN_PASSPORT`, `SM_ATREIAN_PASSPORT`, `login_events.xml`/`xsd`, and `account_passports`/`account_stamps` tables).
- **Pre-encryption packet-size protection (`AionServerPacket.writeSafe` + `AionConnection.writeData`):** safely discards packets exceeding `MAX_CLIENT_SUPPORTED_PACKET_SIZE` (8192 bytes) before advancing the encryption key; limits were also reduced in `SM_DAEVAPASS_SYNC`, `S_CREATE_ACHIEVEMENT_EVENT`, `SM_AIONLOOK_SHOP_LIST`, and `SM_BR_TEMPLATE_SYNC`.
- **Thread-safe and null-safe lifecycle:** an `objectId` lock shared by `PlayerEnterWorldService` and `PlayerLeaveWorldService`, atomic idempotence (`Player.markLeaveWorldStarted()`), `volatile` `clientConnection`, controller initialization before parallel loading in `PlayerService.getPlayer()`, and per-stage isolation in `PlayerService.storePlayer()` and `PlayerLeaveWorldService.leaveWorld()`.

### 3.8. Audit and Complete Removal of Retail 4.8-Only Legacy Systems

- **Housing and villages (Oriel/Pernon):** complete removal of services, DAOs, models, controllers, packets, handlers, XML/XSD templates, configuration (`housing.properties`), commands (`house`, `auction`), maps (`ORIEL`, `PERNON`, `HOUSING_*`), cabinets (`StorageType.HOUSE_STORAGE_*` / `Player.cabinets`), and SQL tables (`houses`, `house_bids`, `house_scripts`, `house_object_cooldowns`, `player_registered_items`, `towns`).
- **Mounts and RideRobot remnants:** removal of `RideController`, `MountAction`, `RideInfo`, `SM_RIDE`, `SM_RIDE_ROBOT`, `RideRobotEffect`, `RideRobotCondition`, `START_SPRINT`/`END_SPRINT`, XML attribute `ride_usable`, `RIDE` map flag, and `RIDE`/`FLY_RIDE` zone, while fully preserving **Toy Pets**, `MovementMask.VEHICLE`, and Classic 5.0 Quick Glide `FLY_SPRINT`/`FLY_SPRINT_END`.
- **Shugo Arcade (`UpgradeArcadeService`):** complete removal of `UpgradeArcadeService`, `UpgradeArcadeData`, `ArcadeProgress`, `CM_UPGRADE_ARCADE`, `SM_UPGRADE_ARCADE`, `arcadelist.xml`/`xsd`, and `gameserver.event.arcade.*`.
- **Legion Dominion & Challenge Tasks:** removal of `LegionDominionService`, `ChallengeTaskService`, `StonespearReach` (`301500000`), dedicated packets/DAOs/configs, and SQL tables/columns (`legion_dominion_locations`, `legion_dominion_participants`, `challenge_tasks`, `legions.*_legion_dominion`, `legion_members.challenge_score`), while fully preserving Classic Legions and 5.0 systems (`LegionApplicant`, `LegionDonation`, `LegionCraft`, `LegionMission`, `LegionGrowth`, `S_GUILD_OPENED_BUFF_TREE_INFO`, `S_RANKING_BADGE_LIST`).
- **Mandatory services removed:** complete removal of `AntiHackService` (while retaining `CM_GAMEGUARD` reading), the `services/reward` package (`AdventService`, `StarterKitService`, `VeteranRewardService`, `WebRewardService`), `BonusPackService`, and `FactionPackService`, including DAOs, configuration (`gameserver.web_rewards.enable`, `security.properties`, `custom.properties`, `logback.xml`), and SQL tables (`advent`, `bonus_packs`, `faction_packs`, `player_veteran_rewards`, `player_web_rewards`).
- **KillBountyData / Headhunting and zero-WARN runtime:** complete removal of `KillBountyData`, `model/templates/bounty/*`, `HeadhuntingDAO`, `Headhunter`, `bounties/kill_bounties.{xml,xsd}`, `HTML/headhunting.xhtml`, the event in `custom_events.xml`, the `headhunting` command, references in `PvpService`, and SQL table `headhunting`; correction of 29 misaligned patrol routes or routes with mismatched `pool` in `spawns/Npcs/*.xml` and `npc_walker.xml`; and adjustment to `INFO` logging for expected `DatabaseFactory` fallback, with a reported live startup of **0 `ERROR` and 0 `WARN`**.

### 3.9. Complete Classic 5.0 Audit (NPCs, Spawns/Routes/Geo, Shops, Dialogs, 6,124 Quests, Instances, and Group/Alliance/League)

- **NPCs, AI, and attributes (`npc_templates.xml`):** reported 100% coverage of 40,723 official client NPCs (+1,762 added templates), calibration of 431 Classic 5.0 Lv1 placeholder mobs/bosses, correction of 20 invalid housing AIs, 32 combat AIs, and 22 hostile tribes, plus 91 `title_id`, 620 speeds, 95 `arange`, 3,416 `hpgauge`, and 154 `talk_info is_dialog="true"`.
- **Spawns, routes, and `.geo` collision:** removal of 27 duplicate or obsolete spawn files (17 duplicate instances, 3 empty gather files, 6 legacy 4.8 maps, and a duplicate `800090000`), deduplication of 733 points `< 2.0m` while preserving 100% of `walker_id` values, synchronization of 3,312 routes (64,087 points) in `npc_walker.xml` with `waypoint.csv`, `walker_id` assignment to 130 stationary NPCs, and Z adjustment of 233 buried points using 3D raycasts against `.geo` meshes.
- **Shops, dialogs, teleports, and portals:** reported 100% shop parity (`1,015/1,015` trade lists, 0 missing/divergent, `166/166` trade-in, `13/13` purchase) and complete removal of broken references to deleted maps in `teleport_location.xml`, `npc_teleporter.xml`, `portal_loc.xml`, and `portal_template2.xml`.
- **Quests (6,124 Classic 5.0 quests):** synchronization of levels/repeats/AP/rewards/gathering in `quest_data.xml`, repair of 23 4.8 references in Aturam/Rentus and 512 references in `work_order.xml`, addition of 32 Returning Daeva quests (`returning_daeva.xml`) + 4 events, implementation of 15 new Java handlers (Returning Daeva, Memories armor exchange, and `9615`), and correction of the 7 Steel Rake stubs (`registerOnGetItem`).
- **Classic 5.0 instances:** reconstruction of `instance_cooltimes.xml` with the 94 official EU GameForge entries (removing 32 legacy 4.8 entries and correcting 38 shifted/missing IDs), cleanup of `instance_exit.xml` (fixes for `300540000` and `300800000` + 57 exits added), synchronization of `world_maps.xml`/`auto_group.xml` (`TIARKH_LAB` without collisions), null safety in `SM_INSTANCE_INFO`/`InstanceCooltimeData`, and **32 new `@InstanceID` handlers** (`83` registered handlers, 0 duplicates).
- **Group, Alliance, and League (reported validation against official 5.0 PCAP):** fix for corruption of +43 bytes in `SM_ALLIANCE_MEMBER_INFO` (`JOIN` and `ENTER_OFFLINE`), fixes for three League wire bugs in `SM_ALLIANCE_INFO` (`+0x47 leagueId`, 40B loot block without an extra `0x00`, removal of an extra `worldId` per alliance), complete HP/MP/FP/MaxStats synchronization in `PlayerLifeStats`, authorization and null safety in commands/events/reconnection/exit, and the JUnit 5 `GroupAllianceLeagueWireTest` suite.

### 3.10. Complete Skills Audit (15 Classes) and All 17 Classic 5.0 Main Menu Functions

- **Skills & combat (`12,532` templates, `153` Skill Boosters, `500` Motion Times):** complete parity for all 15 Classic 5.0 classes (including Executioner, Brawler, Luminess, Soul Reaper, and Bard), with `skill_boosters.xml/.xsd` and Java handlers validated by dedicated tests.
- **17 Main Menu 5.0 functions:** end-to-end implementation and correction of `Rank/Competition`, `Reassign`, `Moreth`, `Book of Legends`, `Instance Queue Info`, `Siel's Anvil`, `Manastone/Godstone Removal`, `Altar of Transcendence`, `Abyss Ranking`, `Ranking`, `Combat Talent`, `Legion` (3×20×5 trees + `CM_LEGION_OPEN_BUFF` 16B + 6 donation milestones), `Find Legion` (cross-faction blocking), `Alliance`, `League`, `Macro` (12 slots / 512 chars), and `Login Reward Event` (71 official events, `S 0x01AA` 34B/entry and opcode `C 0x0235`).
- **Live boot validation (Zero-ERROR / Zero-WARN):** fix for the `@XmlType` collision in the global `StaticData` `JAXBContext` (`LegionDonationData$Reward` vs `SielHammerTable$Reward`), complete validation of `static_data.xml` against `static_data.xsd` (`5.9s`), JUnit 5 suite (`251` active tests passed), and validated live startup in **33s** with **0 `ERROR` and 0 `WARN`**.
