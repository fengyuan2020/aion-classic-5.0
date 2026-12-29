[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/relatorio_alteracoes_arquitetura_itens_50.md)

# Architecture and Data Changes — Classic 5.0 EU Item Audit

## Scope of This Stage

- The canonical catalog is `data/europe/Items/client_items.xml`; the five other variants were inventoried separately and were not merged.
- The previous auditor was fixed to locate `data/Strings`; the run went from 0 to 248,529 loaded strings.
- The generator is now protected to preserve localized names by default. Changing displayed text now requires the explicit `--atualizar-nomes` flag.
- Added a new streaming per-item auditor that uses no absolute paths and does not modify the emulator.
- Filled 58 missing `desc` references from official Europe-layer IDs. No Java behavior was used to work around XML data.

## Affected Files

- `Código Fonte - Source Code/game-server/data/static_data/items/item_templates.xml`: corrected 58 `desc` attributes.
- `Emulador Compilado - Compiled Emulator (For Use)/GameServer/data/static_data/items/item_templates.xml`: identical copy of the source.
- `Doc and Tools (Also some Scripts)/Ferramentas Python e PowerShell/parsersXML/rebuild_50_item_templates.py`: EU selection, correct string discovery, and localization protection.
- `Doc and Tools (Also some Scripts)/Ferramentas Python e PowerShell/parsersXML/audit_50_items_complete.py`: per-ID matrix generation, architecture inventory, variant comparison, and test matrix.

## Java, Packets, and Database

No Java service, handler, serializer, opcode, or SQL schema was changed in this stage. They were only inventoried. The matrix contains 433 related Java files, 51 data files, and 68 available official PCAPs. Changes in these layers depend on specific analysis of each discrepancy and official evidence.

## Indicators After the Correction

| Indicator | Result |
| --- | ---: |
| Official Europe items | 79,664 |
| Items in the emulator | 79,664 |
| Compatible in audited fields | 22,560 |
| Confirmed discrepancies | 55,798 |
| Pending relationship/protocol review | 1,306 |
| Items corrected in this stage | 58 |
| Items implemented in this stage | 0 |
| Descriptions still divergent | 0 |
| Java tests run | 19/19 passed |
| End-to-end groups completed | 0/15 |

Compatibility counts do not mean full functionality: an item can only be declared validated after its data, behavior, protocol, persistence, and client-side testing are proven.

## Stage 2 — Masks and Permissions

- Internal masks for all 79,664 items were reconstructed exclusively from `lore`, trade, sale, warehouses, `breakable`, binding, removal on logout, enchantment, fusion, remodeling, splitting, and dyeing in the Europe layer.
- Updated 52,455 templates. Removed inherited flags with no official Classic field (`CAN_AP_EXTRACT`, `CAN_POLISH`, and `LEGION_TRADEABLE`).
- `DELETABLE` remains derived from `breakable`, according to the already documented official discard capture, rather than from `item_drop_permitted`.
- The wire `client_mask` was recalculated separately. Eight items changed compared with the generic layer, reflecting Europe deltas.
- Verifier result: `mask` is 100% identical across all 79,664 items; `client_mask` is 100% identical across the full matrix; XML XSD is valid.
- Also fixed the wire-mask quest predicate: 1,422 records with `<quest>0</quest>` no longer incorrectly receive the quest bit. The 298 records with `<quest>1</quest>` remain marked.
- Indicators after this stage: 42,656 compatible in direct fields, 28,907 confirmed discrepancies, and 8,101 pending relationships requiring additional validation.

## Stage 3 — Direct Usage and Time Fields

- Synchronized `activate_target`, `activate_count`, `casting_delay`, `expire_time`, `return_world`, and `return_alias` in 9,583 templates.
- Target, count, expiration, and return now match the Europe layer 100%; representable delays were also synchronized.
- Eight items remain pending because the client reports `casting_delay=4000000000`, which is outside `xs:int` and Java `int`. The value was not truncated or converted without proof of the unsigned sentinel's meaning.
- Indicators after this stage: 49,500 compatible in direct fields, 20,673 confirmed discrepancies, and 9,491 pending relationships/values requiring additional validation.

## Stage 4 — Basic Catalog Fields and Divinity Quality

- Synchronized `level`, `price`, `max_stack_count`, `quality`, `race`, and `attack_type` in 20,681 templates, always from the Europe layer.
- The server and XSD now recognize `DIVINITY(7)`. Position 7 is proven by official `search_quality7` interfaces; the Europe catalog contains 11 items of this quality, and the official Combat Power rules include the `item_quality_divinity` entry.
- Preserved elemental attack types `MAGICAL_FIRE` and `MAGICAL_WATER` without reducing them to `MAGICAL`; corrected 368 divergent templates.
- Five official records with `max_stack_count=0` (`gold`, `testball`, `arcanium`, `QUNA`, and `FREE_QUNA`) remain pending. Zero was not applied where it would change inventory behavior without evidence of the special meaning.
- Verifier result: level, quality, race, item type, and attack type match 100%; XML XSD is valid. No confirmed discrepancies remain in the direct fields currently audited.
- Indicators after this stage: 66,805 compatible in direct fields, 0 confirmed discrepancies, and 12,859 pending relationships/values requiring additional validation.

## Stage 5 — Direct Weapon and Shield Attributes

- Synchronized all eleven direct `weapon_stats` attributes in 3,974 templates: minimum/maximum damage, speed, critical, physical accuracy, parry, magical accuracy, magical power, range, number of hits, and maximum block.
- Missing XML attributes are now compared by the auditor against the effective value `0` used by Java, eliminating false positives without adding unnecessary zeros to templates.
- Fixed 314 minimum damage differences, 314 maximum damage differences, 284 critical differences, 2,550 physical accuracy differences, 613 parry differences, 2,985 magical accuracy differences, 412 magical power differences, and 68 maximum block differences. Speed, range, and hit count were already correct.
- The auditor no longer reports discrepancies or pending items in `weapon_stats`; XML remains valid against the XSD and source/final product remain identical.
- Indicators after this stage: 71,465 compatible in direct fields, 0 confirmed discrepancies, and 8,199 pending relationships/values requiring additional validation.

## Stage 6 — Class and Level-Range Restrictions

- Synchronized the `restrict` and `restrict_max` matrices in 4,866 templates: changed 4,787 minimum restrictions and 141 maximum restrictions.
- The mapping uses the actual order of all 25 `PlayerClass` ordinals; 24 positions have official sources. The `PlayerClass.ALL` position has no corresponding client field, so its prior effective value is preserved rather than invented.
- The parser now also loads the official `*_max` fields, which were previously discarded, and the auditor compares the matrices after applying the exact expansion used by JAXB/Java.
- Removed the legacy bypass that treated any weapon or armor as valid for every class. Also removed the incorrect copying of another class's minimum/maximum level when the queried class has a zero value.
- Verifier result: 100% equality across the 24 officially mapped positions; zero `restrict` or `restrict_max` discrepancies; XML XSD valid.
- Overall indicators remain at 71,465 compatible, 0 confirmed discrepancies, and 8,199 pending because these matrices were not part of the pending counts before this stage.

## Stage 7 — Direct Attribute Modifiers

- The auditor now compares, per item and as complete tuples, the operation, `StatEnum`, value, and `bonus` flag for official base attributes, `bonus_attrN`, and `stat_enchant`. A generic non-empty `<modifiers>` block is no longer accepted as proof.
- Added 4,010 missing official modifiers to 1,585 templates, without removing existing modifiers or overwriting value conflicts. Source and final product remain identical.
- Proven additional mappings for `ar*`, `magical_resist`, and `questexpboost` resistances; XML and the Java enum already contain the corresponding `StatEnum` values. Representative case `101301113` received `BOOST_QUEST_XP_RATE=10%`, and manastone `167000524` received `MAGICAL_RESIST=300`.
- Preserved 1,853 value/semantics conflicts and 461 items with fields lacking a proven mapping for further investigation: 389 `alldefendratio`, 66 `bleedreduceratio`, four `elementaldefendall`, and two `elementaldefendall` manastones.
- Did not convert `alldefendratio` to `PVP_DEFEND_RATIO`: official item `110100842` reports 30, while the legacy template has 50, showing that a direct equivalence would be incorrect. Other ambiguous fields were not inferred either.
- The full matrix now records 1,660 items with a modifier-specific pending issue: 461 with an unmapped name and 1,204 with at least one missing official tuple; these groups overlap.
- Automated regression ran 25 tests on Java 25; all passed, including real loading of `BOOST_QUEST_XP_RATE=10` and `MAGICAL_RESIST=300` from the synchronized templates.
- Indicators after this stage: 71,316 compatible in audited fields, 0 confirmed discrepancies, and 8,348 pending. The nominal drop in compatible items is due to stricter auditing, not a regression: differences previously hidden by a non-empty `<modifiers>` block are now exposed.

## Stage 8 — Conflicts and Composite Modifiers

- Corrected 2,785 legacy values in 1,191 templates where there was an unambiguous one-to-one match of operation, `StatEnum`, and `bonus` flag; added another 384 official modifiers from the same group.
- Modifier reading now separates direct bonuses from conditional effects. Thirteen templates still had missing direct tuples inside blocks with conditions: added 13 tuples and corrected eight `MAXHP` values, fully preserving bonuses conditional on `charge`.
- Aligned `AllAttackRatio` and `AllDefendRatio` with the conversion already proven in the official skill reconstructor: each value generates the corresponding PvP and PvE modifiers simultaneously. Added 1,160 `PVE_ATTACK_RATIO` tuples, 389 `PVE_DEFEND_RATIO` tuples, and 239 `PVP_DEFEND_RATIO` tuples; corrected 144 legacy PvP defense values.
- Expanded `ElementalDefendAll` to water, wind, fire, and earth, as already defined in the official skill and consumable converters. The four applicable accessories and two manastones received all four resistances, for 24 tuples total.
- `BleedReduceRatio` remained pending on 66 armors. The official string describes bleed damage reduction; current `BLEED_RESISTANCE` represents resistance to applying the effect, so it is not a safe equivalent. A specific stat representation and integration with periodic damage calculation are required.
- The synchronizer now finishes idempotently, with no preserved direct conflicts. The verifier reached 96.9% complete equality for existing blocks and 100% for comparable manastones; remaining full-block differences may include additional modifiers not derived from the audited direct fields.
- Automated regression ran 26 tests on Java 25; all passed, including PvP/PvE expansion and the four elemental resistances. XML remains valid against the XSD.
- Indicators after this stage: 72,900 compatible in audited fields, 0 confirmed discrepancies, and 6,764 pending. Only 66 items still have a direct modifier pending.

## Stage 9 — Bleed Damage Reduction

- The 66 official uses of `BleedReduceRatio` were classified with values 100, 140, 205, and 275. Scaling by one thousand follows the convention of other `Ratio` attributes, corresponding to 10%, 14%, 20.5%, and 27.5% reduction.
- Added stat `BLEED_DAMAGE_REDUCE_RATIO`, separate from `BLEED_RESISTANCE`. The former reduces already-calculated periodic damage; the latter remains exclusively responsible for bleed-state application/resistance chance.
- `BleedEffect` now applies the reduction to the final damage reserved for each tick, with a defensive range of 0 to 1000 and minimum damage of one point.
- Added the official modifier to all 66 templates, and synchronized the source/final-product XSDs with the new enum.
- The synchronizer now finishes idempotently with zero missing modifiers, zero unmapped names, and zero conflicts. The full matrix has no remaining direct modifier issues.
- Automated regression ran 29 tests on Java 25; all passed. Coverage includes all four official values, lower/upper bounds, minimum damage, template loading, and separation from `BLEED_RESISTANCE`.
- The final product was rebuilt and synchronized: JAR `b507257dcf58a5774b72e336c091603aa8a6419edb826d307aa504cdf6bbb136` and ZIP `c91f4a94b6899fcd3b98b8653f2d714528915acfd907515a8c7557141f6c8667` match the artifacts produced by Maven.
- Indicators after this stage: 72,961 compatible in audited fields, 0 confirmed discrepancies, and 6,703 pending. Five of the 66 items remain pending for relationships unrelated to modifiers.

## Stage 10 — Official Skill Activation Actions

- Synchronizer `fix_50_item_activation_skill.py` now uses `data/europe/Items/client_items.xml` as the canonical catalog, resolves names through the official `data/skills/client_skills.xml`, and requires the ID to exist in the server's `skill_templates.xml` before changing an item.
- Added 198 missing `skilluse` actions. Recovered cases include consumables, scrolls, quest items, summons, and transformation items; no skill or effect was invented.
- Four existing quest-item actions had `level="0"`; IDs 182202194, 182205692, 182206724, and 182206726 were aligned with official `activation_level=1`.
- The verifier individually covers all 2,508 records with `activation_skill`: 2,388 official names resolve to the same `skillid` and `level` loaded by the server. The 120 small numeric values (5, 6, 8, 9, and 11), all on equipment, were not treated as skill IDs and remain pending an official semantics dictionary.
- The existing Java flow was preserved: `SkillUseAction` validates through `SkillEngine`, starts the skill using the item template, and item removal/cooldown occurs when cast costs are paid. This stage does not claim end-to-end validation of this flow in the client.
- Source and final product remain identical and XSD-valid, with SHA-256 `cc6f409ac280112dbc9160fc9e12caf795d2f9faafb7435b06a81f7c437130b8`. A second run completed idempotently with zero insertions and zero corrections.
- Automated regression ran all 21 `ClassicItemSystemsTest` tests on Java 25; all passed. New coverage verifies action/target, levels 1 and 5, and ensures an equipment numeric code is not converted to `skilluse`.
- Indicators after this stage: 73,158 compatible in audited fields, 0 confirmed discrepancies, and 6,506 pending. The 15 end-to-end test groups remain at 0/15.

## Stage 11 — Official Item Combinations

- Resolved the 439 Europe records with `assembly_item` through the result's internal name in the same catalog. All produced a unique existing relationship across 313 results; no names were missing or ambiguous, and no group repeated a component.
- The legacy `assembly_items.xml` table contained 89 results and 253 components. Only one group fully matched the Europe layer; the table was rebuilt with all 313 results and 439 official components.
- Inserted 434 `assemble` actions; the five existing actions were validated. The auditor now also compares the `assemble.item` attribute so an action is not treated as correct merely because it has the expected tag.
- Synchronizer `sync_50_item_assembly.py` validates both XML files against their XSDs, requires source/final product to be synchronized initially, records each result and its components, and stops on any unproven relationship. The second run finished with 313/313 exact groups and 439 validated actions, without changes.
- `AssemblyItemAction` now validates aggregated quantities, including if a future combination requires more than one unit of the same component. Result delivery is now checked before committing the operation; if inventory rejects the result, all removed components are returned and there is no success message, cooldown, or animation.
- Java 25 regression loaded the real `item_templates.xml` and `assembly_items.xml`, validated the historic five-component group, a new single-component result, and action resolution to the result. All 22 `ClassicItemSystemsTest` tests passed.
- Source and final product are synchronized: `item_templates.xml` SHA-256 `8100302b6328c7a168df6dccb35d968c56a8f42d48d26a0bd60ec3b972ee5a04`; `assembly_items.xml` SHA-256 `204817496acf294473092eb21f98130e0e3f79af906d66b01ab78c63c086d8e2`; GameServer JAR SHA-256 `b2041d7c4064073b1977bdab7a27be882dbd89ec19fe43e2f8cb2a6b1c867f6e`.
- Indicators after this stage: 73,387 compatible in audited fields, 0 confirmed discrepancies, and 6,277 pending. The 229-item increase in compatibility is due to 205 components that still have another pending relationship; the `assemble` pending issue was eliminated for all 439 items.

## Stage 12 — Official Title Cards

- Evidence correction: the `cash_title` field on old cards is legacy data and does not prove the title remains usable. Official string `STR_OLD_TITLE_NOTICE_DESC` says: “a title card that can no longer be used; dismantling it with Siel's Hammer yields title emblems.” The current catalog `data/PC/client_titles.xml`, not the item's residual field, is authoritative for existence.
- The available Classic 5.0 EU version contains exactly 74 titles, IDs 408–481. Of 411 items with `cash_title`, 337 point to IDs outside this catalog; 336 of them are confirmed in `siel_hammer.xml`. Item 169611050/ID 279 is the only case outside the catalog without `can_crush` and remains pending.
- Removed all 230 legacy `titleadd` actions: 163 inherited from Live and 67 added in the first review of this stage. None of the old cards can now grant a title by double-click. The 74 current cards remain without actions until their official 408–481 templates are reconstructed.
- All 74 current cards also have `can_crush=TRUE`; this does not conflict with their normal use and only makes them eligible for dismantling. The synchronizer uses `client_titles.xml` to decide whether an ID is current and `can_crush`/`crush_name` to classify old cards.
- `player_titles.xml` still contains 300 legacy templates and was not replaced in this correction: at that point, `quest_data.xml` still had 85 grants for 67 old IDs, and persistence strictly loads old titles. Quest grants were handled in Stage 14; removing the legacy catalog remains conditional on migrating existing player records.
- The auditor now indexes separately 74 official titles, 300 legacy server templates, and 4,446 Siel's Hammer-eligible items. `cash_available_minute`, `titleadd.titleid`, and `titleadd.minutes` are evaluated as titles only for IDs present in the current official catalog.
- All 23 `ClassicItemSystemsTest` tests passed on Java 25. Regression confirms representative old cards have no `TitleAddAction` and resolve to their official Siel's Hammer tables.
- Source and final product are synchronized: `item_templates.xml` SHA-256 `cb54ecaec4863cdd581a971e38af631af97b44a63239114ee1d7758c39702f9f`; GameServer JAR remains at SHA-256 `f40839b581bd711e79fe6403822c514cb761176dd2fcf60b928b521d377ce844`.
- Indicators after the correction: 73,560 compatible in audited fields, 0 confirmed discrepancies, and 6,104 pending. The 15 end-to-end groups remain at 0/15.

## Stage 13 — Rebuilding the 74 Current Titles

- Reconstructed the 74 official titles, IDs 408–481, directly from `data/PC/client_titles.xml`. Localized name, universal race, and all 253 declared attributes are traceable to the client; no attribute is unmapped.
- Cards 169611175–169611248 received their permanent `titleadd` actions. The 336 old cards proven by Siel's Hammer remain without title actions, and case 169611050/ID 279 remains pending.
- `speedratio`, `AttackDelayratio`, `boostCastingTimeratio`, and `flyspeedratio` attributes use tenths of a percent in the current catalog. Added `StatPermilleFunction` to preserve values such as 58 = 5.8%, without rounding them to integers accepted by the legacy `rate` function.
- `CriticalDamageBoost` received its own `StatEnum` and integration into normal attack and skill critical calculations, separate from defensive fortitude statistics. Official values 2 and 8 are applied as percentage points to the critical multiplier.
- `AllAttackRatio` and `AllDefendRatio` remain expanded for PvP and PvE, according to the same proven conversion used for items and skills. Legacy percentage attributes containing `%` continue to use `rate`.
- The 300 old templates were preserved as an internal compatibility layer for persisted records. They were not restored to current cards; after Stage 14, their final removal still depends on an explicit, safe migration of existing database records and joint retirement of the six legacy conditions described below.
- Source and final product remain synchronized: `player_titles.xml` SHA-256 `bb00244eca3ccd5be193bf2e2e7af5aab70c81af6d343c91c09d7bda3595f3f8`, `item_templates.xml` SHA-256 `10d15a080e1920084b8eac6b7e6c1ef2160f251e750afcffe9a91f0432d71d1f`, and `modifiers.xsd` SHA-256 `b3581b488f1dd273d27ec930112503b726770c1c201402757c510008fc1e0013`. The auditor now indexes 74 official titles and 374 templates total, distinguishing the current and legacy layers.
- Automated regression ran all 25 `ClassicItemSystemsTest` tests and the complete 136-test GameServer suite on Java 25, with no failures. Coverage includes endpoints 408/481, current card grants, legacy card exclusion, 5.8%/3.5% precision, critical bonus, and PvP/PvE expansion. The JAR was produced in a clean checkout of this stage's commit and synchronized to the final product with SHA-256 `bb3f71240b0f147366159fc257d0673268140c8264adef8f6100be71ff333a21`.
- Indicators after this stage: 73,634 compatible in audited fields, 0 confirmed discrepancies, and 6,030 pending. The 15 end-to-end groups remain at 0/15.

## Stage 14 — Title Rewards in Quests

- Individually inventoried all 85 grants of old titles in `quest_data.xml`: 80 belonged to 73 quests absent from all three current client variants, and 5 belonged to quests 1718, 2368, 2718, 3912, and 4933.
- The five quests still present retain residual fields `light_title45`, `dark_title27`, `dark_title45`, `light_title39`, and `dark_title39` in the official file. None of these names exists among the 74 records in `data/PC/client_titles.xml`; therefore, these fields do not prove a working reward in the current client and cannot be converted to IDs 1–300.
- Removed all 85 `title` properties from the rewards without changing experience, Kinah, AP, fixed items, selectable items, or quest conditions. Source and final product were synchronized with SHA-256 `1d0238b4021e4bcfc0d694d64e8621ec13a35c9b4781a6a0475f8783760b28d4`.
- `parse_quests_50.py` now resolves titles exclusively from the current official catalog and removes any preserved reward pointing to an ID not present there. This prevents a future importer run from silently restoring legacy data.
- Full traceability, including quest, reward group, old ID, client presence, and removal reason, is in `rastreabilidade_recompensas_titulos_quests_50.csv`.
- Templates 1–300 remain loadable only to preserve titles already present in player databases. This stage does not delete persisted records or change titles displayed by existing characters.
- Six `<required_title>278</required_title>` conditions remain in legacy quests 13813, 13820, 13821, 23813, 23820, and 23821, all absent from the current client. They grant no titles and were not removed individually because removing only the condition could reopen old content; handle them together with full deactivation of those quests.
- Validation completed: `quest_data.xml` passed its XSD; the focused test passed 26/26, and the full GameServer suite passed 137/137, with no failures or errors.

## Stage 15 — Legacy Title Persistence and Compatibility

- The active database was queried read-only: there is 1 legacy record in `player_titles`, corresponding to title 101, no current records 408–481, and no active legacy or current references in `players.title_id` or `players.bonus_title_id`. No player data was modified.
- All 300 templates 1–300 now have `available="false"`; the 74 titles 408–481 remain available by default. The old layer remains loadable to preserve historical records, transfers, and rollback, but no longer represents content usable in the client.
- `SM_TITLE_INFO` action 0 now reports the count and serializes only available titles. `CM_TITLE_SET`, `CM_BONUS_TITLE`, `TitleList.addTitle`, active selection, and attribute application reject unavailable templates.
- When loading a character, active or bonus references that are not in the currently acquired list are normalized to `-1`. The current valid bonus title reapplies its attributes after equipment attributes are loaded. At login, action 1 of `SM_TITLE_INFO` now sends the visual title and persisted bonus title separately.
- Created `update_2026-09-27_classic_titles.sql` and `rollback_2026-09-27_classic_titles.sql`. The migration creates archive tables without cascades, copies old titles and selections before clearing active references, and provides explicit restoration. It was deliberately prepared but not run automatically.
- The six conditions for title 278 remain because their quests are also legacy and absent from the client. Remove them together with full quest deactivation, never in isolation.
- Source and final product data are synchronized: `player_titles.xml` SHA-256 `801a5dc05f0bc8ddda49fe4719fc7dedeac4fba969d2feaf74ddff96aab2549a`; `player_titles.xsd` SHA-256 `9844831ceb7019102317eebc05543d5769e8bfa4c874746096115a6cfc8e3092`.
- Per-component traceability is in `inventario_persistencia_titulos_50.csv`. Running the database migration and in-game validation after relog remain pending and do not change the end-to-end indicator of 0/15.
- Automated validation completed on Java 25: 27/27 focused tests, including the filtered binary `SM_TITLE_INFO` payload, and 138/138 full-suite tests, with no failures or errors. Source and product XML files also passed their XSDs.
- In-game validation showed that the JAR still installed in the product was an earlier parallel build, SHA-256 `8f58b7460e9ae065c32152ff5c8f0767505f3b2784f5923808d72ef69f591280`. Decompilation confirmed its `SM_TITLE_INFO` still called `TitleList.size()` and `getTitles()`, sending legacy record 101 along with current titles and leaving the client's collection at zero.
- The active database confirmed acquisition of the cards shown in the test: titles 408 and 481 each have one record in `player_titles`. Therefore, no items were lost and persistence did not fail; the defect was isolated to the serializer binary running in the server.
- Official capture `outros_2026-09-27_16-39-33_00001_20260927163933.pcapng` confirmed the action 0 wire format: `action C`, `reserved C`, `count H`, then for each entry `titleId D` and `expiration D`. An official sample contains six titles (455, 460, 463, 473, 474, and 476) in 58 bytes, exactly the layout implemented in source.
- The current worktree, including parallel changes already present, was rebuilt on Java 25 and integrated into the product. The JAR installed in `GameServer/libs` has SHA-256 `e2e5a00107f877023db860d4bd0103d34ed0eaaaee4370ed1b9b9e482c174e05`; decompilation of the deployed artifact confirms `availableSize()` and `getAvailableTitles()`. The previous binary was temporarily preserved as `game-server-4.8-SNAPSHOT.8f58b746.pre-title-fix.jar` for recovery.
- Regression was repeated after integration: 27/27 focused tests and 138/138 GameServer tests passed. After restarting the GameServer or logging in again with the updated JAR, the initial list should restore already-persisted titles 408 and 481; visual confirmation remains the only manual step in this incident.
- The first retest after boot revealed a second cause: `PlayerEnterWorldService` sent only action 1 of `SM_TITLE_INFO`, without action 0 to restore the persisted collection. The official capture confirms the action 1 → action 0 sequence during world entry. Login now sends both packets in that order so existing database titles 408 and 481 reappear without consuming new cards.
- The same official capture records action 1 as `01 cf01 cf01 0000 00000000`: when there is no bonus title, the third `H` is zero. The serializer was fixed to emit `0000` instead of `FFFF`, with binary regression based on this payload.
- The login correction was recorded in commit `5b1f5fcd5`. The suite passed 28/28 focused tests and 139/139 total tests. The new JAR was deployed to `GameServer/libs` with SHA-256 `ec4354383d69bcd1e364d8699e6cfce0eb232071ae2a4d09ed01e1a6ec9b88df`; the GameServer process must restart to load this version.
- Retesting with two titles isolated the final misalignment: the official 58-byte list is a 4-byte header and six 9-byte entries. Each entry is `titleId D + expiration D + flag C`; the inherited serializer lacked the flag byte. Thus, the first title was accepted, and the first byte of the second was consumed as a flag, invalidating later entries. The byte was implemented, and regression now jointly validates IDs 408 and 481, including size and exact payload end.
- Authorized capture `06_Sistemas_Novos_5.0_2026-09-27_22-01-50_00001_20260927220151.pcapng` confirmed the return/acquisition event before the list: action 6, `titleId D`, and `playerObjId D` (`06 cc010000 bb4c0f2e` for title 460). The legacy serializer wrote only one `H`; `TitleList.addTitle` now sends the correct Classic event before publishing action 0 again.
- The same capture confirmed two simultaneous Altar fusions: the request carries six materials **per fusion** and quantity 2 in the final `C`; the response carries quantity 2 and two records `grade H + itemId D + quantity Q`, even when both have the same item ID. The first reader incorrectly treated the first record's grade as a global header and omitted the grade from later records, leaving the interface stuck after rewards were delivered. Validation, consumption, and `SM_ITEM_COMPOSE_RESULT` were corrected using the complete 34 bytes, without aggregating records on the wire.
- The official request to remove the visual title is `FF FF FF FF FF FF FF FF`. `CM_TITLE_SET` converted the first `D` to `-1`, but compared it only with legacy `H 0xFFFF` and rejected removal. The handler now accepts both sentinels and passes `-1` to `TitleList.setDisplayTitle`.
- Opening bundles in batches remains pending a specific capture. In this session, the only `C_USE_ITEM` packets are the two title cards, and both have the standard 5-byte body with no quantity; there is no evidence to add a field to the handler. Client data proves the multiple-open messages exist, but the opcode, request body, and inventory-space policy must be captured before implementation.
- The entry-size correction is in commit `49607f290`; 28/28 focused tests and 139/139 total tests passed. The deployed JAR has SHA-256 `4cdcb31d0fef06d90c723771b45a971dbf0a9c85c338b89c55ecd540bd65c0ab` and requires another GameServer restart to run.

## Stage 16 — Special Cube Routing

- The audit incorrectly treated `extra_inventory` as evidence for the `expandinventory` action and `quest` as evidence for `queststart`. In the official catalog, both fields classify the storage destination: `quest` routes to the quest cube (`inventory id="2"`), and, when absent, `extra_inventory` routes to the special cube (`inventory id="1"`).
- Classified 5,498 official items with a special destination. Before the correction, 3,767 already had a positive ID, 1,678 had no `inventory` node, and 53 had `id="0"`, equivalent to normal inventory in the server flow.
- Reconstructor `rebuild_50_extra_inventory.py` inserted the 1,678 missing nodes and corrected the 53 zero IDs in canonical source and product XML files. The rule is deterministic, validates the XSD, preserves canonical element order, and stops if source and product are not initially synchronized.
- Twelve legacy templates have a positive special ID without a corresponding `quest` or `extra_inventory` in the client. They were preserved to avoid changing behavior without evidence and remain individually marked as pending in `inventario_cubo_especial_50.csv`.
- The full auditor now compares special-cube semantics directly and no longer produces 5,490 false action relationships. Results changed from 73,634 to 79,112 compatible items and from 6,030 to 552 pending items, with zero confirmed discrepancies among the 79,664 official items.
- Source and product are byte-for-byte synchronized, XSD-valid, and have SHA-256 `f2cffd21ee937958043fe3798d3b2b6367e1c1adf56e586723a541e16c379789`. A second run finished idempotently: 5,498 compatible items, zero insertions, and zero additional corrections.
- Capture `QuestBundleTIamaranta_2026-09-18...pcapng` confirms only the 5-byte `C_USE_ITEM` request and the selectable flow `C_USE_ITEM` → choice list → choice → response; it contains no batch-open quantity. Batch bundle opening remains pending a specific capture, with no speculative protocol changes.
- Automated regression loaded the real XML and validated an inserted node, a corrected `id="0"`, and a quest-cube item. All 30 `ClassicItemSystemsTest` tests and all 142 tests in the full GameServer suite passed on Java 25, with no failures, errors, or skipped tests.
