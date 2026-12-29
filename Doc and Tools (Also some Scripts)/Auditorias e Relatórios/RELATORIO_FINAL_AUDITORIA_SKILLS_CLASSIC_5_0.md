[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/RELATORIO_FINAL_AUDITORIA_SKILLS_CLASSIC_5_0.md)

# Final Report — Complete Technical Audit of Classes and Skills (Aion Classic 5.0)

> [!IMPORTANT]
> **Scope and Validation Honesty:** All Java engine, XSD, and XML fixes (`skill_templates.xml`, `skill_tree.xml`, `motion_times.xml`, `skill_boosters.xml`, `static_data.xml`), 15 individual technical inventories, and 7 new JUnit suites were compiled, run, and validated on **Java 25** across all three servers (`GameForge`, `Remake`, and `Battle Royale`), with synchronization verified by **SHA-256** under `Emulador Compilado - Compiled Emulator (For Use)/`.
> - **Current status:** `APPROVED — STATIC/UNIT` (XSD + JAXB + JUnit + adversarial Elephant Goldfish review + SHA-256 parity).
> - **Live combat validation (client connected to server):** `PENDING LIVE VALIDATION` (not run in this automated session).

---

## 1. Executive Summary and Consolidated Metrics

The audit covered **100% of the 14 playable classes** in Aion Classic 5.0 (13 official classes + the custom `BARD` class ported from Live 5.8) and all shared skills (`ALL_SHARED`). The reference source was decoded data from the official Classic 5.0 client (`BASE` profile, confirmed by REA/Ghidra reverse engineering of `Game.dll`), plus the functional 4.8 implementation / `bard_skills_58.py` pipeline for `BARD`.

| Class | Class ID | Technical Inventory | Total | Passives | Actives | Chains / Charges | Java-specific | Fixed | Already Compliant | New Java Handlers / Extensions |
| :--- | :---: | :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **GLADIATOR** (incl. `WARRIOR` base) | `1` | `Auditoria_Skills_Classic_5_0/GLADIATOR.md` | `379` | `72` | `307` | `127` | `79` | `147` | `232` | `20` |
| **TEMPLAR** (incl. `WARRIOR` base) | `2` | `Auditoria_Skills_Classic_5_0/TEMPLAR.md` | `337` | `48` | `289` | `85` | `63` | `133` | `204` | `43` |
| **ASSASSIN** (incl. `SCOUT` base) | `4` | `Auditoria_Skills_Classic_5_0/ASSASSIN.md` | `386` | `60` | `326` | `127` | `165` | `174` | `212` | `7` |
| **RANGER** (incl. `SCOUT` base) | `5` | `Auditoria_Skills_Classic_5_0/RANGER.md` | `344` | `37` | `307` | `50` | `111` | `138` | `206` | `47` |
| **SORCERER** (incl. `MAGE` base) | `7` | `Auditoria_Skills_Classic_5_0/SORCERER.md` | `307` | `32` | `275` | `44` | `64` | `134` | `173` | `41` |
| **SPIRIT_MASTER** (incl. `MAGE` base) | `8` | `Auditoria_Skills_Classic_5_0/SPIRIT_MASTER.md` | `343` | `32` | `311` | `49` | `165` | `113` | `230` | `31` |
| **CLERIC** (incl. `PRIEST` base) | `10` | `Auditoria_Skills_Classic_5_0/CLERIC.md` | `326` | `34` | `292` | `46` | `96` | `96` | `230` | `13` |
| **CHANTER** (incl. `PRIEST` base) | `11` | `Auditoria_Skills_Classic_5_0/CHANTER.md` | `350` | `31` | `319` | `51` | `106` | `120` | `230` | `52` |
| **REVENANT** (incl. `MONK` base) | `13` | `Auditoria_Skills_Classic_5_0/REVENANT.md` | `248` | `14` | `234` | `70` | `46` | `179` | `69` | `123` |
| **BRAWLER** (incl. `STRIKER` base) | `16` | `Auditoria_Skills_Classic_5_0/BRAWLER.md` | `374` | `54` | `320` | `120` | `75` | `293` | `81` | `158` |
| **LUMINESS** (incl. `ORCHESTRATOR` base) | `19` | `Auditoria_Skills_Classic_5_0/LUMINESS.md` | `270` | `62` | `208` | `25` | `66` | `206` | `64` | `130` |
| **PHOENIX** (incl. `ENGINEER` base) | `22` | `Auditoria_Skills_Classic_5_0/PHOENIX.md` | `144` | `31` | `113` | `51` | `58` | `76` | `68` | `11` |
| **SOUL_REAPER** (incl. `REAPER` base) | `25` | `Auditoria_Skills_Classic_5_0/SOUL_REAPER.md` | `141` | `43` | `98` | `13` | `85` | `91` | `50` | `33` |
| **ALL_SHARED** (`ALL < 10000`) | `26` | `Auditoria_Skills_Classic_5_0/ALL_SHARED.md` | `120` | `69` | `51` | `0` | `6` | `36` | `84` | `0` |
| **BARD** (custom Live 5.8, `ARTIST` base) | `20` | `Auditoria_Skills_Classic_5_0/BARD.md` | `422` | `25` | `397` | `198` | `124` | `367` | `55` | `0` |
| **TOTAL (inventoried entries)** | — | **15 `.md` files (31 fields/skill)** | **4,491** | **644** | **3,847** | **1,056** | **1,309** | **2,303** | **2,188** | **709** |

> *Note:* The total of inventoried entries (`4,491`) includes base skills inherited by two specializations in the same lineage (for example, `WARRIOR` base in `GLADIATOR` and `TEMPLAR`; `SCOUT` base in `ASSASSIN` and `RANGER`; `MAGE` base in `SORCERER` and `SPIRIT_MASTER`; `PRIEST` base in `CLERIC` and `CHANTER`) so each class inventory is fully self-contained.

---

## 2. Reverse-Engineering Evidence (REA / Ghidra)

1. **Official Classic 5.0 client profile:** Binary analysis confirmed that the European Classic 5.0 client uses the `BASE` set (`g_ServerType = 1`).
2. **Exact `EnchantAddDmg` formula (`Game.dll` `0x18066eb10..0x18066eceb` and `0x180fe7268`):** Proved that the additional equipment-enchant bonus per level follows `EnchantSynergyService.getEffectiveEnchantSum(player) * enchantAddDmg`, implemented deterministically in `AttackUtil.java` and `EnchantSynergyService.java`.

---

## 3. Main Fixes Implemented (Java Engine, XSD, and Static Data)

### 3.1. Core SkillEngine, Motions, and New Java Systems

- **New `SkillBooster` system (static XML/XSD, no hardcoded tables):**
  - Created `data/static_data/skills/skill_boosters.xml` (all 153 official `RB_*` rules from the Classic 5.0 client), `data/static_data/skills/skill_boosters.xsd`, `SkillBoosterTemplate.java`, `SkillBoosterData.java` (with an `O(1)` array index and no autoboxing in the combat hot path), and `SkillBoosterService.java` (using `CalculationType.DISPLAY` to avoid RNG-induced desynchronization).
  - Integrated into `AttackUtil`, `AbstractHealEffect`, `Skill`, `Player`, `Effect`, `ProvokerEffect`, `SkillLauncherEffect`, `FirstTargetRangeProperty`, `TargetRangeProperty`, `MaxCountProperty`, `Properties`, and `ChainCondition`.
- **New Java effect handlers:**
  - `BlinkAtkEffect.java` (`LU_BackAttack_G1..G6`; 15 m teleport without a spurious physical hit, with an anti-multi-teleport AoE guard and synchronization in `PlayerMoveController`).
  - `MpAtkDrainInstantEffect.java` and `ProcMpAtkDrainInstantEffect.java` (`RB_SoulDevour_G1..G5`, `4439`, `9637`).
- **Critical Java engine fixes:**
  - **`DispelEffect.java` & `EffectController.java`:** Fixed a global bug where `count` defaulted to `0`, preventing 150+ `<dispel>` skills (including `8674 ALL_StunLike_G1_Dispel`, `1463 WI_DimensionDoor_G1`, `22202 BA_SONGOFDIMENSIONDOOR_G1`, etc.) from removing any effect. Added `isDispellable` and `DispelCategoryType.NEVER` protection (preserving stun/shock breaks), propagated remaining `count` across multiple `<effecttype>`/`<slottype>` entries, added `EFFECTIDRANGE` boundary checks and JAXB annotations.
  - **`CreatureController.java`, `Effect.java` & `ProvokerEffect.java`:** Deliver `AttackStatus.BLOCK` and `AttackStatus.RESIST` notifications (including fully resisted spells in `Effect.applyEffect()`) so `HitType.BLOCKHIT`, `RESISTHIT`, `BLOCK_OR_RESIST` and `PARRY_OR_RESIST` trigger correctly; fixed the buff carrier target and null-safety in `ProvokerEffect`.
  - **`StatSynergyFunction.java` & `StatSynergyEffect.java`:** Fixed a stat leak, replaced random `getMainHandPAttack()` with `CalculationType.DISPLAY`, and added a `ThreadLocal` guard against cyclic recursion.
  - **`OneTimeBoostHealEffect.java`:** Implemented finite charge consumption (5/6 for `PR_HealLife_G1`/`G2`) with `AtomicInteger`, filtering only actual HP-heal effects and delaying cast HoTs (`HealEffect`) until after `hitTime`.
  - **`MpUseAction.java`:** Fixed broken integer-division formula `value / (100 / changeMpPercent)` (which caused inaccuracy and division by zero) and added long arithmetic to protect `ratio` from overflow.
  - **`CreatureLifeStats.java` & `AbstractHealEffect.java`:** `AbnormalState.CURSE` now blocks MP regeneration/healing (mirroring `DISEASE` on HP and implementing `EL_EnervationCurse`) in a thread-safe, overflow-safe way.
  - **`DelayedSpellAttackInstantEffect.java`, `DelayedSkillEffect.java` & `SkillEngine.java`:** Fixed integer division `Knowledge / 100` -> `/ 100f`, added dead/despawned target guard, live target-coordinate fallback, and null-safety in `applyEffectsDirectly`.
  - **`MpAtkDrainInstantEffect.java` & `MpAttackInstantEffect.java`:** Applied `delta` through `calculateBaseValue`, moved `setReserveds` to after `calculate(...)` (preventing phantom MP damage when resisted/dodged), and calculated exact drained MP (`before - after`).
  - **`Player.java`, `ChainSkills.java`, `ChainCondition.java` & `Skill.java`:** Thread-safe synchronization in `ChainSkills`; fixed multicast cooldown bypass (`Self_Chain_Count` / `time == 0` / independent `_1TH` reset); added multi-status `counter_skill` + `counter_time`, `ultra_skill` / `ultra_damage_boost`, `pve_damage`, `target_valid_hppercent`, `glide_only` (`PlayerRestrictions`), and safe decoupling of `firstTargetDieObserver` through `firstTargetDieObserverOwner`.
  - **`MotionTime.java`, `motion_times.xml` & `WeaponTypeWrapper.java`:** Added `2blade`, `gauntlet`, `dimensionsword`, `runesword` and 91 blocks / 2,198 entries in `motion_times.xml` (0 missing player motions); fixed fallback in `MotionTime.getTimesFor` loop; normalized `GUN_1H -> GUN`.
  - **`SkillTreeData.java`, `SkillLearnTemplate.java`, `Effects.java` & `MoveLocationEffect.java`:** Removed `PlayerClass.ALL` duplication (26x), added null-safety + `.trim()` for `blendingSources`, set `MOVELOCATION` to `ALWAYS_NO_RESIST`, and fixed AoE teleport destination per target.

### 3.2. XML Corrections by Class Group and Cross-Class Sweep

- **Warrior (`GLADIATOR` / `TEMPLAR`):** Synchronized 233 skills in `skill_templates.xml` (`pve_damage`, `enchant_add_dmg`, counters, Classic 5.0 damage/durations); fixed `8770 FI_COUNTERCHAIN_G1_PROC` `ATTACK_SPEED` sign (`+10% -> -10%`); filled `<dispel>` for `2558 KN_PURIFYWING_UP_G1`.
- **Scout (`ASSASSIN` / `RANGER`):** Fixed 266 skills (migrated 12 `Slayer`/`Werewolf Form` entries from `<deform>` to `<polymorph type="PC">`; removed spurious `ATTACK_SPEED` from `2531`/`3005` and fixed `3005 MAXHP 400 -> 2500`; changed `3792 RA_STEELARROW_G1` `PARRY +300 -> -300`; filled `<dispel>` for `2599/3780/3950/3956/4295/8833/8834`).
- **Mage (`SORCERER` / `SPIRIT_MASTER`):** Fixed 204 skills (`WI_WindCutter`, `WI_IllusionDance`, `WI_Sleep_G1`, `WI_TurnedMirror`/`8771`, `WI_IcyShield`/`8590`, inverted `EL_Enfeeblement` sign `+50 -> -50`, `EL_EnervationCurse` 20s + `HEAL_BOOST -700`, `EL_ElementTransfer`, `EL_ConnectBoost`, `3781` `<dispel>`, `3801` `MAGIC_SKILL_BOOST_RESIST +200 -> -200`, `1760..1787` `ATTACK_SPEED PERCENT -10`).
- **Priest (`CLERIC` / `CHANTER`):** Critical `skill_tree.xml` fix (removed 1,576 illegal Cleric lines from `CHANTER` and isolated `PRIEST` base with its 17 official skills); fixed 176 skills (`PR_BlessedShield`, `PR_HealLife_G2`, `PR_MemoryBlur`/`8796`, `PR_Stigma_Suggestion`/`8849`, `PR_Meditation`, `PR_RapidRegeneration_AD_G1`/`9177`, `CH_ParryFocus`, `CH_ParryingStrike`, `CH_SteelStance`, `CH_SlowCrash`, `CH_SoaredRock`, `CH_Providence`, `CH_Control_G1`, `3094 CH_POWERVITALITY_G2` `<dispel>`, `8594`, `8797`, `8828`, `9126`).
- **Classic 3.0–5.0 (`REVENANT`, `BRAWLER`, `LUMINESS`, `PHOENIX`, `SOUL_REAPER`) & `ALL_SHARED`:** Fixed 865+ skills (restored motions/weapons, `TH_ElectricStrike`, `MO_Elec`, `TH_ElectricThrow`, `BM_Control_G1`, `ST_Pparry`, `ST_BANG_*`/`3814`/`3841`/`4505` `<dispel>`, `LU_BackAttack` `<blinkatk>` + `9025`, `9023`/`9024` cast speed, negative `MAGIC_SKILL_BOOST_RESIST` sign for `3239..3244/3751/9009..9022`, 22 `<dispel>` entries for `GU_VASSBLASTER`/`GU_SOULBREAKCANNON`, all `Soul Reaper` skills/passives/blending/procs, 12 `ALL_GlideATK_*`, `1968`/`4237`, `4273`, `8844` `SPEED/FLY_SPEED -60%`, and negative sign on 25 Chain armor procs `8885..9210`).
- **Custom `BARD` (`22000..22742` + 29 shared):** Added `<weapon weapon="HARP"/>` to 366 active/charge/toggle skills + `8217`; filled `<dispel>` for `22202 BA_SONGOFDIMENSIONDOOR_G1` (`ROOT`/`SNARE`); fixed inverted `MAGIC_SKILL_BOOST_RESIST` sign for `22220..22225` and `22338..22345`; added `PARALYZE_RESISTANCE` to `22286..22291`; added `STAGGER_RESISTANCE` to `22292..22297`; set `pvp_damage="65"` on `22269..22277`; added Balaur modifiers to `22347..22358` (`GCHIEF_DRAGON`, `DRAKAN`, `LIZARDMAN`, `NAGA`); set `resistchance="10"` on `22197`.
  - *Transparent open issue recorded in `BARD.md`:* `BA_SONGOFWIND_G1..G7` (`22041..22047`) and `BA_SONGOFWARMTH_G1..G6` (`22157..22162`) had group sub-buffs (`BA_N_SONGOFWIND_ADDEFFECT` / `BA_N_SONGOFWARMTH_ADDEFFECT`) in the 4.8 reference that are absent from the 5.0 client PAKs (not imported by `bard_skills_58.py`); no fictitious ID was injected on the server, avoiding client desynchronization.

---

## 4. Elephant Goldfish Adversarial Review

Three adversarial reviewers in isolated contexts (`egm-codebase-details`, `egm-design`, `egm-implementation-readiness`) audited the Java code, XSD/XML, and the 15 `.md` inventories for `game-server-gameforge`. All real Blockers and Majors they reported were fixed and revalidated before propagation:

- Deterministic `PHYSICAL_ATTACK` (`CalculationType.DISPLAY`) in `SkillBoosterService` and `StatSynergyFunction` (+ anti-recursion guard).
- Closed cooldown-bypass and concurrency gaps in `Player.isSkillDisabled`, `ChainCondition`, `ChainSkills`, and `Skill.endCast`.
- `isDispellable` / `DispelCategoryType.NEVER` protection, `EFFECTIDRANGE` limits, remaining `count` propagation, and JAXB annotations in `DispelEffect` / `EffectController`.
- Delivery of `AttackStatus.BLOCK` / `RESIST` in `CreatureController` / `Effect` and buff-carrier correction/null-safety in `ProvokerEffect`.
- Fixed pre-resist `setReserveds` in `MpAtkDrainInstantEffect` / `MpAttackInstantEffect`, integer division `Knowledge / 100f` in `DelayedSpellAttackInstantEffect`, fallback in `MotionTime.getTimesFor` loop, `OneTimeBoostHealEffect` with cast HoTs and `AtomicInteger`, AoE guard + `PlayerMoveController` in `BlinkAtkEffect`, live coordinates in `DelayedSkillEffect`, and `.md` inventory cleanup (`ultra_damage_boost` and `BARD.md` text).

---

## 5. Controlled Propagation (GameForge -> Remake -> Battle Royale), Java 25 Builds, and SHA-256 Parity

The required order (`GameForge` -> `Remake` -> `Battle Royale`) was followed strictly, using a three-way comparison (`HEAD` GameForge vs. destination) before any write:

| Phase | Server | Propagation Strategy | JUnit Tests (Java 25) | Packaged and Synchronized JAR (`Emulador Compilado - Compiled Emulator (For Use)/`) | SHA-256 Parity (JAR + 8 `static_data` files) |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **1** | `game-server-gameforge` | Reference implementation (51 modified + 15 new) | **240 run, 0 failures, 0 errors** (4 pre-existing skipped) | `Emulador Compilado - Compiled Emulator (For Use)/GameServer-GameForge/libs/game-server-LostAcademyGroup.jar` | **9/9 OK** |
| **2** | `game-server-remake` | Three-way comparison proved 51/51 base files identical (0 Remake conflicts) + 15 new | **236 run, 0 failures, 0 errors** (4 pre-existing skipped) | `Emulador Compilado - Compiled Emulator (For Use)/GameServer-Remake/libs/game-server-remake-LostAcademyGroup.jar` | **9/9 OK** |
| **3** | `game-server-battleroyale` | Three-way comparison: 41 identical base files + 15 copied new files; 10 BR-custom files surgically merged (`QuestEngine` kept absent from `Skill.java`, `br.combat.DamageCalculator` retained in `StatFunctions.java`, reduced `static_data.xml/.xsd` and `DataManager`/`StaticData` preserved, and compact `skill_tree.xml` `minLevel=1` retained after removing only 253 illegal Cleric lines in Chanter / 292 in Priest and restoring base passive 6) | **219 run, 0 failures, 0 errors** (`-Dtest=!NpcAttackReplayTest`, 3 pre-existing skipped, `BrAuditRegressionTest` OK) | `Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/libs/game-server-battleroyale-LostAcademyGroup.jar` | **9/9 OK** |

### New JUnit Suites Added to All 3 Servers

- `test/com/aionemu/gameserver/skillengine/CoreSkillEngineAuditTest.java`
- `test/com/aionemu/gameserver/skillengine/WarriorSkillsAuditTest.java`
- `test/com/aionemu/gameserver/skillengine/ScoutSkillsAuditTest.java`
- `test/com/aionemu/gameserver/skillengine/MageSkillsAuditTest.java`
- `test/com/aionemu/gameserver/skillengine/PriestSkillsAuditTest.java`
- `test/com/aionemu/gameserver/skillengine/ClassicNewClassesSkillsAuditTest.java`
- `test/com/aionemu/gameserver/skillengine/BardSkillsAuditTest.java`

---

## 6. Recommended Next Steps (Live Validation)

1. Start `GameServer-GameForge` in a test environment with a connected Classic 5.0 client and validate the recently implemented mechanics in PvE/PvP combat: `SkillBooster` (`Soul Reaper`), `BlinkAtkEffect` (`Luminess`), finite `OneTimeBoostHealEffect` charges (`Cleric`), `CURSE` MP blocking (`Spiritmaster`), `DispelEffect` (`8674` Remove Shock follow-ups / `1463` / `22202`), `ProvokerEffect` (`BLOCK`/`RESIST`), and the `Bard` Charge/Harp skills.
2. If desired in the future, import sub-IDs `BA_N_SONGOFWARMTH_ADDEFFECT` and `BA_N_SONGOFWIND_ADDEFFECT` into the 5.0 client PAKs through `bard_skills_58.py`, then connect them as `penalty_skill_id` on the server.
