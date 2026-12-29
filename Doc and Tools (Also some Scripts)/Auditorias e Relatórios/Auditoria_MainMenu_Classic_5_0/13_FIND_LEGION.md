[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/13_FIND_LEGION.md)

# Classic 5.0 Technical Audit — Function 13: Find Legion

## 1. Function Identification

- **Main Menu function:** `Find Legion`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_region_search (shortcut SHIFT+G)`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `guild/client_guild_setting.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_GUILD_SEARCH (0x0118) -> S_GUILD_SEARCH_LIST (0x0150):** Paginated search of up to 50 Legions (34 per packet), filtered by the requester's race
  - **C_GUILD_APPLY (0x0119) -> S_GUILD_APPLICATION (0x0151):** Application submission or direct join (`joinType == 1`)

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_LEGION_SEARCH` | `C 0x0118` | `Variable` | Searches Legions by name or presentation text |
| `CM_LEGION_APPLY` | `C 0x0119` | `Variable` | Applies to a Legion using `legionId` |
| `SM_LEGION_SEARCH_LIST` | `S 0x0150` | `Paginated` | Search results |
| `SM_LEGION_APPLICATION` | `S 0x0151` | `Variable` | Application confirmation |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/team/legion/LegionMember.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/LegionApplicantService.java`

### Static data and persistence (MySQL + SQLite HA)
- `legion_applicants` table in `aion_gs.sql` and `schema_gs.sql`

## 5. Audit Findings (including EGM)

- **Critical cross-faction infiltration vulnerability in `LegionApplicantService.apply`:** Although `search()` filtered by the player's race, a modified client could send `C 0x0119` directly with the enemy faction's `legionId` and apply to or directly join (`joinType == 1`) a Legion of the opposing race!

## 6. Implemented Fixes

- Stored `Race` in `LegionMember` (populated from `PlayerCommonData`).
- Added `LegionApplicantService.resolveLegionRace(legion, leader)` and a strict opposing-faction block in `apply()`, responding with `STR_MSG_GUILD_CANT_JOIN` (1401878).

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function12_13_legionBuffCanonicalRulesBoundedPacketsAndSameRaceApplicant`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** Legion system disabled by design in Battle Royale.

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function12_13_legionBuffCanonicalRulesBoundedPacketsAndSameRaceApplicant`.
