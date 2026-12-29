[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/auditoria_arquitetura_skills_50.md)

# Initial Architectural Audit — Aion Classic 5.0 EU Skills

## Scope and Status

This is the general audit required before changing game rules. It covers execution, learning, stigmas, items, NPCs, packets, persistence, tests, and the available official sources.

No claim of 100% functional compatibility is made. The reproducible inventory is in `matriz_rastreabilidade_skills_50.csv`; details by ID and source are in `auditoria_skills_50_completa.json`.

## Sources Reviewed

- Extracted client: `data/skills/client_skills.xml`, `special` and `special2` overlays, learning files, and items.
- Emulator: templates, skill tree, items, NPC skills, Java services, effects, properties, packets, and DAOs.
- Authorized captures: 68 official PCAPs already in the project; 66 gameplay sessions containing `S_KEY` were decoded into 53 files.
- Git history: Skill migrations and fixes from September 14–24, 2026 were located. The history contains relevant fixes, but does not replace official evidence or regression testing.

Material source limitation: no capture contains traffic on port 2106. Therefore, the PCAPs cannot reveal the official `SM_SERVER_LIST` or prove whether the Classic EU server selects the base, `special`, or `special2`.

## Consolidated Inventory

| Measure | Total |
|---|---:|
| IDs in the client/emulator union | 12,140 |
| IDs in the base client | 12,114 |
| Emulator templates | 12,139 |
| Official IDs missing from the emulator | 1 (`50068`) |
| Templates without a definition in the base client | 26 |
| Skills in the player skill tree | 3,969 |
| Skills referenced by NPCs | 2,769 |
| Skills observed in client casts in the PCAPs | 184 |
| Skills observed in server casts in the PCAPs | 347 |
| Skills that differ between client variants | 241 |
| Skills changed specifically by `special2` | 234 |
| Item references still unresolved in the main namespace | 218 |

Categories overlap. The matrix marks active and passive skills, buffs, debuffs, transformations, stigmas, item/equipment skills, NPC/boss skills, and special skills.

## Client Variant Gate

The legacy report used only `data/skills/client_skills.xml`. That is insufficient for the extracted Classic 5.0 client:

- `special2/client_skills.xml` changes 234 Skills and 864 fields;
- 222 of those Skills appear in the player skill tree;
- there are 111 changes to `pve_damage_ratio` and 38 changes to `pvp_damage_ratio`;
- the server model represents `pvp_damage`, but has no equivalent field for `pve_damage_ratio`;
- all 38 divergent PvP ratios currently match the base, not `special2`.

The emulator's `SM_SERVER_LIST.java` sends `0x00000401` (Classic + visible), but the relationship between that bit and the overlay directories has not been proven by an official capture or sufficient binary analysis. Until that is proven, none of the 234 Skills should be automatically changed to `special2`.

## Full Execution Flow

1. `CM_CASTSPELL` reads the ID, level, target type, object/coordinates, and impact time.
2. `PlayerController.useSkill` validates knowledge and context, then creates the execution.
3. `Skill.canUseSkill` validates state, resources, target, range, and conditions.
4. `Skill.useSkill` calculates cast/animation, changes state, and sends `SM_CASTSPELL`.
5. `Skill.endCast` revalidates target/range, consumes resources, creates effects, calculates resistance/conflict, applies cooldown, and fires chains.
6. `Effect.applyEffect` and `EffectController` apply damage, healing, abnormal states, stacking, replacement, and termination.
7. `SM_CASTSPELL_RESULT`, `SM_ABNORMAL_EFFECT`, and related packets synchronize the client.
8. `PlayerSkillListDAO`, `PlayerEffectsDAO`, and `PlayerCooldownsDAO` persist learning, eligible effects, and long cooldowns.

## Priority Architectural Findings

### P0 — Official Source Identity

- Overlay selection has not been proven.
- The 661 non-neutral `pve_damage_ratio` values found in the base have no explicit representation in `SkillTemplate`/`XSD`. It has not been demonstrated whether they were incorporated into effect coefficients.
- The client contains inconsistent spelling and capitalization in enums and effects; normalization must preserve semantics rather than only compare text.

### P0 — Template Coverage and Quality

- One official ID has no template: `50068` (`action_pet_pc_doping3`). In all three official variants, this entry contains only an ID, name, text, and icon; it declares no activation, type, subtype, target, cost, timing, or effects. A full name search found no other official definition or code occurrence. It was reasonably classified as a pending, non-executable client action without a template; creating a template would require inventing fields.
- 26 templates do not exist in the official base: `418`, `459`, `460`, `854`, `993`, `1120`, `1129`, `1264`, `1266`, `1514`, `2075`, `2381`–`2388`, `8397`, `21922`–`21927`.
- 31 Skills use official types with no registered engine mapping; 3 still use types whose Java class is empty (`Activate_Enslave` and `Dummy`). The 3 gathering Skills `2521`–`2523` left that list after `UtilityEffect` began applying the buff cycle and modifiers already declared in XML.
- Official range and target-selection fields were synchronized across 8,349 templates; differences remain in slots, effects, and other subsystems that the matrix does not label as errors without evidence.

### P0 — Missing Skill Tests

- The audit found `maven.test.skip=true`; in this phase the default was changed to `false`, so `mvn test` runs the suite without special flags.
- With the corrected configuration, `mvn test` passes 113 tests on Java 25.
- Six structural Skill tests were added in this phase: ID uniqueness/coverage, player/NPC references, effect tags in the XSD, byte-for-byte source/product synchronization, a guarantee that `UtilityEffect` uses the buff lifecycle, and a check preventing references to messages absent from the Skill engine.
- There is still no behavioral test for a Skill/effect/stigma. The current success does not validate combat.

### P1 — Target Selection and Protocol

- `CM_CASTSPELL` reads `targetObjectId`, but does not pass it to `PlayerController.useSkill`; execution uses the target currently selected in the player's state.
- This may be correct for the protocol, but must be compared against rapid target changes, targets outside line of sight, and types 3/4 in the PCAPs before being retained.
- Cast/result packets already contain several proven 5.0 adaptations, but some fields and hardcoded rules remain unknown.
- The range warning used the nonexistent legacy ID `1402920`, a direct cause of `???`; it was replaced by the official Classic ID `1300022` (`STR_SKILL_TOO_FAR`). After the fix, no direct call in the Skill engine references a message absent from the official client.
- The `add_wpn_range` validation incorrectly replaced longer base ranges with weapon range (for example, 15 m became approximately 2 m). The rule was restored to add base range and weapon range, and distance/target/area-shape fields were reconstructed from the 5.0 client.

### P1 — Defense and Resistance

- The common path checks evasion or magic resistance in `EffectTemplate`, reduces damage through physical/magical and elemental defense in `AttackUtil`/`StatFunctions`, applies PvP/PvE defensive ratios, and then applies shields.
- The focused audit listed 38 Skills with `NoReduce` damage, 3 proc stacks with hardcoded fixed damage, 31 delayed-damage Skills that ignore shields, and 287 magical Skills with an elementless effect that require individual review of the conversion.
- 83 divergences were found where the server declares or forces `noresist` while the official effect field is `0`; 46 target `Enemy`. They were not changed automatically because secondary effects may inherit the first effect's hit result, which depends on server logic not proven by the isolated XML.
- The detailed bypass matrix is in `auditoria_mensagens_defesa_skills_50.json`; no case was treated as an error based only on the effect name.

### P1 — Temporary and Persistent Skills

- `PlayerSkillList` keeps permanent and temporary Skills in the same map by ID.
- A temporary Skill can raise an existing permanent entry without recording the temporary source.
- Removal always marks the entry `DELETED`; this requires tests for equipping/removing a stigma or item when the same ID was already learned from another source.
- Grant source must be traceable so removing one source cannot delete another still-valid source.

### P1 — Stacking, Conflict, and Independent Buffs

- `EffectController` indexes effects by the template's `stack`. Two independent effects with the same stack collide by design.
- Exceptions exist for `conflict_id`, `effectId`, dispel categories, and hardcoded IDs.
- The requirement not to merge distinct buffs depends on both correct XML and controller coexistence tests.
- Tests should cover simultaneous application, refresh, replacement by level, partial dispel, toggle/chant, death, and relog.

### P1 — Persistence

- Effects and cooldowns with 28 seconds or less remaining are not persisted.
- The rule may be correct, but is not tied to Classic 5.0 evidence in the code and needs boundary tests (27.999/28.000/28.001 ms).
- Effect loading restores the skill, level, time, and `force_type`; the audit still needs to prove behavior across death, character switching, and expired-effect cleanup.

### P1 — NPCs and Bosses

- The audit found `NpcSkillList` removing any Skill without a template from the `List` loaded by `DataManager` while constructing an instance. This global mutation was removed in this phase; an invalid reference is now ignored for that instance and logged.
- NPC/boss definitions are predominantly server-side; `client_npcs.xml` does not provide a complete list of combat Skills.
- Phases, priorities, probability, cooldown, target, and triggered spawns must be validated using PCAPs and AI scripts, not only `client_skills.xml`.

### P2 — 4.8 Legacy and Hardcoding

- The charge/cast rule includes a 4.8 comment and web source; this is not definitive evidence for Classic 5.0 EU.
- The effect controller contains IDs specific to conflicts/cooldowns, removal, and Avatar.
- TODOs remain for resistance, control, transformation, movement, hate, range, flight, and special effects.
- The Maven/JAR name still uses `4.8-SNAPSHOT`; this does not prove 4.8 behavior, but makes artifact tracking harder and should be handled separately from game rules.

## Legacy Component Classification

| Classification | Treatment in This Reconstruction |
|---|---|
| Compatible with Classic 5.0 | Preserve only after testing and recording the source |
| Partially compatible | Isolate the difference, adapt XML/Java, and test dependencies |
| Exclusive to Live 4.8 | Remove only with evidence and consumer analysis |
| Not present in the emulator | Implement only with sufficient official parameters |
| Insufficient evidence | Keep pending and visible in the matrix |

## Changes Implemented and Verified in This Phase

| Scope | Evidence | Change | Verification |
|---|---|---|---|
| Full inventory | Base/`special`/`special2` client, emulator data, and 68 authorized PCAPs | Reproducible generator, detailed JSON, and CSV matrix with 12,140 IDs | Full regeneration without silently discarding IDs |
| NPC Skills | `NpcSkillList` and the shared `DataManager` list | An invalid reference no longer removes the loaded definition globally; it is ignored only for that instance | Java 25 compilation and Maven suite |
| Skills `2521`–`2523` | Official `Utility` types, Skill tree, and modifiers already in XML | `UtilityEffect` now inherits the `BufEffect` lifecycle, registering and removing the three declared modifiers | Dedicated structural test and Maven suite |
| Out-of-range Skill message | Official client: `STR_SKILL_TOO_FAR`, ID `1300022`; legacy ID `1402920` is absent | Replaced legacy send in `FirstTargetRangeProperty` | Test cross-checks every Skill-engine call against `client_strings_msg.xml` |
| Range and target selection | Client's `first_target_valid_distance`, `add_wpn_range`, `revision_distance`, `target_range`, and `target_range_opt1..4` | Synchronized 8,349 templates; fixed weapon-range formula | Idempotent auditor, static test of 12,114 Skills, and unit tests for range addition |
| Test execution | `maven.test.skip=true` in the root POM | Tests enabled by default | `mvn test`: 113 tests, 0 failures, 0 errors, 0 skipped |
| Final product | JAR rebuilt from tested code | GameServer JAR synchronized | Identical SHA-256 between `target` and final product |

This table records only what was actually changed. It does not promote other Skills to compatible or turn static differences into confirmed bugs.

## Dependency- and Priority-Based Plan

### Phase 0 — Evidence Foundation

1. Prove whether the official client selects `base`/`special`/`special2` (authorized login capture or verifiable loader analysis).
2. Make the auditor part of validation and prevent IDs from silently disappearing.
3. Add XML/JAXB invariant tests: unique IDs, existing references, unique effect slots, registered Java classes, and synchronized source/product.

### Phase 1 — Engine Before Values

1. Test and fix provenance for temporary/permanent Skills.
2. Test independent stacking, conflict, dispel, toggle/chant, and persistence.
3. Resolve empty Java effects and unrepresented types without inventing fallbacks.
4. Define a proven representation for PvE ratio or document where the coefficient has already been incorporated.

### Phase 2 — Player Skills

1. Group by class and progression, starting with Skills observed in PCAPs.
2. For each group, check template, cost, target, range, cast, cooldown, chain, effects, packets, death/relog/interruption.
3. Audit passives and weapon requirements before active Skills that depend on those attributes.

### Phase 3 — Buffs, Debuffs, and Transformations

1. Validate duration, stack, priority, replacement, dispel, immunity, and persistence.
2. Validate appearance, tribe, stats, speed, and Skill restrictions during transformation.
3. Run coexistence scenarios for distinct buffs and equipment switching.

### Phase 4 — Stigmas, Items, and Equipment

1. Resolve the 218 pending namespace references.
2. Test slots, prerequisites, shards, enchanting, equip/removal, and multiple sources of the same ID.
3. Validate procs, godstones, item Skills, and weapon restrictions against existing PCAPs.

### Phase 5 — NPCs and Bosses

1. ~~Remove shared-data mutation while loading NPC Skills.~~ Completed and covered by the invariant requiring resolved references in current data.
2. Inventory each NPC/boss reference, AI, phase, and condition.
3. Prioritize the 347 IDs observed on the server and keep others classified as unvalidated static data.

### Phase 6 — Regression and Final Product

1. Test relog, character/equipment switching, death, resurrection, interruption, concurrency, and expiration.
2. Compare wire format against PCAPs for covered cases.
3. Synchronize source/product and verify by hash.
4. Only then promote individual Skills from pending to validated.

## Operational Completion Criterion

A Skill is considered validated only when the matrix contains: official source, template, Java execution path, effects, learning/use source, relevant automated tests, and expected result. Skills without PCAPs may be statically validated only for fields defined by the client; server-exclusive behavior remains pending.

As long as any ID lacks a template, effect representation, required test, or sufficient evidence, a claim of 100% compatibility remains prohibited.

---