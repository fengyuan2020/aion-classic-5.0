[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/02_REASSIGN.md)

# Classic 5.0 Technical Audit — Function 02: Reassign

This page records the conclusions and validation reported by the historical audit.

## 1. Function Identification

- **Main Menu function:** `Reassign`
- **UI category:** `Character`
- **Official widget (`game_menu_dialog.xml`):** `item_skill_enchant`
- **Final status:** **100% audited, corrected, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence and Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official 5.0 client BXML files:**
  - `items/client_item_skill_enchant.xml`
  - `items/client_item_skill_enchant_cost.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_ITEM_SKILL_ENCHANT (0x0107):** Request to retune/reassign an equipment skill, consuming Kinah or Quna (SM_QUNA code 0x15C)
  - **S_QUNA (0x011B):** Immediate Quna balance synchronization after reassignment without duplicate message 1401574

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_ITEM_SKILL_REASSIGN` | `C 0x0107` | Variable | Requests replacement or rerolling of the skill bound to the equipment |
| `SM_UPDATE_PLAYER_ITEM` | `S 0x001D` | Variable | Updates `item_skill_id` and the item's reassignment count |
| `SM_QUNA` | `S 0x011B` | `10 bytes` | Updates the Quna balance (`CODE_ITEM_SKILL_REASSIGN = 0x15C`) |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main Files (GameForge — Reference)

- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/item/ItemSkillService.java`

### Static Data and Persistence (MySQL + SQLite HA)

- data/static_data/items/item_skill_enchant.xml and item_skill_enchant.xsd
- Item-skill columns in `inventory` and the `account_quna` table

## 5. Discrepancies Identified During the Audit (including EGM)

- **Incorrect removal of `buffSkill` when unequipping a duplicate item:** When equipment that granted `buffSkill` was unequipped, the service removed the effect even if another equipped item still granted the same skill.
- **Missing state and concurrency guards in Reassign:** Centralized `canReassign` checks were absent (blocking dead players and players trading, running a private store, or affected by shutdown), as was `synchronized (player)` protection against rapid-click race conditions.

## 6. Corrections Implemented

- Corrected `ItemSkillService.onUnequip` to check whether another equipped item still grants the same `buffSkill` before removing the active effect.
- Added `canReassign(Player)` (online, spawned, alive, no trade, no private store, and no imminent shutdown) and `synchronized (player)` mutual exclusion to the Reassign flow.

## 7. Propagation Across the Three Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, compiled, and validated in the GameForge suite.
- **Phase 2 — Remake:** 100% propagated (0 discrepancies) and validated in the Remake suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`ItemSkillService.java`) and validated in the Battle Royale build.

## 8. Automated Validation

- Complete GameForge suite (251/251), Remake suite (247/247), and Battle Royale build validated compilation and `ItemSkillService` regression checks.
