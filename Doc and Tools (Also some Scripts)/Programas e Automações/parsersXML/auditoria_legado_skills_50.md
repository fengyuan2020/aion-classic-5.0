[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/auditoria_legado_skills_50.md)

# Detailed Audit of Classic 5.0 Skills

This audit does not modify data. A difference from the client does not, by itself, prove a 4.8 origin. Aliases and server rules require semantic confirmation.

## Scope and Conclusion

A total of 12,114 official definitions were compared with 12,139 server templates, 3,969 IDs in the player skill tree, and 31,523 learning records. The JAXB registry, Java effect implementations, and XML generators were also examined.

The previous migration did not complete Classic 5.0 compatibility. Official effects are still missing, some conversions have no equivalent, and some implementations are incomplete. The 62 structural cases in the previous report were not the total number of pending issues. The categories below overlap; their totals must not be added together.

## Correction Status

- ADD/PERCENT functions, including Brawler passive 2750, are synchronized with the client's explicit R2/R4 pairs and R6/R7 flags.
- Weapon restrictions and movement permission for skills in the player skill tree are synchronized. Remaining weapon divergences belong to NPCs; `WeaponCondition` does not validate them for NPCs.
- Skills 724, 2088, 2189, and 2206 received the missing official `DispelDebuffPhysical`.
- **4448 and six other Soul Reaper passives:** the second effect now uses `StatSynergy` with the official source, destination, and ratio; the engine recalculates the bonus from the current stat.
- **Soul Reaper Blending:** six combined passives are granted and removed by the official learning combinations. The five Blade Assault grades now share the official counter and trigger the combined skill on the second stack.
- **2521–2523 — Utility:** the templates use a class whose `applyEffect` is empty. JAXB registration and valid XML do not guarantee that the effect executes.

## Risks in the Generators and Previous Update

- `build_50_player_skill_effects.py` no longer generates `PHYSICAL_ATTACK/ADD/10`, NPC 200000, a duration, or a generic value for unknown effects. Untranslated types remain pending.
- `rebuild_50_skill_effects.py` learns mappings from 4.8 templates by statistical frequency. A frequent mapping does not prove equivalence for every 5.0 type and parameter.
- `refresh_50_skills.py` preserves attributes with no explicit source to avoid erasing behavior that is not yet understood. ADD/PERCENT and R6/R7 flags are already handled separately.
- ShapeChange and Polymorph have distinct Java classes; Polymorph also changes the NPC's tribe. The alias used in the previous update does not demonstrate behavioral equivalence.

## How to Read the Counts

A missing effect and a difference in an explicit field are direct evidence. Type conversion, an attribute with no source, motion, and learning policy require semantic review. The `nameId` divergence count includes missing IDs and mismatched IDs; it does not measure translation quality.

| Finding | Occurrences | Skills | Player Skills |
|---|---:|---:|---:|
| definicao_cliente_sem_template | 1 | 1 | 0 |
| template_sem_definicao_cliente | 26 | 26 | 0 |
| efeito_oficial_ausente | 987 | 552 | 0 |
| motion_divergente | 972 | 972 | 588 |
| atributo_preservado_sem_fonte | 60 | 50 | 31 |
| restricao_arma_sem_fonte | 301 | 301 | 281 |
| corrente_divergente | 44 | 19 | 0 |
| tipo_efeito_sem_equivalencia | 79 | 69 | 0 |
| preefeito_sem_condicao_cliente | 12 | 12 | 4 |
| restricao_arma_divergente | 4,878 | 4,878 | 0 |
| efeito_sem_slot_oficial | 6 | 6 | 0 |
| posicao_efeito_duplicada | 1 | 1 | 0 |
| arvore_divergente | 916 | 33 | 33 |

Eight Java classes have empty implementations.

The skill tree was compared using the current generator's class translation; this comparison does not validate the translation itself.
The motion comparison measures names and availability in `motion_times.xml`; by itself, it does not prove that an animation is incorrect in the client. The 26 templates without an official definition do not appear in the player skill tree, and searches for `skill_id`/`skillId`/`skillid` attributes found no references to them in other XML files; this is not sufficient to authorize their removal.

## Recommended Correction Order

1. Remove invented substitutions and values from generators; unknown types must produce a clearly identified pending item.
2. Fix attribute functions, StatBoost contributions, restrictions, and missing effects when the translation is confirmed; preserve effects that are not yet understood.
3. Implement special 5.0 effects in the engine, starting with Soul Reaper StatSynergy and Blending; fix Utility and resolve Control/FlyBoost/RadarAngle.
4. Review motion times, text identifiers, and learning policy. Validate by class and effect type in combat, comparing with official captures when available.

## Validation Limits

This phase is a static analysis. No combat testing or equivalence with Game.dll was demonstrated. Player-skill classification follows the current server tree. This auditor run did not modify any template, Java source, or binary.

## Examples by Category

### definicao_cliente_sem_template

- `50068` / `action_pet_pc_doping3`: server `template` is `None`; client definition is `action_pet_pc_doping3`. Direct divergence.

### template_sem_definicao_cliente

- `418` / `kn_grandprotection_g2`: server `template` is `KN_GRANDPROTECTION_G2`; client is `None`. Confirmed absence; historical origin needs confirmation.
- `459` / `kn_avengingblade_g4`: server `template` is `KN_AVENGINGBLADE_G4`; client is `None`. Confirmed absence; historical origin needs confirmation.
- `460` / `kn_grandprotection_g3`: server `template` is `KN_GRANDPROTECTION_G3`; client is `None`. Confirmed absence; historical origin needs confirmation.
- `854` / `as_hellsblade_g3`: server `template` is `AS_HELLSBLADE_G3`; client is `None`. Confirmed absence; historical origin needs confirmation.
- `993` / `cl_soniceruption_g5`: server `template` is `CL_SONICERUPTION_G5`; client is `None`. Confirmed absence; historical origin needs confirmation.

### efeito_oficial_ausente

- `203` / `Enchant_Effect_COMBINE_60_ProcDamageReduce`: server `effect1` is `None`; client is `Statup`. Direct divergence.
- `203` / `Enchant_Effect_COMBINE_60_ProcDamageReduce`: server `effect2` is `None`; client is `DRBoost`. Direct divergence.
- `204` / `Enchant_Effect_COMBINE_65_4CCDuration`: server `effect1` is `None`; client is `Statup`. Direct divergence.
- `204` / `Enchant_Effect_COMBINE_65_4CCDuration`: server `effect2` is `None`; client is `Statup`. Direct divergence.
- `205` / `Enchant_Effect_COMBINE_75_4CCDuration`: server `effect1` is `None`; client is `Statup`. Direct divergence.

### motion_divergente

- `621` / `RA_Light_BlazingTrap_G1`: server motion is `ThrowTrap`; client motion is `TrapFire`. The official motion is available on the server.
- `622` / `RA_Dark_BlazingTrap_G1`: server motion is `ThrowTrap`; client motion is `TrapFire`. The official motion is available on the server.
- `623` / `RA_Light_BlazingTrap_G2`: server motion is `ThrowTrap`; client motion is `TrapFire`. The official motion is available on the server.
- `624` / `RA_Dark_BlazingTrap_G2`: server motion is `ThrowTrap`; client motion is `TrapFire`. The official motion is available on the server.
- `633` / `RA_Light_ThrowingTrap_G1`: server motion is `PhBurst2`; client motion is `TrapFire`. The official motion is available on the server.

### atributo_preservado_sem_fonte

- `646` / `RA_Stigma_TigerEye_G1`: server `effect1_duration2` is `60000`; client is `None`. Possible residue; absence does not prove an error.
- `646` / `RA_Stigma_TigerEye_G1`: server `effect2_duration2` is `60000`; client is `None`. Possible residue; absence does not prove an error.
- `646` / `RA_Stigma_TigerEye_G1`: server `effect3_duration2` is `60000`; client is `None`. Possible residue; absence does not prove an error.
- `813` / `AS_ClearFocus_G1`: server `effect1_duration2` is `60000`; client is `None`. Possible residue; absence does not prove an error.
- `829` / `AS_PoisoningIntention_G1`: server `effect1_duration2` is `120000`; client is `None`. Possible residue; absence does not prove an error.

### restricao_arma_sem_fonte

- `829` / `AS_PoisoningIntention_G1`: server `weapon` is `['DAGGER', 'GREATSWORD', 'MACE', 'POLEARM', 'STAFF', 'SWORD']`; client is `None`. Residual restriction; check the new fields.
- `830` / `AS_PoisoningIntention_G2`: server `weapon` is `['DAGGER', 'GREATSWORD', 'MACE', 'POLEARM', 'STAFF', 'SWORD']`; client is `None`. Residual restriction; check the new fields.
- `831` / `AS_PoisoningIntention_G3`: server `weapon` is `['DAGGER', 'GREATSWORD', 'MACE', 'POLEARM', 'STAFF', 'SWORD']`; client is `None`. Residual restriction; check the new fields.
- `862` / `AS_PoisoningIntention_G4`: server `weapon` is `['DAGGER', 'GREATSWORD', 'MACE', 'POLEARM', 'STAFF', 'SWORD']`; client is `None`. Residual restriction; check the new fields.
- `919` / `AS_StuningIntention_G1`: server `weapon` is `['DAGGER', 'GREATSWORD', 'MACE', 'POLEARM', 'STAFF', 'SWORD']`; client is `None`. Residual restriction; check the new fields.

### corrente_divergente

- `1629` / `EL_Dispel_G2`: server `chain.category` is `None`; client is `MWE_CHAINL_1TH`. Direct divergence.
- `1629` / `EL_Dispel_G2`: server `chain.time` is `None`; client is `5000`. Direct divergence.
- `1630` / `EL_Dispel_G3`: server `chain.category` is `None`; client is `MWE_CHAINL_1TH`. Direct divergence.
- `1630` / `EL_Dispel_G3`: server `chain.time` is `None`; client is `5000`. Direct divergence.
- `1704` / `EL_Dispel_G4`: server `chain.category` is `None`; client is `MWE_CHAINL_1TH`. Direct divergence.

### tipo_efeito_sem_equivalencia

- `1863` / `Q_Polymorph_Lehpar`: server `effect1_type` is `shapechange`; client is `Polymorph`. Conversion requires semantic review.
- `1865` / `Q_Polymorph_LehparM`: server `effect1_type` is `shapechange`; client is `Polymorph`. Conversion requires semantic review.
- `1868` / `Q_Lycan_Polymorph_M`: server `effect1_type` is `shapechange`; client is `Polymorph`. Conversion requires semantic review.
- `2252` / `Q_Polymorph_Drakan`: server `effect1_type` is `shapechange`; client is `Polymorph`. Conversion requires semantic review.
- `8197` / `Polymorph_Parrot`: server `effect1_type` is `shapechange`; client is `Polymorph`. Conversion requires semantic review.

### preefeito_sem_condicao_cliente

- `2526` / `KN_DefendShield_G1`: server `effect1_preeffect` is `1`; client is `None`. Possible residue.
- `3054` / `KN_DefendShield_G2`: server `effect1_preeffect` is `1`; client is `None`. Possible residue.
- `11540` / `Classic_S_PhyCriAcc_shoulder_G2`: server `effect1_preeffect` is `1`; client is `None`. Possible residue.
- `11568` / `Classic_S_HPBlkHealBoost_torso_G2`: server `effect1_preeffect` is `1`; client is `None`. Possible residue.
- `18481` / `BNMA_Shield_HolyServant`: server `effect1_preeffect` is `2`; client is `None`. Possible residue.

### restricao_arma_divergente

- `8193` / `Item_ReturnHome`: server `weapon` is `['BOW', 'CHAINBLADE', 'DAGGER', 'DIMENSIONSWORD', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'RUNESWORD', 'SPELLBOOK', 'STAFF', 'SWORD']`; client is `['BOW', 'CHAINBLADE', 'DAGGER', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'SPELLBOOK', 'STAFF', 'SWORD']`. Direct divergence.
- `8194` / `ACTIVATE_ENSLAVE`: server `weapon` is `['BOW', 'CHAINBLADE', 'DAGGER', 'DIMENSIONSWORD', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'RUNESWORD', 'SPELLBOOK', 'STAFF', 'SWORD']`; client is `['BOW', 'CHAINBLADE', 'DAGGER', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'SPELLBOOK', 'STAFF', 'SWORD']`. Direct divergence.
- `8195` / `Polymorph_Orc`: server `weapon` is `['BOW', 'CHAINBLADE', 'DAGGER', 'DIMENSIONSWORD', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'RUNESWORD', 'SPELLBOOK', 'STAFF', 'SWORD']`; client is `['BOW', 'CHAINBLADE', 'DAGGER', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'SPELLBOOK', 'STAFF', 'SWORD']`. Direct divergence.
- `8196` / `Dispel_Polymorph`: server `weapon` is `['BOW', 'CHAINBLADE', 'DAGGER', 'DIMENSIONSWORD', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'RUNESWORD', 'SPELLBOOK', 'STAFF', 'SWORD']`; client is `['BOW', 'CHAINBLADE', 'DAGGER', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'SPELLBOOK', 'STAFF', 'SWORD']`. Direct divergence.
- `8198` / `Item_ReturnPoint`: server `weapon` is `['BOW', 'CHAINBLADE', 'DAGGER', 'DIMENSIONSWORD', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'RUNESWORD', 'SPELLBOOK', 'STAFF', 'SWORD']`; client is `['BOW', 'CHAINBLADE', 'DAGGER', 'GAUNTLET', 'GREATSWORD', 'GUN', 'MACE', 'ORB', 'POLEARM', 'SPELLBOOK', 'STAFF', 'SWORD']`. Direct divergence.

### efeito_sem_slot_oficial

- `16953` / `Test_Flying_DelayDD`: server `effect2` is `['hostileup']`; client is `None`. Residual structure; functional equivalence needs confirmation.
- `19512` / `IDElemental_Prime_Buff4`: server `effect2` is `['statdown']`; client is `None`. Residual structure; functional equivalence needs confirmation.
- `19513` / `IDElemental_Prime_Buff5`: server `effect2` is `['statdown']`; client is `None`. Residual structure; functional equivalence needs confirmation.
- `19514` / `IDElemental_Prime_Buff6`: server `effect2` is `['statdown']`; client is `None`. Residual structure; functional equivalence needs confirmation.
- `19515` / `IDElemental_Prime_Buff7`: server `effect2` is `['statdown']`; client is `None`. Residual structure; functional equivalence needs confirmation.

### posicao_efeito_duplicada

- `16959` / `Test_GB_Stance0_MO`: server `effect1` is `2`; client is `1`. Direct divergence.

### arvore_divergente

- `2805` / `ST_upper_high_G1`: `('BRAWLER', '2805', '5', 'PC_ALL').autoLearn` is `true` on the server; client is `false`. According to the current generator's class translation.
- `2805` / `ST_upper_high_G1`: `('BRAWLER', '2805', '5', 'PC_ALL').skillBook` is `None` on the server; client is `true`. According to the current generator's class translation.
- `2805` / `ST_upper_high_G1`: `('BRAWLER', '2805', '6', 'PC_ALL').autoLearn` is `true` on the server; client is `false`. According to the current generator's class translation.
- `2805` / `ST_upper_high_G1`: `('BRAWLER', '2805', '6', 'PC_ALL').skillBook` is `None` on the server; client is `true`. According to the current generator's class translation.
- `2805` / `ST_upper_high_G1`: `('BRAWLER', '2805', '7', 'PC_ALL').autoLearn` is `true` on the server; client is `false`. According to the current generator's class translation.

## Complete Evidence

IDs, classes, fields, and values are in `auditoria_legado_skills_50.json`.

---