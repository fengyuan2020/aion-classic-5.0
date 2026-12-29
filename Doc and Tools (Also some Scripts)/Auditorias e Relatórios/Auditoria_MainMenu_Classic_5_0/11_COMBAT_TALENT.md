[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/11_COMBAT_TALENT.md)

# Classic 5.0 Technical Audit — Function 11: Combat Talent (Combat Power)

## 1. Function Identification

- **Main Menu function:** `Combat Talent (Combat Power)`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_ranking03`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `gamedata/client_combat_power_rule.xml`
  - `PC/combat_power_reward.xml`
  - `system/client_combat_power_rank_buff.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_RANK_LIST (0x0130) / S_RANK_INFO (0x0131):** Cross-server (1000/1001) and local (1002/1003) rankings powered by Combat Power
  - **S_COMBAT_POWER_BUFF_LIST (0x019F / S_DAEVA_PASS_DATA):** List of buffs granted to Combat Talent leaders

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_RANK_LIST` | `S 0x0130 (304)` | `Paginated` | Player list by Combat Talent tab (1000..1003) |
| `SM_RANK_INFO` | `S 0x0131 (305)` | `20 bytes` | Individual player rank and score |
| `S_DAEVA_PASS_DATA` | `S 0x019F (415)` | `Variable` | List of Combat Power ranking buffs |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/CombatTalentService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/items/RandomBonusEffect.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/CombatPowerDAO.java`
- `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/sql/aion_gs.sql`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/items/classic_item_systems.xml` (all 10 official categories from `client_combat_power_rule.xml`)
- `player_combat_power` table in `aion_gs.sql`, `update_2026-12-03_main_menu_systems.sql`, and `schema_gs.sql`

## 5. Audit Findings (including EGM)

- **5 of the 10 `client_combat_power_rule.xml` categories were ignored:** `CombatTalentService` did not count `moros_level` (up to +17,412 points), `additional_option` (random bonus stats), `enchant_option`, `character_exp` (Lv66+ milestones), and `title`.
- **`RandomBonusEffect` did not expose the `StatFunction`s** needed to total `additional_option`.
- **`CombatPowerDAO` had MySQL-only DDL**, incompatible with SQLite HA, and the `player_combat_power` table was missing from `aion_gs.sql`.

## 6. Implemented Fixes

- Added `RandomBonusEffect.getStats()` to return an immutable list of bonuses.
- Expanded `CombatTalentService.calculateCombatPower` to cover all 10 official `client_combat_power_rule.xml` categories with safe 64-bit addition.
- Updated `CombatPowerDAO` with SQLite HA / MySQL dialect detection and compatible `REPLACE INTO`, plus the DDL in `aion_gs.sql`.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest` checks exactly +2186 points for Moreth Lv5), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** Propagated with a clean adaptation for the 9 categories applicable to Battle Royale (without `PlayerMoros`).

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function09_10_11_rankingBadgeWireAndCombatTalentCategories` (confirms canonical value 0 for naked Lv60 and exactly 2186 with Moreth level 5).
