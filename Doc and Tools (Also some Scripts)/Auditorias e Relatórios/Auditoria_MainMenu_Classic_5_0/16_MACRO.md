[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/16_MACRO.md)

# Classic 5.0 Technical Audit — Function 16: Macro

## 1. Function Identification

- **Main Menu function:** `Macro`
- **UI category:** `Support`
- **Official widget (`game_menu_dialog.xml`):** `menu_macro (shortcut U)`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `UI/macro_dialog.xml (slot_num="12")`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_ADD_MACRO / S_MACRO_LIST @ 0x1808C08C0:** Official Classic 5.0 maximum: 12 slots (1..12) and XML limited to 512 characters

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_MACRO_CREATE` | `C 0x0172` | `1B slot + String XML` | Creates or overwrites the player's macro |
| `CM_MACRO_DELETE` | `C 0x0173` | `1B slot` | Removes the macro from the slot |
| `SM_MACRO_LIST` | `S 0x00E7` | `Variable` | Sends all saved macros at login |
| `SM_MACRO_RESULT` | `S 0x00E8` | `1 byte` | Creation / deletion result |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/gameobjects/player/Macros.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_MACRO_CREATE.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_MACRO_DELETE.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/PlayerMacrosDAO.java`

### Static data and persistence (MySQL + SQLite HA)
- `player_macros` table in `aion_gs.sql` and `schema_gs.sql`

## 5. Audit Findings (including EGM)

- **Missing slot (`1..12`) and XML size (`512` character) validation:** A manipulated packet could write negative / high slots (`255`) or huge XML values to the database.
- **A corrupted row in `PlayerMacrosDAO` aborted loading of all macros for the character.**

## 6. Implemented Fixes

- Defined `Macros.MAX_SLOTS = 12` and `Macros.MAX_XML_LENGTH = 512` with strict validation in `Macros.add`, `CM_MACRO_CREATE`, and `CM_MACRO_DELETE`.
- Added per-row `try/catch` handling in `PlayerMacrosDAO.restore` so a corrupted entry does not interrupt loading of the remaining macros.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function16_macrosEnforceOfficialSlotAndXmlLengthBounds`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`Macros`, `CM_MACRO_CREATE`, `CM_MACRO_DELETE`, `PlayerMacrosDAO`) and validated in Battle Royale.

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function16_macrosEnforceOfficialSlotAndXmlLengthBounds` (tests rejection of slot 0, slot 13, null XML, truncation to 512 characters, and deletion).
