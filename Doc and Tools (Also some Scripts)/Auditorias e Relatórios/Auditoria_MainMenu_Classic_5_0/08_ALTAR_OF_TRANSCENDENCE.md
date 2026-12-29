[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/08_ALTAR_OF_TRANSCENDENCE.md)

# Classic 5.0 Technical Audit — Function 08: Altar of Transcendence

## 1. Function Identification

- **Main Menu function:** `Altar of Transcendence`
- **UI category:** `Contents`
- **Official widget (`game_menu_dialog.xml`):** `menu_item_compose`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `items/client_item_compose.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_ITEM_COMPOSE_CANCEL (0x022F):** Safely cancels the Altar of Transcendence progress bar
  - **S_ITEM_COMPOSE_EVENT / S_ITEM_COMPOSE_RESULT:** Start, abort, and list of rolled rewards

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_ITEM_COMPOSE` | `C 0x022E` | `Variable` | Starts composition with a recipe, materials, and quantity |
| `CM_ITEM_COMPOSE_CANCEL` | `C 0x022F` | `4 bytes` | Cancels an active composition |
| `SM_ITEM_COMPOSE_EVENT` | `S 0x0175` | `9 bytes` | STARTED / ABORTED event |
| `SM_ITEM_COMPOSE_RESULT` | `S 0x0176` | `Variable` | List of generated rewards |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/item/ItemComposeService.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/items/item_compose.xml` and `item_compose.xsd`

## 5. Audit Findings (including EGM)

- **`hasRoom` limited to recipes with <= 3 results:** The nested loop over 3 positions failed or underestimated the required space for recipes with 4 or more distinct results.
- **Non-atomic Kinah/material debit and no immediate persistence:** `decreaseKinah` did not check its boolean return value, a failure mid-material loop did not roll back Kinah or materials already debited, and `InventoryDAO.store(requester)` was missing after rewards were delivered.

## 6. Implemented Fixes

- Generalized `ItemComposeService.hasRoom` with a conservative per-bag upper bound for recipes where `results.size() > 3`.
- Replaced the debit with `tryDecreaseKinah` + `Math.multiplyExact`, implemented full rollback (Kinah + all materials already consumed) on a mid-loop failure, and added `InventoryDAO.store(requester)`.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, compiled, and validated in the GameForge test suite.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% surgically propagated in `ItemComposeService.java`.

## 8. Automated Validation

- `Classic50ProtocolParityAndFlowTest` (`CM_ITEM_COMPOSE_CANCEL`) and a full build on all 3 servers.
