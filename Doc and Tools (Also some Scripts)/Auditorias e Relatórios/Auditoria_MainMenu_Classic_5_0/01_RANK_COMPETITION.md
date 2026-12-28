[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/01_RANK_COMPETITION.md)

# Classic 5.0 Technical Audit — Function 01: Rank / Competition

This page records the conclusions and validation reported by the historical audit.

## 1. Function Identification

- **Main Menu function:** `Rank / Competition`
- **UI category:** `Character`
- **Official widget (`game_menu_dialog.xml`):** `cha_rank (P shortcut)`
- **Final status:** **100% audited, corrected, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence and Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official 5.0 client BXML files:**
  - `world/client_abyss_rank.xml`
  - `world/client_pvp_rank.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_ABYSS_RANK (0x00ED):** exactly 69 bytes: [Q curAP][D curRank][D curRating][D percent][D allKill][D maxRank][D dayKill][Q dayAP][D weekKill][Q weekAP][D laterKill][Q laterAP][C 0][D 0]
  - **C_ABYSS_RANKING_PLAYERS (0x01AF):** queries Abyss Rank leaderboard pagination in the Classic 5.0 client

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_ABYSS_RANK` | `S 0x00ED (237)` | `69 bytes` | Personal Abyss Rank, AP, daily/weekly kills, and percentage progress |
| `CM_ABYSS_RANKING_PLAYERS` | `C 0x01AF` | `4+ bytes` | Request for an Abyss Ranking player page |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main Files (GameForge — Reference)

- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/utils/stats/AbyssRankEnum.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_ABYSS_RANK.java`
- `Código Fonte - Source Code/game-server-gameforge/config/main/ranking.properties`
- `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/config/main/ranking.properties`

### Static Data and Persistence (MySQL + SQLite HA)

- config/main/ranking.properties (official Classic 5.0 quotas for STAR1_OFFICER..SUPREME_COMMANDER)
- `abyss_rank` table in aion_gs.sql and commons/resources/sqlite/schema_gs.sql

## 5. Discrepancies Identified During the Audit (including EGM)

- **Incorrect AP thresholds (4.x remnants):** `AbyssRankEnum.java` required inherited values that differed from `world/client_abyss_rank.xml` (e.g. `GRADE1_SOLDIER` = `153600`, `STAR1_OFFICER`..`SUPREME_COMMANDER` = `205824` in Classic 5.0).
- **Mismatched ranking quotas (`require_order`):** `config/main/ranking.properties` used 4.x quotas (`1000/700/500/300`) instead of the official Classic 5.0 quotas (`700/500/300/200/100/30/10/3/1`).
- **32-bit integer overflow in `SM_ABYSS_RANK`:** The calculation `(100 * rank.getAp()) / apRequired` overflowed `int` when `ap > 21,474,836`, producing a negative percentage bar on the client.

## 6. Corrections Implemented

- Updated `AbyssRankEnum.java` with the 18 exact `require_point` thresholds from `world/client_abyss_rank.xml` (`0` through `205824`).
- Updated `config/main/ranking.properties` (source code and `Emulador Compilado - Compiled Emulator (For Use)`) with the official Classic 5.0 quotas (`700/500/300/200/100/30/10/3/1`).
- Changed `SM_ABYSS_RANK.java` to 64-bit arithmetic `(100L * rank.getAp()) / apRequired` with a strict clamp of `[0, 100]`.

## 7. Propagation Across the Three Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function01_abyssRankThresholdsAnd64BitProgressPercent`), and synchronized by SHA-256.
- **Phase 2 — Remake:** 100% propagated (0 discrepancies), validated in the JUnit suite, and synchronized by SHA-256.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`AbyssRankEnum`, `SM_ABYSS_RANK`, `ranking.properties`) while preserving Battle Royale-specific rules.

## 8. Automated Validation

- MainMenuClassic50AuditTest#function01_abyssRankThresholdsAnd64BitProgressPercent (checks thresholds 0/1200/153600/205824, the 69-byte payload, and a 100% clamp without overflow at 50,000,000 AP).
