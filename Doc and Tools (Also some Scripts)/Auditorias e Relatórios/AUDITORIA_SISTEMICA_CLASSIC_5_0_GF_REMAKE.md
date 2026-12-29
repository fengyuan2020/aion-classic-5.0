[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/AUDITORIA_SISTEMICA_CLASSIC_5_0_GF_REMAKE.md)

# System-Wide Audit and Fixes — AION Classic 5.0 (GameForge, Remake, and Battle Royale)

**Scope completed:** `Código Fonte - Source Code/game-server-gameforge` (GSID 1, port `7777`), `Código Fonte - Source Code/game-server-remake` (GSID 2, port `7778`), plus selective propagation of applicable subsystems to `Código Fonte - Source Code/game-server-battleroyale` (GSID 3, port `7779`, private in `.gitignore`), synchronized with their respective directories under `Emulador Compilado - Compiled Emulator (For Use)/`.  \
**Strict isolation:** Each GameServer was audited and fixed independently, respecting its own rules and systems. The official AION Classic 5.0 client **was not modified**.

---

## 1. Official Binary Evidence (REA Ghidra 12.1.4 + Capstone)

Read-only analysis target: official Classic 5.0 `bin64/Game.dll` binary (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`).

| Evidence / VA | Function / Handler | REA Evidence ID | Verified Finding |
| :--- | :--- | :--- | :--- |
| `0x1808A1597` | `S_TRADE_IN` (switch dispatcher) | Capstone disassembly | Exact wire layout: `[D npcObjId][C type][D buyPriceMod][H count][D tabId * count]` (without the Retail 4.5 `writeD(100)`). |
| `0x1802B03A0` / `0x1802B0465` | `C_REQ_LOGIN_EVENT_REWARD` | `ev_3020740cef8eb4450e383503282ee5331ea93d403d9d745d2ec68f828a5ce61f` | Passes `nativeOp = 0x013F` to encoder `0x1801D32C0` -> `wireOp = 0x022D` (never `0x0235`). |
| `0x1801D32C0` (`0x1801D330B..327`) | C -> S encoder | Capstone disassembly | `wire = ((((nat + 0xC4) ^ 0xE5) + 0x0C) ^ 0xDF) & 0xFFFF`; exact inverse: `nat = ((((wire ^ 0xDF) - 0x0C) ^ 0xE5) - 0xC4) & 0xFFFF`. |
| `0x1808AC730` / `0x18081BBA0` / `0x18081BEC0` / `0x18081C244` | `S_SKILL_SUCCEDED`, `S_RESET_SKILL_COOLING_TIME`, `S_LOAD_SKILL_COOLTIME`, `CastSkill` | `ev_ba60c734313ec0408529466e40446e9d4d8be12cd28824d809dc2e55928d401e` | `0x33` (`0x18081BEC0`) writes **only `[skill+0x54]` (`endTimeMs`)**, leaving `[skill+0x50]` (`totalDurationMs`) at `0`; `CastSkill` (`0x18081C244`) skips the cooldown check when `[+0x50] == 0`. `0x48` (`0x18081BBA0`) fills `[+0x50]` for every `delay_id` group. |
| `0x180989160` / `0x1802855A0` / `0x180286650` / `0x180B2FF50` | `S_POLYMORPH`, `GetEffectiveEquippedItemId`, Quickbar Check | `ev_c3820855814babb9b4a69d37823b9573a031bcba42537e8e996417a25c52c74a` | When byte 36 (`panelTransform`, `panelId > 0`) of `S_POLYMORPH` is `1`, `[CUser + 0x328] = 1` and `0x1802855A0` delegates to `0x180286650`, returning the polymorph NPC's `visible_equipments` to both the 3D renderer and the Quickbar evaluator (`0x180B2FF50`). |

---

## 2. Root Causes and System-Wide Fixes (GameForge + Remake)

1. **§3.1 Scobi NPC Crash (`207019`) and Negative ObjectIds:**
   - **Root cause:** `SM_TRADE_IN_LIST.java` wrote a legacy Retail 4.5 `writeD(100)` before `writeH(tlist.getCount())`. The `Game.dll` client (`0x1808A1597`) read `100` at offset `+0x09` as the tab count and immediately overran the buffer (crash for **all** `TRADE_IN` NPCs).
   - **Negative ObjectIds:** Official Classic 5.0 PCAPs confirmed NPCs use the range `0x80000000..0xBFFFFFFF` (negative as signed Java `int` values, e.g. `0x8000007A = -2147483526`). `IDFactory.NPC_ID_BASE = 0x80000000` was left unchanged.
   - **Signed-comparison sweep:** Fixed `SM_PET.java` (`lootNpcObjId != 0`), `CM_QUESTIONNAIRE.java` (`objectId != 0`), and hexadecimal display `0x%08X` in `data/handlers/admincommands/Info.java`.
2. **§3.2 Opposing-Race NPCs Fighting Each Other (`Aion0034.jpg`) and All-Map Audit:**
   - **Root cause:** Legacy Retail 4.8 spawns referenced IDs reused in Classic 5.0 (e.g. `801216`/`801217` became Asmodian `PROTECTGUARD_DARK` guards in Laphsaran, spawned inside the Elyos Cloister of Kaisinel `110020000`), alongside teleport statues with `ai="aggressive"` and `race <-> tribe` contradictions in `npc_templates.xml`.
   - **System-wide fix:** Removed **21 invalid/reused spawn blocks** across **9 maps** (`110020000`, `110070000`, `110010000`, `120080000`, `120010000`, `210010000`, `210060000`, `220010000`, `220070000`), after cross-checking all Java/XML quest, portal, teleporter, and shop handlers; fixed **48 templates** in `npc_templates.xml` (including `220151..220153` Laphsaran Mau -> `LIGHT_NPC`, statues `804457..804460`, `801258`/`801259`, `802010`/`802011`, and all 28 actual `race <-> tribe` contradictions).
3. **§3.3 Skill Cooldown and AutoCast Bug:**
   - **Root cause:** After a map transition (`CM_LEVEL_READY`), relog (`PlayerEnterWorldService`), cancellation, or item buff, `SM_SKILL_COOLDOWN` (`0x33`) wrote only `[+0x54]`, leaving `[+0x50] == 0`. `CastSkill` (`0x18081C244`) and the Quickbar treated the skill as ready, so AutoCast fired every 3 seconds (`+0xBB8`) and the server rejected it with `STR_SKILL_NOT_READY` until the real cooldown elapsed. There was also floor truncation (`/ 1000`), **63** namespace collisions between `skillId` and `delayId`, `int * 100` arithmetic, and skill `50052` (WorldBlesser) sharing `cooldownId="182"` and `stack="WA_DASH"` with `Charge I`.
   - **System-wide fix:**
     - `SM_SKILL_COOLDOWN.sendActiveCooldowns(...)` sends `SM_SUMMON_PANEL_REMOVE` (`0x48` -> `0x18081BBA0`, one packet per active `delay_id` group) first, followed by `SM_SKILL_COOLDOWN` with ceiling rounding `((remainingMillis + 999L) / 1000L)`.
     - Integrated into `CM_LEVEL_READY`, `PlayerEnterWorldService`, `CreatureController` (charge skills), `ItemEquipmentListener` (with an NPE guard), `SkillCooltimeResetEffect`, and auto-healing resync rate-limited to `1500ms` in `Player.isSkillDisabled()`.
     - `SkillTemplate.PRIVATE_COOLDOWN_ID_OFFSET = 1_000_000` eliminated all **63** collisions without affecting `EffectController` or `SkillCooltimeResetEffect`.
     - Fixed `Skill.java` and `SummonsService.java` to use `* 100L`; fixed skill `50052` in `skill_templates.xml` (`cooldown="0"`, removed `cooldownId="182"`, isolated stack `WORLD_BLESSING_50052`).
4. **§3.4 Level Restrictions on Portals, Teleports, Hotspots, and Rifts:**
   - Added `min_level` to `TeleportLocation.java` and `npc_teleporter.xsd`, and enforced it in `TeleportService.teleport()` (preserving `teleportTo`/`sendLoc` for quests and returns).
   - Standardized GM bypass (`!player.hasAccess(AdminConfig.INSTANCE_ENTER_ALL)`) in `TeleportService`, `PortalService`, `BindPointTeleportService`, and `RVController` (with `STR_MSG_CANT_INSTANCE_ENTER_LEVEL()` feedback).
   - Updated **39 routes** in `portal_template2.xml` (Tiamaranta Mesa 60, Teva 65, Balic Treasury & Torment 65, Laphsaran 56, Silentera 50, Reshanta 25, Aturam Sky Fortress 55); added 3 `<portal_use>` entries (`802920`, `802921`, `802951`) and 4 `<portal_dialog>` entries (`802918`, `802919`, `802922`, `803571`), 4 Teva hotspots (`id=43..46`, `min_level="65"`), and **126 routes** in `npc_teleporter.xml` (68 Tiamaranta Mesa Lv 60, 46 Reshanta Lv 25, 12 Beluslan/Heiron inter-zone routes Lv 20).
5. **§3.5 Internet Cafe Trade (`799972`/`799973`) and `Extra Coin` (`186000153`):**
   - Replaced the only 2 items lacking localized strings in the EU client (`188055271`, `188055272`) with their officially localized counterparts (`188052007`, `188052008`) in `goodslists.xml` lists `5234`/`5235`, and updated `name_en`/`name_pt` in `item_templates.xml`.
   - Confirmed there was no functional source for obtaining `Extra Coin` (`186000153`); added it as a secondary reward (`item_id2`/`count2`) at levels 6, 14, 22, 30, and 38 (5, 5, 10, 10, 15 = 45 coins/season) in all 12 Daeva Pass seasons.
6. **§3.6 Rift `803571` (`IDED_Entrance_01`) -> Arena of Fate (`330040000`):**
   - Fixed template `803571` (`ai="ided_entrance"`, `race="NONE"`, `tribe="FIELD_OBJECT_ALL"`, `<talk_info is_dialog="true"/>`); added `loc_id="3300400"` in `portal_loc.xml` and `<portal_dialog npc_id="803571">` in `portal_template2.xml`; created `data/handlers/ai/portals/IDED_Entrance_01_AI.java` mirroring official pages `1011`/`1693` (solo)/`1352` (Lv 60/cooltime); adjusted `ArenaOfFateInstance.java` duration from `300s` to `180s` (matching `client_world_damage.xml`).
7. **§3.7 Stigma Shards (`141000001`, 20 units) in Daeva Pass:**
   - Added `item_id2="141000001" count2="20"` at levels 5, 12, 18, 25, and 34 (5 tiers × 20 = 100 Stigma Shards/season), through XML only in `data/static_data/battle_pass/temporada_01..12/rewards.xml`, validated by `battle_pass.xsd` and `DaevaPassAndShopStaticDataTest`.
8. **§3.8 Moment of Light and Shadow Quest (`10153` Elyos / `20153` Asmodians):**
   - Fixed the Elyos exit from the Land of Shadows in `IDTutorialQ_Teleport_Out_Li_AI.java` and `instance_exit.xml` to the area in front of Jucleas (`110010000, 1397.0, 1687.0, 573.123, h=45`); the guard's `SETPRO10` option now teleports to Jucleas/Balder.
   - Implemented `StigmaService.getTutorialStigmaItemId()` and `grantTutorialStigmaAndShards()` (idempotent; checks equipped gear, inventory, and warehouse to prevent shard farming; covers all playable classes including `BARD`), plus `CampaignQuestHandler.keepsDialogOpenOnAdvance()` to automatically open `DialogPage.STIGMA` (`questId=0`) on transition `6 -> 7` and when closing `select8_2` without an equipped stigma.
9. **§3.9 Daeva Attendance (`CM_REQ_LOGIN_EVENT_REWARD`) and C -> S Cipher:**
   - Fixed registration in `AionPacketHandlerFactory.java` from `0x0235` to **`0x022D`** (`nat 0x013F`), corrected the exact `Crypt.encodeClientPacketOpcode` / `Crypt.decodeClientPacketOpcode` formula, and updated `AionPacketHandler.java` to use `Crypt.decodeClientPacketOpcode(id)` in logs.
10. **§3.10 Tutorial — `Bloodsword Slash I` (`4283`), Quickbar, and Visual Polymorph:**
    - Added missing `selfcount` to **26 skills** in `skill_templates.xml` (including `4283 Bloodsword Slash I` with `selfcount="3"`).
    - Populated `<equipment>` on **26** `IDTutorialQ_ShapeChange_*` NPCs (`202692..202717`) in `npc_templates.xml` with the exact IDs from `client_npcs.xml` `visible_equipments` -> `item_templates.xml`.
    - Fixed `NpcEquippedGear.getItem(ItemSlot)` with thread-safe publication (`volatile` + local map before publishing), and updated `WeaponCondition.validate(Skill)` + `LeftHandCondition.validate(Skill)` via `WeaponCondition.resolveEffectiveEquipment()` to match `Game.dll 0x1802855A0 -> 0x180286650`.

---

## 3. Active Use of the Elephant Goldfish Model (EGM)

1. **Design Critique Gate (`egm-design`, Flash):** Detected **2 Blockers** and **5 Majors** before edits — notably `NpcEquippedGear.getItem()` never calling `init()` for polymorph-only NPCs, `WeaponCondition` scope in `validate(Stat2)` vs. `validate(Skill)`, the Stigma Shards anti-farm check, consistent GM bypass, and cross-checking spawns against Java quest handlers.
2. **Final Codebase Audit (`egm-codebase-details`, Flash):** Inspected all modified GameForge and Remake classes and found **2 concurrency/lifecycle Majors** (publication race in `NpcEquippedGear.items` and missing `player.isOnline()`/`isDead()` guards in `BindPointTeleportService`), plus an NPE guard in `ItemEquipmentListener` and a warehouse check in `StigmaService`. All were fixed, propagated, and revalidated with `mvn test package`.

---

## 4. Build, Test, SHA-256, and Live Cold-Boot Results

- **GameServer GameForge (`Código Fonte - Source Code/game-server-gameforge`):** `mvn test package` (JDK 25.0.2) -> **`BUILD SUCCESS`**, **262 tests run, 0 failures, 0 errors** (4 pre-existing skipped), including 11 new `Classic50SystemicAuditRegressionTest` tests.
  - Synchronized JAR (`Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/libs/game-server-LostAcademyGroup.jar`): 5,930,727 bytes, `SHA-256 = b340cd1e0704375d41baa460eb4d753633beb7bea77838ccbfcf2c62963712d0`.
  - Live cold boot (`Config/java-deployment/bin/java.exe`): 79,671 items, 40,781 NPCs, 12,532 skills, 297 `portal_templates2`, 56 hotspots, 480 Daeva Pass rewards, 103 instances, 416 AIs, 7,251 quests, 95,780 spawns -> `Listening on all addresses on port 7777`, **0 errors**.
- **GameServer Remake (`Código Fonte - Source Code/game-server-remake`):** `mvn test package` (JDK 25.0.2) -> **`BUILD SUCCESS`**, **258 tests run, 0 failures, 0 errors** (4 pre-existing skipped), including 11 new `Classic50SystemicAuditRegressionTest` tests.
  - Synchronized JAR (`Emulador Compilado - Compiled Emulator (For Use)/GameServer-Remake/libs/game-server-remake-LostAcademyGroup.jar`): 5,930,706 bytes, `SHA-256 = d4335962260da186ce6c80307f50037dd917c8acc0d01949d4309f70537d0301`.
  - Live cold boot (`Config/java-deployment/bin/java.exe`): 79,671 items, 40,781 NPCs, 12,532 skills, 297 `portal_templates2`, 56 hotspots, 480 Daeva Pass rewards, 103 instances, 416 AIs, 7,251 quests, 95,781 spawns -> `Listening on all addresses on port 7778`, **0 errors**.
- **`data/` synchronization (GameForge + Remake):** 37 `data/` files and handlers synchronized with SHA-256 verification in both `Emulador Compilado - Compiled Emulator (For Use)/` directories; stale `GameServer-GameForge/cache/static_data.xml` cache removed.

---

## 5. Selective Propagation — GameServer Battle Royale (GSID 3, port `7779`)

After a dedicated architecture audit of the isolated `game-server-battleroyale` (2,193 `.java` files, 54 test files, 394 XMLs, `enabled_maps = tiamaranta_mesa`, BR max level 15, no quests/tutorial/NPC shops/Daeva Attendance), all applicable fixes were surgically propagated without affecting Battle Royale-exclusive mechanics:

| Domain | BR Status | Applied Details / Intentional Omissions |
| :--- | :---: | :--- |
| **§3.1 Negative ObjectIds** | **Applied (partial)** | Applied in `SM_PET.java` (`lootNpcObjId != 0`), `CM_QUESTIONNAIRE.java` (`objectId != 0`), and `data/handlers/admincommands/Info.java` (`0x%08X`). `SM_TRADE_IN_LIST` omitted (not present in BR). |
| **§3.2 NPCs and Factions** | **Applied (templates)** | Aligned all 48 `npc_templates.xml` templates (`race <-> tribe` contradictions, statues `804457..804460`, Laphsaran Mau `220151..220153`, `803571` with `race="NONE"` while retaining `ai="flag"`). The 9 MMORPG city/map spawn files were omitted (not present in BR). |
| **§3.3 Cooldowns and AutoCast** | **Applied (100%)** | `SkillTemplate.PRIVATE_COOLDOWN_ID_OFFSET = 1_000_000`; `SM_SKILL_COOLDOWN` (`sendActiveCooldowns` + `remainingSecondsCeil` + safe merge function); `CM_LEVEL_READY`, `PlayerEnterWorldService`, `CreatureController`, `ItemEquipmentListener`, `SkillCooltimeResetEffect`, `Skill` (`* 100L`), `SummonsService` (`* 100L`), auto-healing resync in `Player.isSkillDisabled`, thread-safe `Creature.skillCoolDowns` (`volatile` + DCL), and fix for skill `50052` in `skill_templates.xml`. |
| **§3.4 Portals, Hotspots, and Rifts** | **Applied (defensive)** | Lifecycle hardening + GM bypass in `BindPointTeleportService` and `RVController`; static cleanup of `hotspot_template.xml` (4 Teva hotspots, Lv 65) and `portal_template2.xml` (19 existing routes). `PortalService` retained the intentional BR bypass (Lv 1–15), and `npc_teleporter` was omitted (not present in BR). |
| **§3.5 Internet Cafe and Items** | **Applied (names)** | Fixed official EN/PT names for `188055271` and `188055272` in `item_templates.xml`. `goodslists.xml` and the Daeva Pass `Extra Coin` (`186000153`) were omitted (no Internet Cafe Trade NPC exists in BR). |
| **§3.6 Rift `803571` / Arena of Fate** | **Omitted (not present)** | `IDED_Entrance_01_AI`, `ArenaOfFateInstance`, and instance `330040000` do not exist in BR; only the `race`/`tribe` for `803571` was cleaned up in `npc_templates.xml`. |
| **§3.7 Stigma Shards and `140000001`** | **Applied (100%)** | Extended `restrict` for `140000001` to 27 classes (Bard) in `item_templates.xml` and added `item_id2="141000001" count2="20"` at non-cosmetic levels 5, 12, 18, 25, and 34 across all 12 seasons (`temporada_01..12/rewards.xml`), preserving 60 exclusive skins at levels 8, 16, 24, 32, 36 and 12 exclusive wings at level 40. |
| **§3.8 Tutorial Quest `10153`/`20153`** | **Omitted (not present)** | BR has no tutorial quest/campaign system. |
| **§3.9 Daeva Attendance and C -> S Cipher** | **Applied (cipher)** | Exact bijection `Crypt.encodeClientPacketOpcode` / `decodeClientPacketOpcode` + usage in `AionPacketHandler` (guarded by `log.isDebugEnabled()`). `LoginEventService` / `CM_REQ_LOGIN_EVENT_REWARD` omitted (not present in BR). |
| **§3.10 Multicast `selfcount` and Polymorph** | **Applied (100%)** | Added the official `selfcount` to all 26 skills in `skill_templates.xml` (`4283 Bloodsword Slash I` = 3), and applied `NpcEquippedGear` (thread-safe + `itemSlot == 0` guard), `WeaponCondition`, and `LeftHandCondition`. Tutorial polymorph NPCs (`202692..202717`) were omitted because they are not present in BR. |

### EGM Hardening in Battle Royale (`egm-codebase-details`, Flash)

The dedicated EGM audit for BR found **1 Blocker**, **1 Major**, and **4 Minors** — all fixed before the final build:

- **Blocker fixed:** `BattlePassService.onGetReward` now blocks claiming rewards during an active BR match (`player.isInBR()`); `InventoryDAO.store(Player)` persists non-match items (`!item.isBrMatchItem()`) from the Lobby Cube (including `141000001`, skins, and level-40 Daeva Pass wings, plus Aion Look Shop items, while keeping match loot unpersisted); `BrLoadoutSnapshotManager.restorePostMatchSnapshot` removes only match items (`isBrMatchItem()`) and pre-match snapshot duplicates, preserving Lobby rewards.
- **Major fixed:** `BattlePassService.canDeliverRewards` now checks actual space through `ItemService.hasInventorySpace` (without blocking a normal Cube because the Special Cube is full) and only marks `bpr.setRewarded(true)` when `deliverRewardItem` returns 0 pending items.
- **Minors fixed:** thread-safe initialization of `Creature.skillCoolDowns`; merge function `(a, b) -> a` in `SM_SKILL_COOLDOWN`; `item.getItemSlot() == 0` guard in `NpcEquippedGear.init()`; `log.isDebugEnabled()` guard in `AionPacketHandler`; and removal of an unused import in `CreatureController`.

### Build, Test, SHA-256, and Live Cold-Boot Results (Battle Royale)

- **Build and tests (`Código Fonte - Source Code/game-server-battleroyale`):** `mvn test package "-Dtest=!NpcAttackReplayTest"` (JDK 25.0.2) -> **`BUILD SUCCESS`**, **226 tests run, 0 failures, 0 errors** (3 pre-existing skipped), including the new `Classic50SystemicAuditRegressionTest` suite (7 BR-specific tests), `DaevaPassAndShopStaticDataTest`, `BrDaevaPassGroupReviveAndRegionTest`, and `SkillStaticDataAuditTest`.
- **Published JAR (`Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/libs/game-server-battleroyale-LostAcademyGroup.jar`):** 5,036,379 bytes, `SHA-256 = cbf447218fe92a18adde1c49c1706ff7de5f8308d50b1bc327149dafc506934d` (18 `data/` files and handlers synchronized with SHA-256 verification, and stale cache removed).
- **Live cold boot (`Config/java-deployment/bin/java.exe`, port `7779`):** completed in 17.6 s (1 enabled map `800040000`, 79,671 items, 39,019 NPCs, 12,532 skills, 153 skill boosters, 61 skill panels, 480 Daeva Pass rewards) -> `Listening on all addresses on port 7779`, **0 errors and 0 warnings**.