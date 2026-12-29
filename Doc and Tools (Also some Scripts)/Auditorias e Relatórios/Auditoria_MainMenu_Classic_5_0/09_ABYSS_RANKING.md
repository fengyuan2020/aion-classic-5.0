[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/09_ABYSS_RANKING.md)

# Classic 5.0 Technical Audit — Function 09: Abyss Ranking

## 1. Function Identification

- **Main Menu function:** `Abyss Ranking`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_ranking01`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `world/client_abyss_rank.xml`
  - `world/client_ranking_season.xml`
  - `world/client_ranking_reward.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **C_ABYSS_RANKING_PLAYERS (0x01AF):** Queries Elyos / Asmodian players in Abyss Ranking
  - **C_ABYSS_RANKING_LEGIONS (0x0134):** Queries Elyos / Asmodian Legions in Abyss Ranking

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `CM_ABYSS_RANKING_PLAYERS` | `C 0x01AF` | `1 byte (raceId)` | Requests pages of the player Abyss Ranking |
| `CM_ABYSS_RANKING_LEGIONS` | `C 0x0134` | `1 byte (raceId)` | Requests pages of the Legion Abyss Ranking |
| `SM_ABYSS_RANKING_PLAYERS` | `S 0x008A` | `Variable` | Paginated list of ranked players |
| `SM_ABYSS_RANKING_LEGIONS` | `S 0x008B` | `Variable` | Paginated list of ranked Legions |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_ABYSS_RANKING_LEGIONS.java`

### Static data and persistence (MySQL + SQLite HA)
- `config/main/ranking.properties` (official Classic 5.0 quotas synchronized with function #01)

## 5. Audit Findings (including EGM)

- **No null-player guard in `CM_ABYSS_RANKING_LEGIONS`:** If the packet arrived during a connection transition without an `activePlayer`, querying the cache and sending a response caused a `NullPointerException`.

## 6. Implemented Fixes

- Added an `if (player == null) return;` guard and `Race` validation in `CM_ABYSS_RANKING_LEGIONS.runImpl()`.

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function09_10_11_rankingBadgeWireAndCombatTalentCategories`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** The Legions tab is disabled by design in Battle Royale (`CM_ABYSS_RANKING_LEGIONS` is absent).

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function09_10_11_rankingBadgeWireAndCombatTalentCategories`.
