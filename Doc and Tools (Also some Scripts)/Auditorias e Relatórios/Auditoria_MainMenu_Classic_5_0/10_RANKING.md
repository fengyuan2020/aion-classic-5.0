[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/10_RANKING.md)

# Classic 5.0 Technical Audit — Function 10: Ranking (Combat Power & Badges)

## 1. Function Identification

- **Main Menu function:** `Ranking (Combat Power & Badges)`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_ranking02`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `world/client_ranking_badge.xml`
  - `world/client_ranking_season.xml`
  - `world/client_ranking_reward.xml`
  - `europe/World/client_ranking_reward.xml`
  - `system/client_combat_power_rank_buff.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_RANKING_BADGE (0x0138):** [D badgeId][C shown] (5 bytes)
  - **S_RANKING_BADGE_LIST (0x013A / SM_LEGION_HOUSING_NOTICE) @ 0x1808CAF90:** [D activeBadgeId][H count] + count * ([D badgeId][D param1(rankId)][D expireTime])
  - **C_COMBAT_POWER_RANK_COMMENT (0x01F4) / S_COMBAT_POWER_RANK_COMMENT_RESULT (0x01A1):** Rank #1 comment persisted in the database

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_RANKING_BADGE` | `S 0x0138 (312)` | `5 bytes` | Active badge + display flag for the player |
| `SM_RANKING_BADGE_OTHER` | `S 0x0139 (313)` | `5 bytes` | Broadcasts badge visibility to nearby players |
| `SM_LEGION_HOUSING_NOTICE` | `S 0x013A (314)` | `6 + 12*n bytes` | S_RANKING_BADGE_LIST: official list of acquired badges |
| `CM_RANKING_BADGE_DISPLAY` | `C 0x00C8` | `9 bytes` | Toggles the ranking badge display and saves to `player_settings` |
| `CM_RANKING_BADGE_LIST` | `C 0x01BB` | `0 bytes` | Requests S_RANKING_BADGE_LIST |
| `CM_COMBAT_POWER_RANK_BUFF` | `C 0x01F3` | `Variable` | Requests ranking buff |
| `CM_COMBAT_POWER_RANK_COMMENT` | `C 0x01F4` | `String` | Sets the Rank #1 comment (max. 15 chars) |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/ranking/ranking_badges.xml`
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/ranking/ranking_badges.xsd`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dataholders/RankingBadgeData.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/RankingCommentDAO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/ranking/RankingService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_RANKING_BADGE.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_RANKING_BADGE_DISPLAY.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_COMBAT_POWER_RANK_BUFF.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/PlayerSettingsDAO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/player/PlayerEnterWorldService.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/ranking/ranking_badges.xml` + `.xsd` (53/53 official badges from `world/client_ranking_badge.xml`)
- `ranking_comments` table in `aion_gs.sql`, `update_2026-12-03_main_menu_systems.sql`, and `commons/resources/sqlite/schema_gs.sql`

## 5. Audit Findings (including EGM)

- **Badge IDs were fabricated in Java code:** `RankingService` generated `type * 100 + rank` instead of using the 53 canonical IDs from `world/client_ranking_badge.xml`.
- **Rank #1 comments were lost on restart:** `rankComments` existed only in memory, without a DAO or SQL table.
- **`SM_RANKING_BADGE` always sent `badgeId = 0` and did not send `S_RANKING_BADGE_LIST` at login.**
- **`PlayerSettingsDAO.saveSettings` did not reset `PersistentState.UPDATED`**, and `CM_RANKING_BADGE_DISPLAY` did not persist the change to the database.
- **BLOCKER found during adversarial EGM review:** The `BadgeEntry` parameter order in `RankingService.buildBadgeListPacket` had `expireEpoch` and `rankId` swapped (`Game.dll 0x1808CAF90` expects `[D badgeId][D param1][D expireTime]`).

## 6. Implemented Fixes

- Added `ranking_badges.xml/.xsd` (53/53 official entries), `RankingBadgeData.java`, and registrations in `static_data.xml/.xsd`, `StaticData.java`, and `DataManager.java`.
- Added `RankingCommentDAO.java` (MySQL + SQLite HA) and integrated preload / persistence in `RankingService`.
- Updated `SM_RANKING_BADGE` to accept `(int badgeId, boolean shown)`, corrected the `BadgeEntry(id, rankId, expireEpoch)` order, sent `SM_RANKING_BADGE` + `SM_LEGION_HOUSING_NOTICE` in `PlayerEnterWorldService`, and added immediate persistence in `CM_RANKING_BADGE_DISPLAY` + `PlayerSettingsDAO`.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, validated through XSD + JUnit, and synchronized via SHA-256.
- **Phase 2 — Remake:** 100% propagated (including XML/XSD/SQL) and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** Propagated `SM_RANKING_BADGE`, `CM_RANKING_BADGE_DISPLAY`, `CM_COMBAT_POWER_RANK_BUFF`, `PlayerSettingsDAO`, and `RankingService.getActiveBadgeId` with Battle Royale compatibility.

## 8. Automated Validation

- `MainMenuClassic50AuditTest#staticDataXmlsPassXsdValidationAndLoadCanonicalClassic50Catalogs` (53/53 badges + XSD) and `#function09_10_11_rankingBadgeWireAndCombatTalentCategories`.
