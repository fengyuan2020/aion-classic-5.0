[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/14_ALLIANCE.md)

# Classic 5.0 Technical Audit — Function 14: Alliance

## 1. Function Identification

- **Main Menu function:** `Alliance`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_force (shortcut L)`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `UI/force_dialog.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_ALLIANCE_INFO (0x00F5) @ 0x1808B7F50:** 113-byte base without a League, verified in official PCAPs #1698 and #2008
  - **S_ALLIANCE_READY_CHECK (0x00FA):** Ready-check protocol initiated exclusively by a captain / vice-captain

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_ALLIANCE_INFO` | `S 0x00F5` | `113B (base)` | Alliance state, loot rules (7 tiers including Divinity), and groups 1000..1003 |
| `SM_ALLIANCE_MEMBER_INFO` | `S 0x00F6` | `72..86B` | Member join, leave, movement, and offline status |
| `SM_ALLIANCE_READY_CHECK` | `S 0x00FA` | `5 bytes` | Alliance Ready Check control |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/team/alliance/events/CheckAllianceReadyEvent.java`

### Static data and persistence (MySQL + SQLite HA)
- N/A (volatile in-memory team state)

## 5. Audit Findings (including EGM)

- **Ready Check authorization bypass:** Any regular member could trigger `ALLIANCE_CHECKREADY_START`, `CANCEL`, or `AUTOCANCEL` without an `alliance.isSomeCaptain(player)` check.
- **Negative underflow of `allianceReadyStatus`:** Repeated `READY` / `NOTREADY` packets, or packets sent with no active check, decremented `readyStatus` below 0 and prevented automatic completion (`== 0`).

## 6. Implemented Fixes

- Required `alliance.isSomeCaptain(player)` for `START`, `CANCEL`, and `AUTOCANCEL` in `CheckAllianceReadyEvent`.
- Rejected `READY` / `NOTREADY` when `readyStatus <= 0` and ensured a clamp at `>= 0` for every transition.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`GroupAllianceLeagueWireTest` + `MainMenuClassic50AuditTest.function14_15_allianceReadyCaptainAndLeagueInviteAndLeadership`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`CheckAllianceReadyEvent.java`) and validated in Battle Royale.

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function14_15_allianceReadyCaptainAndLeagueInviteAndLeadership` and `GroupAllianceLeagueWireTest` (6/6).
