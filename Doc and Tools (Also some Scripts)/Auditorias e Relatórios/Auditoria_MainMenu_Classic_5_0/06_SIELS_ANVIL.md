[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/06_SIELS_ANVIL.md)

# Classic 5.0 Technical Audit — Function 06: Siel's Anvil

## 1. Function Identification

- **Main Menu function:** `Siel's Anvil`
- **UI category:** `Contents`
- **Official widget (`game_menu_dialog.xml`):** `menu_highcraft`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `items/client_item_special_craft.xml`
  - `europe/Items/client_item_special_craft.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_SIEL_ANVIL_POINTS_INFO (0x01AB):** Accumulated Siel's Anvil points by recipe/tier
  - **C_SIEL_ANVIL_CRAFT:** Special crafting execution with material consumption and points fallback

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_SIEL_ANVIL_POINTS_INFO` | `S 0x01AB (427)` | `Variable` | Synchronization of accumulated Siel's Anvil points |
| `SM_SIEL_ANVIL_RESULT` | `S 0x0174` | `Variable` | Siel's Anvil crafting result |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/craft/SielAnvilService.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/items/siel_anvil.xml` and `siel_anvil.xsd`
- `player_siel_anvil` table in `update_2026-09-17_siel_anvil.sql` and `schema_gs.sql`

## 5. Audit Findings (including EGM)

- **Rollback bug for partially debited stacks (`refundDebits`):** When refunding a stackable item that had only been partially decremented (and therefore had not been removed from inventory), attempting to reattach the existing `Item` instance could duplicate the stack or fail.
- **Unnecessary `ItemService.addItem` call with a zero count:** Missing `if (count > 0)` guard before adding crafting results or refunds.

## 6. Implemented Fixes

- Fixed `SielAnvilService.refundDebits` to refund partially debited stacks by `itemId` + `count` through `ItemService.addItem`, guarded by `count > 0`, while preserving atomic rollback for non-stackable items.
- Added an `if (count > 0)` guard before item delivery in the crafting flow.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, compiled, and validated in the GameForge test suite.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** Siel's Anvil is disabled by design in Battle Royale (`siel_anvil.xml` removed).

## 8. Automated Validation

- Full GameForge suite (251/251) and Remake suite (247/247).
