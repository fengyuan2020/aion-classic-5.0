[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/17_LOGIN_REWARD_EVENT.md)

# Classic 5.0 Technical Audit — Function 17: Login Reward Event (Attendance)

## 1. Function Identification

- **Main Menu function:** `Login Reward Event (Attendance)`
- **UI category:** `Support`
- **Official widget (`game_menu_dialog.xml`):** `menu_reward`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `PC/client_login_event.xml`
  - `system/client_not_connected_period_reward_config.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_LOGIN_EVENT_INFO (0x01AA / 426) @ 0x1808D0240, 0x180245602, 0x1802B01AE:** [C resetFlag][H count] + count * 34B (0x22): [+0x00 D eventId][+0x04 C attendType][+0x05 D claimedDays][+0x09 C canClaimToday][+0x0A D replenishAvailable][+0x0E D inarowClaimedCount][+0x12 Q startEpochSec][+0x1A Q endEpochSec]
  - **C_REQ_LOGIN_EVENT_REWARD (dec 0x013F -> wire 0x0235) @ 0x1802B03A0:** [D eventId] — previously registered under the WRONG opcode 0x022D!
  - **C_REQ_LOGIN_EVENT_INAROW_REWARD (dec 0x0140 -> wire 0x0232) @ 0x18089A30E:** Claims the consecutive milestone chest (`inarow_item_k`)
  - **C_REQ_LOGIN_EVENT_REPLENISH_REWARD (dec 0x0141 -> wire 0x0233) @ 0x1802B0278:** Replenishes missed days using Kinah / Quna / item

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_LOGIN_EVENT_INFO` | `S 0x01AA (426)` | `3 + 34*n bytes` | Sends active login attendance events at login and after each claim (replaces the legacy name `SM_COSMETIC_TITLE_INIT`) |
| `CM_REQ_LOGIN_EVENT_REWARD` | `C 0x0235` | `4 bytes` | Claims the current day's daily reward |
| `CM_REQ_LOGIN_EVENT_INAROW_REWARD` | `C 0x0232` | `4..8 bytes` | Claims a consecutive milestone reward |
| `CM_REQ_LOGIN_EVENT_REPLENISH_REWARD` | `C 0x0233` | `4 bytes` | Replenishes a missed day by charging the cost configured for the event |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/login_event/login_events.xml`
- `Código Fonte - Source Code/game-server-gameforge/data/static_data/login_event/login_events.xsd`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dataholders/LoginEventData.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/LoginEventDAO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LoginEventService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_LOGIN_EVENT_INFO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_COSMETIC_TITLE_INIT.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/ServerPacketsOpcodes.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/factories/AionPacketHandlerFactory.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_REQ_LOGIN_EVENT_REWARD.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_REQ_LOGIN_EVENT_INAROW_REWARD.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_REQ_LOGIN_EVENT_REPLENISH_REWARD.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/player/PlayerEnterWorldService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/player/PlayerLeaveWorldService.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/login_event/login_events.xml` + `.xsd` (71/71 official non-test events from `PC/client_login_event.xml`, all items resolved, 0 pending, event `10057` active)
- `player_login_event` table in `aion_gs.sql`, `update_2026-12-03_main_menu_systems.sql`, and `commons/resources/sqlite/schema_gs.sql`

## 5. Audit Findings (including EGM)

- **Entire system was missing / a stub:** There was no XML, DataHolder, DAO, Service, or SQL table; opcode `0x01AA` was incorrectly named `SM_COSMETIC_TITLE_INIT` and never sent events.
- **WRONG CLIENT opcode in `AionPacketHandlerFactory`:** `CM_REQ_LOGIN_EVENT_REWARD` was registered as `0x022D` instead of **`0x0235`** (proven by disassembly of `Game.dll 0x1802B03A0`, decoded `0x013F` -> wire `0x0235`), so the daily claim click never reached the handler!
- **MAJOR findings in adversarial EGM review:** (1) `LoginEventService` did not clear `progressByAccount` on logout (`PlayerLeaveWorldService`); (2) automatic monthly cycle reset was missing when `YearMonth(lastClaimDate) < YearMonth(today)`; (3) Quna refund in `refundReplenishCost` and synchronization on the account's `progress` object were missing.

## 6. Implemented Fixes

- Imported all 71 official non-test events from `PC/client_login_event.xml` into `login_events.xml/.xsd` + `LoginEventData.java` (100% of items resolved against `item_templates.xml` `cName`, 0 pending).
- Implemented `LoginEventDAO` (MySQL + SQLite HA), `LoginEventService` (daily claims, consecutive `inarow` milestones, replenishment with full Kinah/Quna/item charge/refund, automatic monthly reset, account lock `synchronized (progress)`, and logout cleanup), and `SM_LOGIN_EVENT_INFO` (exactly `3 + 34*n` bytes).
- Fixed `AionPacketHandlerFactory` (`0x022D` -> **`0x0235`**), updated `ServerPacketsOpcodes` (`426 -> SM_LOGIN_EVENT_INFO.class`), connected the 3 CMs to the service, and integrated hooks into `PlayerEnterWorldService` and `PlayerLeaveWorldService`.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, validated through XSD + JUnit (`MainMenuClassic50AuditTest.function17_loginRewardEventOpcodesWireAndReplenishCalculation`), and synchronized.
- **Phase 2 — Remake:** 100% propagated (including XML/XSD/SQL) and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** Login Reward Event disabled by design in Battle Royale (`CM_BR_DISABLED_FEATURE`).

## 8. Automated Validation

- `MainMenuClassic50AuditTest#staticDataXmlsPassXsdValidationAndLoadCanonicalClassic50Catalogs` (71 events + XSD) and `#function17_loginRewardEventOpcodesWireAndReplenishCalculation` (opcode 0x0235, exact 37-byte wire size, replenishment calculation, and month rollover).
