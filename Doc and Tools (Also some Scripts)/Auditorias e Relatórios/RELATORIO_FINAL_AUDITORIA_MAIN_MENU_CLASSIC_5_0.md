[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/RELATORIO_FINAL_AUDITORIA_MAIN_MENU_CLASSIC_5_0.md)

# Final Report — Complete Audit of the 17 Main Menu Functions (Aion Classic 5.0)

## 1. Executive Summary

End-to-end technical audit of all **17 Main Menu functions** highlighted for Aion Classic 5.0, conducted under the **Google Elephant Goldfish (EGM)** methodology with required binary evidence through **REA / Ghidra** on the official client (`bin64/Game.dll`) and extraction of the 34 official BXML files.

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Game.dll SHA-256:** `26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`
- **Validated servers:** GameForge (reference, `251` JUnit 5 tests, 0 failures), Remake (`247` JUnit 5 tests, 0 failures), and Battle Royale (surgical propagation preserving BR overrides).
- **Dual persistence:** MySQL (`aion_gs.sql` + `update_2026-12-03_main_menu_systems.sql`) and SQLite HA (`commons/resources/sqlite/schema_gs.sql`, 118 statements validated in the `commons` test suite).
- **Canonical XML/XSD catalogs validated through W3C SchemaFactory:** `ranking/ranking_badges.xml` (53/53 badges), `legion/legion_buffs.xml` (3x20x5 + `init_quna=400`), `legion/legion_donation.xml` (6 official milestones), `login_event/login_events.xml` (71/71 non-test events, 0 unresolved items), and master `static_data.xsd`.

## 2. Consolidated Matrix of the 17 Audited Functions

| # | Function | Category | Widget | Main Fixes | Individual Inventory |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 01 | **Rank / Competition** | Character | `cha_rank (P shortcut)` | Updated `AbyssRankEnum.java` with the 18 exact `require_point` thresholds from `world/client_abyss_rank.xml` (`0` at... | `Auditoria_MainMenu_Classic_5_0/01_RANK_COMPETITION.md` |
| 02 | **Reassign** | Character | `item_skill_enchant` | Fixed `ItemSkillService.onUnequip` to check whether another equipped item still grants the same `buffSkill` an... | `Auditoria_MainMenu_Classic_5_0/02_REASSIGN.md` |
| 03 | **Moreth (Chronicle of Time)** | Contents | `menu_moros` | Hardened `MorosService.record` against null/empty maps, quantities `<= 0`, and arithmetic overflow using `Math.addExa... | `Auditoria_MainMenu_Classic_5_0/03_MORETH.md` |
| 04 | **Book of Legends** | Contents | `menu_storybook` | Fixed `SM_STORYBOOK_FINISHED_LIST` to serialize `finishedStorybookIds` in the exact layout from `Game.dll 0x1808CB1B... | `Auditoria_MainMenu_Classic_5_0/04_BOOK_OF_LEGENDS.md` |
| 05 | **Instance Queue Info** | Contents | `menu_indun` | Fixed `SM_INSTANCE_INFO` to calculate `(cooldown.getReuseTime() - now) / 1000L` as a `long`, clamp to `[0, Inte... | `Auditoria_MainMenu_Classic_5_0/05_INSTANCE_QUEUE_INFO.md` |
| 06 | **Siel's Anvil** | Contents | `menu_highcraft` | Fixed `SielAnvilService.refundDebits` to refund partially debited stacks by `itemId` + `count` through `I... | `Auditoria_MainMenu_Classic_5_0/06_SIELS_ANVIL.md` |
| 07 | **Manastone / Godstone Removal** | Contents | `menu_option_clear` | Fixed `Item.setGodStone(null)` to check `if (godStone == null && this.godStone != null)`. | `Auditoria_MainMenu_Classic_5_0/07_MANASTONE_GODSTONE_REMOVAL.md` |
| 08 | **Altar of Transcendence** | Contents | `menu_item_compose` | Generalized `ItemComposeService.hasRoom` with a conservative per-bag upper bound for recipes where `results.size() >... | `Auditoria_MainMenu_Classic_5_0/08_ALTAR_OF_TRANSCENDENCE.md` |
| 09 | **Abyss Ranking** | Community | `menu_ranking01` | Added an `if (player == null) return;` guard and `Race` validation in `CM_ABYSS_RANKING_LEGIONS.runImpl()`. | `Auditoria_MainMenu_Classic_5_0/09_ABYSS_RANKING.md` |
| 10 | **Ranking (Combat Power & Badges)** | Community | `menu_ranking02` | Created `ranking_badges.xml/.xsd` (53/53 official entries), `RankingBadgeData.java`, and registration in `static_data.xml/.... | `Auditoria_MainMenu_Classic_5_0/10_RANKING.md` |
| 11 | **Combat Talent (Combat Power)** | Community | `menu_ranking03` | Added `RandomBonusEffect.getStats()` to return an immutable list of bonuses. | `Auditoria_MainMenu_Classic_5_0/11_COMBAT_TALENT.md` |
| 12 | **Legion (Buff Tree, Donation, Craft, Mission & Management)** | Community | `menu_region (G shortcut)` | Created `legion_buffs.xml/.xsd` (complete 3x20x5), `LegionBuffData.java`, `LegionBuffDAO.java` (with `REPLACE...` fallback ... | `Auditoria_MainMenu_Classic_5_0/12_LEGION.md` |
| 13 | **Find Legion** | Community | `menu_region_search (SHIFT+G shortcut)` | Stored `Race` in `LegionMember` (populated from `PlayerCommonData`). | `Auditoria_MainMenu_Classic_5_0/13_FIND_LEGION.md` |
| 14 | **Alliance** | Community | `menu_force (L shortcut)` | Required `alliance.isSomeCaptain(player)` for `START`, `CANCEL`, and `AUTOCANCEL` in `CheckAllianceReadyEvent`. | `Auditoria_MainMenu_Classic_5_0/14_ALLIANCE.md` |
| 15 | **League (Alliance Union)** | Community | `menu_force_union (SHIFT+L shortcut)` | Fixed all 3 wire bugs in `SM_ALLIANCE_INFO` according to disassembly at `Game.dll 0x1808B7F50..0x1808B81C0`:... | `Auditoria_MainMenu_Classic_5_0/15_LEAGUE.md` |
| 16 | **Macro** | Support | `menu_macro (U shortcut)` | Defined `Macros.MAX_SLOTS = 12` and `Macros.MAX_XML_LENGTH = 512` with strict validation in `Macros.add`, `CM_MACRO_CR... | `Auditoria_MainMenu_Classic_5_0/16_MACRO.md` |
| 17 | **Login Reward Event (Attendance)** | Support | `menu_reward` | Imported all 71 official non-test events from `PC/client_login_event.xml` (resolving 100% of items against `i... | `Auditoria_MainMenu_Classic_5_0/17_LOGIN_REWARD_EVENT.md` |

## 3. Main Critical Defects Eliminated (Binary Evidence + EGM)

1. **Login Reward Event (#17):** Corrected `CM_REQ_LOGIN_EVENT_REWARD` opcode from `0x022D` to **`0x0235`** (`Game.dll 0x1802B03A0`); complete service with 71 official events, `SM_LOGIN_EVENT_INFO` of `3 + 34*n` bytes (`0x01AA`), automatic monthly reset, full refund (Kinah/Quna/item), and cache cleanup on logout.
2. **League (#15):** Eliminated the 3 wire bugs in `SM_ALLIANCE_INFO` (`leagueId` at `+0x47`, 40-byte loot block without extra `0x00`, removal of extra `worldId` per Alliance), blocked cross-faction invitations, and fixed leadership transfer (`LeagueChangeLeaderEvent`).
3. **Legion (#12):** Corrected `CM_LEGION_OPEN_BUFF` from 8B to **16B** (`Game.dll 0x18089B3B0`); rewrote `LegionBuffService` with a 3x20x5 catalog, step-20 exclusivity across trees, actual Legion Essence and `2200` Mint Coin charges per tree, real `StatOwner`, MySQL/SQLite HA persistence (including tree activation without open nodes), and 6 official donation milestones.
4. **Book of Legends (#04):** `SM_STORYBOOK_FINISHED_LIST` (`0x014C`) serializes completed books (9B/entry); `SM_STORYBOOK_UPDATE` (`0x014E`) sends `finished=1` at `+8` (`Game.dll 0x1808CB520`); fixed per-bag space calculation for multiple rewards.
5. **Ranking (#10) & Combat Talent (#11):** 53 canonical badges (`ranking_badges.xml`), corrected order `BadgeEntry(id, rankId, expireEpoch)` (a blocker found in EGM review), SQL persistence for Rank #1 comments, and coverage of all 10 official `client_combat_power_rule.xml` categories.
6. **Find Legion (#13):** Blocked cross-faction application/direct-entry vulnerability through `LegionApplicantService.resolveLegionRace`.
7. **Rank (#01), Instance Queue (#05), Manastone/Godstone (#07), Altar (#08), Alliance (#14), Macro (#16):** official 5.0 thresholds/quotas, overflow-safe 64-bit arithmetic, OOM/buffer protection in CMs, atomic economy rollback, visual `SM_UPDATE_PLAYER_APPEARANCE` update, and the official 12-slot / 512-character macro limits.

## 4. `Emulador Compilado - Compiled Emulator (For Use)` Synchronization (SHA-256)

- **GameServer-GameForge:** `libs/commons-LostAcademyGroup.jar`, `libs/game-server-LostAcademyGroup.jar`, `config/main/ranking.properties`, `static_data.xml/.xsd`, `ranking_badges.xml/.xsd`, `legion_buffs.xml/.xsd`, `legion_donation.xml/.xsd`, `login_events.xml/.xsd`, and SQL scripts.
- **GameServer-Remake:** `libs/commons-LostAcademyGroup.jar`, `libs/game-server-remake-LostAcademyGroup.jar`, `config/main/ranking.properties`, all 10 static XML/XSD files, and SQL scripts.
- **GameServer-BattleRoyale (private/gitignored):** `libs/commons-LostAcademyGroup.jar`, `libs/game-server-battleroyale-LostAcademyGroup.jar`, `config/main/ranking.properties`, and SQL scripts (excluding modules disabled by BR mode).

## 5. Live Startup Validation (`Emulador Compilado - Compiled Emulator (For Use)`)

1. **First Live Boot Detection (GameServer-GameForge):** When initializing the global `JAXBContext` for `StaticData.class`, a default XML name collision, `"reward"`, was detected between `SielHammerTable$Reward` and `LegionDonationData$Reward` (`IllegalAnnotationsException`), while the complete `static_data.xml` had already passed `XmlMerger` + XSD validation in `5.943 ms`.
2. **Fix and Automated Regression Coverage:** Added unique `@XmlType(name = "...")` annotations to `LegionDonationData$Reward` (`LegionDonationReward`), `LegionBuffData$*`, `LoginEventData$*`, and `RankingBadgeData$RankingBadgeTemplate`, plus a `JAXBContext.newInstance(StaticData.class)` assertion in `MainMenuClassic50AuditTest` (propagated to `game-server-remake` and checked against `StaticData` in `game-server-battleroyale`).
3. **Second Live Boot (ChatServer -> LoginServer -> GameServer-GameForge):**
   - **Startup time:** 33 seconds (`Connected to login server`, `Connected to chat server`).
   - **Catalogs loaded live:** 12,532 skill templates, 153 skill booster rules, 500 motion times, 698 option-clear entries, 9 Legion donation groups, 3 Legion buff trees, 53 ranking badges, 71 login reward events (1 active), 1,640 Aion Look goods, 12 Battle Pass seasons, and 118 SQLite HA statements (`mode=ONLINE integrity=ok`).
   - **Log results:** `server_errors.log` = **0 lines** | `server_warnings.log` = **0 lines** | `server_console.log` = **0 occurrences of `ERROR` or `WARN`**.
