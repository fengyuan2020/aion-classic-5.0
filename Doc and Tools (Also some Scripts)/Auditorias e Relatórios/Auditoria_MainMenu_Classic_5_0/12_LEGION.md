[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/12_LEGION.md)

# Classic 5.0 Technical Audit — Function 12: Legion (Buff Tree, Donations, Crafting, Missions & Management)

## 1. Function Identification

- **Main Menu function:** `Legion (Buff Tree, Donation, Craft, Mission & Management)`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_region (shortcut G)`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `PC/client_guild_buff.xml`
  - `guild/client_guild_buff_config.xml`
  - `guild/client_guild_setting.xml`
  - `PC/client_guild_donation.xml`
  - `PC/client_guild_donation_reward.xml`
  - `PC/client_guild_donation_setting.xml`
  - `PC/client_guild_craft.xml`
  - `PC/client_guild_growth.xml`
  - `europe/PC/client_achievement_guild.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_GUILD_OPEN_BUFF (wire 0x019F, dec 0x010D) @ 0x18078E546 -> 0x18089B3B0:** Exactly 16 bytes: [D treeId][D stepId][D choiceId][D enchantLevel] (previously only 8 bytes were read!)
  - **C_GUILD_BUY_BUFF (0x019C) / C_GUILD_ACTIVE_TREE (0x019D):** Purchase buffs with Mint Coins (`buy_price = 2200` per tree) and activate a tree (`active_price = 1` Legion Essence)
  - **S_GUILD_BUFF_TREE (0x015E..0x0162):** Synchronizes the opened tree, unlocked buff, member's active buffs (31 bytes/entry), and active tree

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_LEGION_OPEN_BUFF` | `C 0x019F` | `16 bytes` | [D treeId][D stepId][D choiceId][D enchantLevel] |
| `CM_LEGION_BUY_BUFF` | `C 0x019C` | `2 + 16*n bytes` | Buys buffs unlocked in the active tree for 2200 Mint Coins per tree |
| `CM_LEGION_ACTIVE_TREE` | `C 0x019D` | `4 bytes` | Activates the PvE / PvP Def / PvP Atk tree by consuming 1 Legion Essence |
| `SM_LEGION_TERRITORY_INFO` | `S 0x015E (350)` | `6 + 16*n bytes` | Active tree + opened Legion nodes |
| `SM_LEGION_TREE_OPENED` | `S 0x015F (351)` | `17 bytes` | Tree-open confirmation |
| `SM_LEGION_BUFF_OPENED` | `S 0x0160 (352)` | `17 bytes` | Node-open / enchantment confirmation |
| `SM_USER_LEGION_BUFF_INFO` | `S 0x0161 (353)` | `2 + 31*n bytes` | Player's active buffs with expiration and attribute metadata |
| `SM_LEGION_TREE_ACTIVE_INFO` | `S 0x0162 (354)` | `8 bytes` | Active tree change notification |
| `CM_LEGION` | `C 0x00F1` | `Variable` | Legion management + crafting donations (case 0x14 protected against OOM) |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/legion/legion_buffs.xml`
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/legion/legion_buffs.xsd`
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/legion/legion_donation.xml`
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/legion/legion_donation.xsd`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dataholders/LegionBuffData.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dataholders/LegionDonationData.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/LegionBuffDAO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LegionBuffService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LegionDonationService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LegionService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LegionCraftService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LegionMissionService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_LEGION_OPEN_BUFF.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_LEGION.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/legion/legion_buffs.xml` + `.xsd` (3 trees × 20 steps × 5 enchants + `init_quna=400`)
- `data/static_data/legion/legion_donation.xml` + `.xsd` (6 canonical milestones: 3 individual `item_id=186000184` + 3 Legion milestones in Essence Pieces)
- `legion_buff_trees` and `player_legion_buffs` tables in `aion_gs.sql`, `update_2026-12-03_main_menu_systems.sql`, and `commons/resources/sqlite/schema_gs.sql`

## 5. Audit Findings (including EGM)

- **`CM_LEGION_OPEN_BUFF` truncated at 8 bytes:** It read only `treeId` and `buffId`, discarding `choiceId` and `enchantLevel` sent by the client (`Game.dll 0x18089B3B0` sends 16 bytes).
- **`LegionBuffService` was an in-memory stub with no XML, DAO, or real attribute application:** It did not consume Legion Essence or Mint Coins, lost all state on restart, and did not apply `StatOwner` modifiers to the character.
- **Donation milestone rewards (`client_guild_donation_reward.xml`) were missing:** All 6 individual / Legion rewards and the `trySpendCoins` method were absent.
- **OOM vector in `CM_LEGION` case 0x14 and missing rollback in `LegionCraftService.donate`:** A forged count could allocate an arbitrary list; a full warehouse caused the produced item to be lost instead of being sent through `SystemMailService`.
- **`LegionService.appointRank` had no rank-range / BG validation**, and **`LegionMissionService` ignored `campaignActivity`**.
- **MAJOR finding in the adversarial EGM review:** `LegionBuffDAO.updateActiveTree` only performed an `UPDATE`, so it failed to persist the active tree if the Legion had not yet opened any steps in that tree.

## 6. Implemented Fixes

- Added complete `legion_buffs.xml/.xsd` (3×20×5), `LegionBuffData.java`, and `LegionBuffDAO.java` (with `REPLACE INTO` fallback in `updateActiveTree` to persist an empty active tree); rewrote `LegionBuffService` with sequential unlocks, exclusivity of step 20 across trees (`STR_GUILD_BUFF_TAKING_02_DESC`), actual Legion Essence charges (`openBuff` and `setActiveTree`), a `buy_price=2200` Mint Coin charge **once per tree** (`STR_GUILD_BUFF_BUY_DESC`), real `StatOwner` application, an expiration scheduler, and cleanup on logout / leave / kick / disband.
- Updated `CM_LEGION_OPEN_BUFF` to read all 16 bytes `[D tree][D step][D choice][D enchant]`.
- Updated `legion_donation.xml/.xsd`, `LegionDonationData`, and `LegionDonationService` with the 6 canonical milestones (`item_id=186000184` and Essence Pieces) and `trySpendCoins`.
- Hardened `CM_LEGION` (bounded allocation in `case 0x14`), `LegionService` (`appointRank` rejects invalid ranks and direct promotion to `BRIGADE_GENERAL`, adds null guards and `LegionBuffService` hooks), `LegionCraftService` (atomic rollback + mail fallback to the BG), and `LegionMissionService`.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, validated through XSD + JUnit (`Classic50ProtocolParityAndFlowTest` + `MainMenuClassic50AuditTest`), and synchronized.
- **Phase 2 — Remake:** 100% propagated (including XML/XSD/SQL) and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** Legion system disabled by design in Battle Royale.

## 8. Automated Validation

- `MainMenuClassic50AuditTest#staticDataXmlsPassXsdValidationAndLoadCanonicalClassic50Catalogs`, `#function12_13_legionBuffCanonicalRulesBoundedPacketsAndSameRaceApplicant`, and `Classic50ProtocolParityAndFlowTest` (checks 16 bytes, exact costs of 8/18/1 Essence, sequential order, and OOM guard).
