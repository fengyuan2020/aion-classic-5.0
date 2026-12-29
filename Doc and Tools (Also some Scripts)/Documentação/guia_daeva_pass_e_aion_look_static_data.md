[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](pt-BR/Documenta%C3%A7%C3%A3o/guia_daeva_pass_e_aion_look_static_data.md)

# Official Technical Guide — Daeva Pass & Aion Look Shop 100% in `static_data`

This document describes the definitive Single Source of Truth architecture for **Daeva Pass** and the **Aion Look Shop (SHIFT+R -> SHOP)** across all three Aion Classic 5.0 emulator GameServers (`game-server-gameforge`, `game-server-remake`, and `game-server-battleroyale`) and its integration with `Version.dll`.

All static content (seasons, missions, Actions, rewards, shop categories, item catalog, and rotation/exclusivity settings) resides **exclusively in XML validated by W3C XSD under `data/static_data/`**. The database stores **only** each player's individual progress, missions, and claims.

---

## 1. Complete Directory Structure

### 1.1. Daeva Pass (`data/static_data/battle_pass/`)

~~~text
data/static_data/battle_pass/
├── battle_pass.xsd          # Shared W3C XSD schema (validates root and seasons)
├── policy.xml               # Global server policy (MMORPG or BATTLE_ROYALE, timezone, rules)
├── actions.xml              # Documented catalog of reusable Actions
├── temporada_01/            # January
│   ├── season.xml
│   ├── missions.xml
│   └── rewards.xml
├── temporada_02/            # February
│   ├── season.xml
│   ├── missions.xml
│   └── rewards.xml
...
└── temporada_12/            # December
    ├── season.xml
    ├── missions.xml
    └── rewards.xml
~~~

### 1.2. Aion Look Shop (`data/static_data/aion_look_shop/`)

~~~text
data/static_data/aion_look_shop/
├── aion_look_shop.xsd       # W3C XSD schema for the shop
├── categories.xml           # 5 categories, per-rotation quotas (15 Skins / 5 Candies / 5 Pets), and seed salts
├── rotation.xml             # 12-hour cycle in America/Sao_Paulo and 3-month exclusivity window
└── items/
    ├── fashion.xml          # Outfits and cosmetic clothing (270 items)
    ├── skins.xml            # Special skins / shields / appearances (30 items)
    ├── wings.xml            # Cosmetic wings (64 items)
    ├── stigmas.xml          # Class stigmas (487 items)
    ├── candies.xml          # Transformation candies (283 items)
    ├── pets.xml             # Pets (156 items)
    └── consumables.xml      # Food (249) and Scrolls (101) — 350 items
~~~

Both directories are imported automatically by `data/static_data/static_data.xml` through `XmlMerger` with `singleRootTag="true"` and `recursiveImport="true"`, and validated at startup in `DataManager` (`BattlePassData.linkAndValidate(ITEM_DATA)` and `AionLookShopData.linkAndValidate(ITEM_DATA)`).

---

## 2. XML and XSD Schemas

### 2.1. `policy.xml` (Daeva Pass)

~~~xml
<battle_pass_data xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                  xsi:noNamespaceSchemaLocation="battle_pass.xsd">
    <policy profile="MMORPG"
            timezone="America/Sao_Paulo"
            allow_same_race_pvp="false"
            pvp_antifeed_cooldown_sec="300"
            required_context="ANY"
            min_unique_skins_per_season="0"
            wings_only_final_tier="false"
            exclusivity_months="3"/>
</battle_pass_data>
~~~

In `game-server-battleroyale`, `policy.xml` enables the mandatory startup safeguards:

- `profile="BATTLE_ROYALE"`
- `allow_same_race_pvp="true"` (everyone-versus-everyone combat / mixed teams)
- `required_context="BR_MATCH"` (ignores events outside an active match, preventing Lobby farming)
- `forbidden_triggers="PVE_KILL,QUEST_COMPLETE,CRAFT,GATHER,NPC_BUY"` (startup fails if any Action/mission uses conventional MMORPG triggers)
- `min_unique_skins_per_season="5"` (startup fails if any season has fewer than 5 unique skins or repeats skins across seasons)
- `wings_only_final_tier="true"` (startup fails if level 40 is not Wings or if Wings appear at levels 1–39)
- `exclusivity_months="3"` (dynamically feeds `CosmeticExclusivityIndex`)

### 2.2. `temporada_XX/season.xml`

~~~xml
<battle_pass_data xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                  xsi:noNamespaceSchemaLocation="../battle_pass.xsd">
    <season month="12" client_season_id="2031" category="STANDARD" min_level="1" max_level="40"
            theme_en="Solorius Festival" theme_pt="Festival de Solorius"
            name_en="Season 12: Solorius Festival" name_pt="Temporada 12: Festival de Solorius"/>
</battle_pass_data>
~~~

Rules validated by XSD and at startup:

- `month`: integer `1..12` (exactly one season per month, no gaps or duplicates).
- `category`: strictly `STANDARD` (no Premium/Deluxe category is accepted).
- `min_level`: `1` (available from character level 1).
- `client_season_id`: `2020..2031` (native slots in the 5.0 client's `BattlePassSeasonTable`).

### 2.3. `temporada_XX/missions.xml`

~~~xml
<battle_pass_data xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                  xsi:noNamespaceSchemaLocation="../battle_pass.xsd">
    <season_missions month="12">
        <!-- Simple mission with a contextual filter (<bind>) -->
        <mission event_id="199" category="DAILY" action_id="1102" target="3" exp="35"
                 title_en="Heart of Tiamaranta Brawler"
                 desc_en="Eliminate 3 enemy players inside Heart of Tiamaranta."
                 title_pt="Lutador do Coracao de Tiamaranta"
                 desc_pt="Elimine 3 jogadores inimigos no Coracao de Tiamaranta.">
            <bind zone_names="TIAMARANTA_HEART"/>
        </mission>

        <!-- Composite mission (requires all <sub_action> entries in the same match) -->
        <mission event_id="216" category="SEASON" action_id="1501" target="3" exp="150"
                 reset_on="MATCH_END"
                 title_en="Ultimate Match: Solorius"
                 desc_en="In a single match: eliminate 4+ players, open 3+ chests, and claim 1st place."
                 title_pt="Partida Perfeita: Solorius"
                 desc_pt="Em uma unica partida: elimine 4+ jogadores, abra 3+ baus e conquiste o 1o lugar.">
            <sub_action action_id="1101" target="4"/>
            <sub_action action_id="1301" target="3"/>
            <sub_action action_id="1003" target="1"/>
        </mission>
    </season_missions>
</battle_pass_data>
~~~

### 2.4. `temporada_XX/rewards.xml`

~~~xml
<battle_pass_data xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                  xsi:noNamespaceSchemaLocation="../battle_pass.xsd">
    <season_rewards month="12">
        <reward reward_id="1441" level="1" item_id="186000462" count="15"/>
        <!-- Exclusive skin: automatically blocked in the Aion Look Shop for 3 months -->
        <reward reward_id="1448" level="8" item_id="110901234" count="1" exclusive="true" is_skin="true"/>
        <!-- Level 40: exclusive Wings (required in Battle Royale) -->
        <reward reward_id="1480" level="40" item_id="187060110" count="1" exclusive="true" is_wings="true"/>
    </season_rewards>
</battle_pass_data>
~~~

---

## 3. Official Action Catalog (`actions.xml`)

The mission engine (`BattlePassEventDispatcher`) is fully orthogonal and data-driven: each `<action>` combines a **Trigger** (real gameplay event), an **Accumulation Mode** (`SUM`, `SLIDING_WINDOW`, `DISTINCT`, `COMPOSITE`), an optional **Reset** (`NONE`, `TRUE_DEATH`, `MATCH_END`, `MATCH_LOSS`, `ZONE_LEAVE`), and optional filters (`<filter>` on the Action + `<bind>` on the mission).

Any Action unused by every season causes a startup error (no dead or fictitious Actions).

### 3.1. MMORPG Actions (`game-server-gameforge` and `game-server-remake` — 26 Actions)

| Action ID | Code | Trigger | Mode | Reset | Parameters / Filters | Usage |
|---|---|---|---|---|---|---|
| 101 | `PVP_KILL_ANY` | `PVP_KILL` | `SUM` | `NONE` | Anti-feed 300s, opposing faction, no duel/same account/group | Legitimate PvP kills on any map |
| 102 | `PVP_KILL_MAP` | `PVP_KILL` | `SUM` | `NONE` | `<bind map_ids="..."/>` | PvP kills on specific maps (Reshanta, Inggison, Gelkmaros, etc.) |
| 103 | `PVP_KILL_RACE` | `PVP_KILL` | `SUM` | `NONE` | `<bind target_race="OPPOSING\|ELYOS\|ASMODIANS"/>` | PvP kills filtered by target race |
| 104 | `PVP_KILL_STREAK` | `PVP_KILL` | `SUM` | `TRUE_DEATH` | `target` (streak without dying) | Consecutive PvP kills without dying |
| 105 | `PVP_TIMED_HUNT` | `PVP_KILL` | `SLIDING_WINDOW` | `NONE` | `window_sec="600"` (10 minutes) | Multiple PvP kills in a sliding window |
| 106 | `PVP_UNIQUE_VICTIMS` | `PVP_KILL` | `DISTINCT` | `NONE` | `distinct_by="VICTIM_ID"` | Eliminate distinct enemy players (do not repeat a victim) |
| 107 | `PVP_DAMAGE_DEALT` | `DAMAGE_DEALT` | `SUM` | `NONE` | `<filter damage_source="PVP"/>` | Accumulate direct damage in PvP combat |
| 108 | `PVP_KILL_WITH_SKIN` | `PVP_KILL` | `SUM` | `NONE` | `<bind required_skins="..."/>` | PvP kills while wearing/remodeling with a season skin |
| 201 | `PVE_KILL_ANY` | `PVE_KILL` | `SUM` | `NONE` | `target` (kills; ignores pets/flags/housing) | General PvE hunting on any map |
| 202 | `PVE_KILL_MAP` | `PVE_KILL` | `SUM` | `NONE` | `<bind map_ids="..."/>` | PvE expeditions on specific maps |
| 203 | `PVE_KILL_RATING` | `PVE_KILL` | `SUM` | `NONE` | `<bind npc_ratings="ELITE,HERO,LEGENDARY"/>` | Hunt Elite, Hero, or Legendary monsters |
| 204 | `PVE_FAST_CLEAR` | `PVE_KILL` | `SLIDING_WINDOW` | `NONE` | `window_sec="300"` (5 minutes) | Fast monster kills within a short window |
| 205 | `PVE_KILL_WITH_SKIN` | `PVE_KILL` | `SUM` | `NONE` | `<bind required_skins="..."/>` | PvE hunting while wearing a themed season skin |
| 301 | `ITEM_COLLECT_GAMEPLAY` | `ITEM_ACQUIRE` | `SUM` | `NONE` | `<filter sources="MONSTER_DROP,CRAFT,GATHER,QUEST"/>` | Collect items through legitimate gameplay (excludes Shop/Trade/Broker/Mail) |
| 302 | `ITEM_COLLECT_QUALITY` | `ITEM_ACQUIRE` | `SUM` | `NONE` | `<filter sources="MONSTER_DROP,CRAFT,QUEST"/>` + `<bind item_qualities="..."/>` | Acquire items of a given rarity through gameplay |
| 303 | `NPC_MERCHANT_BUY` | `NPC_BUY` | `SUM` | `NONE` | `<filter sources="NPC_MERCHANT"/>` | Legitimate purchases from NPC merchants (`TradeService`) |
| 401 | `EXPLORE_MAP` | `ZONE_ENTER` | `SUM` | `NONE` | `<bind map_ids="..."/>` | Arrive at a specific Atreia map |
| 402 | `EXPLORE_DISTINCT_MAPS` | `ZONE_ENTER` | `DISTINCT` | `NONE` | `distinct_by="MAP_ID"` | Explore multiple distinct Atreia maps |
| 403 | `STAY_IN_MAP` | `TIME_TICK` | `SUM` | `NONE` | `<bind map_ids="..."/>` | Minutes spent active inside a specific map |
| 404 | `EXPLORE_WITH_SKIN` | `ZONE_ENTER` | `SUM` | `NONE` | `<bind map_ids="..." required_skins="..."/>` | Visit territory while wearing a commemorative season skin |
| 501 | `CRAFT_ITEMS` | `CRAFT` | `SUM` | `NONE` | `target` (items crafted through `CraftService`) | Craft items |
| 502 | `GATHER_NODES` | `GATHER` | `SUM` | `NONE` | `target` (Essencetapping/Aethertapping gathers) | Gather resources from nodes |
| 503 | `QUEST_COMPLETE` | `QUEST_COMPLETE` | `SUM` | `NONE` | `target` (quests completed through `QuestService`) | Legitimately complete quests in Atreia |
| 504 | `ONLINE_TIME` | `TIME_TICK` | `SUM` | `NONE` | `target` (minutes alive and online) | Active connected time in Atreia |
| 505 | `EQUIP_SEASON_SKIN` | `EQUIP_SKIN` | `SUM` | `NONE` | `<bind required_skins="..."/>` | Equip or remodel with a season skin (Wardrobe/Remodel) |
| 601 | `COMPOSITE_SEASONAL_ALL` | — | `COMPOSITE` (`ALL`) | `NONE` | Child `<sub_action>` entries with their own `action_id`, `target`, and `<bind>` | Multi-stage weekly/seasonal composite challenges |

### 3.2. Battle Royale-Exclusive Actions (`game-server-battleroyale` — 27 Actions)

There are no PvE, quest, crafting, gathering, or merchant triggers. All require `context="BR_MATCH"` in Tiamaranta Mesa (`800040000`).

| Action ID | Code | Trigger | Mode | Reset | Parameters / Filters | Usage |
|---|---|---|---|---|---|---|
| 1001 | `BR_PLAY_MATCH` | `BR_MATCH_END` | `SUM` | `NONE` | `target` (matches) | Complete Battle Royale matches |
| 1002 | `BR_TOP_PLACEMENT` | `BR_MATCH_END` | `SUM` | `NONE` | `<bind max_placement="5"/>` | Finish in the Top N |
| 1003 | `BR_WIN_MATCH` | `BR_MATCH_END` | `SUM` | `NONE` | `max_placement="1"` | Victory Royale (1st place) |
| 1004 | `BR_WIN_STREAK` | `BR_MATCH_END` | `SUM` | `MATCH_LOSS` | `max_placement="1"` | Consecutive wins without a loss |
| 1005 | `BR_WIN_NO_TRUE_DEATH` | `BR_MATCH_END` | `SUM` | `NONE` | `max_placement="1" no_true_death="true"` | Win without permanent death (ally revive in Duo/Trio/Squad allowed!) |
| 1006 | `BR_SURVIVE_MINUTES` | `TIME_TICK` | `SUM` | `NONE` | `target` (minutes alive in the match) | Time survived in an active match |
| 1007 | `BR_SURVIVE_ROUNDS` | `BR_PHASE_SURVIVE` | `SUM` | `NONE` | `target` (phases survived) | Survive storm phase closures |
| 1101 | `BR_PVP_KILL` | `PVP_KILL` | `SUM` | `NONE` | `target` (eliminations) | PvP eliminations in Battle Royale |
| 1102 | `BR_PVP_KILL_REGION` | `PVP_KILL` | `SUM` | `NONE` | `<bind zone_names="..."/>` | Kills in a specific Tiamaranta sector |
| 1103 | `BR_PVP_KILL_SINGLE_MATCH` | `PVP_KILL` | `SUM` | `MATCH_END` | `target` (kills in the same match) | High-elimination performance in one match |
| 1104 | `BR_PVP_KILL_STREAK` | `PVP_KILL` | `SUM` | `TRUE_DEATH` | `target` (kills without permanent death) | Kill streak without permanent elimination |
| 1105 | `BR_PVP_FAST_KILLS` | `PVP_KILL` | `SLIDING_WINDOW` | `NONE` | `window_sec="180"` (3 minutes) | Fast kills during a hectic fight |
| 1106 | `BR_PVP_DAMAGE_DEALT` | `DAMAGE_DEALT` | `SUM` | `NONE` | `damage_source="PVP"` | Accumulated PvP damage in BR |
| 1107 | `BR_PVP_KILL_WITH_SKIN` | `PVP_KILL` | `SUM` | `NONE` | `<bind required_skins="..."/>` | Kills while wearing a season skin/wings |
| 1108 | `BR_WIN_WITH_SKIN` | `BR_MATCH_END` | `SUM` | `NONE` | `max_placement="1"` + `<bind required_skins="..."/>` | Victory Royale while wearing a season skin |
| 1201 | `BR_VISIT_REGION` | `ZONE_ENTER` | `SUM` | `NONE` | `<bind zone_names="..."/>` | Reach a specific Tiamaranta sector |
| 1202 | `BR_VISIT_DISTINCT_REGIONS_MATCH` | `ZONE_ENTER` | `DISTINCT` | `MATCH_END` | `distinct_by="REGION_NAME"` | Visit N distinct sectors in the same match |
| 1203 | `BR_STAY_IN_REGION` | `TIME_TICK` | `SUM` | `NONE` | `<bind zone_names="..."/>` | Spend N minutes in a Tiamaranta sector |
| 1204 | `BR_EQUIP_SEASON_SKIN` | `EQUIP_SKIN` | `SUM` | `NONE` | `<bind required_skins="..."/>` | Enter/equip the commemorative season skin |
| 1301 | `BR_OPEN_CHEST` | `CHEST_OPEN` | `SUM` | `NONE` | `target` (chests) | Open supply chests |
| 1302 | `BR_OPEN_CHEST_TIER` | `CHEST_OPEN` | `SUM` | `NONE` | `<bind chest_tiers="TIER_3,TIER_4,TIER_5"/>` | Open chests of a specific tier |
| 1303 | `BR_LOOT_RESOURCES` | `ITEM_ACQUIRE` | `SUM` | `NONE` | `sources="BR_LOOT,CHEST"` | Collect items from chests or defeated bodies |
| 1304 | `BR_LOOT_RARITY` | `ITEM_ACQUIRE` | `SUM` | `NONE` | `sources="BR_LOOT,CHEST"` + `<bind item_qualities="..."/>` | Collect items of a specific rarity |
| 1401 | `BR_STORM_DAMAGE_TAKEN` | `DAMAGE_TAKEN` | `SUM` | `NONE` | `damage_source="STORM"` | Withstand accumulated storm/gas damage |
| 1402 | `BR_SURVIVE_STORM_PHASE` | `BR_PHASE_SURVIVE` | `SUM` | `NONE` | `<bind storm_phase_min="3"/>` | Reach an advanced storm phase |
| 1403 | `BR_SAFE_ZONE_MINUTES` | `TIME_TICK` | `SUM` | `NONE` | `in_safe_zone="true"` | Spend N minutes inside the Safe Zone |
| 1501 | `BR_COMPOSITE_MATCH` | — | `COMPOSITE` (`ALL`) | `MATCH_END` | Child `<sub_action>` entries | Single-match composite challenge |

---

## 4. Creating or Editing Seasons, Missions, and Rewards (XML Only)

No Java, SQL, or `.properties` changes are needed to adjust future content:

1. **Edit a month's missions (`temporada_MM/missions.xml`):**
   - Edit `target`, `exp`, `title_en/pt`, `desc_en/pt`, `action_id`, or `<bind .../>` directly in XML.
   - To add a mission, use a unique `event_id` (from available `ScheduledMissionEventTable` slots) that references an existing `action_id` in `actions.xml`.
   - To create a new variation without code changes, declare a new `<action>` in `actions.xml` combining any `trigger` + `mode` + `reset_on` + `<filter>`.
2. **Edit a month's rewards (`temporada_MM/rewards.xml`):**
   - Edit `item_id` and `count` (levels `1..40`). Every `item_id` is validated at startup against `item_templates.xml`.
   - For seasonal cosmetics, set `exclusive="true"` and `is_skin="true"` (or `is_wings="true"` at level 40). The server automatically updates the 3-month block in the Aion Look Shop without editing any code lists.
3. **Apply in production:**
   - Copy changed XML files to the corresponding GameServer's `data/static_data/` folder under `Emulador Compilado - Compiled Emulator (For Use)`; remove the merge cache (`cache/`) or let `XmlMerger` detect the change by timestamp/CRC32, then restart the server.
   - Any XSD error, nonexistent item ID, orphan Action, or BR policy violation aborts startup with an explicit diagnostic message.

---

## 5. Automatic Calendar in `America/Sao_Paulo`

Implemented in `BattlePassSeasonCalendar`:

- Uses the real `America/Sao_Paulo` timezone (`java.time.ZoneId`), independent of the UTC clock or operating-system timezone.
- Each season begins on the **1st day at `00:00:00 BRT`** of its month (`January = temporada_01` ... `December = temporada_12`) and ends exactly when the next month begins at `00:00:00 BRT` (respecting 28/29/30/31-day months, leap years, and applicable daylight-saving rules).
- Automatically rolls over `temporada_12 -> temporada_01` at the new year without manual restart (`BattlePassService` checks every minute and instantly syncs online players).
- **Absolute isolation between seasons and years:** all individual persistence uses `season_cycle = year * 100 + month` (e.g. `202612` for December 2026, `202701` for January 2027), ensuring progress, missions, and claims never mix.

---

## 6. General Rules (Standard-Only) and `Version.dll` Integration

- **Available from Level 1** (`min_level="1"`, `Start_Limit_Lv=0`).
- **`STANDARD` category only:**
  - `S_BATTLEPASS_LIST` (`0x0117`) and `S_BATTLEPASS_UPDATED` (`0x0118`) send `STANDARD_PASS_TYPE = 1` (confirmed by disassembly of `Game.dll` at `0x18048D27D` and `0x18048E617`: `passType=1` enables only the Standard track and blocks the Premium track in the client) and zero the 100 unlock bytes.
  - `SM_DAEVAPASS_SYNC` (`0x01E5` / wire `0x027D`) unconditionally zeroes the 4 Premium reward fields (`unlockItem1/2`, `unlockCount1/2`).
  - `Version.dll` (`daevapass_sync.h`) intercepts `DlgBattlePass::Refresh` (`0x48B5A0`) and recursively traverses the entire widget tree through `UIWidget::GetChildren()` (vtable `+0x2F8`), hiding and disabling `btn_open_advanced`, `STR_DEVAPASS_DIALOG_UNLOCK_ACTIVATION`, `reward_list_p`, `buy_level_popup_btn`, `buy_personalpass_popup_btn`, `bp_charge`, `end_buypass_*`, `bp_tab_2..6`, `path_tab_new_2..6`, `badge_event_2..6`, `badge_hot_2..6`, and purchase popups (`popup_buyexp`, `popup_advanced`, `popup_buypersonalpass`), while centering `receiv_all` at `x = 166`.

---

## 7. Battle Royale Specifics (`game-server-battleroyale`)

1. **9 canonical Tiamaranta Mesa sectors (`800040000`, 3072×3072):** `br.map.TiamarantaRegionResolver` deterministically partitions the map into the 9 codes referenced in `missions.xml`: `TIAMARANTA_HEART`, `TIAMARANTA_NORTH_BASTION`, `TIAMARANTA_SOUTH_PLAINS`, `TIAMARANTA_EAST_CITADEL`, `TIAMARANTA_WEST_HIGHLANDS`, `TIAMARANTA_NW_COAST`, `TIAMARANTA_NE_VOLCANO`, `TIAMARANTA_SW_RUINS`, `TIAMARANTA_SE_CRYSTALS`.
2. **Team revive rule (`BR_WIN_NO_TRUE_DEATH` and `TRUE_DEATH`):**
   - In team modes (`Duo`, `Trio`, `Squad`), when a member falls while at least one ally is still standing (`MatchTeam.hasOtherStandingMember`), the player enters the **downed** state — they are NOT permanently eliminated, do NOT drop a corpse chest, and do NOT trigger `onPlayerPermanentDeath`.
   - Allies can revive them through a resurrection skill (`ResurrectEffect` + `CM_REVIVE(SKILL_REVIVE)` + `PlayerReviveService.skillRevive` -> `MatchManager.onPlayerRevivedByTeammate`), clearing the `downed` state with `wasPermanentlyEliminated == false`.
   - If the last standing ally falls (the entire team is eliminated), in `Solo` mode, or on disconnect, all members receive permanent elimination (`recordElimination` -> `onPlayerPermanentDeath`), resetting `TRUE_DEATH` streaks and setting `noTrueDeath = false`.
3. **BR-exclusive rewards:**
   - 60 unique skins (5 per season, levels 8, 16, 24, 32, and 36) with **no repeats** across the 12 seasons.
   - 12 unique Wings **strictly at level 40** (no Wings at levels 1–39).
   - Quna at the other levels (no Kinah in Battle Royale).

---

## 8. Aion Look Shop and Dynamic 3-Month Exclusivity Rule

- **Unified engine (`com.aionemu.gameserver.services.shop.AionLookShopService`):** identical code in all 3 GameServers, fed 100% by `data/static_data/aion_look_shop/`.
- **Deterministic 12-hour rotation** (`America/Sao_Paulo`, cycles `00:00..11:59` and `12:00..23:59` BRT): 15 Skins/Fashion/Wings, all class stigmas, 5 Candies, 5 Pets, and all Consumables (Foods & Scrolls).
- **Dynamic 3-month exclusivity (`CosmeticExclusivityIndex`):**
  - Built automatically at startup from items marked `exclusive="true"` / `is_skin="true"` / `is_wings="true"` in `temporada_01..12/rewards.xml` (no fixed code lists!).
  - A cosmetic from season `M` (`1..12`) in current month `C` (`1..12` in `America/Sao_Paulo`) remains blocked while:
    `((C - M + 12) % 12) < 3`
  - Examples:
    - Season 01 (Jan): blocked in **Jan, Feb, Mar** -> automatically available in **April**.
    - Season 11 (Nov): blocked in **Nov, Dec, Jan** -> automatically available in **February**.
    - Season 12 (Dec): blocked in **Dec, Jan, Feb** -> automatically available in **March**.
  - Enforced in **two layers**: hidden from catalog listings (`getActiveCatalogFor`) and rejected server-side at purchase (`handlePurchase`).

---

## 9. Persistence, Database Migration, and Troubleshooting

- **Tables retained (strictly individual player state):**
  - `player_battle_pass` (`PK: id, player_id, season_cycle`)
  - `player_battle_pass_reward` (`PK: id, player_id, season_id, season_cycle`)
  - `player_battle_pass_quest` (`PK: object_id`, columns `season_cycle` and `meta`)
- **Retired and removed tables:** `daeva_pass_seasons`, `daeva_pass_missions`, `daeva_pass_rewards`, `daeva_pass_season_state`, `aionlook_shop`, `aionlook_shop_rotation`.
- **Idempotent migration:** `sql/update_static_data_daevapass_shop.sql` (MariaDB/MySQL), `PlayerBattlePassDAO.ensurePlayerTables()`, and `SqliteSchemaBootstrap.migratePlayerBattlePassTables()` (SQLite HA in `commons`), preserving all player historical records.
- **Common startup errors:**
  - `Unknown item_id=...`: the item listed in `rewards.xml` or `aion_look_shop/items/*.xml` does not exist in `item_templates.xml`. Fix the XML.
  - `Dead/unused Action id=...`: an Action in `actions.xml` is not referenced by any season. Remove it or use it.
  - `Forbidden trigger ...`: a Battle Royale mission attempted to use a prohibited trigger (`PVE_KILL`, `NPC_BUY`, `CRAFT`, `GATHER`, `QUEST_COMPLETE`). Replace it with a BR Action (`1001..1501`).
