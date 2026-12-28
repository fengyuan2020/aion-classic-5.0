[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/03_MORETH.md)

# Classic 5.0 Technical Audit — Function 03: Moreth (Chronicle of Time)

This page records the conclusions and validation reported by the historical audit.

## 1. Function Identification

- **Main Menu function:** `Moreth (Chronicle of Time)`
- **UI category:** `Contents`
- **Official widget (`game_menu_dialog.xml`):** `menu_moros`
- **Final status:** **100% audited, corrected, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence and Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official 5.0 client BXML files:**
  - `PC/client_moros_point.xml`
  - `PC/client_moros_setting.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_MOROS_INFO (0x0169):** Sends the Moreth level, points accumulated in the level, and available records (maximum 20, restoring one every 30 minutes)
  - **C_MOROS_RECORD (0x022C):** Registers eligible items in Moreth, converting them to points and advancing passives

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_MOROS_INFO` | `S 0x0169` | `16 bytes` | Moreth state (level, points, available records) |
| `CM_MOROS_RECORD` | `C 0x022C` | Variable | Objects and quantities to register in Moreth |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main Files (GameForge — Reference)

- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/player/MorosService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/dao/PlayerMorosDAO.java`
- `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/sql/aion_gs.sql`
- `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/sql/update_2026-12-03_main_menu_systems.sql`

### Static Data and Persistence (MySQL + SQLite HA)

- data/static_data/moros/moros.xml and moros.xsd
- The `player_moros` table is present in `aion_gs.sql`, `update_2026-12-03_main_menu_systems.sql`, and `commons/resources/sqlite/schema_gs.sql`

## 5. Discrepancies Identified During the Audit (including EGM)

- **Overflow and malformed-input vulnerability in `MorosService.record`:** Quantities `<= 0` or sums that overflowed `long`/`int` (e.g. repeated `Long.MAX_VALUE` values in the map) were not rejected before balance validation.
- **Missing DDL in `aion_gs.sql` and SQLite HA dialect handling in `PlayerMorosDAO`:** The `player_moros` table was absent from the base MySQL `aion_gs.sql` script, and `ensureTable` needed to distinguish SQLite HA from MySQL.

## 6. Corrections Implemented

- Hardened `MorosService.record` against a `null` or empty map, quantities `<= 0`, and arithmetic overflow using `Math.addExact` and `Math.multiplyExact`.
- Updated `PlayerMorosDAO.ensureTable` with dual DDL (MySQL InnoDB + SQLite HA) and added the `player_moros` table to `aion_gs.sql` and `update_2026-12-03_main_menu_systems.sql`.

## 7. Propagation Across the Three Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MorosServiceTest` + `MainMenuClassic50AuditTest.function03_morethRejectsInvalidCountsAndOverflow`), and synchronized.
- **Phase 2 — Remake:** 100% propagated, with SQL updated and tested.
- **Phase 3 — Battle Royale (private / Gitignored):** Feature disabled by design in Battle Royale (`PlayerMoros` absent); DDL retained for SQLite/MySQL schema compatibility.

## 8. Automated Validation

- MorosServiceTest (4/4), MorosPassiveSkillTest, and MainMenuClassic50AuditTest#function03_morethRejectsInvalidCountsAndOverflow.
