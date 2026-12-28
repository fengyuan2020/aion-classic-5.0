[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/04_BOOK_OF_LEGENDS.md)

# Classic 5.0 Technical Audit — Function 04: Book of Legends

This page records the conclusions and validation reported by the historical audit.

## 1. Function Identification

- **Main Menu function:** `Book of Legends`
- **UI category:** `Contents`
- **Official widget (`game_menu_dialog.xml`):** `menu_storybook`
- **Final status:** **100% audited, corrected, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence and Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official 5.0 client BXML files:**
  - `PC/client_storybook.xml`
  - `PC/client_storybook_reward.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_USER_STORY_BOOK_FINISHED_LIST_LOAD (0x014C) @ 0x1808CB1B0..0x1808CB21E:** [D playerObjId][H count] + count * 9B ([D playerObjId][D storybookId][C 1])
  - **S_USER_STORY_BOOK_UPDATE_RESULT (0x014E) @ 0x1808CB520:** [D playerObjId][D storybookId][C finished (offset +8)][H count] + count * 12B ([D bookId][D itemId][D count])

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_STORYBOOK_FINISHED_LIST` | `S 0x014C (332)` | `6 + 9*n bytes` | Completed-book list sent at login before 0x014D |
| `SM_STORYBOOK_LIST` | `S 0x014D (333)` | Variable | Partial progress of items registered in books |
| `SM_STORYBOOK_UPDATE` | `S 0x014E (334)` | `11 + 12*n bytes` | Registration confirmation with `finished` flag at +8, triggering completion in the UI |
| `SM_STORYBOOK_RESET` | `S 0x014F (335)` | `8 bytes` | Book reset |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main Files (GameForge — Reference)

- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_STORYBOOK_FINISHED_LIST.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_STORYBOOK_UPDATE.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/player/StorybookService.java`
- `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/sql/aion_gs.sql`

### Static Data and Persistence (MySQL + SQLite HA)

- data/static_data/storybook/storybook.xml and storybook.xsd
- Tables `player_storybook_finished` and `player_storybook_items` in `aion_gs.sql`, `update_2026-12-03_main_menu_systems.sql`, and `schema_gs.sql`

## 5. Discrepancies Identified During the Audit (including EGM)

- **`SM_STORYBOOK_FINISHED_LIST` always empty:** The packet wrote a fixed `[D objId][H 0]`, ignoring completed books in the player's database and preventing the UI from showing them after login.
- **`SM_STORYBOOK_UPDATE` always wrote `finished = 0` at offset +8:** Ghidra analysis at `0x1808CB520` reported that byte `+8` triggers the book-completion state in the UI; the server never sent `1`.
- **Inventory space bug in `StorybookService.rewardItemsFit`:** Each reward was checked individually instead of accumulating slots per bag, potentially approving multiple rewards that would not fit together.
- **Missing tables in `aion_gs.sql`:** `player_storybook_finished` and `player_storybook_items` were absent from the base SQL script.

## 6. Corrections Implemented

- Corrected `SM_STORYBOOK_FINISHED_LIST` to serialize `finishedStorybookIds` in the exact `Game.dll 0x1808CB1B0` layout (`[D objId][H n]` + `n * ([D objId][D bookId][C 1])`).
- Corrected `SM_STORYBOOK_UPDATE` to accept and write `boolean finished` at `+8`; updated `StorybookService` to send the completed list at login and `finished = true` when a book is completed.
- Corrected `StorybookService.rewardItemsFit` to sum all slots required per bag via `fits()` before deducting fragments.
- Added tables `player_storybook_finished` and `player_storybook_items` to `aion_gs.sql` and the migration.

## 7. Propagation Across the Three Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function04_bookOfLegendsWireFormatMatchesGameDll`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`SM_STORYBOOK_FINISHED_LIST`, `SM_STORYBOOK_UPDATE`, `StorybookService`) and validated in Battle Royale.

## 8. Automated Validation

- MainMenuClassic50AuditTest#function04_bookOfLegendsWireFormatMatchesGameDll (validates exactly 6 + 9*n bytes for 0x014C and the finished=1 flag at offset +8 of 0x014E).
