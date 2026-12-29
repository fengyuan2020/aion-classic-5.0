[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/07_MANASTONE_GODSTONE_REMOVAL.md)

# Classic 5.0 Technical Audit — Function 07: Manastone / Godstone Removal

## 1. Function Identification

- **Main Menu function:** `Manastone / Godstone Removal`
- **UI category:** `Contents`
- **Official widget (`game_menu_dialog.xml`):** `menu_option_clear`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `items/client_option_clear.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_ITEM_OPTION_CLEAR / CM_MANASTONE case 3 (0x02EA):** 26 bytes in the Classic 5.0 client: [C action=3][D itemObjId][C unused][D unused][per-slot flags]
  - **C_GODSTONE_CLEAR (CM_GODSTONE_CLEAR):** Direct Godstone removal through the menu window without an NPC, controlled by `option_clear.xml`

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_MANASTONE` | `C 0x02EA` | `26 bytes (case 3)` | Batch Manastone removal through the Option Clear window |
| `CM_GODSTONE_CLEAR` | `C 0x02ED` | `4 bytes` | Godstone removal through the Option Clear window |
| `SM_UPDATE_PLAYER_APPEARANCE` | `S 0x0024 (36)` | `Variable` | Updates the equipped weapon's visual glow when a Godstone is removed |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/gameobjects/Item.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/item/ItemSocketService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_MANASTONE.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_GODSTONE_CLEAR.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/items/option_clear.xml` and `option_clear.xsd`
- `item_stones` table in `aion_gs.sql` and `schema_gs.sql`

## 5. Audit Findings (including EGM)

- **NPE in `Item.setGodStone(null)`:** If called when `this.godStone` was already `null`, it threw a `NullPointerException`.
- **Kinah charged without checking inventory space for `OptionClearType.RETURN`:** In `clearManastones` and `clearGodstone`, if the cube was full, Kinah and the stone were consumed before the lack of space was detected.
- **No visual refresh after removing a Godstone from an equipped weapon:** `clearGodstone` did not send `SM_UPDATE_PLAYER_APPEARANCE`, so nearby clients kept displaying the Godstone's glow.
- **Unbounded buffer read in `CM_MANASTONE` case 3 and missing `hasStore()` guard:** A truncated packet or one with extra flags could cause `BufferUnderflowException` or leave trailing bytes unread.

## 6. Implemented Fixes

- Fixed `Item.setGodStone(null)` to check `if (godStone == null && this.godStone != null)`.
- Added `ItemSocketService.hasInventorySpace` before the Kinah debit in `clearManastones` and `clearGodstone`, `Math.addExact` for the Kinah total, and an `SM_UPDATE_PLAYER_APPEARANCE` broadcast when the item is equipped.
- Hardened `CM_MANASTONE` (read bounded by `getRemainingBytes()`, drain the trailing bytes, and guard with `player.hasStore()`) and `CM_GODSTONE_CLEAR` (state guards).

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function07_manastoneGodstoneNullSafetyAndBoundedRead`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`Item`, `ItemSocketService`, `CM_GODSTONE_CLEAR`, and `CM_MANASTONE`, preserving the amplification block at <= +15).

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function07_manastoneGodstoneNullSafetyAndBoundedRead` (checks `setGodStone(null)` without an NPE and bounded reads in `CM_MANASTONE` case 3 with a malformed packet).
