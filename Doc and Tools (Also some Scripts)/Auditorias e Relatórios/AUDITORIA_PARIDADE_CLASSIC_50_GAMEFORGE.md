[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/AUDITORIA_PARIDADE_CLASSIC_50_GAMEFORGE.md)

# PARITY AUDIT AND CORRECTIONS — AION CLASSIC 5.0 (GAMEFORGE)

**Project:** Aion Classic 5.0 — Lost Academy Group\
**Audited and corrected targets:** `Código Fonte - Source Code/game-server-gameforge` (`GSID 1`, port `7777`) and fully propagated to `Código Fonte - Source Code/game-server-remake` (`GSID 2`, port `7778`), fully synchronized with `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/` and `Emulador Compilado - Compiled Emulator (For Use)/GameServer-Remake/`\
**Official reference:** Official GameForge Aion Classic 5.0 client (`client_default_key.xml`, `client_items.xml`, `client_pc_exp_reward.xml`, `client_strings_npc.xml`, `quest.xml`, `bin64/Game.dll`) and official Classic 5.0 network captures (`Doc and Tools (Also some Scripts)/Client e Coletas/`)\
**Isolation:** Each GameServer was audited, built, tested, and committed independently (`fix(gameforge)` and `fix(remake)`). `game-server-battleroyale` and the official reference client remained untouched.

---

# 01 - PARITY AUDIT

## Summary of the 12 Identified Discrepancies and Proven Root Causes

| # | Area / System | Reproduced Symptom | Proven Root Cause | Origin |
|---:|---|---|---|---|
| 1 | **Level restrictions & Rift `803571`** | A level 79 character reduced with `.set level 10` entered Teva (`800060000`) normally; Beluslan routes (`220040000`) and scrolls allowed entry without validation. | 1) `admin.properties` had `gameserver.administration.instance.enter_all = 1`, used directly as a level/entry bypass for all portals, teleporters, hotspots, and Rifts—GM accounts silently ignored `.set level 10`. 2) `portal_template2.xml` did not require `min_level="20"` on 6 `<portal_use>` entries and Beluslan's `<portal_scroll name="DF3_RETURN_AREA_1">`; `802918/802919/802922` used only `dialog="10000"` instead of the official `dialog="104"` (`HACTION_TELEPORT_SIMPLE`), and `802922` incorrectly charged `5000` Kinah; `730663/730664` had `ai="general"` and no `<portal_dialog>`. 3) `npc_teleporter.xml` had 12 Beluslan `FLIGHT` routes without `min_level="20"`. 4) `TeleportService.useTeleportScroll()` and `MultiReturnAction` did not validate level or race. 5) `PortalService.checkPlayerSize()` did not block groups in solo instances (`maxPlayers == 1`, such as Arena of Fate `330040000`). | Config + XML Data + Server Logic |
| 2 | **Starting consumables and Quickbar** | New characters received legacy consumables (`Lesser Running Scroll`, old potions), and the Quickbar did not include preconfigured `[Supply]` consumables. | `player_initial_data.xml` contained an item list from older versions, and `PlayerService.newPlayer()` did not initialize the `shortcuts` blob (`SM_UI_SETTINGS type=1`) according to `client_default_key.xml` and the official wire format `[4B LE totalLen][4B LE uncompLen][zlib(CD 00 01 00 + UTF-16LE XML + 00 00)]`. | XML Data + Character Initialization |
| 3 | **Sanctum Soldier (`730648`) — proximity shout** | When approaching `730648` (`Sanctum Soldier`) or `730649` (`Pandaemonium Guardian`), no shout was emitted. | 1) `npc_shouts.xml` lacked the official strings `465354` (`STR_CHAT_LC1a_LGuard_GUIDE_02`: `"A short check is performed before teleporting."`) and `465358` (`STR_CHAT_DC1a_DGuard_GUIDE_02`). 2) `CreatureEventHandler.isInSeeRange()` required `aggroRange > 0`, blocking `ShoutEventHandler.onSee()` for peaceful NPCs (`aggroRange = 0`, `srange = 20`). 3) `CityGateTeleportAI` did not handle proximity events or anti-spam control. | XML Data + AI |
| 4 | **Combat Talent (`4.143` vs `4.237`) and Attributes** | The exact same equipment resulted in `+94` extra Combat Talent points (`4.237` vs. the official `4.143`), in addition to discrepancies in Physical Attack, HP, Physical Defense, Parry, Block, and Movement Speed. | 1) `PlayerMorosDAO.load()` assigned `Moreth/Moros Lv 1` (`+94` CT) to all characters below level 50, while official Classic 5.0 captures and `STR_MSG_MOROS_RESTRICT` prove the Moreth system remains locked below level 50 (`4.237 - 94 = 4.143`). 2) `PASSIVE` skills learned at character creation/earlier levels were never applied on login (`PlayerService.getPlayer()` did not invoke passive application because `duration == 0` is not persisted in `player_effects`), omitting Weapon Mastery (`+20%..+26%` PAtk/MAtk), Armor Mastery (`+10%..+20%` PDef), Shield Mastery (`+5%` Block), `Boost HP I (+3%)`, `Boost Physical Attack I (+7)`, `Boost Parry I (+80)`, and `Winged Defence (+100` PDef). 3) `BRAWLER` and `PHOENIX` started without their secondary dual-wield weapon in `player_initial_data.xml`. 4) The starting scroll was outdated and gave `+20%` speed instead of `+30%` (`[Supply] Greater Sprinting Scroll`, `164000224`). | Formulas + Login/Stats + XML Data |
| 5 | **Starting tutorial buffs (`390000000`)** | Only `{class} transformation` was granted, showing a 24-hour timer; `Blessing of the Shadowrealm` did not appear. | 1) `LandOfShadowsInstance` applied the transformation for 24 hours instead of permanently (`0`, serialized as infinite `-1` in `SM_ABNORMAL_STATE`) and did not map `BARD`. 2) It did not apply `InstanceBuff(19)` (`Blessing of the Shadowrealm`), and `SM_PLAYER_SPAWN` (`S_WORLD 0x0F`, 42 bytes) wrote `0` at bytes `34..35` instead of the `instance_bonusattr` ID `19` (`0x0013`) observed in official captures. 3) `InstanceBuff.isActive()` depended on `Future<?> task != null`, failing for permanent buffs (`time == 0`). | Instance Script + Packet + Model |
| 6 | **The tutorial's initial objective only started after moving** | After entering `Land of Shadows` (`390000000`) and remaining still, the initial objective did not start. | `LandOfShadowsInstance` only called `iniciaAbertura()` when the watcher detected movement of `>= 5m` from the entry point. | Instance Script |
| 7 | **Tutorial monster loot** | Monsters on the tutorial map allowed loot interaction (opening an empty window or dropping unintended loot). | `world_maps.xml` set the default `drop_type` for `390000000`; `LandOfShadowsInstance` did not clear drops from regular mobs, and `DropRegistrationService` still sent `SM_LOOT_STATUS(LOOT_ENABLE)` even when the final drop list was empty after `onDropRegistered`. | XML Data + Drop Service + Instance Script |
| 8 | **EXP table and monster EXP** | Level progression and monster EXP gains differed substantially from the official version (initial quest `10153`/`20153` for `15.490 XP` did not land exactly at Lv 5; monsters used the synthetic formula `40 + level`). | `player_experience_table.xml` contained a placeholder (`1000, 2000...` inherited from the client's dummy `pcexp_table.xml`) instead of the official cumulative Classic 5.0 table; `StatFunctions.calculateBaseExp()` used an artificial linear formula not calibrated against official captures. | XML Data + EXP Formula |
| 9 | **Configurable flight restriction system** | Flying/gliding was possible in the tutorial (`390000000`), and there was no centralized `.properties` control to block entire maps and specific regions (`MAP_ID:REGION_ID`) with precedence over `FREE_FLY_EVERYWHERE`. | `world_maps.xml` marked `390000000` with the `FLY` flag; `FREE_FLY_EVERYWHERE` ignored all restrictions in `FlyController`, `PlayerController`, `Player`, and `WorldMapTemplate`; and no dedicated flight restriction configuration existed. | Architecture / Config + Controllers |
| 10 | **Craft skills at character creation** | Lv 1 characters did not receive `Essencetapping` (`30002`), `Aethertapping` (`30003`), and `Morph Substances` (`40009`). | `craft_skill_tree.xml` required `minLevel="10"`, and `SkillLearnService` restricted migration to level `>= 10`. | XML Data + SkillLearnService |
| 11 | **Tutorial stigmas (`10153`/`20153`)** | Only one generic or incorrect stigma was granted at the Stigma Master step (`203711`/`204061`). | `StigmaService` mapped only one item per class instead of the official Classic 5.0 `_NoTrade` pair (two Lv 1 `NORMAL` stigmas + `320` `[Event] Stigma Shards` `141000002`; e.g. Templar `140001020` Holy Shield I/IV + `140001028` Break Power I/VI). | Stigma Service |
| 12 | **Return to Sanctum / Pandaemonium** | After completing the tutorial, return skills/scrolls, death, or reconnection could send the character back to pre-tutorial maps (`110030000` Sanctum Gate / `120030000` Pandaemonium Entrance). | 1) No tutorial exit point (`IDTutorialQ_Teleport_Out_*`, `CityGateTeleportAI`, `_10153`/`_20153`) updated the bind point to the normal capital (`110010000`/`120010000`), leaving `bindPoint == null` -> fallback to `player_initial_data.getSpawnLocation()` (`110030000`/`120030000`). 2) `PlayerBindPointDAO.updateBindPoint()` called `stmt.setFloat(6, player.getObjectId())` instead of `setInt`. | Bind Point + DAO + Tutorial/Login Handlers |

---

# 02 - IMPLEMENTED CORRECTIONS

## 2.1. Level Restrictions and Rift `803571` (§3)
- `config/administration/admin.properties` and `src/com/aionemu/gameserver/configs/administration/AdminConfig.java`:
  - Added the dedicated property `gameserver.administration.bypass_entry_level = false` and method `AdminConfig.canBypassEntryRequirements(Player)`. GM accounts using `.set level 10` now undergo the same validation as regular players unless explicitly enabled.
- `src/com/aionemu/gameserver/services/teleport/TeleportService.java`:
  - Added `getWorldMinEntryLevel(int worldId)` (`220040000 -> 20`, `800040000 -> 60`, `800060000 -> 65`, `330040000 -> 60`), applied in `teleport()`, `canUseTeleportScroll()`, and `useTeleportScroll()` (which now returns `boolean`).
- `src/com/aionemu/gameserver/services/teleport/PortalService.java`, `BindPointTeleportService.java`, `RVController.java`, `MultiReturnAction.java`, and `data/handlers/ai/portals/IDED_Entrance_01_AI.java`:
  - Standardized validation through `!AdminConfig.canBypassEntryRequirements(player)` across all flows (dialog portals, use portals, teleporters, hotspots, Rifts, multi-return scrolls, and Arena of Fate entry).
  - Added strict solo validation (`maxPlayers == 1 && player.isInTeam()`) in `PortalService.checkPlayerSize()` and validation before consuming the item in `MultiReturnAction`.
- `data/static_data/portals/portal_template2.xml`, `data/static_data/npc_teleporter.xml`, and `data/static_data/npcs/npc_templates.xml`:
  - Added `min_level="20"` to 6 Beluslan `<portal_use>` entries (`loc_id 2200401..2200408`), the `<portal_scroll name="DF3_RETURN_AREA_1">`, and all 12 Beluslan `FLIGHT` routes (`204718`, `204747`, `204756`, `205266..205268`).
  - Updated `802918`, `802919`, and `802922` (`kinah="0"`) to accept both `dialog="104"` (official) and `dialog="10000"`; registered `730663` (Elyos, Lv 65, `12000` Kinah) and `730664` (Asmodians, Lv 65, `12000` Kinah) with `ai="portal_dialog"`.

## 2.2. Starting Consumables and Quickbar
- `data/static_data/player_initial_data.xml`:
  - Replaced legacy consumables for all 14 classes with official Classic 5.0 `[Supply]` consumables (`164000230 ×10` for casting classes `SORCERER`, `SPIRIT_MASTER`, `CLERIC`, `BARD`; `164000221 ×10` for the other 10 classes, including `LUMINESS`; plus `164000224 ×10`, `164000227 ×10`, `160003577 ×10`, `160003578 ×10`, `164000259 ×10`, and `169300007 ×30`).
- `src/com/aionemu/gameserver/services/player/QuickbarPresetService.java` **(new)** and `PlayerService.java`:
  - Generates and persists the canonical Quickbar from `client_default_key.xml` (class skills + `[Supply]` consumables in 0-indexed slots `19, 20, 21, 22, 23, and 31`) in the exact `SM_UI_SETTINGS type=1` format, only when a new character is created (never overwrites existing characters or duplicates slots).

## 2.3. Proximity Shout for Sanctum Soldier and Pandaemonium Guardian (§5)
- `data/static_data/npc_shouts/npc_shouts.xml` and `data/handlers/ai/portals/CityGateTeleportAI.java`:
  - Registered the official lines `465354` (`730648` in `110030000`) and `465358` (`730649` in `120030000`) — `"A short check is performed before teleporting."`.
  - Implemented a trigger in `handleCreatureSee` / `handleCreatureMoved` with a range of `15.0f` m, a persistence lock (`playersInProximity`), and a per-player cooldown of `60,000 ms`, preventing continuous repetition while a player remains nearby.

## 2.4. Combat Talent and Attributes (§6)
- `src/com/aionemu/gameserver/services/player/MorosService.java`, `CombatTalentService.java`, and `PlayerController.java`:
  - Officially locks Moreth/Moros below level 50 (`MorosService.isUnlocked(player)`), removing the incorrect `+94` CT (`4.237 -> 4.143`) and premature `SM_MOROS_INFO` packet; automatic activation occurs in `onLevelChange()` upon reaching level 50.
- `src/com/aionemu/gameserver/services/SkillLearnService.java` and `PlayerService.java`:
  - Added `SkillLearnService.applyLearnedPassiveSkills(Player)`, called in `PlayerService.getPlayer()` after loading equipment/effects, ensuring all class passives are applied (weapon/armor/shield/dual-wield masteries and HP/PAtk/PDef/Parry/Block bonuses) and full HP/MP initialization for new characters.
- `data/static_data/player_initial_data.xml`:
  - Added the missing dual-wield off-hand weapon for `BRAWLER` (second `102500432`) and `PHOENIX` (second `101800054`).

## 2.5. Tutorial Buffs, Automatic Opening, and Loot Removal (§7, §8, §9)
- `src/com/aionemu/gameserver/model/instance/InstanceBuff.java`, `SM_PLAYER_SPAWN.java`, and `data/handlers/instance/LandOfShadowsInstance.java`:
  - `InstanceBuff` now supports permanent duration (`time == 0`, controlled by the `active` flag).
  - `SM_PLAYER_SPAWN` writes `instanceBonusAttrId = 19` (`Blessing of the Shadowrealm`) at wire offset `34..35` for `390000000` (and `0` on other maps).
  - `LandOfShadowsInstance` covers all 14 classes (including `BARD -> "LU"`), applies `{class} transformation` with `DURACAO_PERMANENTE = 0` (infinite `-1` on the client) and `InstanceBuff(19)`, schedules `iniciaAbertura()` automatically after `2,500 ms` (idempotent with `AtomicBoolean`) even when the player is still, and clears drops from regular monsters while preserving chests (`804157..804175`).
- `src/com/aionemu/gameserver/services/drop/DropRegistrationService.java` and `data/static_data/world_maps.xml`:
  - Suppresses `SM_LOOT_STATUS(LOOT_ENABLE)` when the final drop list is empty after `onDropRegistered`, keeping normal corpse decay; `390000000` was updated to `drop_type="NONE"` and has no `FLY` flag.

## 2.6. EXP Table and Monster EXP (§10)
- `data/static_data/player_experience_table.xml`:
  - Replaced the dummy table with the official cumulative Classic 5.0 curve for 80 levels, anchored to 24 exact points from official PCAPs and `client_pc_exp_reward.xml` (`15,490 XP` = exactly Lv 5).
- `src/com/aionemu/gameserver/utils/stats/StatFunctions.java`:
  - Replaced the synthetic linear formula with a strictly monotonic curve calibrated against official PCAPs (`Lv 5 = 330 XP`, `Lv 65 = 72,507 XP`), scaled by `NpcRating` and `NpcRank`.

## 2.7. Configurable Flight Restriction System (§11)
- Created `config/main/flight_restrictions.properties`, `FlightRestrictionsConfig.java`, and `FlightRestrictionService.java`; registered them in `Config.java` and integrated them with precedence over `FREE_FLY_EVERYWHERE` in `FlyController.java`, `PlayerController.java`, `Player.java`, and `WorldMapTemplate.java`.

## 2.8. Lv 1 Craft, Tutorial Stigmas, and Return to the Capital (§12, §13, §14)
- `data/static_data/skill_tree/craft_skill_tree.xml` and `SkillLearnService.java`: auto-learn `30002`, `30003`, and `40009` at level `1` for all classes and races.
- `src/com/aionemu/gameserver/services/StigmaService.java`: `getTutorialStigmaItemIds(PlayerClass)` grants the official pair of two Lv 1 `_NoTrade` `NORMAL` stigmas + `320` `[Event] Stigma Shards` (`141000002`) idempotently for all 13 Classic 5.0 classes (plus a universal fallback for `BARD`).
- `PlayerBindPointDAO.java`, `TeleportService.java`, `PlayerEnterWorldService.java`, `PlayerLeaveWorldService.java`, `IDTutorialQ_Teleport_Out_Li_AI.java`, `IDTutorialQ_Teleport_Out_Da_AI.java`, `CityGateTeleportAI.java`, `_10153MomentOfLightAndShadow.java`, and `_20153TheMomentOfLightAndShadow.java`:
  - Fixed the `setFloat -> setInt` bug in `PlayerBindPointDAO.updateBindPoint()`.
  - Added `hasCompletedTutorialIntro`, `ensureNormalCapitalBindPoint`, and `resolveEffectiveBindPoint`, ensuring that after leaving/completing the tutorial, the character always has a bind point and returns to `110010000` (Sanctum) or `120010000` (Pandaemonium), never to `110030000`/`120030000`, and never overwriting valid obelisks in the normal world.

---

# 03 - ATTRIBUTE AND EXP COMPARISON

## 3.1. Combat Talent and Attribute Comparison (Level 1 Elyos Templar, Identical Starting Equipment)

Official reference: Classic 5.0 captures (`Templar Lv 1`, `Phoenix Lv 1`, `Sorcerer Lv 1`) and official Classic 5.0 templates (`PlayerClass.TEMPLAR`: `Power=115, Health=100, Agility=100, Accuracy=100, Knowledge=90, Will=105, healthMult=460, willMult=400`).

| Attribute / Metric | Official Classic 5.0 | Emulator Before | Emulator After | Difference Before | Difference After | Origin / Identified Cause |
|---|---:|---:|---:|---:|---:|---|
| **Combat Talent (Templar Lv 1)** | **4.143** | 4.237 | **4.143** | `+94` (`+2.27%`) | `0` (`0.00%`) | `MorosService` added `moros_level=1` (`+94`) below Lv 50. Fixed through `MorosService.isUnlocked(player)`. |
| **Max HP (base + passives)** | Base + `Boost HP I (+3%)` | No passives (`0%` bonus) | Base + passives applied at login | `-3%` | `0%` | `SkillLearnService.applyLearnedPassiveSkills()` was not called in `PlayerService.getPlayer()`. |
| **Physical Attack (Sword)** | Base + `Enhanced Sword (+24%)` + `Boost PAtk I (+7)` | No `+24%` and no `+7` | Passives `1` and `122` active at login | `-24% - 7` | `0` | Passives `p_equip_enhancedsword_g1 (1)` and `p_statboostphysicaloffense_g1 (122)` are now applied at login. |
| **Physical Defense / Parry / Block** | With passives (`120 +80 Parry`, `7 +5% Block`, `121` PDef) | No passive bonuses | Passives `7`, `120`, `121` active at login | `-80 Parry`, `-5% Block` | `0` | Same `applyLearnedPassiveSkills()` pipeline at login. |
| **Movement Speed (base + boots)** | `6.00` base / `6.96` with Novice boots (`+16%`) | `6.96` (old scroll gave only `+20%`) | `6.96` base + `[Supply]` scroll `+30%` (`164000224`) | `-10%` with scroll | `0%` | `player_initial_data.xml` changed from `164000001` (`+20%`) to `164000224` (`+30%`). |
| **Dual-Wield Off-Hand (Brawler/Phoenix)** | 2 weapons equipped | 1 weapon (empty off-hand) | 2 weapons (`102500432 ×2` / `101800054 ×2`) | `-1` off-hand weapon | `0` | Off-hand added in `player_initial_data.xml`. |

## 3.2. EXP Curve Comparison (Levels, Initial Quest, and Monsters)

| Progression Milestone | Official Classic 5.0 (PCAP / XML) | Emulator Before | Emulator After | Difference After |
|---|---:|---:|---:|---:|
| **Lv 1 -> Lv 2 (`expNeed`)** | `650` | `1,000` (dummy) | **`650`** | `0` (`0.00%`) |
| **Lv 2 -> Lv 3 (`expNeed`)** | `1,917` (cumulative `2,567`) | `2,000` | **`1,917`** (`2,567`) | `0` (`0.00%`) |
| **Lv 3 -> Lv 4 (`expNeed`)** | `4,230` (cumulative `6,797`) | `3,000` | **`4,230`** (`6,797`) | `0` (`0.00%`) |
| **Lv 4 -> Lv 5 (`expNeed`)** | `8,693` (cumulative **`15,490`**) | `4,000` | **`8,693`** (**`15,490`**) | `0` (`0.00%`) |
| **Quest `10153`/`20153` (`15,490 XP`)** | **Exactly level 5** (`0%`) | Incorrectly skipped ahead | **Exactly level 5** (`0%`) | `0` levels |
| **Lv 9 -> Lv 10 (`cumulative`)** | `213,454` (`+73,125`) | Linear dummy | **`213,454`** | `0` (`0.00%`) |
| **Lv 16 (`expNeed`)** | `392,297` | Linear dummy | **`392,297`** | `0` (`0.00%`) |
| **Lv 28 (`expNeed`)** | `4,012,536` | Linear dummy | **`4,012,536`** | `0` (`0.00%`) |
| **Lv 65 (`expNeed`)** | `1,852,539,978` | Different | **`1,852,539,978`** | `0` (`0.00%`) |
| **Lv 66 (`expNeed`)** | `3,030,546,885` | Different | **`3,030,546,885`** | `0` (`0.00%`) |
| **Normal Monster Lv 5 (`DISCIPLINED`)** | `~330 XP` | `45 XP` (`40 + lv`) | **`330 XP`** | Calibrated to official value |
| **Normal Monster Lv 65 (`Balic PCAP`)** | `72,507 XP` | `105 XP` (`40 + lv`) | **`72,507 XP`** | `0` (`0.00%`) |

---

# 04 - CLASS MATRIX (ALL 14 PLAYABLE CLASSES)

All 14 playable classes (both races, Elyos and Asmodians) automatically receive:
- **Lv 1 Craft:** `30002` (Essencetapping), `30003` (Aethertapping), `40009` (Morph Substances).
- **Tutorial Buffs (`390000000`):** Permanent class transformation (`duration = 0` -> infinite `-1`, no 24-hour timer) + `Blessing of the Shadowrealm` (`InstanceBuff(19)` + `SM_PLAYER_SPAWN` offset `34..35 = 19`).
- **Shared Consumables (`[Supply]` + Quickbar):** `164000227 ×10` (slot `20`), `164000224 ×10` (slot `21`), `160003577 ×10` (slot `22`), `160003578 ×10` (slot `23`), `164000259 ×10` (slot `31`), and `169300007 ×30` (Odella Powder in inventory).

| Class | Tutorial Form Code (`390000000`) | Speed Scroll (Slot `19`) | Tutorial Stigma Pair (`10153`/`20153`, `320` Shards `141000002`) | Specific Notes |
|---|---|---|---|---|
| **GLADIATOR** | `FI` | `164000221 ×10` (Courage) | `140001002` (Improved Stamina I/I) + `140001167` (Piercing Rupture I/III) | Lv 1 passives applied at login |
| **TEMPLAR** | `KN` | `164000221 ×10` (Courage) | `140001020` (Holy Shield I/IV) + `140001028` (Break Power I/VI) | CT Lv 1 = **`4.143`** validated |
| **ASSASSIN** | `AS` | `164000221 ×10` (Courage) | `140001070` (Sigil Strike I/VIII) + `140001074` (Ambush I/VII) | Native dual-wield validated |
| **RANGER** | `RA` | `164000221 ×10` (Courage) | `140001041` (Arrow Deluge I/VIII) + `140005358` (Instant Sprint I/I) | Bow + traps Quickbar |
| **SORCERER** | `WI` | `164000230 ×10` (Awakening) | `140001124` (Lumiel's Wisdom I/I) + `140001135` (Boon of Quickness I/I) | Racial slot `26` (`1381` E / `1382` A) |
| **SPIRIT_MASTER** | `EL` | `164000230 ×10` (Awakening) | `140001140` (Absorb Vitality I/IX) + `140001149` (Command: Wall of Protection I/I) | Casting Speed scroll |
| **CLERIC** | `PR` | `164000230 ×10` (Awakening) | `140001091` (Empyrean Lord's Favour I/I) + `140005359` (Sprint Skill I/I) | Casting Speed scroll |
| **CHANTER** | `CH` | `164000221 ×10` (Courage) | `140001105` (Rage Spell I/I) + `140005360` (Raging Encouragement I/I) | Attack Speed scroll |
| **REVENANT** (`THUNDERER`) | `TH` | `164000221 ×10` (Courage) | `140001324` (Electric Charge I/I) + `140001305` (Thunderstrike I/III) | Classic 5.0 Quickbar |
| **BRAWLER** | `BM` | `164000221 ×10` (Courage) | `140005407` (Battle-Ready I/I) + `140005361` (Whirling Blow I/VII) | Dual-wield corrected (`102500432 ×2`) |
| **LUMINESS** | `LU` | `164000221 ×10` (Courage) | `140001357` (Instant Leap I/VI) + `140005362` (Deathly Prophecy I/VI) | Uses Attack Speed (`client_default_key.xml`) |
| **PHOENIX** (`GUNNER`) | `GU` | `164000221 ×10` (Courage) | `140005408` (Rapid Fire Posture I/I) + `140005363` (Spirit Cannon I/II) | Dual-wield corrected (`101800054 ×2`) |
| **SOUL_REAPER** | `RB` | `164000221 ×10` (Courage) | `140005398` (Blood and Runes I/II) + `140005399` (Sardonic Laughter I/II) | Classic 5.0 Quickbar |
| **BARD** *(custom/extension)* | `LU` | `164000230 ×10` (Awakening) | `140000001` (Healing Light II, universal Lv 1) | Mapped in `LandOfShadowsInstance` and Quickbar |

---

# 05 - FLIGHT RESTRICTION CONFIGURATION

**Configuration file:** `config/main/flight_restrictions.properties` (in source and in `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/config/main/flight_restrictions.properties`).\
**Precedence:** Rules in this file are applied on the server (`FlyController`, `PlayerController`, `Player.isInsideZoneType`, `WorldMapTemplate`) **before** `CustomConfig.FREE_FLY_EVERYWHERE`, ensuring an effective block even on servers with global free flight enabled.

## Available Parameters

```properties
# Globally enables/disables the entire flight restriction system
gameserver.flight.restrictions.enabled = true

# Enables/disables the full-map restriction category
gameserver.flight.restrictions.maps.enabled = true

# Enables/disables the specific region/zone restriction category
gameserver.flight.restrictions.regions.enabled = true

# Prevents starting flight (PageUp / wings button) in restricted areas
gameserver.flight.restrictions.block_activation = true

# Prevents gliding in restricted areas
gameserver.flight.restrictions.block_gliding = true

# Automatically cancels active flight or gliding upon entering a restricted map/region
gameserver.flight.restrictions.cancel_active_flight = true

# List of entire map IDs where flight is blocked (comma- or semicolon-separated)
gameserver.flight.restrictions.maps = 390000000

# List of specific regions/zones in MAP_ID:REGION_ID format
# REGION_ID accepts either the zone name (ZoneName / xmlName) or the numeric MapRegion regionId
gameserver.flight.restrictions.regions =

# Rules individually disabled without removing them from the lists above
gameserver.flight.restrictions.disabled =
```

## Practical Examples (No Java Code Changes)
1. **Block the tutorial (`390000000`) + an additional map (e.g. Sanctum `110010000`):**
   `gameserver.flight.restrictions.maps = 390000000, 110010000`
2. **Block only a specific region in Inggison or Gelkmaros:**
   `gameserver.flight.restrictions.regions = 210050000:INGGISON_ILLUSION_FORTRESS_210050000, 220070000:220070100`
3. **Temporarily disable only one specific rule while keeping it documented:**
   `gameserver.flight.restrictions.disabled = 110010000` ou `210050000:INGGISON_ILLUSION_FORTRESS_210050000`
4. **Allow gliding but block active flight only:**
   `gameserver.flight.restrictions.block_activation = true` e `gameserver.flight.restrictions.block_gliding = false`

---

# 06 - TESTS AND RESULTS

## 6.1. Build, Script Compilation, and Automated Test Suite
- **Main build (`mvn test package`, JDK 25.0.2):** `2,603` main source files + `55` test classes -> **`BUILD SUCCESS`**.
- **Full test run (JUnit 5 / Surefire):** **`273` tests run, `0` failures, `0` errors** (`4` pre-existing skipped), including the **`11` new system tests** in `test/com/aionemu/gameserver/Classic50ParityAuditRegressionTest.java`.
- **Explicit compilation of all changed handlers in `data/handlers/` (`javac --release 25`):** `HANDLER_JAVAC_EXIT=0` (zero errors in `CityGateTeleportAI`, `IDED_Entrance_01_AI`, `LandOfShadowsInstance`, `IDTutorialQ_Teleport_Out_Li_AI`, `IDTutorialQ_Teleport_Out_Da_AI`, `_10153MomentOfLightAndShadow`, `_20153TheMomentOfLightAndShadow`).
- **Deploy synchronization (`Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/`):**
  - JAR `libs/game-server-LostAcademyGroup.jar`: `5,950,597` bytes, `SHA-256 = 613D5D33203873163C8ADD09CD72D61F367B1C80400E643B64C5707BCF89F6E3` (`match=True`).
  - `17/17` `config/` and `data/` files synchronized with `100%` identical SHA-256 verification; stale cache `cache/static_data.xml` removed and regenerated.
- **Live cold boot (`GameServer-GameForge`, `Config/java-deployment/bin/java.exe`):**
  - `server_console.log`: **`0` errors / `0` exceptions**, `static_data.xml` XSD validated (`15,715 ms`), 80 EXP levels, `79,671` items, `40,781` NPCs, `3,791` NPC shouts, `14` starting templates, `203` teleporters, `299` `portal_templates2`, `56` hotspots, `17` instance buffs, `103` instances, `416` AIs, `7,251` quests, `95,780` spawns -> `Listening on all addresses on port 7777` in `48s`.
- **Full propagation and validation — GameServer Remake (`GSID 2`, port `7778`):**
  - **Prior parity audit:** All `39` pre-existing files involved were `100%` identical in `HEAD` between `game-server-gameforge` and `game-server-remake`, fully preserving all Remake-specific configurations and systems (`custom.properties` with `gameserver.freefly.enable = true`, where `flight_restrictions.properties` takes precedence in tutorial `390000000`).
  - **Build and tests (`mvn test package`, JDK 25.0.2):** `BUILD SUCCESS` — **`269` tests run, `0` failures, `0` errors** (`4` pre-existing skipped), including the `11` new `Classic50ParityAuditRegressionTest` tests.
  - **Explicit handler compilation (`javac --release 25`):** `REMAKE_HANDLER_JAVAC_EXIT=0`.
  - **Deploy synchronization (`Emulador Compilado - Compiled Emulator (For Use)/GameServer-Remake/`):**
    - JAR `libs/game-server-remake-LostAcademyGroup.jar`: `5,950,576` bytes, `SHA-256 = 7A1EAE15725D41826698A870BEF2C7533FEC6326FF8779E9B3A32C171C033FA3` (`match=True`).
    - `17/17` `config/` and `data/` files synchronized with identical `SHA-256`; `cache/static_data.xml` regenerated.
  - **Live cold boot (`GameServer-Remake`, port `7778`):** **`0` errors / `0` exceptions**, `static_data.xml` XSD validated (`13,531 ms`), `95,781` spawns -> `Listening on all addresses on port 7778` in `42s`.
- **Local path audit (`CONTEXT.md` Rule 3):** `0` occurrences of absolute paths/drive letters in the `44` changed/created files in `game-server-gameforge`, the `44` files in `game-server-remake`, and this report.

## 6.2. Matrix of the 22 Acceptance Criteria

| Criterion | Verified Scope | Expected | Achieved | Status |
|---:|---|---|---|---|
| 01 | Tiamaranta Mesa (`800040000`, Lv 60) — levels `10, 19, 20, 59, 60, 64, 65, 66` + GM `.set level 10` | Block `< 60`, allow `>= 60`, no default GM bypass | Blocked for `10..59` (including GM), allowed `>= 60` | **PASS** |
| 02 | Teva (`800060000`, Lv 65) — portals `802918/802919/802922/730663/730664` (`104` and `10000`), hotspots `43..46` + GM `.set level 10` | Block `< 65`, allow `>= 65`, `802922` free | All routes reject `10..64` and accept `65/66` | **PASS** |
| 03 | Beluslan (`220040000`, Lv 20) — portals, 12 `FLIGHT` routes, `DF3_RETURN_AREA_1` scroll | Block `< 20` and opposite race; allow Asmo `>= 20` | Rejects Lv `10/19` and Elyos; accepts Asmo `>= 20` on all routes | **PASS** |
| 04 | Rift `803571` (`330040000`, Arena of Fate) | Lv `60..75`, solo (`maxMember=1`), daily cooltime, no GM bypass | Rejects `< 60`, `> 75`, and groups; accepts solo `60..75` | **PASS** |
| 05 | Starting `[Supply]` consumables for all 14 classes | Official `[Supply]` package + `169300007 ×30`, no legacy items | All IDs validated in `item_templates.xml` for `14/14` classes | **PASS** |
| 06 | Starting Quickbar (skills + consumables) + persistence without overwrite | Slots `19..23, 31` + class skills, wire `CD 00 01 00`, no duplicates/overwrite | `14` classes × `2` races validated; existing `shortcuts` preserved | **PASS** |
| 07 | Proximity shout for `Sanctum Soldier` (`730648`) and `Pandaemonium Guardian` (`730649`) | `465354`/`465358` (`"A short check is performed before teleporting."`), `15m` range, anti-spam | Configured in `npc_shouts.xml` + proximity lock and `60s` cooldown in `CityGateTeleportAI` | **PASS** |
| 08 | Combat Talent (`4.143` vs `4.237`) | Exactly `4.143` on a Lv 1 Templar (no `+94` Moros below Lv 50) | Exact **`4.143`** in unit test; Moros unlocks at Lv 50 | **PASS** |
| 09 | Derived attributes (HP, PAtk, PDef, Parry, Block, MoveSpeed, Dual-Wield) | Passives applied at login + Brawler/Phoenix off-hand + `+30%` scroll | `applyLearnedPassiveSkills()` active at login + `102500432 ×2` / `101800054 ×2` | **PASS** |
| 10 | `{class} transformation` buff without 24-hour timer | Permanent (`duration=0` -> infinite `-1`) for all 14 classes | `DURACAO_PERMANENTE = 0` and complete mapping of all 14 classes (including `BARD`) | **PASS** |
| 11 | `Blessing of the Shadowrealm` tutorial buff | Permanent `InstanceBuff(19)` + `SM_PLAYER_SPAWN` offset `34..35 = 19` | Validated in `SM_PLAYER_SPAWN` (`42` bytes, offset `34 = 19`) and `LandOfShadowsInstance` | **PASS** |
| 12 | Tutorial's initial objective without needing to move | Starts automatically (`2.5s`) even when idle, idempotent | `depois(ATRASO_AUTO_ABERTURA_MS, this::iniciaAbertura)` with `AtomicBoolean` | **PASS** |
| 13 | Tutorial monsters without loot or empty loot window | `drop_type="NONE"`, zero mob drops, no `SM_LOOT_STATUS(LOOT_ENABLE)`, chests preserved | Validated in `world_maps.xml`, `LandOfShadowsInstance`, and `DropRegistrationService` | **PASS** |
| 14 | Official Classic 5.0 EXP table | `15,490 XP` = exactly Lv 5; 24 official anchors and monotonicity Lv 1..80 | `getStartExpForLevel(5) == 15490`, `getLevelForExp(15490) == 5`, exact Lv 65/66 | **PASS** |
| 15 | Monster base EXP calibrated to official values | Monotonic Lv 1..80, Lv 5 = `330 XP`, Lv 65 Balic = `72,507 XP` | Validated in `StatFunctions.calculateBaseExp()` for all levels and ratings | **PASS** |
| 16 | `.properties` configurable flight restrictions | Map (`390000000`) and region (`MAP:REGION`) blocks, independent toggles, active cancellation, precedence over `FREE_FLY_EVERYWHERE` | All scenarios validated in `FlightRestrictionService` + `WorldMapTemplate` + `FlyController` + `PlayerController` | **PASS** |
| 17 | Craft skills at creation (`30002`, `30003`, `40009`) | Auto-learn Lv 1 for all classes and both races | Validated in `craft_skill_tree.xml` (Elyos and Asmodians) | **PASS** |
| 18 | Tutorial stigmas (`10153`/`20153`) | Official pair of two Lv 1 `_NoTrade` `NORMAL` stigmas + `320` Shards for all classes | `13/13` Classic 5.0 classes validated (Templar `140001020` + `140001028`, `320` shards) | **PASS** |
| 19 | Return to normal Sanctum (`110010000`) after tutorial | Never return to `110030000`; repair null/old binds without overwriting other maps | Validated in `TeleportService.resolveEffectiveBindPoint()` and Elyos handlers | **PASS** |
| 20 | Return to normal Pandaemonium (`120010000`) after tutorial | Never return to `120030000`; official coordinates `120010000 (1665, 1400, 194.7)` | Validated in `TeleportService.resolveEffectiveBindPoint()` and Asmodian handlers | **PASS** |
| 21 | No regression for existing characters | Existing valid Quickbar and bind points are never overwritten | Validated for non-null `shortcuts` and bind in Verteron (`210030000`) | **PASS** |
| 22 | Clean build, synchronized deploy, error-free cold boot, complete documentation | `mvn test package` green, SHA-256 verified, clean boot, 6 sections documented | `273/273` tests green, `0` boot errors, complete report | **PASS** |

## 6.3. Items Recommended for Visual Validation with a Connected Client
Although all server logic, packet wire framing, XML data, XSD, and live boot were successfully verified, the following purely visual aspects should be checked when connecting the graphical client:
1. Visual rendering of both buff icons in the HUD in `Land of Shadows` (`390000000`), confirming there is no `24h` counter on `{class} transformation` and that the `Blessing of the Shadowrealm` tooltip appears.
2. The Quickbar appears populated with the 6 `[Supply]` consumables in slots `20..24` and `32` (1-indexed UI) after creating a new character, logging out, and logging in again.
3. The speech/chat bubble for `Sanctum Soldier` (`730648`) and `Pandaemonium Guardian` (`730649`) appears when approached, and visually confirm there is no spam while standing still.
4. Visually confirm the wings close immediately when attempting to fly/glide in `390000000` (and when crossing into a region configured in `flight_restrictions.properties`) and that the attributes panel (`P`) shows Combat Talent `4.143` for a Lv 1 Templar.
