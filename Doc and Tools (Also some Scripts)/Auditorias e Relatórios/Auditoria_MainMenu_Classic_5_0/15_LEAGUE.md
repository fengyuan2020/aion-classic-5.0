[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/15_LEAGUE.md)

# Classic 5.0 Technical Audit — Function 15: League (Alliance Union)

## 1. Function Identification

- **Main Menu function:** `League (Alliance Union)`
- **UI category:** `Community`
- **Official widget (`game_menu_dialog.xml`):** `menu_force_union (shortcut SHIFT+L)`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `UI/force_union_dialog.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_ALLIANCE_INFO (0x00F5) @ 0x1808B7F50..0x1808B81C0:** Offset +0x47 (`r15d`) MUST be `leagueId` (>0 activates the League parser); League block = `[H count][40B lootRules (no extra 0x00)][count * (D pos, D allianceObjId, D members, S captainName — NO worldId!)]`

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_ALLIANCE_INFO` | `S 0x00F5` | `113B + League block (205B for 2 alliances)` | Full League state synchronized to the client |
| `CM_GROUP_DISTRIBUTION / CM_ALLIANCE_COMMAND` | `C 0x0116 / 0x0117` | `Variable` | League invitations, leader changes, movement, and removals |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_ALLIANCE_INFO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/team/league/LeagueService.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/team/league/events/LeagueMoveEvent.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/model/team/league/events/LeagueChangeLeaderEvent.java`

### Static data and persistence (MySQL + SQLite HA)
- N/A (volatile in-memory team state)

## 5. Audit Findings (including EGM)

- **3 CRITICAL WIRE BUGS IN `SM_ALLIANCE_INFO` THAT BROKE THE LEAGUE WINDOW IN THE CLIENT:** (1) wrote `subType` (`0`) at `+0x47` instead of `leagueId`, causing the client to ignore the League block; (2) wrote one extra `0x00` byte after `0x02` in the League loot rules (`41B` instead of `40B`); (3) wrote an extra `writeD(captainWorldId)` at the end of each Alliance entry, desynchronizing the stream from the 2nd Alliance onward.
- **Cross-faction invitation bug and swapped messages in `LeagueService.canInvite`:** It did not check `inviter.getRace() != invited.getRace()` or `inviterAlliance.isLeader(inviter)`, and it swapped `STR_UNION_ALREADY_MY_UNION` / `STR_UNION_ALREADY_OTHER_UNION`.
- **Leadership bug and NPE in `LeagueChangeLeaderEvent` and `LeagueMoveEvent`:** Broken comparison `team.equals(leagueMember.getObject())` and reversed arguments to `STR_UNION_CHANGE_LEADER`.

## 6. Implemented Fixes

- Fixed all 3 wire bugs in `SM_ALLIANCE_INFO` according to disassembly of `Game.dll 0x1808B7F50..0x1808B81C0`: `writeD(leagueId)` at `+0x47`, an exactly 40-byte League loot block, and Alliance entries without `worldId` (exact 205-byte size validated by a test).
- Fixed `LeagueService.canInvite` (null / leader / same-race checks and correct message order) and made `moveAlliance` null-safe.
- Fixed `LeagueMoveEvent` and `LeagueChangeLeaderEvent` (correct position swap `0 <-> pos`, correct recipients, and `STR_UNION_CHANGE_LEADER(oldLeader, newLeader)`).

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`GroupAllianceLeagueWireTest` + `MainMenuClassic50AuditTest`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** 100% propagated (`SM_ALLIANCE_INFO`, `LeagueService`, `LeagueMoveEvent`, `LeagueChangeLeaderEvent`), preserving Battle Royale's `LootGroupRules`.

## 8. Automated Validation

- `GroupAllianceLeagueWireTest` (6/6, checks exactly 205 bytes and `leagueId` at +71) and `MainMenuClassic50AuditTest#function14_15_allianceReadyCaptainAndLeagueInviteAndLeadership`.
