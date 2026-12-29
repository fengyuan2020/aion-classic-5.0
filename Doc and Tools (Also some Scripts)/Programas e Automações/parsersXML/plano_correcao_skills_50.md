[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/plano_correcao_skills_50.md)

# Classic 5.0 Skill Correction Plan

Canonical sources: `client_skills.xml`, `client_skill_learns.xml`, other XMLs extracted from the Classic 5.0 client, and official captures when behavior is not described in the data. No substitute values or structures inherited solely because they resemble 4.8 will be used.

## Phase 1 — Generator Safety and Deterministic Fields

Status: **completed on 2026-09-18**.

- Unknown effects are no longer converted to `PHYSICAL_ATTACK/ADD/10`.
- The generator no longer uses NPC `200000`, a duration, or a generic value to fill in stubs.
- Clones from earlier grades are accepted only when all official effects have a confirmed translation.
- `StatBoost` distinguishes the fixed contribution in R2 from the percentage contribution in R4.
- `StatUp` and `StatDown` handle R13/R6 and R14/R7 separately.
- `ShapeChange` is no longer treated as equivalent to `Polymorph`.
- Four official `DispelDebuffPhysical` effects were restored.
- Weapon, off-hand, and movement restrictions were synchronized for player skills, including `GAUNTLET`, `DIMENSIONSWORD`, and `RUNESWORD`.

Completion criteria: valid XML, idempotent execution, synchronized source and product, and passing regression tests.

## Phase 2 — Effects Already Supported by the Engine

Status: **completed on 2026-09-18 for fields with confirmed translations**.

- `AlwaysResist`, `Dispel`, `StatUp`, `Reflector`, and `DeboostHealAmount` were completed using explicit client fields.
- Target slot, dispel category, target-slot level, and `nameId` were synchronized from the official XMLs.
- `TargetLock` was implemented as a dedicated mechanic for `RB_Isolation_G1`: it maintains the caster/target link, applies the three official damage modifiers, ends outside the official range, and activates/removes visual skill 9638 on the caster.
- The normalizer is idempotent, with a valid XSD and regression tests.

## Phase 3 — Special 5.0 Mechanics

Status: **in progress**.

- `StatSynergy` was implemented in the engine and applied to the seven Soul Reaper passives present in the player tree.
- Soul Reaper learning `Blending` was separated from Luminess's musical effect: six combined passives are granted/removed according to the official prerequisite combinations.
- `stack_level`-based `Blending` was implemented from the official table: all five `Blade Assault` grades share the counter and trigger skill 9639 on the second stack. Five internal templates with the legacy marker were also converted to their official combinations.
- Validate `Blade Assault` stacking in-game and run a regression check for Luminess's musical Blending.
- `FlyBoost`, `RadarAngle`, and `Control` were registered as distinct types. `FlyBoost` now only enables the Quick Glide measured in the official client; `RadarAngle` preserves its 180/240/300/360 degrees; and `Control` replaces the false `Deform` with model 200000 before the official visual `Deform`.
- Validate Quick Glide, radar expansion, and the three Frenzy skills (`Control`) in-game.
- The 453 `ShapeChange` effects with confirmed official models were separated from the old `Polymorph`/`Deform` aliases, preserving existing models and restrictions.
- `Provoker` now receives the actual defensive result of the attack. `Boost evasivo I`, its higher-grade version, and `Defesa confiante I` now trigger only on `DodgeHit`/`ParryHit`, as in the client.
- `Sleep I` uses the official model-less `Deform`: it applies only the abnormal state and does not end a visual transformation that is already active.
- Validate `TargetLock` in-game: damage to the marked target, protection from third parties, penalty against other targets, and termination beyond 30 m.
- Implement `Utility` or replace the type only after its official semantics have been demonstrated.
- Continue reviewing internal-content/NPC `Polymorph` entries, which are not part of the player tree.

## Phase 4 — Skill Tree, Motions, and Functional Validation

Status: **pending**.

- Review the 33 skills with divergent learning policies without assuming that the current generator correctly translates every class.
- Import existing motions and identify assets that are actually missing.
- Validate in-game by class: cost, weapon, movement, damage, duration, dispel, chain, passives, and special effects.
- Compare ambiguous behavior with PCAPs and Game.dll, documenting the evidence used.

## Order by Impact

1. Missing effects already supported by the engine.
2. `StatSynergy` for the Soul Reaper passives.
3. Validate `Blade Assault` stack-based `Blending` and regression-test Luminess's musical Blending.
4. Types without JAXB registration and empty Java classes (`FlyBoost`, `Control`, `RadarAngle`, and `Utility`).
5. Skill tree and motions.
