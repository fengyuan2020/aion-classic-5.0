[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_Skills_Classic_5_0/SORCERER.md)

# Technical Skill Inventory — SORCERER (including base MAGE) (Aion Classic 5.0)

## A. Class Identification

- **Name:** SORCERER (including base MAGE)
- **Class ID:** `7`
- **Reference classes in the official client:** `MAGE, WIZARD`
- **Total skills (direct + subskills/procs/penalties):** `307` (`297` direct + `10` related)
- **Passive skills:** `32`
- **Active skills (Active/Toggle/Maintain/Charge/Provoked):** `275`
- **Chains:** `44`
- **Skills with Java-specific behavior:** `64`
- **Skills fixed:** `134`
- **Skills that were already correct:** `173`
- **Skills that required new Java behavior:** `41`

> **References:** Official source extracted from `Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/data/skills/client_skills.xml` (confirmed through reverse engineering of the official binary using profile `BASE` / `g_ServerType=1`); reference server: `Código Fonte - Source Code/game-server-gameforge/`.

- Java/XML: added a guard in `DelayedSpellAttackInstantEffect.java` against dead or despawned targets; fixed `DispelEffect.java` (`1424`, `1463`, `2534`); synchronized `WI_WindCutter`, `WI_Sleep_G1`, `WI_TurnedMirror`, and `WI_IcyShield`/`8590` with Classic 5.0.

---

## B. Individual Skill Inventory

### [4] Basic Garment (`P_EQUIP_EnhancedCloth_G1`)

1. **Skill ID:** `4`
2. **Original name:** `P_EQUIP_EnhancedCloth_G1`
3. **Client display name:** Basic Garment
4. **Original description:** Allows you to wear clothing. A skill to be proud of.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Amr_Mastery(r1=0, r2=10, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4"`); `skill_tree.xml` (`skillId="4"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [5] Basic Leather Armour Proficiency (`P_EQUIP_EnhancedLeather_G1`)

1. **Skill ID:** `5`
2. **Original name:** `P_EQUIP_EnhancedLeather_G1`
3. **Client display name:** Basic Leather Armour Proficiency
4. **Original description:** Allows you to wear leather armour.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 80 (MAGE, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=5`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Amr_Mastery(r1=0, r2=10, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="5"`); `skill_tree.xml` (`skillId="5"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [6] Basic Chain Armour Proficiency (`P_EQUIP_EnhancedChain_G1`)

1. **Skill ID:** `6`
2. **Original name:** `P_EQUIP_EnhancedChain_G1`
3. **Client display name:** Basic Chain Armour Proficiency
4. **Original description:** Allows you to wear chain armour.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 80 (MAGE, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=6`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Amr_Mastery(r1=0, r2=10, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="6"`); `skill_tree.xml` (`skillId="6"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [64] Spellbook (`P_EQUIP_EnhancedBook_G1`)

1. **Skill ID:** `64`
2. **Original name:** `P_EQUIP_EnhancedBook_G1`
3. **Client display name:** Spellbook
4. **Original description:** Allows you to use spellbooks.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=64`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="64"`); `skill_tree.xml` (`skillId="64"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [67] Basic Clothing Proficiency (`P_EQUIP_EnhancedRobe_G1`)

1. **Skill ID:** `67`
2. **Original name:** `P_EQUIP_EnhancedRobe_G1`
3. **Client display name:** Basic Clothing Proficiency
4. **Original description:** Allows you to wear cloth armour.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=67`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Amr_Mastery(r1=0, r2=10, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="67"`); `skill_tree.xml` (`skillId="67"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [70] Advanced Cloth Armour Proficiency I (`P_EQUIP_Robe_G1`)

1. **Skill ID:** `70`
2. **Original name:** `P_EQUIP_Robe_G1`
3. **Client display name:** Advanced Cloth Armour Proficiency I
4. **Original description:** Grants Advanced Cloth Armour Proficiency.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 2 (WIZARD, race=ALL, auto=False, stigma=False), Lv 3 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=70`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Amr_Mastery(r1=0, r2=10, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="70"`); `skill_tree.xml` (`skillId="70"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [71] Advanced Spellbook Training I (`P_EQUIP_Book_G1`)

1. **Skill ID:** `71`
2. **Original name:** `P_EQUIP_Book_G1`
3. **Client display name:** Advanced Spellbook Training I
4. **Original description:** Allows you to use spellbooks skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 2 (WIZARD, race=ALL, auto=False, stigma=False), Lv 3 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=71`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=2, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="71"`); `skill_tree.xml` (`skillId="71"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [75] Advanced Orb Training I (`P_EQUIP_Orb_G1`)

1. **Skill ID:** `75`
2. **Original name:** `P_EQUIP_Orb_G1`
3. **Client display name:** Advanced Orb Training I
4. **Original description:** Allows you to use orbs skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 2 (WIZARD, race=ALL, auto=False, stigma=False), Lv 3 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=75`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=28, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="75"`); `skill_tree.xml` (`skillId="75"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [105] Concentration I (`P_Concentration_G1`)

1. **Skill ID:** `105`
2. **Original name:** `P_Concentration_G1`
3. **Client display name:** Concentration I
4. **Original description:** Boosts [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=107`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(concentration:25)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="105"`); `skill_tree.xml` (`skillId="105"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [117] Boost Magical Attack I (`P_StatBoostMagiclOffense_G1`)

1. **Skill ID:** `117`
2. **Original name:** `P_StatBoostMagiclOffense_G1`
3. **Client display name:** Boost Magical Attack I
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 10 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=354`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:20)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_offensepowerup.offensepowerup.fire; fire_fx=skill_mindboost.mindboost.cast; hit_fx=skill_body_powerup.body_powerup.hit
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="117"`); `skill_tree.xml` (`skillId="117"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [119] Boost Maximum MP I (`P_StatBoostMaxMP_G1`)

1. **Skill ID:** `119`
2. **Original name:** `P_StatBoostMaxMP_G1`
3. **Client display name:** Boost Maximum MP I
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 16 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=355`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxMp:)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_offensepowerup.offensepowerup.fire; fire_fx=skill_mindboost.mindboost.cast; hit_fx=skill_body_powerup.body_powerup.hit
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="119"`); `skill_tree.xml` (`skillId="119"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [139] Boost Magical Attack III (`P_StatBoostMagiclOffense_G3`)

1. **Skill ID:** `139`
2. **Original name:** `P_StatBoostMagiclOffense_G3`
3. **Client display name:** Boost Magical Attack III
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 50 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=354`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:180)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="139"`); `skill_tree.xml` (`skillId="139"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [140] Raise Elemental Defence I (`P_StatBoostElementalDefendAll_G1`)

1. **Skill ID:** `140`
2. **Original name:** `P_StatBoostElementalDefendAll_G1`
3. **Client display name:** Raise Elemental Defence I
4. **Original description:** Boosts [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue].
5. **Technical behavior description:** `Magical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Magical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 19 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=140`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(ElementalDefendAll:100)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="140"`); `skill_tree.xml` (`skillId="140"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [141] Boost Spell Resist I (`P_StatBoostMCReduceRate_G1`)

1. **Skill ID:** `141`
2. **Original name:** `P_StatBoostMCReduceRate_G1`
3. **Client display name:** Boost Spell Resist I
4. **Original description:** Increases Crit Spell resistance.
5. **Technical behavior description:** `Magical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Magical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 30 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalCriticalReduceRate:20)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="141"`); `skill_tree.xml` (`skillId="141"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [142] Boost Spell Resist II (`P_StatBoostMCReduceRate_G2`)

1. **Skill ID:** `142`
2. **Original name:** `P_StatBoostMCReduceRate_G2`
3. **Client display name:** Boost Spell Resist II
4. **Original description:** Increases Crit Spell resistance.
5. **Technical behavior description:** `Magical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Magical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 51 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalCriticalReduceRate:40)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="142"`); `skill_tree.xml` (`skillId="142"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1351] Flame Bolt I (`MA_FlameBolt_G1`)

1. **Skill ID:** `1351`
2. **Original name:** `MA_FlameBolt_G1`
3. **Client display name:** Flame Bolt I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 2 (WIZARD, race=ALL, auto=False, stigma=False), Lv 3 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1000 ms` (`delay_id=111`)
13. **Motion time:** motion=Pointfire (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 38 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=53 delta=17 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_1h_lv1; fire_fx=FC_fire_evopoint.pointfire1.fire_lv1; hit_fx=skill_fireammodd.fireammodd.hit_lv1; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv1
24. **Animations and sound effects:** motion=Pointfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_9.ogg, Sounds/motion/swishverb2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1351"`); `skill_tree.xml` (`skillId="1351"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1000ms, MP 38 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1352] Flame Bolt II (`MA_FlameBolt_G2`)

1. **Skill ID:** `1352`
2. **Original name:** `MA_FlameBolt_G2`
3. **Client display name:** Flame Bolt II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 12 (WIZARD, race=ALL, auto=False, stigma=False), Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 14 (WIZARD, race=ALL, auto=False, stigma=False), Lv 15 (WIZARD, race=ALL, auto=False, stigma=False), Lv 16 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1000 ms` (`delay_id=111`)
13. **Motion time:** motion=Pointfire (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 66 (+1/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=206 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_1h_lv2; fire_fx=FC_fire_evopoint.pointfire1.fire_lv2; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv2
24. **Animations and sound effects:** motion=Pointfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_9.ogg, Sounds/motion/swishverb2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1352"`); `skill_tree.xml` (`skillId="1352"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1000ms, MP 66 (+1/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1353] Flame Bolt III (`MA_FlameBolt_G3`)

1. **Skill ID:** `1353`
2. **Original name:** `MA_FlameBolt_G3`
3. **Client display name:** Flame Bolt III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1000 ms` (`delay_id=111`)
13. **Motion time:** motion=Pointfire (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 76 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=296 delta=13 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_1h_lv2; fire_fx=FC_fire_evopoint.pointfire1.fire_lv2; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv2
24. **Animations and sound effects:** motion=Pointfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_9.ogg, Sounds/motion/swishverb2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1353"`); `skill_tree.xml` (`skillId="1353"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1000ms, MP 76 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1354] Flame Bolt IV (`MA_FlameBolt_G4`)

1. **Skill ID:** `1354`
2. **Original name:** `MA_FlameBolt_G4`
3. **Client display name:** Flame Bolt IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1000 ms` (`delay_id=111`)
13. **Motion time:** motion=Pointfire (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 127 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=439 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_1h_lv3; fire_fx=FC_fire_evopoint.pointfire1.fire_lv3; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv2
24. **Animations and sound effects:** motion=Pointfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_9.ogg, Sounds/motion/swishverb2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1354"`); `skill_tree.xml` (`skillId="1354"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1000ms, MP 127 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1355] Frozen Shock I (`MA_FrozenShock_G1`)

1. **Skill ID:** `1355`
2. **Original name:** `MA_FrozenShock_G1`
3. **Client display name:** Frozen Shock I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m; the target receives the status [%e1.SpellATK_Instant.AddEffect]. Chain Skill Level 2 Ice Chain, Frost – Frozen Shock
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainB_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `20000 ms` (`delay_id=115`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 50 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=101 delta=9 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainB_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv1; fire_fx=FC_fire_evopoint.pointfire3.water_lv1; hit_fx=skill_frozenshock.frozenshock.hit_lv1
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1355"`); `skill_tree.xml` (`skillId="1355"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=20000ms, MP 50 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1356] Frozen Shock II (`MA_FrozenShock_G2`)

1. **Skill ID:** `1356`
2. **Original name:** `MA_FrozenShock_G2`
3. **Client display name:** Frozen Shock II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m; the target receives the status [%e1.SpellATK_Instant.AddEffect]. Chain Skill Level 2 Ice Chain, Frost – Frozen Shock
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainB_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `20000 ms` (`delay_id=115`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 88 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=194 delta=8 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainB_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv2; fire_fx=FC_fire_evopoint.pointfire3.water_lv2; hit_fx=skill_frozenshock.frozenshock.hit_lv2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1356"`); `skill_tree.xml` (`skillId="1356"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=20000ms, MP 88 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1357] Frozen Shock III (`MA_FrozenShock_G3`)

1. **Skill ID:** `1357`
2. **Original name:** `MA_FrozenShock_G3`
3. **Client display name:** Frozen Shock III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m; the target receives the status [%e1.SpellATK_Instant.AddEffect]. Chain Skill Level 2 Ice Chain, Frost – Frozen Shock
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainB_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `20000 ms` (`delay_id=115`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 147 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=300 delta=7 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainB_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.water_lv3; hit_fx=skill_frozenshock.frozenshock.hit_lv2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1357"`); `skill_tree.xml` (`skillId="1357"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=20000ms, MP 147 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1358] Erosion I (`MA_GravityCage_G1`)

1. **Skill ID:** `1358`
2. **Original name:** `MA_GravityCage_G1`
3. **Client display name:** Erosion I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical earth damage on a target within [%First_Target_Valid_Distance]m of you, and deals further [%e2.SpellATK.Damage] damage every [%e2.SpellATK.CheckTime] for [%e2.SpellATK.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=SpellATK.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 12 (WIZARD, race=ALL, auto=False, stigma=False), Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 3 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `3000 ms` (`delay_id=113`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 37 (+1/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=30 delta=3 elem=Earth; e2 SpellATK (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 15000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100; e2: noresist=True, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_earth_1h_lv1; fire_fx=FC_fire_evonormal.fire_evonormal.earth_lv1; hit_fx=skill_dimensionalclow.dimensionalclow.hit_earth1; interval_hit_fx=skill_dimensionalclow.dimensionalclow.hit_earth1
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1358"`); `skill_tree.xml` (`skillId="1358"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=SpellATK according to client 5.0 (cast=0ms, cd=3000ms, MP 37 (+1/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1362] Ice Chain I (`MA_IceGrab_G1`)

1. **Skill ID:** `1362`
2. **Original name:** `MA_IceGrab_G1`
3. **Client display name:** Ice Chain I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within [%First_Target_Valid_Distance]m of you, and reduces its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 3 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `10000 ms` (`delay_id=116`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 42 (+1/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=66 delta=13 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=100, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv1; fire_fx=FC_fire_evopoint.pointfire4.water_lv1; hit_fx=FC_WI_icegrap.G1.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_water_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1362"`); `skill_tree.xml` (`skillId="1362"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=2000ms, cd=10000ms, MP 42 (+1/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1363] Ice Chain II (`MA_IceGrab_G2`)

1. **Skill ID:** `1363`
2. **Original name:** `MA_IceGrab_G2`
3. **Client display name:** Ice Chain II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within [%First_Target_Valid_Distance]m of you, and reduces its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 16 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `10000 ms` (`delay_id=116`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 70 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=212 delta=6 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=100, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv2; fire_fx=FC_fire_evopoint.pointfire4.water_lv2; hit_fx=FC_WI_icegrap.G2.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_water_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1363"`); `skill_tree.xml` (`skillId="1363"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=2000ms, cd=10000ms, MP 70 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1364] Ice Chain III (`MA_IceGrab_G3`)

1. **Skill ID:** `1364`
2. **Original name:** `MA_IceGrab_G3`
3. **Client display name:** Ice Chain III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within [%First_Target_Valid_Distance]m of you, and reduces its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `10000 ms` (`delay_id=116`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 100 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=289 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=100, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv2; fire_fx=FC_fire_evopoint.pointfire4.water_lv2; hit_fx=FC_WI_icegrap.G2.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_water_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1364"`); `skill_tree.xml` (`skillId="1364"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=2000ms, cd=10000ms, MP 100 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1365] Ice Chain IV (`MA_IceGrab_G4`)

1. **Skill ID:** `1365`
2. **Original name:** `MA_IceGrab_G4`
3. **Client display name:** Ice Chain IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within [%First_Target_Valid_Distance]m of you, and reduces its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `10000 ms` (`delay_id=116`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 145 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=375 delta=8 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=100, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.water_lv3; hit_fx=FC_WI_icegrap.G2.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_water_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1365"`); `skill_tree.xml` (`skillId="1365"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=2000ms, cd=10000ms, MP 145 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1366] Blaze I (`MA_IgnicBurn_G1`)

1. **Skill ID:** `1366`
2. **Original name:** `MA_IgnicBurn_G1`
3. **Client display name:** Blaze I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Reduces the target’s [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. This debuff cannot be removed. Chain Skill Level 2 Flame Bolt – Blaze
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 4 (WIZARD, race=ALL, auto=False, stigma=False), Lv 5 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=118`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 60 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=92 delta=12 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(MagicalResist:200)
18. **Secondary effects:** none
19. **Effect duration:** e2: 30000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv1; fire_fx=FC_fire_evopoint.pointfire4.fire_lv1; hit_fx=skill_ignicburn.ignicburn.hit_lv1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1366"`); `skill_tree.xml` (`skillId="1366"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=0ms, cd=16000ms, MP 60 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -30 -> -200
30. **Corrections made:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -30 -> -200
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1367] Blaze II (`MA_IgnicBurn_G2`)

1. **Skill ID:** `1367`
2. **Original name:** `MA_IgnicBurn_G2`
3. **Client display name:** Blaze II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Reduces the target’s [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. This debuff cannot be removed. Chain Skill Level 2 Flame Bolt – Blaze
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 14 (WIZARD, race=ALL, auto=False, stigma=False), Lv 15 (WIZARD, race=ALL, auto=False, stigma=False), Lv 16 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=118`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 93 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=198 delta=5 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(MagicalResist:200)
18. **Secondary effects:** none
19. **Effect duration:** e2: 30000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv2; fire_fx=FC_fire_evopoint.pointfire4.fire_lv2; hit_fx=skill_ignicburn.ignicburn.hit_lv2
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1367"`); `skill_tree.xml` (`skillId="1367"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=0ms, cd=16000ms, MP 93 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -35 -> -200
30. **Corrections made:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -35 -> -200
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1368] Blaze III (`MA_IgnicBurn_G3`)

1. **Skill ID:** `1368`
2. **Original name:** `MA_IgnicBurn_G3`
3. **Client display name:** Blaze III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Reduces the target’s [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. This debuff cannot be removed. Chain Skill Level 2 Flame Bolt – Blaze
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=118`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 126 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=288 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(MagicalResist:200)
18. **Secondary effects:** none
19. **Effect duration:** e2: 30000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv2; fire_fx=FC_fire_evopoint.pointfire4.fire_lv2; hit_fx=skill_ignicburn.ignicburn.hit_lv2
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1368"`); `skill_tree.xml` (`skillId="1368"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=0ms, cd=16000ms, MP 126 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -40 -> -200
30. **Corrections made:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -40 -> -200
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1369] Blaze IV (`MA_IgnicBurn_G4`)

1. **Skill ID:** `1369`
2. **Original name:** `MA_IgnicBurn_G4`
3. **Client display name:** Blaze IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Reduces the target’s [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. This debuff cannot be removed. Chain Skill Level 2 Flame Bolt – Blaze
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=118`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 174 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=401 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(MagicalResist:200)
18. **Secondary effects:** none
19. **Effect duration:** e2: 30000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.fire_lv3; hit_fx=skill_ignicburn.ignicburn.hit_lv2
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1369"`); `skill_tree.xml` (`skillId="1369"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=0ms, cd=16000ms, MP 174 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -45 -> -200
30. **Corrections made:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -45 -> -200
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1370] Absorb Energy I (`MA_RefreshMind_G1`)

1. **Skill ID:** `1370`
2. **Original name:** `MA_RefreshMind_G1`
3. **Client display name:** Absorb Energy I
4. **Original description:** Restores your MP by [%e1.MPHeal_Instant.Heal].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 12 (WIZARD, race=ALL, auto=False, stigma=False), Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 14 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=120`)
13. **Motion time:** motion=heal (instant=True, speed=50); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=172 delta=6 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_conjnormal.conjnormal.cast_heal; fire_fx=fire_conjnormal.conjnormal.fire_heal; hit_fx=skill_refreshmind.refreshmind.hit_lv1
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1370"`); `skill_tree.xml` (`skillId="1370"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1371] Absorb Energy II (`MA_RefreshMind_G2`)

1. **Skill ID:** `1371`
2. **Original name:** `MA_RefreshMind_G2`
3. **Client display name:** Absorb Energy II
4. **Original description:** Restores your MP by [%e1.MPHeal_Instant.Heal].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=120`)
13. **Motion time:** motion=heal (instant=True, speed=50); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=326 delta=6 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_conjnormal.conjnormal.cast_heal; fire_fx=fire_conjnormal.conjnormal.fire_heal; hit_fx=skill_refreshmind.refreshmind.hit_lv2
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1371"`); `skill_tree.xml` (`skillId="1371"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1372] Absorb Energy III (`MA_RefreshMind_G3`)

1. **Skill ID:** `1372`
2. **Original name:** `MA_RefreshMind_G3`
3. **Client display name:** Absorb Energy III
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP.
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=120`)
13. **Motion time:** motion=heal (instant=True, speed=50); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=469 delta=6 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_conjnormal.conjnormal.cast_heal; fire_fx=fire_conjnormal.conjnormal.fire_heal; hit_fx=skill_refreshmind.refreshmind.hit_lv2
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1372"`); `skill_tree.xml` (`skillId="1372"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1373] Root I (`MA_Root_G1`)

1. **Skill ID:** `1373`
2. **Original name:** `MA_Root_G1`
3. **Client display name:** Root I
4. **Original description:** Immobilizes a target within [%First_Target_Valid_Distance]m for [%e1.Root.RemainTime].
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Root.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=117`)
13. **Motion time:** motion=debuff (instant=True, speed=50); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 35 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Root(:10)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=500, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_debuff.debuff.debuff_normal; fire_fx=fire_debuff.debuff.debuff_normal; status_fx=sts_root.root.status
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1373"`); `skill_tree.xml` (`skillId="1373"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`
27. **Expected behavior on the official client:** execute e1=Root according to client 5.0 (cast=0ms, cd=30000ms, MP 35 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1377] Stone Skin I (`MA_StoneSkin_G1`)

1. **Skill ID:** `1377`
2. **Original name:** `MA_StoneSkin_G1`
3. **Client display name:** Stone Skin I
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 10 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 12 (WIZARD, race=ALL, auto=False, stigma=False), Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 6 (WIZARD, race=ALL, auto=False, stigma=False), Lv 7 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False), Lv 8 (WIZARD, race=ALL, auto=False, stigma=False), Lv 9 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 88 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:246); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1377"`); `skill_tree.xml` (`skillId="1377"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 88 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
30. **Corrections made:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1378] Stone Skin II (`MA_StoneSkin_G2`)

1. **Skill ID:** `1378`
2. **Original name:** `MA_StoneSkin_G2`
3. **Client display name:** Stone Skin II
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 181 (+5/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:620); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1378"`); `skill_tree.xml` (`skillId="1378"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 181 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
30. **Corrections made:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1379] Stone Skin III (`MA_StoneSkin_G3`)

1. **Skill ID:** `1379`
2. **Original name:** `MA_StoneSkin_G3`
3. **Client display name:** Stone Skin III
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 256 (+5/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:1013); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1379"`); `skill_tree.xml` (`skillId="1379"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 256 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
30. **Corrections made:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1380] Stone Skin IV (`MA_StoneSkin_G4`)

1. **Skill ID:** `1380`
2. **Original name:** `MA_StoneSkin_G4`
3. **Client display name:** Stone Skin IV
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 308 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:1210); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1380"`); `skill_tree.xml` (`skillId="1380"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 308 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
30. **Corrections made:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1381] Aetheric Spell I (`MA_CeletialOdd_G1`)

1. **Skill ID:** `1381`
2. **Original name:** `MA_CeletialOdd_G1`
3. **Client display name:** Aetheric Spell I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 11 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 12 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 13 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 14 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 15 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 16 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 17 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 18 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 5 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=545`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=752 delta=34 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1381"`); `skill_tree.xml` (`skillId="1381"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1382] Pandaemonium Focus I (`MA_PandemoniumFocus_G1`)

1. **Skill ID:** `1382`
2. **Original name:** `MA_PandemoniumFocus_G1`
3. **Client display name:** Pandaemonium Focus I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 11 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 12 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 13 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 14 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 15 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 16 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 17 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 18 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 5 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=546`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=752 delta=34 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1382"`); `skill_tree.xml` (`skillId="1382"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1383] Frozen Shock IV (`MA_FrozenShock_G4`)

1. **Skill ID:** `1383`
2. **Original name:** `MA_FrozenShock_G4`
3. **Client display name:** Frozen Shock IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m; the target receives the status [%e1.SpellATK_Instant.AddEffect]. Chain Skill Level 2 Ice Chain, Frost – Frozen Shock
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainB_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `20000 ms` (`delay_id=115`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 185 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=378 delta=7 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainB_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.water_lv3; hit_fx=skill_frozenshock.frozenshock.hit_lv2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1383"`); `skill_tree.xml` (`skillId="1383"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=20000ms, MP 185 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1384] Flame Bolt V (`MA_FlameBolt_G5`)

1. **Skill ID:** `1384`
2. **Original name:** `MA_FlameBolt_G5`
3. **Client display name:** Flame Bolt V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1000 ms` (`delay_id=111`)
13. **Motion time:** motion=Pointfire (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 158 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=538 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_1h_lv3; fire_fx=FC_fire_evopoint.pointfire1.fire_lv3; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv2
24. **Animations and sound effects:** motion=Pointfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_9.ogg, Sounds/motion/swishverb2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1384"`); `skill_tree.xml` (`skillId="1384"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1000ms, MP 158 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1385] Absorb Energy IV (`MA_RefreshMind_G4`)

1. **Skill ID:** `1385`
2. **Original name:** `MA_RefreshMind_G4`
3. **Client display name:** Absorb Energy IV
4. **Original description:** Restores your MP by [%e1.MPHeal_Instant.Heal].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=120`)
13. **Motion time:** motion=heal (instant=True, speed=50); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=589 delta=6 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_conjnormal.conjnormal.cast_heal; fire_fx=fire_conjnormal.conjnormal.fire_heal; hit_fx=skill_refreshmind.refreshmind.hit_lv2
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1385"`); `skill_tree.xml` (`skillId="1385"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1386] Blaze V (`MA_IgnicBurn_G5`)

1. **Skill ID:** `1386`
2. **Original name:** `MA_IgnicBurn_G5`
3. **Client display name:** Blaze V
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Reduces the target’s [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. This debuff cannot be removed. Chain Skill Level 2 Flame Bolt – Blaze
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=118`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 224 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=498 delta=9 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(MagicalResist:200)
18. **Secondary effects:** none
19. **Effect duration:** e2: 30000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.fire_lv3; hit_fx=skill_ignicburn.ignicburn.hit_lv2
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1386"`); `skill_tree.xml` (`skillId="1386"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=0ms, cd=16000ms, MP 224 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -50 -> -200
30. **Corrections made:** chain_skill_prob: 100 -> removed; e2 StatDown MAGICAL_RESIST: -50 -> -200
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1388] Ice Chain V (`MA_IceGrab_G5`)

1. **Skill ID:** `1388`
2. **Original name:** `MA_IceGrab_G5`
3. **Client display name:** Ice Chain V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within [%First_Target_Valid_Distance]m of you, and reduces its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `10000 ms` (`delay_id=116`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 180 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=462 delta=11 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=100, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.water_lv3; hit_fx=FC_WI_icegrap.G2.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_water_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1388"`); `skill_tree.xml` (`skillId="1388"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=2000ms, cd=10000ms, MP 180 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1390] Stone Skin V (`MA_StoneSkin_G5`)

1. **Skill ID:** `1390`
2. **Original name:** `MA_StoneSkin_G5`
3. **Client display name:** Stone Skin V
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 395 (+10/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:1365); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1390"`); `skill_tree.xml` (`skillId="1390"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 395 (+10/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
30. **Corrections made:** e2 StatUp PVP_DEFEND_RATIO: 400 -> 500
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1391] Aetheric Spell II (`MA_CeletialOdd_G2`)

1. **Skill ID:** `1391`
2. **Original name:** `MA_CeletialOdd_G2`
3. **Client display name:** Aetheric Spell II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 22 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 23 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 24 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 25 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 26 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 27 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 28 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 29 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 30 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=545`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=1116 delta=50 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1391"`); `skill_tree.xml` (`skillId="1391"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1392] Aetheric Spell III (`MA_CeletialOdd_G3`)

1. **Skill ID:** `1392`
2. **Original name:** `MA_CeletialOdd_G3`
3. **Client display name:** Aetheric Spell III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 34 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 35 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 36 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 37 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 38 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 39 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 40 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 41 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 42 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=545`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=1721 delta=39 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1392"`); `skill_tree.xml` (`skillId="1392"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1393] Pandaemonium Focus II (`MA_PandemoniumFocus_G2`)

1. **Skill ID:** `1393`
2. **Original name:** `MA_PandemoniumFocus_G2`
3. **Client display name:** Pandaemonium Focus II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 22 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 23 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 24 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 25 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 26 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 27 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 28 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 29 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 30 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=546`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=1116 delta=50 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1393"`); `skill_tree.xml` (`skillId="1393"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1394] Pandaemonium Focus III (`MA_PandemoniumFocus_G3`)

1. **Skill ID:** `1394`
2. **Original name:** `MA_PandemoniumFocus_G3`
3. **Client display name:** Pandaemonium Focus III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 34 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 35 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 36 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 37 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 38 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 39 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 40 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 41 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 42 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=546`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=1721 delta=39 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1394"`); `skill_tree.xml` (`skillId="1394"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1424] Time and Space Jump I (`WI_DiemsionJump_G1`)

1. **Skill ID:** `1424`
2. **Original name:** `WI_DiemsionJump_G1`
3. **Client display name:** Time and Space Jump I
4. **Original description:** Teleport instantly [%e1.RandomMoveLoc.Distance]m ahead. Chain Skill Level 2 Remove Shock - Time and Space Jump
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=RandomMoveLoc, e2=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: ALL_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=548`)
13. **Motion time:** motion=none (instant=True, speed=100); instantaneous
14. **MP, HP, or other resource cost:** MP 100 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Dispel(0:119682, 255:)
18. **Secondary effects:** e1 RandomMoveLoc(r1=0, r2=30, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainH_1th (time=1500ms, prob=100%, alter=False, self=1); pre=ALL_ChainA_1th (precount=1)
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1424"`); `skill_tree.xml` (`skillId="1424"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RandomMoveLocEffect.java`
27. **Expected behavior on the official client:** execute e1=RandomMoveLoc, e2=Dispel according to client 5.0 (cast=0ms, cd=60000ms, MP 100 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1425] Refracting Shard I (`WI_MagicalChain_G1`)

1. **Skill ID:** `1425`
2. **Original name:** `WI_MagicalChain_G1`
3. **Client display name:** Refracting Shard I
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you, and absorbs MP equal to [%e1.SpellATKDrain_Instant.MPHeal]%% of the inflicted damage.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `3000 ms` (`delay_id=549`)
13. **Motion time:** motion=Pointfire5 (instant=False, speed=100); min=0.8s / max=0.8s / anim=1.5000001s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=208 delta=5 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_MagicalChain.G1.cast; fire_fx=FC_WI_MagicalChain.G1.fire; hit_fx=FC_WI_MagicalChain.G1.hit; ammo_fx=FC_WI_MagicalChain.G1.ammo
24. **Animations and sound effects:** motion=Pointfire5; voice=b_attack_water_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1425"`); `skill_tree.xml` (`skillId="1425"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=1000ms, cd=3000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1426] Elemental Ward I (`WI_ElementalSeal_G1`)

1. **Skill ID:** `1426`
2. **Original name:** `WI_ElementalSeal_G1`
3. **Client display name:** Elemental Ward I
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] and [%e2.StatUp.StatName] by [%e2.StatUp.Value] for [%e1.StatUp.RemainTime]. Stigma Skill.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=550`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 263 (+7/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(ElementalDefendAll:300); e2 StatUp(MagicalResist:300)
18. **Secondary effects:** none
19. **Effect duration:** e1: 40000ms; e2: 40000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=air, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_ElementalSeal.G1.fire
24. **Animations and sound effects:** motion=heal; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1426"`); `skill_tree.xml` (`skillId="1426"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 263 (+7/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** duration2: 60000 -> 40000
30. **Corrections made:** duration2: 60000 -> 40000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1428] Arcane Thunderbolt I (`WI_StormShock_G1`)

1. **Skill ID:** `1428`
2. **Original name:** `WI_StormShock_G1`
3. **Client display name:** Arcane Thunderbolt I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to the target within [%First_Target_Valid_Distance]m, and stuns them for a short time. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `40000 ms` (`delay_id=551`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 387 (+18/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=817 delta=20 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_StormShock.G1.cast; fire_fx=FC_WI_StormShock.G1.fire; hit_fx=FC_WI_StormShock.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1428"`); `skill_tree.xml` (`skillId="1428"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=stun according to client 5.0 (cast=1000ms, cd=40000ms, MP 387 (+18/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1429] Arcane Thunderbolt II (`WI_StormShock_G2`)

1. **Skill ID:** `1429`
2. **Original name:** `WI_StormShock_G2`
3. **Client display name:** Arcane Thunderbolt II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to the target within [%First_Target_Valid_Distance]m, and stuns them for a short time. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `40000 ms` (`delay_id=551`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 417 (+9/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=880 delta=18 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_StormShock.G1.cast; fire_fx=FC_WI_StormShock.G1.fire; hit_fx=FC_WI_StormShock.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1429"`); `skill_tree.xml` (`skillId="1429"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=stun according to client 5.0 (cast=1000ms, cd=40000ms, MP 417 (+9/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1430] Curse of Old Roots I (`WI_CursedCorruptTree_G1`)

1. **Skill ID:** `1430`
2. **Original name:** `WI_CursedCorruptTree_G1`
3. **Client display name:** Curse of Old Roots I
4. **Original description:** Transforms a target within a [%First_Target_Valid_Distance]m radius into a cursed tree for [%e1.Deform.RemainTime]. The transformed target cannot move or act. Once the target is attacked, the effect disappears immediately. If the target is a player, the duration is reduced. Chain Skill Level 2 Remove Shock – Curse of Old Roots
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Deform, e2=Sleep.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`DeBuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: ALL_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=10m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=552`)
13. **Motion time:** motion=Debuff (instant=True, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 269 (+12/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=25%
17. **Applied buffs and debuffs:** e2 Sleep(:)
18. **Secondary effects:** e1 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 20000ms; e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainH_1th (time=1500ms, prob=100%, alter=False, self=1); pre=ALL_ChainA_1th (precount=1); penalty=ALL_StunLike_G1_Dispel
23. **Visual effects:** cast_fx=FC_WI_Cursedtree.G1.cast; fire_fx=FC_WI_Cursedtree.G1.fire; hit_fx=FC_WI_Cursedtree.G1.hit
24. **Animations and sound effects:** motion=Debuff; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1430"`); `skill_tree.xml` (`skillId="1430"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Deform, e2=Sleep according to client 5.0 (cast=0ms, cd=60000ms, MP 269 (+12/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: removed obsolete Classic 4.x effects e3:statup
30. **Corrections made:** effects: removed obsolete Classic 4.x effects e3:statup
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1431] Exchange Vitality I (`WI_HPMPExchange_G1`)

1. **Skill ID:** `1431`
2. **Original name:** `WI_HPMPExchange_G1`
3. **Client display name:** Exchange Vitality I
4. **Original description:** Exchanges your current HP with your MP. Stigma Skill
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=SwitchHPMP_Instant.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=553`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SwitchHPMP_Instant(r1=0, r2=100, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_HPMPExchange.G1.fire
24. **Animations and sound effects:** motion=heal; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1431"`); `skill_tree.xml` (`skillId="1431"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SwitchHpMpEffect.java`
27. **Expected behavior on the official client:** execute e1=SwitchHPMP_Instant according to client 5.0 (cast=0ms, cd=180000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1432] Magic Assist I (`WI_ManaBoost_G1`)

1. **Skill ID:** `1432`
2. **Original name:** `WI_ManaBoost_G1`
3. **Client display name:** Magic Assist I
4. **Original description:** For [%e1.BoostSkillCastingTime.RemainTime], reduces the casting time of your magical skills by [%e1.BoostSkillCastingTime.CastingBonus]%% and increases [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e3.StatUp.StatName] by [%e3.StatUp.Value] and [%e4.StatUp.StatName] by [%e4.StatUp.Value].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=554`)
13. **Motion time:** motion=debuff2 (instant=False, speed=100); min=0.76666665s / max=0.76666665s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 734 (+15/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:10); e2 statup(MagicalSkillBoost:300); e3 StatUp(MagicalHitAccuracy:300); e4 statup(MagicalCritical:100)
18. **Secondary effects:** none
19. **Effect duration:** e1: 60000ms; e2: 60000ms; e3: 60000ms; e4: 60000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-; e4: pre=e3 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100; e3: noresist=True, elem=Fire, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_ManaBoost.G1.fire
24. **Animations and sound effects:** motion=debuff2; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1432"`); `skill_tree.xml` (`skillId="1432"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup according to client 5.0 (cast=0ms, cd=180000ms, MP 734 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1433] Wintry Armour I (`Wi_IcyShield_G1`)

1. **Skill ID:** `1433`
2. **Original name:** `Wi_IcyShield_G1`
3. **Client display name:** Wintry Armour I
4. **Original description:** You reflect [%e1.Reflector.FixedDamage] damage back to the enemy for [%e1.Reflector.RemainTime] when an enemy within [%e1.Reflector.MaxRange]m attacks you with [%e1.Reflector.Condition]. Also decreases their movement and attack speed for [%e2.Provoker.OtherSkill.e1.Snare.RemainTime] and the casting time of magic skills increases. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Reflector, e2=Provoker.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=555`)
13. **Motion time:** motion=elsummon2 (instant=True, speed=100); min=0.6333333s / max=0.6333333s / anim=1.3333333s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 734 (+15/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Reflector(:1000)
18. **Secondary effects:** e2 Provoker(r1=, r2=, r17=WI_IcyShield_G1_Proc)
19. **Effect duration:** e1: 30000ms; e2: 15000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=EveryHit prob=1000
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_Wi_IcyShield.G1.fire
24. **Animations and sound effects:** motion=elsummon2; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1433"`); `skill_tree.xml` (`skillId="1433"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ProvokerEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReflectorEffect.java`
27. **Expected behavior on the official client:** execute e1=Reflector, e2=Provoker according to client 5.0 (cast=0ms, cd=180000ms, MP 734 (+15/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e1 Reflector effectid: 153 -> 155
30. **Corrections made:** e1 Reflector effectid: 153 -> 155
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1434] Glacial Shard I (`WI_ZeroPoint_G1`)

1. **Skill ID:** `1434`
2. **Original name:** `WI_ZeroPoint_G1`
3. **Client display name:** Glacial Shard I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=556`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 1169 (+25/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=3852 delta=78 elem=Water
16. **Multipliers and attributes involved:** PvE=163%; PvP=45%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_ZeroPoint.G1.cast; fire_fx=FC_WI_ZeroPoint.G1.fire; hit_fx=FC_WI_ZeroPoint.G1.hit; pre_fx=FC_WI_ZeroPoint.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_swater_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1434"`); `skill_tree.xml` (`skillId="1434"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 1169 (+25/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; pvp_damage: 65 -> 45; value: 3669 -> 3852; delta: 75 -> 78; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; pvp_damage: 65 -> 45; value: 3669 -> 3852; delta: 75 -> 78; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1435] Wind Cut Down I (`WI_WindCutter_G1`)

1. **Skill ID:** `1435`
2. **Original name:** `WI_WindCutter_G1`
3. **Client display name:** Wind Cut Down I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m and reduces [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `16000 ms` (`delay_id=557`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 196 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=598 delta=10 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(ElementalDefendAll:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_WindCutter.G1.cast; fire_fx=FC_WI_WindCutter.G1.fire; hit_fx=FC_WI_WindCutter.G1.hit; interval_hit_fx=FC_STS.sts.Bleed_int; pre_fx=FC_WI_WindCutter.G1.pre
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_water_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1435"`); `skill_tree.xml` (`skillId="1435"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=800ms, cd=16000ms, MP 196 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=0)
30. **Corrections made:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=0)
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1436] Wind Cut Down II (`WI_WindCutter_G2`)

1. **Skill ID:** `1436`
2. **Original name:** `WI_WindCutter_G2`
3. **Client display name:** Wind Cut Down II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m and reduces [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `16000 ms` (`delay_id=557`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 217 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=664 delta=12 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(ElementalDefendAll:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_WindCutter.G1.cast; fire_fx=FC_WI_WindCutter.G1.fire; hit_fx=FC_WI_WindCutter.G1.hit; interval_hit_fx=FC_STS.sts.Bleed_int; pre_fx=FC_WI_WindCutter.G1.pre
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_water_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1436"`); `skill_tree.xml` (`skillId="1436"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=800ms, cd=16000ms, MP 217 (+6/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=20)
30. **Corrections made:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=20)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1437] Wind Cut Down III (`WI_WindCutter_G3`)

1. **Skill ID:** `1437`
2. **Original name:** `WI_WindCutter_G3`
3. **Client display name:** Wind Cut Down III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m and reduces [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `16000 ms` (`delay_id=557`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 257 (+5/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=746 delta=12 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(ElementalDefendAll:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_WindCutter.G1.cast; fire_fx=FC_WI_WindCutter.G1.fire; hit_fx=FC_WI_WindCutter.G1.hit; interval_hit_fx=FC_STS.sts.Bleed_int; pre_fx=FC_WI_WindCutter.G1.pre
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_water_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1437"`); `skill_tree.xml` (`skillId="1437"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=800ms, cd=16000ms, MP 257 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=40)
30. **Corrections made:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=40)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1438] Wind Cut Down IV (`WI_WindCutter_G4`)

1. **Skill ID:** `1438`
2. **Original name:** `WI_WindCutter_G4`
3. **Client display name:** Wind Cut Down IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m and reduces [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `16000 ms` (`delay_id=557`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 287 (+5/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=814 delta=14 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(ElementalDefendAll:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_WindCutter.G1.cast; fire_fx=FC_WI_WindCutter.G1.fire; hit_fx=FC_WI_WindCutter.G1.hit; interval_hit_fx=FC_STS.sts.Bleed_int; pre_fx=FC_WI_WindCutter.G1.pre
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_water_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1438"`); `skill_tree.xml` (`skillId="1438"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=800ms, cd=16000ms, MP 287 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=60)
30. **Corrections made:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=60)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1439] Illusion Storm I (`WI_IllusionStorm_G1`)

1. **Skill ID:** `1439`
2. **Original name:** `WI_IllusionStorm_G1`
3. **Client display name:** Illusion Storm I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on up to 6 targets within a 10m radius. Targets are stunned for [%e2.Stun.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=0)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=558`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 538 (+10/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=475 delta=8 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IllusionStorm.G1.fire; hit_fx=FC_WI_IllusionStorm.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1439"`); `skill_tree.xml` (`skillId="1439"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=180000ms, MP 538 (+10/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1440] Illusion I (`WI_IllusionDance_G1`)

1. **Skill ID:** `1440`
2. **Original name:** `WI_IllusionDance_G1`
3. **Client display name:** Illusion I
4. **Original description:** Heals one of your special physical conditions and allows you to evade physical attacks [%e2.AlwaysDodge.Count] times and resist magic attacks [%e3.AlwaysResist.Count] times for [%e2.AlwaysDodge.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=DispelDebuffPhysical, e2=AlwaysDodge, e3=AlwaysResist.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=560`)
13. **Motion time:** motion=alterfire (instant=True, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 269 (+5/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 AlwaysDodge(2:); e3 AlwaysResist(1:)
18. **Secondary effects:** e1 DispelDebuffPhysical(r1=0, r2=1, r17=0)
19. **Effect duration:** e2: 10000ms; e3: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_IllusionDance.G1.cast; fire_fx=FC_WI_IllusionDance.G1.fire
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1440"`); `skill_tree.xml` (`skillId="1440"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/AlwaysDodgeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/AlwaysResistEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelDebuffPhysicalEffect.java`
27. **Expected behavior on the official client:** execute e1=DispelDebuffPhysical, e2=AlwaysDodge, e3=AlwaysResist according to client 5.0 (cast=0ms, cd=60000ms, MP 269 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: added missing e3 AlwaysResist (value=2, 10000ms, effectid=204)
30. **Corrections made:** effects: added missing e3 AlwaysResist (value=2, 10000ms, effectid=204)
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1441] Summon Rock I (`WI_RockFall_G1`)

1. **Skill ID:** `1441`
2. **Original name:** `WI_RockFall_G1`
3. **Client display name:** Summon Rock I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within a [%First_Target_Valid_Distance]m radius. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=561`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 404 (+8/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=713 delta=12 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_RockFall.G1.fire; hit_fx=FC_WI_RockFall.G1.hit; pre_fx=FC_WI_RockFall.G1.Pre
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1441"`); `skill_tree.xml` (`skillId="1441"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 404 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1442] Supplication of Focus I (`WI_SoulGain_G1`)

1. **Skill ID:** `1442`
2. **Original name:** `WI_SoulGain_G1`
3. **Client display name:** Supplication of Focus I
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] for [%e1.StatUp.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=562`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 134 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalHitAccuracy:1000)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_Soulgain.g1.fire
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1442"`); `skill_tree.xml` (`skillId="1442"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 134 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1443] Sleeping Storm I (`WI_SleepingStorm_G1`)

1. **Skill ID:** `1443`
2. **Original name:** `WI_SleepingStorm_G1`
3. **Client display name:** Sleeping Storm I
4. **Original description:** Forces a target up to [%First_Target_Valid_Distance]m away and up to 6 enemies within a 12m radius of the target to fall asleep for [%e1.Sleep.RemainTime]. If the target is a player, the duration is reduced. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=12m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `120000 ms` (`delay_id=563`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 512 (+10/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=40%
17. **Applied buffs and debuffs:** e1 Sleep(:)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=200, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SleepingStorm.G1.cast; fire_fx=FC_WI_SleepingStorm.G1.fire; hit_fx=FC_WI_SleepingStorm.G1.hit; status_fx=sts_sleep.sleep.status; pre_fx=FC_WI_SleepingStorm.G1.pre
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1443"`); `skill_tree.xml` (`skillId="1443"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep according to client 5.0 (cast=1000ms, cd=120000ms, MP 512 (+10/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: removed obsolete Classic 4.x effects e2:statup
30. **Corrections made:** effects: removed obsolete Classic 4.x effects e2:statup
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1444] Flame Spray I (`WI_FlameStrike_G1`)

1. **Skill ID:** `1444`
2. **Original name:** `WI_FlameStrike_G1`
3. **Client display name:** Flame Spray I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3500 ms`
12. **Cooldown:** `30000 ms` (`delay_id=564`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 878 (+17/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2549 delta=48 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=70%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_FlameStrike.G1.cast; fire_fx=FC_WI_FlameStrike.G1.fire; hit_fx=FC_WI_FlameStrike.G1.hit; pre_fx=FC_WI_FlameStrike.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1444"`); `skill_tree.xml` (`skillId="1444"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=3500ms, cd=30000ms, MP 878 (+17/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1445] Boon of Iron-Clad I (`WI_PhysicalWall_G1`)

1. **Skill ID:** `1445`
2. **Original name:** `WI_PhysicalWall_G1`
3. **Client display name:** Boon of Iron-Clad I
4. **Original description:** Creates a protective shield that blocks all attacks and increases [%e2.StatUp.StatName] by [%e2.StatUp.Value] for [%e1.Shield.RemainTime]. (The shield blocks a total of [%e1.Shield.ShieldValue] damage).
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=565`)
13. **Motion time:** motion=alterfire (instant=True, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 352 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:100); e2 StatUp(arStunLike:1000)
18. **Secondary effects:** none
19. **Effect duration:** e1: 5000ms; e2: 5000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_PhysicalWall.G1.cast; fire_fx=FC_WI_PhysicalWall.G1.fire
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1445"`); `skill_tree.xml` (`skillId="1445"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 352 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1446] Ice Harpoon I (`WI_Stigma_IceLance_G1`)

1. **Skill ID:** `1446`
2. **Original name:** `WI_Stigma_IceLance_G1`
3. **Client display name:** Ice Harpoon I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2500 ms`
12. **Cooldown:** `6000 ms` (`delay_id=591`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 281 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1120 delta=0 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_IceLance.G1.cast; fire_fx=FC_WI_IceLance.G1.fire; hit_fx=FC_WI_IceLance.G1.hit; ammo_fx=FC_WI_IceLance.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1446"`); `skill_tree.xml` (`skillId="1446"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2500ms, cd=6000ms, MP 281 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1447] Big Magma Eruption I (`WI_Light_Stigma_VolcanicFlame_G1`)

1. **Skill ID:** `1447`
2. **Original name:** `WI_Light_Stigma_VolcanicFlame_G1`
3. **Client display name:** Big Magma Eruption I
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=570`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 562 (+8/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1613 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_VolcanicFlame.G1.cast; fire_fx=FC_wi_VolcanicFlame.G1.fire; hit_fx=FC_wi_VolcanicFlame.G1.hit; interval_hit_fx=FC_wi_VolcanicFlame.G1.interval; pre_fx=skill_wi_VolcanicFlame.VolcanicFlame.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1447"`); `skill_tree.xml` (`skillId="1447"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 562 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1448] Lava Tempest I (`WI_Dark_Stigma_LavaWave_G1`)

1. **Skill ID:** `1448`
2. **Original name:** `WI_Dark_Stigma_LavaWave_G1`
3. **Client display name:** Lava Tempest I
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=571`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 562 (+8/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1613 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_LavaWave.G1.cast; fire_fx=FC_wi_LavaWave.G1.fire; hit_fx=FC_wi_LavaWave.G1.hit; interval_hit_fx=FC_wi_LavaWave.G1.interval; pre_fx=skill_wi_LavaWave.LavaWave.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1448"`); `skill_tree.xml` (`skillId="1448"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 562 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1449] Ancestral Magma Eruption I (`WI_Light_Stigma_AtomicEnergy_G1`)

1. **Skill ID:** `1449`
2. **Original name:** `WI_Light_Stigma_AtomicEnergy_G1`
3. **Client display name:** Ancestral Magma Eruption I
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=570`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 499 (+7/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1313 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AtomicEnergy.G1.cast; fire_fx=FC_WI_AtomicEnergy.G1.fire; hit_fx=FC_WI_AtomicEnergy.G1.hit; interval_hit_fx=FC_WI_AtomicEnergy.G1.interval; pre_fx=skill_WI_AtomicEnergy.AtomicEnergy.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1449"`); `skill_tree.xml` (`skillId="1449"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 499 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1450] Ancestral Lava Tsunami I (`WI_Dark_Stigma_AtomicEnergy_G1`)

1. **Skill ID:** `1450`
2. **Original name:** `WI_Dark_Stigma_AtomicEnergy_G1`
3. **Client display name:** Ancestral Lava Tsunami I
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=571`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 499 (+7/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1313 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AtomicEnergy.G1.cast; fire_fx=FC_WI_AtomicEnergy.G1.fire; hit_fx=FC_WI_AtomicEnergy.G1.hit; interval_hit_fx=FC_WI_AtomicEnergy.G1.interval; pre_fx=skill_WI_AtomicEnergy.AtomicEnergy.pre_dark
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1450"`); `skill_tree.xml` (`skillId="1450"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 499 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1451] Soul Absorption II (`WI_SoulEater_G2`)

1. **Skill ID:** `1451`
2. **Original name:** `WI_SoulEater_G2`
3. **Client display name:** Soul Absorption II
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you, and absorbs MP equal to [%e1.SpellATKDrain_Instant.MPHeal]%% of the inflicted damage.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=605`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** HP_RATIO 10 (+0/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=729 delta=13 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_water_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.water_lv3; hit_fx=FC_WI_SoulEater.G1.hit
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_swater_a; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1451"`); `skill_tree.xml` (`skillId="1451"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=2000ms, cd=60000ms, HP_RATIO 10 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1452] Kaisinel's Wrath I (`WI_DivineSlayer_G1`)

1. **Skill ID:** `1452`
2. **Original name:** `WI_DivineSlayer_G1`
3. **Client display name:** Kaisinel's Wrath I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within a [%First_Target_Valid_Distance]m radius and up to 5 enemies within a 10m radius of the target. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Asmodian or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=5, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=567`)
13. **Motion time:** motion=elsummon3 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.6000001s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1783 delta=32 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_DivineSlayer.G1.cast; fire_fx=FC_WI_DivineSlayer.G1.fire; hit_fx=FC_WI_DivineSlayer.G1.hit; interval_hit_fx=FC_WI_DivineSlayer.G1.interval; pre_fx=skill_WI_DivineSlayer.DivineSlayer.pre_beam
24. **Animations and sound effects:** motion=elsummon3; voice=b_attack_sfire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1452"`); `skill_tree.xml` (`skillId="1452"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1453] Lumiel's Wrath I (`WI_AbysalSlayer_G1`)

1. **Skill ID:** `1453`
2. **Original name:** `WI_AbysalSlayer_G1`
3. **Client display name:** Lumiel's Wrath I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within a [%First_Target_Valid_Distance]m radius and up to 5 enemies within a 10m radius of the target. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Elyos or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=5, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=568`)
13. **Motion time:** motion=elsummon3 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.6000001s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1783 delta=32 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AbysalSlayer.G1.cast; fire_fx=FC_WI_AbysalSlayer.G1.fire; hit_fx=FC_WI_AbysalSlayer.G1.hit; pre_fx=skill_WI_AbysalSlayer.AbysalSlayer_G1.pre
24. **Animations and sound effects:** motion=elsummon3; voice=b_attack_sfire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1453"`); `skill_tree.xml` (`skillId="1453"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1454] Curse of Roots I (`WI_CursedTree_G1`)

1. **Skill ID:** `1454`
2. **Original name:** `WI_CursedTree_G1`
3. **Client display name:** Curse of Roots I
4. **Original description:** Transforms the target into a tree for [%e1.Deform.RemainTime] seconds. The transformed target cannot move or act. Once the target is attacked, the effect disappears immediately. If the target is a player, the duration is reduced. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Deform, e2=Sleep.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`DeBuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1500 ms`
12. **Cooldown:** `30000 ms` (`delay_id=569`)
13. **Motion time:** motion=Debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 74 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=40%
17. **Applied buffs and debuffs:** e2 Sleep(:)
18. **Secondary effects:** e1 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 20000ms; e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=-50, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_Cursedtree.G1.cast; fire_fx=FC_WI_Cursedtree.G1.fire; hit_fx=FC_WI_Cursedtree.G1.hit; interval_hit_fx=skill_delayburst.delayburst.inteval_lv1
24. **Animations and sound effects:** motion=Debuff; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1454"`); `skill_tree.xml` (`skillId="1454"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Deform, e2=Sleep according to client 5.0 (cast=1500ms, cd=30000ms, MP 74 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: removed obsolete Classic 4.x effects e3:statup
30. **Corrections made:** effects: removed obsolete Classic 4.x effects e3:statup
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1455] Magma Eruption I (`WI_Light_AtomicEnergy_G1`)

1. **Skill ID:** `1455`
2. **Original name:** `WI_Light_AtomicEnergy_G1`
3. **Client display name:** Magma Eruption I
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 26 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 27 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 28 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 29 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 30 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 31 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 32 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 33 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=570`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 499 (+7/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1313 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AtomicEnergy.G1.cast; fire_fx=FC_WI_AtomicEnergy.G1.fire; hit_fx=FC_WI_AtomicEnergy.G1.hit; interval_hit_fx=FC_WI_AtomicEnergy.G1.interval; pre_fx=skill_WI_AtomicEnergy.AtomicEnergy.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1455"`); `skill_tree.xml` (`skillId="1455"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 499 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1456] Lava Tsunami I (`WI_Dark_AtomicEnergy_G1`)

1. **Skill ID:** `1456`
2. **Original name:** `WI_Dark_AtomicEnergy_G1`
3. **Client display name:** Lava Tsunami I
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 26 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 27 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 28 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 29 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 30 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 31 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 32 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 33 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=571`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 499 (+7/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1313 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AtomicEnergy.G1.cast; fire_fx=FC_WI_AtomicEnergy.G1.fire; hit_fx=FC_WI_AtomicEnergy.G1.hit; interval_hit_fx=FC_WI_AtomicEnergy.G1.interval; pre_fx=skill_WI_AtomicEnergy.AtomicEnergy.pre_dark
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1456"`); `skill_tree.xml` (`skillId="1456"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 499 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1457] Ice Sheet I (`WI_Dark_FrostPillar_G1`)

1. **Skill ID:** `1457`
2. **Original name:** `WI_Dark_FrostPillar_G1`
3. **Client display name:** Ice Sheet I
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 150 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv2; fire_fx=FC_fire_evopoint.pointfire2.water_lv2; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1457"`); `skill_tree.xml` (`skillId="1457"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 150 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1458] Illusion Gate I (`WI_Dark_IllusionGate_G1`)

1. **Skill ID:** `1458`
2. **Original name:** `WI_Dark_IllusionGate_G1`
3. **Client display name:** Illusion Gate I
4. **Original description:** Summons the Magical Gate through which the group members including the caster can return to Pandaemonium.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SummonGroupGate.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=3m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `5000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=379`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 383 (+11/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonGroupGate(r1=0, r2=60, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1458"`); `skill_tree.xml` (`skillId="1458"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonGroupGateEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonGroupGate according to client 5.0 (cast=5000ms, cd=60000ms, MP 383 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1459] Delayed Blast I (`WI_DelayedExplosion_G1`)

1. **Skill ID:** `1459`
2. **Original name:** `WI_DelayedExplosion_G1`
3. **Client display name:** Delayed Blast I
4. **Original description:** Inflicts [%e1.DelayedSpellATK_Instant.Damage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, after a delay of [%e1.DelayedSpellATK_Instant.DelayedTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=112`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 63 (+3/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=291 delta=12 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv2; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv2; hit_fx=FC_WI_delayedexplosion.G1.hit; interval_hit_fx=skill_delayburst.delayburst.inteval_lv1
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1459"`); `skill_tree.xml` (`skillId="1459"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=30000ms, MP 63 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1460] Delayed Blast II (`WI_DelayedExplosion_G2`)

1. **Skill ID:** `1460`
2. **Original name:** `WI_DelayedExplosion_G2`
3. **Client display name:** Delayed Blast II
4. **Original description:** Inflicts [%e1.DelayedSpellATK_Instant.Damage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, after a delay of [%e1.DelayedSpellATK_Instant.DelayedTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=112`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 106 (+2/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=450 delta=11 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv3; hit_fx=FC_WI_delayedexplosion.G1.hit; interval_hit_fx=skill_delayburst.delayburst.inteval_lv1
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1460"`); `skill_tree.xml` (`skillId="1460"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=30000ms, MP 106 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1463] Blind Leap I (`WI_DimensionDoor_G1`)

1. **Skill ID:** `1463`
2. **Original name:** `WI_DimensionDoor_G1`
3. **Client display name:** Blind Leap I
4. **Original description:** Instantly teleports the caster up to [%e1.RandomMoveLoc.Distance]m, and restores mobility and full movement speed.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=RandomMoveLoc, e2=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=375`)
13. **Motion time:** motion=none (instant=True, speed=50); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RandomMoveLoc(r1=0, r2=15, r17=); e2 Dispel(r1=Effect_Type, r2=Root, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1463"`); `skill_tree.xml` (`skillId="1463"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RandomMoveLocEffect.java`
27. **Expected behavior on the official client:** execute e1=RandomMoveLoc, e2=Dispel according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1464] Aether Flame I (`WI_FireShooter_G1`)

1. **Skill ID:** `1464`
2. **Original name:** `WI_FireShooter_G1`
3. **Client display name:** Aether Flame I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target immobilized in mid-air and within [%First_Target_Valid_Distance]m of you.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: OpenAerial
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `500 ms` (`delay_id=574`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 118 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=360 delta=8 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=skill_fireshooter.FireShooter.fire; hit_fx=FC_wi_FireShooter.G1.hit
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_sfire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1464"`); `skill_tree.xml` (`skillId="1464"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=500ms, MP 118 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1465] Flame Cage I (`WI_FlameCage_G1`)

1. **Skill ID:** `1465`
2. **Original name:** `WI_FlameCage_G1`
3. **Client display name:** Flame Cage I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, and deals further [%e2.SpellATK.Damage] damage every [%e2.SpellATK.CheckTime] for [%e2.SpellATK.RemainTime]. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=SpellATK.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `5000 ms` (`delay_id=114`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 47 (+1/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=69 delta=2 elem=Fire; e2 SpellATK (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 15000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv2; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv2; hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2; interval_hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1465"`); `skill_tree.xml` (`skillId="1465"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=SpellATK according to client 5.0 (cast=0ms, cd=5000ms, MP 47 (+1/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1466] Flame Cage II (`WI_FlameCage_G2`)

1. **Skill ID:** `1466`
2. **Original name:** `WI_FlameCage_G2`
3. **Client display name:** Flame Cage II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, and deals further [%e2.SpellATK.Damage] damage every [%e2.SpellATK.CheckTime] for [%e2.SpellATK.RemainTime]. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=SpellATK.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `5000 ms` (`delay_id=114`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 58 (+1/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=99 delta=3 elem=Fire; e2 SpellATK (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 15000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv2; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv2; hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2; interval_hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1466"`); `skill_tree.xml` (`skillId="1466"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=SpellATK according to client 5.0 (cast=0ms, cd=5000ms, MP 58 (+1/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1467] Flame Cage III (`WI_FlameCage_G3`)

1. **Skill ID:** `1467`
2. **Original name:** `WI_FlameCage_G3`
3. **Client display name:** Flame Cage III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, and deals further [%e2.SpellATK.Damage] damage every [%e2.SpellATK.CheckTime] for [%e2.SpellATK.RemainTime]. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=SpellATK.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `5000 ms` (`delay_id=114`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 74 (+1/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=135 delta=3 elem=Fire; e2 SpellATK (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 15000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv3; hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2; interval_hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1467"`); `skill_tree.xml` (`skillId="1467"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=SpellATK according to client 5.0 (cast=0ms, cd=5000ms, MP 74 (+1/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1469] Winter Binding I (`WI_FrozenField_G1`)

1. **Skill ID:** `1469`
2. **Original name:** `WI_FrozenField_G1`
3. **Client display name:** Winter Binding I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] water damage on the enemies within a 15m radius of you, and immobilises them for [%e2.Root.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Root.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=15m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=373`)
13. **Motion time:** motion=Areafire2 (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0666666s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 82 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=23 delta=1 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Root(:30)
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainN_1th (time=3000ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h; fire_fx=FC_WI_frozenfield.G1.fire; hit_fx=skill_areadd.areadd.hit_water1; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Areafire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1469"`); `skill_tree.xml` (`skillId="1469"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Root according to client 5.0 (cast=0ms, cd=60000ms, MP 82 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1470] Winter Binding II (`WI_FrozenField_G2`)

1. **Skill ID:** `1470`
2. **Original name:** `WI_FrozenField_G2`
3. **Client display name:** Winter Binding II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] water damage on the enemies within a 15m radius of you, and immobilises them for [%e2.Root.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Root.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=15m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=373`)
13. **Motion time:** motion=Areafire2 (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0666666s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 117 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=32 delta=1 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Root(:30)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainN_1th (time=3000ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h; fire_fx=FC_WI_frozenfield.G2.fire; hit_fx=skill_areadd.areadd.hit_water1; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Areafire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1470"`); `skill_tree.xml` (`skillId="1470"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Root according to client 5.0 (cast=0ms, cd=60000ms, MP 117 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1471] Winter Binding III (`WI_FrozenField_G3`)

1. **Skill ID:** `1471`
2. **Original name:** `WI_FrozenField_G3`
3. **Client display name:** Winter Binding III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] water damage on the enemies within a 15m radius of you, and immobilises them for [%e2.Root.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Root.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=15m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=373`)
13. **Motion time:** motion=Areafire2 (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0666666s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 169 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=44 delta=1 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Root(:30)
18. **Secondary effects:** none
19. **Effect duration:** e2: 14000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainN_1th (time=3000ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h; fire_fx=FC_WI_frozenfield.G2.fire; hit_fx=skill_areadd.areadd.hit_water1; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Areafire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1471"`); `skill_tree.xml` (`skillId="1471"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Root according to client 5.0 (cast=0ms, cd=60000ms, MP 169 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1472] Gain Mana I (`WI_GainMana_G1`)

1. **Skill ID:** `1472`
2. **Original name:** `WI_GainMana_G1`
3. **Client display name:** Gain Mana I
4. **Original description:** Immediately restores [%e1.MPHeal_Instant.Heal] MP and then [%e2.MPHeal.CheckTimeHeal] MP every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=BUFF (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=576`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=210 delta=2 elem=Water; e2 MPHeal (DoT/HoT): val=0 tick=1000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 5000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_wi_gainmana.G1.fire; status_fx=FC_wi_gainmana.G1.sts; interval_hit_fx=skill_healing.healing.hit_normal
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1472"`); `skill_tree.xml` (`skillId="1472"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=0ms, cd=60000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1481] Ice Sheet I (`WI_Light_FrostPillar_G1`)

1. **Skill ID:** `1481`
2. **Original name:** `WI_Light_FrostPillar_G1`
3. **Client display name:** Ice Sheet I
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 150 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv2; fire_fx=FC_fire_evopoint.pointfire2.water_lv2; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1481"`); `skill_tree.xml` (`skillId="1481"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 150 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1482] Illusion Gate I (`WI_Light_IllusionGate_G1`)

1. **Skill ID:** `1482`
2. **Original name:** `WI_Light_IllusionGate_G1`
3. **Client display name:** Illusion Gate I
4. **Original description:** Summons the Magical Gate through which the group members including the caster can return to Sanctum.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SummonGroupGate.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=3m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `5000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=379`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 383 (+11/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonGroupGate(r1=0, r2=60, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1482"`); `skill_tree.xml` (`skillId="1482"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonGroupGateEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonGroupGate according to client 5.0 (cast=5000ms, cd=60000ms, MP 383 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1483] Magic Fist I (`WI_MagicFist_G1`)

1. **Skill ID:** `1483`
2. **Original name:** `WI_MagicFist_G1`
3. **Client display name:** Magic Fist I
4. **Original description:** Strikes down a target immobilized in mid-air that is within [%First_Target_Valid_Distance]m of you and inflicts [%e1.SpellATK_Instant.FixDamage] damage.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant, e2=CloseAerial.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: OpenAerial
9. **Restrictions:** CancelRate=5
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=436`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 214 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1031 delta=24 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e2 CloseAerial(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=skill_magicfist.magicfist.fire; hit_fx=FC_wi_MagicFist.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1483"`); `skill_tree.xml` (`skillId="1483"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/CloseAerialEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=CloseAerial according to client 5.0 (cast=0ms, cd=10000ms, MP 214 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1484] Fire Burst I (`WI_MassExplosion_G1`)

1. **Skill ID:** `1484`
2. **Original name:** `WI_MassExplosion_G1`
3. **Client display name:** Fire Burst I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m of you and on up to 6 enemies within a 7m radius of the target. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=7m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `12000 ms` (`delay_id=371`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 178 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=650 delta=14 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.fire_lv3; hit_fx=skill_areadd.areadd.hit_fire_1; pre_fx=skill_areadd.areadd.pre_fire1
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1484"`); `skill_tree.xml` (`skillId="1484"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=12000ms, MP 178 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 542 -> 650; delta: 12 -> 14
30. **Corrections made:** value: 542 -> 650; delta: 12 -> 14
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1485] Fire Burst II (`WI_MassExplosion_G2`)

1. **Skill ID:** `1485`
2. **Original name:** `WI_MassExplosion_G2`
3. **Client display name:** Fire Burst II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m of you and on up to 6 enemies within a 7m radius of the target. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=7m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `12000 ms` (`delay_id=371`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 228 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=842 delta=13 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.fire_lv3; hit_fx=skill_areadd.areadd.hit_fire_1; pre_fx=skill_areadd.areadd.pre_fire2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1485"`); `skill_tree.xml` (`skillId="1485"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=12000ms, MP 228 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 702 -> 842; delta: 11 -> 13
30. **Corrections made:** value: 702 -> 842; delta: 11 -> 13
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1486] Fire Burst III (`WI_MassExplosion_G3`)

1. **Skill ID:** `1486`
2. **Original name:** `WI_MassExplosion_G3`
3. **Client display name:** Fire Burst III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m of you and on up to 6 enemies within a 7m radius of the target. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=7m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `12000 ms` (`delay_id=371`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 255 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=980 delta=24 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.fire_lv3; hit_fx=skill_areadd.areadd.hit_fire_1; pre_fx=skill_areadd.areadd.pre_fire2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1486"`); `skill_tree.xml` (`skillId="1486"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=12000ms, MP 255 (+6/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 817 -> 980; delta: 20 -> 24
30. **Corrections made:** value: 817 -> 980; delta: 20 -> 24
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1495] Sleep I (`WI_Sleep_G1`)

1. **Skill ID:** `1495`
2. **Original name:** `WI_Sleep_G1`
3. **Client display name:** Sleep I
4. **Original description:** Forces a target within [%First_Target_Valid_Distance]m to fall asleep for [%e1.Sleep.RemainTime]. If the target is a player, the duration is reduced.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep, e2=Deform.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `15000 ms` (`delay_id=374`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 110 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=40%
17. **Applied buffs and debuffs:** e1 Sleep(:)
18. **Secondary effects:** e2 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 20000ms; e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=-50, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_debuff.debuff.debuff_normal; fire_fx=fire_debuff.debuff.debuff_normal; hit_fx=sts_sleep.sleep.hit; status_fx=sts_sleep.sleep.status
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1495"`); `skill_tree.xml` (`skillId="1495"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep, e2=Deform according to client 5.0 (cast=2000ms, cd=15000ms, MP 110 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2: replaced obsolete statup with official Deform (model=0, effectid=175, 20s)
30. **Corrections made:** e2: replaced obsolete statup with official Deform (model=0, effectid=175, 20s)
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1497] Tranquillising Cloud I (`WI_SleepingCloud_G1`)

1. **Skill ID:** `1497`
2. **Original name:** `WI_SleepingCloud_G1`
3. **Client display name:** Tranquillising Cloud I
4. **Original description:** Forces a target within [%First_Target_Valid_Distance]m of you and enemies within a 5m radius of the target to fall asleep for [%e1.Sleep.RandomTime]~[%e1.Sleep.RemainTime].
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=5m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `180000 ms` (`delay_id=388`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Sleep(:)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms (rand -10000ms)
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=100, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SleepingCloud.G1.cast; fire_fx=FC_WI_SleepingCloud.G1.fire; hit_fx=FC_WI_SleepingCloud.G1.hit; status_fx=sts_sleep.sleep.status; pre_fx=FC_WI_SleepingCloud.G1.pre
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1497"`); `skill_tree.xml` (`skillId="1497"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep according to client 5.0 (cast=2000ms, cd=180000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1498] Soul Freeze I (`WI_SoulFreeze_G1`)

1. **Skill ID:** `1498`
2. **Original name:** `WI_SoulFreeze_G1`
3. **Client display name:** Soul Freeze I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical damage on a target within [%First_Target_Valid_Distance]m as well as silencing it for [%e2.Silence.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Silence.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 22 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=389`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 233 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=614 delta=13 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Silence(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 8000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3; hit_fx=FC_WI_SoulFreeze.G1.hit; status_fx=FC_WI_SoulFreeze.G1.sts
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_water_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1498"`); `skill_tree.xml` (`skillId="1498"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SilenceEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Silence according to client 5.0 (cast=1000ms, cd=30000ms, MP 233 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1503] Aether's Hold I (`WI_WizardryHook_G1`)

1. **Skill ID:** `1503`
2. **Original name:** `WI_WizardryHook_G1`
3. **Client display name:** Aether's Hold I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magic damage to a target within [%First_Target_Valid_Distance]m, and causes it to become [%e1.SpellATK_Instant.AddEffect].
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2800 ms`
12. **Cooldown:** `60000 ms` (`delay_id=435`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 134 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=266 delta=8 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv2; fire_fx=skill_wizardryhook.wizardryhook.fire; hit_fx=FC_WI_wizardryhook.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1503"`); `skill_tree.xml` (`skillId="1503"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2800ms, cd=60000ms, MP 134 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1504] Aether's Hold II (`WI_WizardryHook_G2`)

1. **Skill ID:** `1504`
2. **Original name:** `WI_WizardryHook_G2`
3. **Client display name:** Aether's Hold II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magic damage to a target within [%First_Target_Valid_Distance]m, and causes it to become [%e1.SpellATK_Instant.AddEffect].
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2800 ms`
12. **Cooldown:** `60000 ms` (`delay_id=435`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 193 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=362 delta=8 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_wizardryhook.wizardryhook.fire; hit_fx=FC_WI_wizardryhook.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1504"`); `skill_tree.xml` (`skillId="1504"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2800ms, cd=60000ms, MP 193 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1506] Aether's Hold III (`WI_WizardryHook_G3`)

1. **Skill ID:** `1506`
2. **Original name:** `WI_WizardryHook_G3`
3. **Client display name:** Aether's Hold III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magic damage to a target within [%First_Target_Valid_Distance]m, and causes it to become [%e1.SpellATK_Instant.AddEffect].
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2800 ms`
12. **Cooldown:** `60000 ms` (`delay_id=435`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 240 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=462 delta=11 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_wizardryhook.wizardryhook.fire; hit_fx=FC_WI_wizardryhook.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1506"`); `skill_tree.xml` (`skillId="1506"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2800ms, cd=60000ms, MP 240 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1508] Aether Flame II (`WI_FireShooter_G2`)

1. **Skill ID:** `1508`
2. **Original name:** `WI_FireShooter_G2`
3. **Client display name:** Aether Flame II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target immobilized in mid-air and within [%First_Target_Valid_Distance]m of you.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: OpenAerial
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `500 ms` (`delay_id=574`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 154 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=476 delta=8 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=skill_fireshooter.FireShooter.fire; hit_fx=FC_wi_FireShooter.G1.hit
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_sfire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1508"`); `skill_tree.xml` (`skillId="1508"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=500ms, MP 154 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1509] Gain Mana II (`WI_GainMana_G2`)

1. **Skill ID:** `1509`
2. **Original name:** `WI_GainMana_G2`
3. **Client display name:** Gain Mana II
4. **Original description:** Immediately restores [%e1.MPHeal_Instant.Heal] MP and then [%e2.MPHeal.CheckTimeHeal] MP every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=BUFF (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=576`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=300 delta=2 elem=Water; e2 MPHeal (DoT/HoT): val=0 tick=1000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 5000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_wi_gainmana.G1.fire; status_fx=FC_wi_gainmana.G1.sts; interval_hit_fx=skill_healing.healing.hit_normal
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1509"`); `skill_tree.xml` (`skillId="1509"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=0ms, cd=60000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1512] Delayed Blast III (`WI_DelayedExplosion_G3`)

1. **Skill ID:** `1512`
2. **Original name:** `WI_DelayedExplosion_G3`
3. **Client display name:** Delayed Blast III
4. **Original description:** Inflicts [%e1.DelayedSpellATK_Instant.Damage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, after a delay of [%e1.DelayedSpellATK_Instant.DelayedTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=112`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 136 (+3/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=578 delta=11 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv3; hit_fx=FC_WI_delayedexplosion.G1.hit; interval_hit_fx=skill_delayburst.delayburst.inteval_lv1
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1512"`); `skill_tree.xml` (`skillId="1512"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=30000ms, MP 136 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1516] Ice Sheet II (`WI_Light_FrostPillar_G2`)

1. **Skill ID:** `1516`
2. **Original name:** `WI_Light_FrostPillar_G2`
3. **Client display name:** Ice Sheet II
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 209 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1516"`); `skill_tree.xml` (`skillId="1516"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 209 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1517] Ice Sheet II (`WI_Dark_FrostPillar_G2`)

1. **Skill ID:** `1517`
2. **Original name:** `WI_Dark_FrostPillar_G2`
3. **Client display name:** Ice Sheet II
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 209 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1517"`); `skill_tree.xml` (`skillId="1517"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 209 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1520] Winter Binding IV (`WI_FrozenField_G4`)

1. **Skill ID:** `1520`
2. **Original name:** `WI_FrozenField_G4`
3. **Client display name:** Winter Binding IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] water damage on the enemies within a 15m radius of you, and immobilises them for [%e2.Root.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Root.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=15m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=373`)
13. **Motion time:** motion=Areafire2 (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0666666s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 210 (+5/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=59 delta=1 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Root(:30)
18. **Secondary effects:** none
19. **Effect duration:** e2: 14000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainN_1th (time=3000ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h; fire_fx=FC_WI_frozenfield.G2.fire; hit_fx=skill_areadd.areadd.hit_water1; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Areafire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1520"`); `skill_tree.xml` (`skillId="1520"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Root according to client 5.0 (cast=0ms, cd=60000ms, MP 210 (+5/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1523] Magic Fist II (`WI_MagicFist_G2`)

1. **Skill ID:** `1523`
2. **Original name:** `WI_MagicFist_G2`
3. **Client display name:** Magic Fist II
4. **Original description:** Strikes down a target immobilized in mid-air that is within [%First_Target_Valid_Distance]m of you and inflicts [%e1.SpellATK_Instant.FixDamage] damage.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant, e2=CloseAerial.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: OpenAerial
9. **Restrictions:** CancelRate=5
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=436`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 284 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1312 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e2 CloseAerial(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=skill_magicfist.magicfist.fire; hit_fx=FC_wi_MagicFist.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1523"`); `skill_tree.xml` (`skillId="1523"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/CloseAerialEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=CloseAerial according to client 5.0 (cast=0ms, cd=10000ms, MP 284 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1524] Soul Freeze II (`WI_SoulFreeze_G2`)

1. **Skill ID:** `1524`
2. **Original name:** `WI_SoulFreeze_G2`
3. **Client display name:** Soul Freeze II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical damage on a target within [%First_Target_Valid_Distance]m as well as silencing it for [%e2.Silence.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Silence.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=389`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 294 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=783 delta=19 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Silence(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 8000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3; hit_fx=FC_WI_SoulFreeze.G1.hit; status_fx=FC_WI_SoulFreeze.G1.sts
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_water_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1524"`); `skill_tree.xml` (`skillId="1524"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SilenceEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Silence according to client 5.0 (cast=1000ms, cd=30000ms, MP 294 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1527] Flame Cage IV (`WI_FlameCage_G4`)

1. **Skill ID:** `1527`
2. **Original name:** `WI_FlameCage_G4`
3. **Client display name:** Flame Cage IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, and deals further [%e2.SpellATK.Damage] damage every [%e2.SpellATK.CheckTime] for [%e2.SpellATK.RemainTime]. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=SpellATK.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `5000 ms` (`delay_id=114`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 90 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=165 delta=4 elem=Fire; e2 SpellATK (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 15000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv3; hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2; interval_hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1527"`); `skill_tree.xml` (`skillId="1527"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=SpellATK according to client 5.0 (cast=0ms, cd=5000ms, MP 90 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1541] Winged Magic I (`WI_SeraphicEnergy_G1`)

1. **Skill ID:** `1541`
2. **Original name:** `WI_SeraphicEnergy_G1`
3. **Client display name:** Winged Magic I
4. **Original description:** Boosts magical attack by [%e1.BoostSpellAttackEffect.EffectBonus1]%% while flying.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=BoostSpellAttackEffect.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 10 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=1541`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 BoostSpellAttackEffect(r1=0, r2=5, r17=)
19. **Effect duration:** e1: 60000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1541"`); `skill_tree.xml` (`skillId="1541"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSpellAttackEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSpellAttackEffect according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1548] Winged Sage I (`WI_WizardsGift_G1`)

1. **Skill ID:** `1548`
2. **Original name:** `WI_WizardsGift_G1`
3. **Client display name:** Winged Sage I
4. **Original description:** While flying, increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue], [%e2.StatBoost.StatName] by [%e2.StatBoost.FixValue], and [%e3.StatBoost.StatName] by [%e3.StatBoost.RateValue]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatBoost, e3=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 25 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=1548`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(KNO:10); e2 StatBoost(WIL:10); e3 StatBoost(FlySpeed:)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1548"`); `skill_tree.xml` (`skillId="1548"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatBoost, e3=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1551] Advanced Spellbook Training II (`P_EQUIP_Book_G2`)

1. **Skill ID:** `1551`
2. **Original name:** `P_EQUIP_Book_G2`
3. **Client display name:** Advanced Spellbook Training II
4. **Original description:** Allows you to use spellbooks skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 25 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=592`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=4, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1551"`); `skill_tree.xml` (`skillId="1551"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1552] Advanced Spellbook Training III (`P_EQUIP_Book_G3`)

1. **Skill ID:** `1552`
2. **Original name:** `P_EQUIP_Book_G3`
3. **Client display name:** Advanced Spellbook Training III
4. **Original description:** Allows you to use spellbooks skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=593`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=6, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1552"`); `skill_tree.xml` (`skillId="1552"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1553] Boon of Peace I (`WI_AbsenceSoul_G1`)

1. **Skill ID:** `1553`
2. **Original name:** `WI_AbsenceSoul_G1`
3. **Client display name:** Boon of Peace I
4. **Original description:** Decreases the Enmity of all enemies within 5m.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=HostileUp.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=5m, MaxCount=6, Relation=Enemy, Species=NPC
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=594`)
13. **Motion time:** motion=alterfire (instant=True, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 87 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 HostileUp(r1=0, r2=-80000, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_AbsenceSoul.G1.fire; hit_fx=FC_WI_AbsenceSoul.G1.hit
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1553"`); `skill_tree.xml` (`skillId="1553"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HostileUpEffect.java`
27. **Expected behavior on the official client:** execute e1=HostileUp according to client 5.0 (cast=0ms, cd=120000ms, MP 87 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1554] Vaizel's Wisdom I (`WI_ArcaneBoost_G1`)

1. **Skill ID:** `1554`
2. **Original name:** `WI_ArcaneBoost_G1`
3. **Client display name:** Vaizel's Wisdom I
4. **Original description:** Spell casting time decreased by [%e1.BoostSkillCastingTime.CastingBonus]%% for [%e1.BoostSkillCastingTime.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=595`)
13. **Motion time:** motion=Buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 229 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:25)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_QuickCasting.G1.cast; fire_fx=FC_wi_QuickCasting.G1.fire
24. **Animations and sound effects:** motion=Buff; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1554"`); `skill_tree.xml` (`skillId="1554"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime according to client 5.0 (cast=0ms, cd=30000ms, MP 229 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** duration2: 15000 -> 20000
30. **Corrections made:** duration2: 15000 -> 20000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1555] Zikel's Wisdom I (`WI_ArcanePower_G1`)

1. **Skill ID:** `1555`
2. **Original name:** `WI_ArcanePower_G1`
3. **Client display name:** Zikel's Wisdom I
4. **Original description:** Increases your [%e1.StatUp.StatName] by [%e1.StatUp.Value] for [%e1.StatUp.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=596`)
13. **Motion time:** motion=Buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 229 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoost:300)
18. **Secondary effects:** none
19. **Effect duration:** e1: 15000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_arcane.Power.fire
24. **Animations and sound effects:** motion=Buff; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1555"`); `skill_tree.xml` (`skillId="1555"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=30000ms, MP 229 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1556] Lumiel's Wisdom I (`WI_ArcaneWisdom_G1`)

1. **Skill ID:** `1556`
2. **Original name:** `WI_ArcaneWisdom_G1`
3. **Client display name:** Lumiel's Wisdom I
4. **Original description:** For [%e1.BoostSkillCost.RemainTime], you can use skills with only [%e1.BoostSkillCost.BonusRate]%% of the required MP. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCost.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=595`)
13. **Motion time:** motion=Buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 BoostSkillCost(r1=0, r2=50, r17=)
19. **Effect duration:** e1: 15000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_arcane.Wisdom.fire
24. **Animations and sound effects:** motion=Buff; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1556"`); `skill_tree.xml` (`skillId="1556"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCostEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCost according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1557] Flame Harpoon I (`WI_BurningSoul_G1`)

1. **Skill ID:** `1557`
2. **Original name:** `WI_BurningSoul_G1`
3. **Client display name:** Flame Harpoon I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 14 (WIZARD, race=ALL, auto=False, stigma=False), Lv 15 (WIZARD, race=ALL, auto=False, stigma=False), Lv 16 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 19 (WIZARD, race=ALL, auto=False, stigma=False), Lv 20 (WIZARD, race=ALL, auto=False, stigma=False), Lv 21 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `6000 ms` (`delay_id=597`)
13. **Motion time:** motion=MaPointfire (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 88 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=350 delta=9 elem=Fire
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_firebolt.firebolt.cast; fire_fx=FC_wi_firebolt.firebolt.fire; hit_fx=FC_wi_firebolt.firebolt.hit_burningsoul; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv3
24. **Animations and sound effects:** motion=MaPointfire; voice=b_attack_fire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1557"`); `skill_tree.xml` (`skillId="1557"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=6000ms, MP 88 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1558] Flame Harpoon II (`WI_BurningSoul_G2`)

1. **Skill ID:** `1558`
2. **Original name:** `WI_BurningSoul_G2`
3. **Client display name:** Flame Harpoon II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `6000 ms` (`delay_id=597`)
13. **Motion time:** motion=MaPointfire (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 118 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=509 delta=17 elem=Fire
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_firebolt.firebolt.cast; fire_fx=FC_wi_firebolt.firebolt.fire; hit_fx=FC_wi_firebolt.firebolt.hit_burningsoul; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv3
24. **Animations and sound effects:** motion=MaPointfire; voice=b_attack_fire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1558"`); `skill_tree.xml` (`skillId="1558"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=6000ms, MP 118 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1559] Flame Harpoon III (`WI_BurningSoul_G3`)

1. **Skill ID:** `1559`
2. **Original name:** `WI_BurningSoul_G3`
3. **Client display name:** Flame Harpoon III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `6000 ms` (`delay_id=597`)
13. **Motion time:** motion=MaPointfire (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 164 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=709 delta=16 elem=Fire
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_firebolt.firebolt.cast; fire_fx=FC_wi_firebolt.firebolt.fire; hit_fx=FC_wi_firebolt.firebolt.hit_burningsoul; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv3
24. **Animations and sound effects:** motion=MaPointfire; voice=b_attack_fire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1559"`); `skill_tree.xml` (`skillId="1559"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=6000ms, MP 164 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1560] Curse of Weakness I (`WI_CounterMagic_G1`)

1. **Skill ID:** `1560`
2. **Original name:** `WI_CounterMagic_G1`
3. **Client display name:** Curse of Weakness I
4. **Original description:** Curses a target within [%First_Target_Valid_Distance]m. For [%e1.MagicCounterATK.RemainTime], each time they use magical skills, they take magic damage equal to [%e1.MagicCounterATK.Damage]%% of their Max HP. This damage will not exceed [%e1.MagicCounterATK.MaxDamage]. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=MagicCounterATK.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=598`)
13. **Motion time:** motion=debuff (instant=True, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 103 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 MagicCounterATK(r1=0, r2=5, r17=)
19. **Effect duration:** e1: 60000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_CounterMagic.G1.cast; fire_fx=FC_WI_CounterMagic.G1.fire; hit_fx=FC_WI_CounterMagic.G1.hit
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1560"`); `skill_tree.xml` (`skillId="1560"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MagicCounterAtkEffect.java`
27. **Expected behavior on the official client:** execute e1=MagicCounterATK according to client 5.0 (cast=0ms, cd=180000ms, MP 103 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1561] Curse of Weakness II (`WI_CounterMagic_G2`)

1. **Skill ID:** `1561`
2. **Original name:** `WI_CounterMagic_G2`
3. **Client display name:** Curse of Weakness II
4. **Original description:** Curses a target within [%First_Target_Valid_Distance]m. For [%e1.MagicCounterATK.RemainTime], each time they use magical skills, they take magic damage equal to [%e1.MagicCounterATK.Damage]%% of their Max HP. This damage will not exceed [%e1.MagicCounterATK.MaxDamage]. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=MagicCounterATK.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=598`)
13. **Motion time:** motion=debuff (instant=True, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 148 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 MagicCounterATK(r1=0, r2=10, r17=)
19. **Effect duration:** e1: 60000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_CounterMagic.G1.cast; fire_fx=FC_WI_CounterMagic.G1.fire; hit_fx=FC_WI_CounterMagic.G1.hit
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1561"`); `skill_tree.xml` (`skillId="1561"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MagicCounterAtkEffect.java`
27. **Expected behavior on the official client:** execute e1=MagicCounterATK according to client 5.0 (cast=0ms, cd=180000ms, MP 148 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1564] Robe of Flame I (`WI_FlameSeal_G1`)

1. **Skill ID:** `1564`
2. **Original name:** `WI_FlameSeal_G1`
3. **Client display name:** Robe of Flame I
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 23 (WIZARD, race=ALL, auto=False, stigma=False), Lv 24 (WIZARD, race=ALL, auto=False, stigma=False), Lv 25 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 102 (+5/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoost:40)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.FlameArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1564"`); `skill_tree.xml` (`skillId="1564"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 102 (+5/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1565] Robe of Flame II (`WI_FlameSeal_G2`)

1. **Skill ID:** `1565`
2. **Original name:** `WI_FlameSeal_G2`
3. **Client display name:** Robe of Flame II
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 169 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoost:80)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.FlameArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1565"`); `skill_tree.xml` (`skillId="1565"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 169 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1566] Robe of Cold I (`WI_FrozenSeal_G1`)

1. **Skill ID:** `1566`
2. **Original name:** `WI_FrozenSeal_G1`
3. **Client display name:** Robe of Cold I
4. **Original description:** For [%e1.Reflector.RemainTime], each time an enemy within [%e1.Reflector.MaxRange]m attacks you, you reflect [%e1.Reflector.FixedDamage] damage to the enemy and slow down its movement speed for [%e2.Provoker.OtherSkill.e1.Snare.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Reflector, e2=Provoker.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 157 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Reflector(:20)
18. **Secondary effects:** e2 Provoker(r1=, r2=, r17=WI_FrozenSeal_G1_Proc)
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=EveryHit prob=1000
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.frozenArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1566"`); `skill_tree.xml` (`skillId="1566"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ProvokerEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReflectorEffect.java`
27. **Expected behavior on the official client:** execute e1=Reflector, e2=Provoker according to client 5.0 (cast=0ms, cd=10000ms, MP 157 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e1 Reflector effectid: 153 -> 155
30. **Corrections made:** e1 Reflector effectid: 153 -> 155
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [1567] Inferno I (`WI_HellFire_G1`)

1. **Skill ID:** `1567`
2. **Original name:** `WI_HellFire_G1`
3. **Client display name:** Inferno I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 34 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=601`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 433 (+8/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1524 delta=37 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_hellfire.G1.cast; fire_fx=FC_wi_hellfire.G1.Fire; hit_fx=FC_wi_hellfire.G1.hit; status_fx=sts_stun.stun.status; pre_fx=skill_wi_hellfire.hellfire.pre
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1567"`); `skill_tree.xml` (`skillId="1567"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=4000ms, cd=60000ms, MP 433 (+8/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1568] Freezing Wind I (`WI_HydroImpact_G1`)

1. **Skill ID:** `1568`
2. **Original name:** `WI_HydroImpact_G1`
3. **Client display name:** Freezing Wind I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 26 (WIZARD, race=ALL, auto=False, stigma=False), Lv 27 (WIZARD, race=ALL, auto=False, stigma=False), Lv 28 (WIZARD, race=ALL, auto=False, stigma=False), Lv 29 (WIZARD, race=ALL, auto=False, stigma=False), Lv 30 (WIZARD, race=ALL, auto=False, stigma=False), Lv 31 (WIZARD, race=ALL, auto=False, stigma=False), Lv 32 (WIZARD, race=ALL, auto=False, stigma=False), Lv 33 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=5m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `2000 ms` (`delay_id=602`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=50); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 177 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=412 delta=14 elem=Water
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2; PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_F_WI_IceLance.G1.cast; fire_fx=FC_F_WI_IceLance.G1.fire; hit_fx=FC_F_WI_IceLance.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1568"`); `skill_tree.xml` (`skillId="1568"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=2000ms, MP 177 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1569] Freezing Wind II (`WI_HydroImpact_G2`)

1. **Skill ID:** `1569`
2. **Original name:** `WI_HydroImpact_G2`
3. **Client display name:** Freezing Wind II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=5m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `2000 ms` (`delay_id=602`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=50); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 238 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=573 delta=13 elem=Water
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2; PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_F_WI_IceLance.G1.cast; fire_fx=FC_F_WI_IceLance.G1.fire; hit_fx=FC_F_WI_IceLance.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1569"`); `skill_tree.xml` (`skillId="1569"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=2000ms, MP 238 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1570] Flame Fusion I (`WI_MeltDown_G1`)

1. **Skill ID:** `1570`
2. **Original name:** `WI_MeltDown_G1`
3. **Client display name:** Flame Fusion I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to a target within [%First_Target_Valid_Distance]m, and decreases their [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Statdown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 35 (WIZARD, race=ALL, auto=False, stigma=False), Lv 36 (WIZARD, race=ALL, auto=False, stigma=False), Lv 37 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `10000 ms` (`delay_id=603`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 116 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=314 delta=7 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Statdown(ElementalDefendFire:120)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.fire_lv3; hit_fx=FC_WI_MagmaBlazing.G1.hit; pre_fx=FC_WI_MagmaBlazing.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1570"`); `skill_tree.xml` (`skillId="1570"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Statdown according to client 5.0 (cast=800ms, cd=10000ms, MP 116 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** duration2: 10000 -> 20000
30. **Corrections made:** duration2: 10000 -> 20000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1571] Boon of Clairvoyance I (`WI_MindsEye_G1`)

1. **Skill ID:** `1571`
2. **Original name:** `WI_MindsEye_G1`
3. **Client display name:** Boon of Clairvoyance I
4. **Original description:** For [%e1.Search.RemainTime], you can see through basic stealth.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Search.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=604`)
13. **Motion time:** motion=buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 90 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Search(r1=, r2=, r17=)
19. **Effect duration:** e1: 10000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_Mindeye.G1.fire
24. **Animations and sound effects:** motion=buff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1571"`); `skill_tree.xml` (`skillId="1571"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SearchEffect.java`
27. **Expected behavior on the official client:** execute e1=Search according to client 5.0 (cast=0ms, cd=60000ms, MP 90 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1572] Soul Absorption I (`WI_SoulEater_G1`)

1. **Skill ID:** `1572`
2. **Original name:** `WI_SoulEater_G1`
3. **Client display name:** Soul Absorption I
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you, and absorbs MP equal to [%e1.SpellATKDrain_Instant.MPHeal]%% of the inflicted damage.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 38 (WIZARD, race=ALL, auto=False, stigma=False), Lv 39 (WIZARD, race=ALL, auto=False, stigma=False), Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=605`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** HP_RATIO 10 (+0/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=573 delta=13 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_water_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.water_lv3; hit_fx=FC_WI_SoulEater.G1.hit
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_swater_a; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1572"`); `skill_tree.xml` (`skillId="1572"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=2000ms, cd=60000ms, HP_RATIO 10 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1573] Flaming Meteor I (`WI_Meteor_G1`)

1. **Skill ID:** `1573`
2. **Original name:** `WI_Meteor_G1`
3. **Client display name:** Flaming Meteor I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to enemies around 5m from a point within [%First_Target_Valid_Distance]m of you, and also has a chance to stun them for [%e2.Stun.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 41 (WIZARD, race=ALL, auto=False, stigma=False), Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Area, Opt1=5m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `1500 ms`
12. **Cooldown:** `60000 ms` (`delay_id=606`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 203 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=491 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (30%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.fire_lv3; hit_fx=FC_WI_Meteor.G1.hit; pre_fx=skill_wi_meteor.meteor.pre
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_fire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1573"`); `skill_tree.xml` (`skillId="1573"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=1500ms, cd=60000ms, MP 203 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1574] Robe of Earth I (`WI_WizardrySeal_G1`)

1. **Skill ID:** `1574`
2. **Original name:** `WI_WizardrySeal_G1`
3. **Client display name:** Robe of Earth I
4. **Original description:** Increases your [%e1.StatUp.StatName] by [%e1.StatUp.Value], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e3.StatUp.StatName] by [%e3.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp, e3=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 87 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(mpRegen:21); e2 StatUp(ElementalDefendFire:20); e3 StatUp(ElementalDefendWater:20)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms; e3: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1_2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.WizardryArmor.fire; hit_fx=aura_dexup.dexup.status1
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1574"`); `skill_tree.xml` (`skillId="1574"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 87 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1575] Robe of Earth II (`WI_WizardrySeal_G2`)

1. **Skill ID:** `1575`
2. **Original name:** `WI_WizardrySeal_G2`
3. **Client display name:** Robe of Earth II
4. **Original description:** Increases your [%e1.StatUp.StatName] by [%e1.StatUp.Value], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e3.StatUp.StatName] by [%e3.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp, e3=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 25 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 118 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(mpRegen:33); e2 StatUp(ElementalDefendFire:25); e3 StatUp(ElementalDefendWater:25)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms; e3: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1_2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.WizardryArmor.fire; hit_fx=aura_dexup.dexup.status1
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1575"`); `skill_tree.xml` (`skillId="1575"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 118 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1576] Robe of Earth III (`WI_WizardrySeal_G3`)

1. **Skill ID:** `1576`
2. **Original name:** `WI_WizardrySeal_G3`
3. **Client display name:** Robe of Earth III
4. **Original description:** Increases your [%e1.StatUp.StatName] by [%e1.StatUp.Value], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e3.StatUp.StatName] by [%e3.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp, e3=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 37 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 163 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(mpRegen:45); e2 StatUp(ElementalDefendFire:30); e3 StatUp(ElementalDefendWater:30)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms; e3: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1_2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.WizardryArmor.fire; hit_fx=aura_dexup.dexup.status1
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1576"`); `skill_tree.xml` (`skillId="1576"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 163 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1578] Boost Magical Attack II (`P_StatBoostMagiclOffense_G2`)

1. **Skill ID:** `1578`
2. **Original name:** `P_StatBoostMagiclOffense_G2`
3. **Client display name:** Boost Magical Attack II
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 41 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=354`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:100)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1578"`); `skill_tree.xml` (`skillId="1578"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1579] Boost Maximum MP II (`P_StatBoostMaxMP_G2`)

1. **Skill ID:** `1579`
2. **Original name:** `P_StatBoostMaxMP_G2`
3. **Client display name:** Boost Maximum MP II
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=355`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxMp:)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1579"`); `skill_tree.xml` (`skillId="1579"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1580] Advanced Spellbook Training IV (`P_EQUIP_Book_G4`)

1. **Skill ID:** `1580`
2. **Original name:** `P_EQUIP_Book_G4`
3. **Client display name:** Advanced Spellbook Training IV
4. **Original description:** Allows you to use spellbooks skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 50 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=593`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=8, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1580"`); `skill_tree.xml` (`skillId="1580"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1581] Lightburst I (`WI_DivineStalker_G1`)

1. **Skill ID:** `1581`
2. **Original name:** `WI_DivineStalker_G1`
3. **Client display name:** Lightburst I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Asmodian or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=608`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=80); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1855 delta=40 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_DivineStalker.G1.cast; fire_fx=FC_WI_DivineStalker.G1.fire; hit_fx=FC_WI_DivineStalker.G1.hit; ammo_fx=FC_WI_DivineStalker.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1581"`); `skill_tree.xml` (`skillId="1581"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1582] Shadowburst I (`WI_AbysalStalker_G1`)

1. **Skill ID:** `1582`
2. **Original name:** `WI_AbysalStalker_G1`
3. **Client display name:** Shadowburst I
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Elyos or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=608`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=80); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1855 delta=40 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AbysalStalker.G1.cast; fire_fx=FC_WI_AbysalStalker.G1.fire; hit_fx=FC_WI_AbysalStalker.G1.hit; ammo_fx=FC_WI_AbysalStalker.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1582"`); `skill_tree.xml` (`skillId="1582"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1583] Inferno II (`WI_HellFire_G2`)

1. **Skill ID:** `1583`
2. **Original name:** `WI_HellFire_G2`
3. **Client display name:** Inferno II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 42 (WIZARD, race=ALL, auto=False, stigma=False), Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=601`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 555 (+8/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1982 delta=38 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_hellfire.G1.cast; fire_fx=FC_wi_hellfire.G1.Fire; hit_fx=FC_wi_hellfire.G1.hit; status_fx=sts_stun.stun.status; pre_fx=skill_wi_hellfire.hellfire.pre
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1583"`); `skill_tree.xml` (`skillId="1583"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=4000ms, cd=60000ms, MP 555 (+8/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1584] Frost I (`WI_Light_FrozenCore_G1`)

1. **Skill ID:** `1584`
2. **Original name:** `WI_Light_FrozenCore_G1`
3. **Client display name:** Frost I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m and decreases its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 43 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 44 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 45 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 46 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 47 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 48 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 49 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 50 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=611`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 193 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=642 delta=12 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_WI_FrozenCore.FrozenCore.fire; hit_fx=FC_WI_FrozenCore_G1.G1.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_swater_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1584"`); `skill_tree.xml` (`skillId="1584"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=0ms, cd=10000ms, MP 193 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1585] Frostbite I (`WI_Dark_FrozenCore_G1`)

1. **Skill ID:** `1585`
2. **Original name:** `WI_Dark_FrozenCore_G1`
3. **Client display name:** Frostbite I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m and decreases its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 43 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 44 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 45 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 46 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 47 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 48 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 49 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 50 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=611`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 194 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=642 delta=12 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_WI_FrozenCore.FrozenCore.fire; hit_fx=FC_WI_FrozenCore_G1.G1.hit; interval_hit_fx=FC_WI_FrozenCore_G1.G1.interval
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_swater_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1585"`); `skill_tree.xml` (`skillId="1585"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=0ms, cd=10000ms, MP 194 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1586] Robe of Cold II (`WI_FrozenSeal_G2`)

1. **Skill ID:** `1586`
2. **Original name:** `WI_FrozenSeal_G2`
3. **Client display name:** Robe of Cold II
4. **Original description:** For [%e1.Reflector.RemainTime], each time an enemy within [%e1.Reflector.MaxRange]m attacks you, you reflect [%e1.Reflector.FixedDamage] damage to the enemy and slow down its movement speed for [%e2.Provoker.OtherSkill.e1.Snare.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Reflector, e2=Provoker.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 43 (WIZARD, race=ALL, auto=False, stigma=False), Lv 44 (WIZARD, race=ALL, auto=False, stigma=False), Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 206 (+4/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Reflector(:40)
18. **Secondary effects:** e2 Provoker(r1=, r2=, r17=WI_FrozenSeal_G2_Proc)
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=EveryHit prob=1000
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.frozenArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1586"`); `skill_tree.xml` (`skillId="1586"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ProvokerEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReflectorEffect.java`
27. **Expected behavior on the official client:** execute e1=Reflector, e2=Provoker according to client 5.0 (cast=0ms, cd=10000ms, MP 206 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e1 Reflector effectid: 153 -> 155
30. **Corrections made:** e1 Reflector effectid: 153 -> 155
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1587] Boon of Strength I (`WI_Light_icyVeins_G1`)

1. **Skill ID:** `1587`
2. **Original name:** `WI_Light_icyVeins_G1`
3. **Client display name:** Boon of Strength I
4. **Original description:** Increases your [%e1.StatUp.StatName] by [%e1.StatUp.Value] and [%e1.StatUp.StatName2] by [%e1.StatUp.Value2] for [%e1.StatUp.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=612`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 201 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoost:500, MagicalHitAccuracy:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 15000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IcyVeins.G1.fire_light
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1587"`); `skill_tree.xml` (`skillId="1587"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=180000ms, MP 201 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1588] Boon of Quickness I (`WI_Dark_icyVeins_G1`)

1. **Skill ID:** `1588`
2. **Original name:** `WI_Dark_icyVeins_G1`
3. **Client display name:** Boon of Quickness I
4. **Original description:** Reduces the casting time of all your magic skills by [%e1.BoostSkillCastingTime.CastingBonus]%% for [%e1.BoostSkillCastingTime.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=612`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 201 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:50)
18. **Secondary effects:** none
19. **Effect duration:** e1: 15000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IcyVeins.G1.fire_dark
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1588"`); `skill_tree.xml` (`skillId="1588"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime according to client 5.0 (cast=0ms, cd=180000ms, MP 201 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1590] Robe of Flame III (`WI_FlameSeal_G3`)

1. **Skill ID:** `1590`
2. **Original name:** `WI_FlameSeal_G3`
3. **Client display name:** Robe of Flame III
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False), Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 216 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoost:100)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.FlameArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1590"`); `skill_tree.xml` (`skillId="1590"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 216 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1591] Aetheric Spell IV (`MA_CeletialOdd_G4`)

1. **Skill ID:** `1591`
2. **Original name:** `MA_CeletialOdd_G4`
3. **Client display name:** Aetheric Spell IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 46 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 47 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 48 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 49 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 50 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 51 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 52 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 53 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 54 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=545`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=2227 delta=37 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1591"`); `skill_tree.xml` (`skillId="1591"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1592] Pandaemonium Focus IV (`MA_PandemoniumFocus_G4`)

1. **Skill ID:** `1592`
2. **Original name:** `MA_PandemoniumFocus_G4`
3. **Client display name:** Pandaemonium Focus IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 46 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 47 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 48 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 49 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 50 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 51 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 52 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 53 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 54 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=546`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=2227 delta=37 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1592"`); `skill_tree.xml` (`skillId="1592"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1593] Flame Fusion II (`WI_MeltDown_G2`)

1. **Skill ID:** `1593`
2. **Original name:** `WI_MeltDown_G2`
3. **Client display name:** Flame Fusion II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to a target within [%First_Target_Valid_Distance]m, and decreases their [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Statdown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 46 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `10000 ms` (`delay_id=603`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 149 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=406 delta=7 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Statdown(ElementalDefendFire:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.fire_lv3; hit_fx=FC_WI_MagmaBlazing.G1.hit; pre_fx=FC_WI_MagmaBlazing.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1593"`); `skill_tree.xml` (`skillId="1593"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Statdown according to client 5.0 (cast=800ms, cd=10000ms, MP 149 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** duration2: 10000 -> 20000
30. **Corrections made:** duration2: 10000 -> 20000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1594] Cometfall I (`WI_Napalm_G1`)

1. **Skill ID:** `1594`
2. **Original name:** `WI_Napalm_G1`
3. **Client display name:** Cometfall I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage on a ground target within [%First_Target_Valid_Distance]m and to up to 5 enemies within a 10m radius of the target.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 47 (WIZARD, race=ALL, auto=False, stigma=False), Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=5, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `15000 ms` (`delay_id=613`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 519 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=702 delta=11 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_F_WI_GroundBurst.G1.cast; fire_fx=FC_F_WI_GroundBurst.G1.fire; hit_fx=FC_F_WI_GroundBurst.G1.hit; ammo_fx=FC_F_WI_GroundBurst.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_sfire_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1594"`); `skill_tree.xml` (`skillId="1594"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=15000ms, MP 519 (+7/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 399 -> 519; delta: 5 -> 7
30. **Corrections made:** value: 399 -> 519; delta: 5 -> 7
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1595] Flame Harpoon IV (`WI_BurningSoul_G4`)

1. **Skill ID:** `1595`
2. **Original name:** `WI_BurningSoul_G4`
3. **Client display name:** Flame Harpoon IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 48 (WIZARD, race=ALL, auto=False, stigma=False), Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `6000 ms` (`delay_id=597`)
13. **Motion time:** motion=MaPointfire (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 215 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=891 delta=15 elem=Fire
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_firebolt.firebolt.cast; fire_fx=FC_wi_firebolt.firebolt.fire; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv3
24. **Animations and sound effects:** motion=MaPointfire; voice=b_attack_fire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1595"`); `skill_tree.xml` (`skillId="1595"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=6000ms, MP 215 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1596] Robe of Earth IV (`WI_WizardrySeal_G4`)

1. **Skill ID:** `1596`
2. **Original name:** `WI_WizardrySeal_G4`
3. **Client display name:** Robe of Earth IV
4. **Original description:** Increases your [%e1.StatUp.StatName] by [%e1.StatUp.Value], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e3.StatUp.StatName] by [%e3.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp, e3=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 48 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 214 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(mpRegen:56); e2 StatUp(ElementalDefendFire:35); e3 StatUp(ElementalDefendWater:35)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms; e3: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1_2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.WizardryArmor.fire; hit_fx=aura_dexup.dexup.status1
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1596"`); `skill_tree.xml` (`skillId="1596"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 214 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1597] Barrier of Severance I (`WI_iceBarrier_G1`)

1. **Skill ID:** `1597`
2. **Original name:** `WI_iceBarrier_G1`
3. **Client display name:** Barrier of Severance I
4. **Original description:** Creates a shield that blocks [%e1.Shield.CoverValue] damage for [%e1.Shield.RemainTime] each time the caster receives [%e1.Shield.Condition]. The caster is stunned. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=BuffStun.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=614`)
13. **Motion time:** motion=elsummon2 (instant=True, speed=135); min=0.6333333s / max=0.6333333s / anim=1.3333333s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 214 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:20000)
18. **Secondary effects:** e2 BuffStun(r1=, r2=, r17=)
19. **Effect duration:** e1: 8000ms; e2: 8000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_icebarrier.G1.cast; fire_fx=FC_wi_icebarrier.G1.fire; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=elsummon2; voice=b_buff_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1597"`); `skill_tree.xml` (`skillId="1597"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BuffStunEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=BuffStun according to client 5.0 (cast=0ms, cd=120000ms, MP 214 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1598] Freezing Wind III (`WI_HydroImpact_G3`)

1. **Skill ID:** `1598`
2. **Original name:** `WI_HydroImpact_G3`
3. **Client display name:** Freezing Wind III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 49 (WIZARD, race=ALL, auto=False, stigma=False), Lv 50 (WIZARD, race=ALL, auto=False, stigma=False), Lv 51 (WIZARD, race=ALL, auto=False, stigma=False), Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=5m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `2000 ms` (`delay_id=602`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=50); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 316 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=729 delta=13 elem=Water
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2; PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_F_WI_IceLance.G1.cast; fire_fx=FC_F_WI_IceLance.G1.fire; hit_fx=FC_F_WI_IceLance.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1598"`); `skill_tree.xml` (`skillId="1598"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=2000ms, MP 316 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1599] Ice Sheet III (`WI_Light_FrostPillar_G3`)

1. **Skill ID:** `1599`
2. **Original name:** `WI_Light_FrostPillar_G3`
3. **Client display name:** Ice Sheet III
4. **Original description:** Deals magical water damage to up to 6 enemies within a selected area of effect and reduces their movement speeds for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 276 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1599"`); `skill_tree.xml` (`skillId="1599"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 276 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1600] Ice Sheet III (`WI_Dark_FrostPillar_G3`)

1. **Skill ID:** `1600`
2. **Original name:** `WI_Dark_FrostPillar_G3`
3. **Client display name:** Ice Sheet III
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 276 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1600"`); `skill_tree.xml` (`skillId="1600"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 276 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1743] Advanced Orb Training II (`P_EQUIP_Orb_G2`)

1. **Skill ID:** `1743`
2. **Original name:** `P_EQUIP_Orb_G2`
3. **Client display name:** Advanced Orb Training II
4. **Original description:** Allows you to use orbs skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 25 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=642`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=34, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1743"`); `skill_tree.xml` (`skillId="1743"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1745] Advanced Orb Training III (`P_EQUIP_Orb_G3`)

1. **Skill ID:** `1745`
2. **Original name:** `P_EQUIP_Orb_G3`
3. **Client display name:** Advanced Orb Training III
4. **Original description:** Allows you to use orbs skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=644`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=38, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1745"`); `skill_tree.xml` (`skillId="1745"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1777] Advanced Orb Training IV (`P_EQUIP_Orb_G4`)

1. **Skill ID:** `1777`
2. **Original name:** `P_EQUIP_Orb_G4`
3. **Client display name:** Advanced Orb Training IV
4. **Original description:** Allows you to use orbs skilfully.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Wpn_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 50 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=644`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Wpn_Mastery(r1=0, r2=44, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1777"`); `skill_tree.xml` (`skillId="1777"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Wpn_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1968] Remove Shock I (`ALL_ShockReflect_G1`)

1. **Skill ID:** `1968`
2. **Original name:** `ALL_ShockReflect_G1`
3. **Client display name:** Remove Shock I
4. **Original description:** Removes all Stun, Knockback, Stumble, Spin, and Aether's Hold conditions and increases [%e2.StatUp.StatName] by [%e2.StatUp.Value] for [%e2.StatUp.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Evade, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: stunlike
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=688`)
13. **Motion time:** motion=none (instant=True, speed=100); instantaneous
14. **MP, HP, or other resource cost:** MP 81 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Evade(0:stunlike, 255:); e2 StatUp(arstunlike:2000)
18. **Secondary effects:** none
19. **Effect duration:** e2: 7000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** cat=ALL_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** hit_fx=FC_ALL_ShockReflect.shockreflect.fire; status_fx=FC_ALL_ShockReflect.shockreflect.sts
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1968"`); `skill_tree.xml` (`skillId="1968"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/EvadeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Evade, e2=StatUp according to client 5.0 (cast=0ms, cd=60000ms, MP 81 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; e2 StatUp arStunLike: 1000 -> 2000 per Classic 5.0 client
30. **Corrections made:** chain_skill_prob: 100 -> removed; e2 StatUp arStunLike: 1000 -> 2000 per Classic 5.0 client
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2184] Illusion Storm II (`WI_IllusionStorm_G2`)

1. **Skill ID:** `2184`
2. **Original name:** `WI_IllusionStorm_G2`
3. **Client display name:** Illusion Storm II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on up to 6 targets within a 10m radius. Targets are stunned for [%e2.Stun.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=558`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 564 (+14/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=493 delta=13 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IllusionStorm.G1.fire; hit_fx=FC_WI_IllusionStorm.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2184"`); `skill_tree.xml` (`skillId="2184"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=180000ms, MP 564 (+14/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2186] Summon Rock II (`WI_RockFall_G2`)

1. **Skill ID:** `2186`
2. **Original name:** `WI_RockFall_G2`
3. **Client display name:** Summon Rock II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within a [%First_Target_Valid_Distance]m radius. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=561`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 423 (+10/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=740 delta=19 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_RockFall.G1.fire; hit_fx=FC_WI_RockFall.G1.hit; pre_fx=FC_WI_RockFall.G1.Pre
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2186"`); `skill_tree.xml` (`skillId="2186"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 423 (+10/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2188] Illusion Storm III (`WI_IllusionStorm_G3`)

1. **Skill ID:** `2188`
2. **Original name:** `WI_IllusionStorm_G3`
3. **Client display name:** Illusion Storm III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on up to 6 targets within a 10m radius. Targets are stunned for [%e2.Stun.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=558`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 601 (+15/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=528 delta=13 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IllusionStorm.G1.fire; hit_fx=FC_WI_IllusionStorm.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2188"`); `skill_tree.xml` (`skillId="2188"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=180000ms, MP 601 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2190] Summon Rock III (`WI_RockFall_G3`)

1. **Skill ID:** `2190`
2. **Original name:** `WI_RockFall_G3`
3. **Client display name:** Summon Rock III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within a [%First_Target_Valid_Distance]m radius. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=561`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 451 (+11/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=793 delta=19 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_RockFall.G1.fire; hit_fx=FC_WI_RockFall.G1.hit; pre_fx=FC_WI_RockFall.G1.Pre
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2190"`); `skill_tree.xml` (`skillId="2190"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 451 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2192] Ice Harpoon II (`WI_Stigma_IceLance_G2`)

1. **Skill ID:** `2192`
2. **Original name:** `WI_Stigma_IceLance_G2`
3. **Client display name:** Ice Harpoon II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2500 ms`
12. **Cooldown:** `6000 ms` (`delay_id=591`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 315 (+8/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1223 delta=30 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_IceLance.G1.cast; fire_fx=FC_WI_IceLance.G1.fire; hit_fx=FC_WI_IceLance.G1.hit; ammo_fx=FC_WI_IceLance.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2192"`); `skill_tree.xml` (`skillId="2192"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2500ms, cd=6000ms, MP 315 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2193] Lightburst II (`WI_DivineStalker_G2`)

1. **Skill ID:** `2193`
2. **Original name:** `WI_DivineStalker_G2`
3. **Client display name:** Lightburst II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Asmodian or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 52 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=608`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=80); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2351 delta=59 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_DivineStalker.G1.cast; fire_fx=FC_WI_DivineStalker.G1.fire; hit_fx=FC_WI_DivineStalker.G1.hit; ammo_fx=FC_WI_DivineStalker.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2193"`); `skill_tree.xml` (`skillId="2193"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2194] Shadowburst II (`WI_AbysalStalker_G2`)

1. **Skill ID:** `2194`
2. **Original name:** `WI_AbysalStalker_G2`
3. **Client display name:** Shadowburst II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Elyos or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 52 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=608`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=80); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2351 delta=59 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AbysalStalker.G1.cast; fire_fx=FC_WI_AbysalStalker.G1.fire; hit_fx=FC_WI_AbysalStalker.G1.hit; ammo_fx=FC_WI_AbysalStalker.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2194"`); `skill_tree.xml` (`skillId="2194"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2195] Flaming Meteor II (`WI_Meteor_G2`)

1. **Skill ID:** `2195`
2. **Original name:** `WI_Meteor_G2`
3. **Client display name:** Flaming Meteor II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to enemies around 5m from a point within [%First_Target_Valid_Distance]m of you, and also has a chance to stun them for [%e2.Stun.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Area, Opt1=5m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `1500 ms`
12. **Cooldown:** `60000 ms` (`delay_id=606`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 263 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=613 delta=15 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (30%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.fire_lv3; hit_fx=FC_WI_Meteor.G1.hit; pre_fx=skill_wi_meteor.meteor.pre
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_fire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2195"`); `skill_tree.xml` (`skillId="2195"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=1500ms, cd=60000ms, MP 263 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2196] Curse of Weakness III (`WI_CounterMagic_G3`)

1. **Skill ID:** `2196`
2. **Original name:** `WI_CounterMagic_G3`
3. **Client display name:** Curse of Weakness III
4. **Original description:** Curses a target within [%First_Target_Valid_Distance]m. For [%e1.MagicCounterATK.RemainTime], each time they use magical skills, they take magic damage equal to [%e1.MagicCounterATK.Damage]%% of their Max HP. This damage will not exceed [%e1.MagicCounterATK.MaxDamage]. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=MagicCounterATK.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=598`)
13. **Motion time:** motion=debuff (instant=True, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 190 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 MagicCounterATK(r1=0, r2=12, r17=)
19. **Effect duration:** e1: 60000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_CounterMagic.G1.cast; fire_fx=FC_WI_CounterMagic.G1.fire; hit_fx=FC_WI_CounterMagic.G1.hit
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2196"`); `skill_tree.xml` (`skillId="2196"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MagicCounterAtkEffect.java`
27. **Expected behavior on the official client:** execute e1=MagicCounterATK according to client 5.0 (cast=0ms, cd=180000ms, MP 190 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2197] Frozen Shock V (`MA_FrozenShock_G5`)

1. **Skill ID:** `2197`
2. **Original name:** `MA_FrozenShock_G5`
3. **Client display name:** Frozen Shock V
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m; the target receives the status [%e1.SpellATK_Instant.AddEffect]. Chain Skill Level 2 Ice Chain, Frost – Frozen Shock
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainB_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `20000 ms` (`delay_id=115`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 237 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=489 delta=11 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainB_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.water_lv3; hit_fx=skill_frozenshock.frozenshock.hit_lv2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2197"`); `skill_tree.xml` (`skillId="2197"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=20000ms, MP 237 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2199] Flame Spray II (`WI_FlameStrike_G2`)

1. **Skill ID:** `2199`
2. **Original name:** `WI_FlameStrike_G2`
3. **Client display name:** Flame Spray II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3500 ms`
12. **Cooldown:** `30000 ms` (`delay_id=564`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 948 (+24/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2797 delta=67 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=70%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_FlameStrike.G1.cast; fire_fx=FC_WI_FlameStrike.G1.fire; hit_fx=FC_WI_FlameStrike.G1.hit; pre_fx=FC_WI_FlameStrike.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2199"`); `skill_tree.xml` (`skillId="2199"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=3500ms, cd=30000ms, MP 948 (+24/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2200] Delayed Blast IV (`WI_DelayedExplosion_G4`)

1. **Skill ID:** `2200`
2. **Original name:** `WI_DelayedExplosion_G4`
3. **Client display name:** Delayed Blast IV
4. **Original description:** Inflicts [%e1.DelayedSpellATK_Instant.Damage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, after a delay of [%e1.DelayedSpellATK_Instant.DelayedTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=112`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 180 (+4/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=716 delta=16 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv3; hit_fx=FC_WI_delayedexplosion.G1.hit; interval_hit_fx=skill_delayburst.delayburst.inteval_lv1
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2200"`); `skill_tree.xml` (`skillId="2200"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=30000ms, MP 180 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2201] Inferno III (`WI_HellFire_G3`)

1. **Skill ID:** `2201`
2. **Original name:** `WI_HellFire_G3`
3. **Client display name:** Inferno III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=601`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 720 (+16/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2507 delta=56 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_hellfire.G1.cast; fire_fx=FC_wi_hellfire.G1.Fire; hit_fx=FC_wi_hellfire.G1.hit; status_fx=sts_stun.stun.status; pre_fx=skill_wi_hellfire.hellfire.pre
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2201"`); `skill_tree.xml` (`skillId="2201"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=4000ms, cd=60000ms, MP 720 (+16/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; pvp_duration: 80 -> removed; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; pvp_duration: 80 -> removed; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2202] Frost II (`WI_Light_FrozenCore_G2`)

1. **Skill ID:** `2202`
2. **Original name:** `WI_Light_FrozenCore_G2`
3. **Client display name:** Frost II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m and decreases its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 54 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 55 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 56 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 57 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 58 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 59 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 60 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 61 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 62 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=611`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 253 (+5/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=824 delta=18 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_WI_FrozenCore.FrozenCore.fire; hit_fx=FC_WI_FrozenCore_G1.G1.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_swater_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2202"`); `skill_tree.xml` (`skillId="2202"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=0ms, cd=10000ms, MP 253 (+5/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2203] Frostbite II (`WI_Dark_FrozenCore_G2`)

1. **Skill ID:** `2203`
2. **Original name:** `WI_Dark_FrozenCore_G2`
3. **Client display name:** Frostbite II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m and decreases its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 54 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 55 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 56 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 57 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 58 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 59 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 60 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 61 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 62 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=611`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 253 (+5/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=824 delta=18 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_WI_FrozenCore.FrozenCore.fire; hit_fx=FC_WI_FrozenCore_G1.G1.hit; interval_hit_fx=FC_WI_FrozenCore_G1.G1.interval
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_swater_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2203"`); `skill_tree.xml` (`skillId="2203"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=0ms, cd=10000ms, MP 253 (+5/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2205] Illusion Storm IV (`WI_IllusionStorm_G4`)

1. **Skill ID:** `2205`
2. **Original name:** `WI_IllusionStorm_G4`
3. **Client display name:** Illusion Storm IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on up to 6 targets within a 10m radius. Targets are stunned for [%e2.Stun.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=558`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 654 (+15/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=573 delta=12 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IllusionStorm.G1.fire; hit_fx=FC_WI_IllusionStorm.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2205"`); `skill_tree.xml` (`skillId="2205"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=180000ms, MP 654 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2207] Summon Rock IV (`WI_RockFall_G4`)

1. **Skill ID:** `2207`
2. **Original name:** `WI_RockFall_G4`
3. **Client display name:** Summon Rock IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within a [%First_Target_Valid_Distance]m radius. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=561`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 491 (+11/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=859 delta=19 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_RockFall.G1.fire; hit_fx=FC_WI_RockFall.G1.hit; pre_fx=FC_WI_RockFall.G1.Pre
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2207"`); `skill_tree.xml` (`skillId="2207"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 491 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2209] Aether Flame III (`WI_FireShooter_G3`)

1. **Skill ID:** `2209`
2. **Original name:** `WI_FireShooter_G3`
3. **Client display name:** Aether Flame III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target immobilized in mid-air and within [%First_Target_Valid_Distance]m of you.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: OpenAerial
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `500 ms` (`delay_id=574`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 200 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=587 delta=12 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=skill_fireshooter.FireShooter.fire; hit_fx=FC_wi_FireShooter.G1.hit
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_sfire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2209"`); `skill_tree.xml` (`skillId="2209"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=500ms, MP 200 (+4/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2210] Robe of Cold III (`WI_FrozenSeal_G3`)

1. **Skill ID:** `2210`
2. **Original name:** `WI_FrozenSeal_G3`
3. **Client display name:** Robe of Cold III
4. **Original description:** For [%e1.Reflector.RemainTime], each time an enemy within [%e1.Reflector.MaxRange]m attacks you, you reflect [%e1.Reflector.FixedDamage] damage to the enemy and slow down its movement speed for [%e2.Provoker.OtherSkill.e1.Snare.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Reflector, e2=Provoker.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 267 (+5/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Reflector(:60)
18. **Secondary effects:** e2 Provoker(r1=, r2=, r17=WI_FrozenSeal_G3_Proc)
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=EveryHit prob=1000
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.frozenArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2210"`); `skill_tree.xml` (`skillId="2210"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ProvokerEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReflectorEffect.java`
27. **Expected behavior on the official client:** execute e1=Reflector, e2=Provoker according to client 5.0 (cast=0ms, cd=10000ms, MP 267 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e1 Reflector effectid: 153 -> 155
30. **Corrections made:** e1 Reflector effectid: 153 -> 155
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2211] Ice Sheet IV (`WI_Light_FrostPillar_G4`)

1. **Skill ID:** `2211`
2. **Original name:** `WI_Light_FrostPillar_G4`
3. **Client display name:** Ice Sheet IV
4. **Original description:** Deals magical water damage to up to 6 enemies within a selected area of effect and reduces their movement speeds for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 317 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2211"`); `skill_tree.xml` (`skillId="2211"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 317 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2212] Ice Sheet IV (`WI_Dark_FrostPillar_G4`)

1. **Skill ID:** `2212`
2. **Original name:** `WI_Dark_FrostPillar_G4`
3. **Client display name:** Ice Sheet IV
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 317 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2212"`); `skill_tree.xml` (`skillId="2212"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 317 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2213] Wind Cut Down V (`WI_WindCutter_G5`)

1. **Skill ID:** `2213`
2. **Original name:** `WI_WindCutter_G5`
3. **Client display name:** Wind Cut Down V
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m and reduces [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `16000 ms` (`delay_id=557`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 334 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=954 delta=18 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(ElementalDefendAll:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_WindCutter.G1.cast; fire_fx=FC_WI_WindCutter.G1.fire; hit_fx=FC_WI_WindCutter.G1.hit; interval_hit_fx=FC_STS.sts.Bleed_int; pre_fx=FC_WI_WindCutter.G1.pre
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_water_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2213"`); `skill_tree.xml` (`skillId="2213"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=800ms, cd=16000ms, MP 334 (+7/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=80)
30. **Corrections made:** e2: replaced obsolete bleed with StatDown ElementalDefendAll -150 (20s, basiclvl=80)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2289] Stamina Absorption I (`WI_VitalityDrain_G1`)

1. **Skill ID:** `2289`
2. **Original name:** `WI_VitalityDrain_G1`
3. **Client display name:** Stamina Absorption I
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] water damage to a target at a distance of up to [%First_Target_Valid_Distance]m away and absorbs [%e1.SpellATKDrain_Instant.HPHeal]%% of the damage dealt as HP and [%e1.SpellATKDrain_Instant.MPHeal]%% as MP.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 11 (WIZARD, race=ALL, auto=False, stigma=False), Lv 12 (WIZARD, race=ALL, auto=False, stigma=False), Lv 13 (WIZARD, race=ALL, auto=False, stigma=False), Lv 14 (WIZARD, race=ALL, auto=False, stigma=False), Lv 15 (WIZARD, race=ALL, auto=False, stigma=False), Lv 16 (WIZARD, race=ALL, auto=False, stigma=False), Lv 17 (WIZARD, race=ALL, auto=False, stigma=False), Lv 18 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=610`)
13. **Motion time:** motion=VitalityDrain (instant=True, speed=100); min=0.16666667s / max=0.16666667s / anim=1.3s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 346 (+7/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=540 delta=10 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_VitalityDrain.G1.cast; fire_fx=FC_WI_VitalityDrain.G1.fire; hit_fx=FC_WI_VitalityDrain.G1.hit
24. **Animations and sound effects:** motion=VitalityDrain; voice=b_attack_sfire_a; sounds=vattack3
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2289"`); `skill_tree.xml` (`skillId="2289"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=0ms, cd=30000ms, MP 346 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2290] Stamina Absorption II (`WI_VitalityDrain_G2`)

1. **Skill ID:** `2290`
2. **Original name:** `WI_VitalityDrain_G2`
3. **Client display name:** Stamina Absorption II
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] water damage to a target at a distance of up to [%First_Target_Valid_Distance]m away and absorbs [%e1.SpellATKDrain_Instant.HPHeal]%% of the damage dealt as HP and [%e1.SpellATKDrain_Instant.MPHeal]%% as MP.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 52 (WIZARD, race=ALL, auto=False, stigma=False), Lv 53 (WIZARD, race=ALL, auto=False, stigma=False), Lv 54 (WIZARD, race=ALL, auto=False, stigma=False), Lv 55 (WIZARD, race=ALL, auto=False, stigma=False), Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=610`)
13. **Motion time:** motion=VitalityDrain (instant=True, speed=100); min=0.16666667s / max=0.16666667s / anim=1.3s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 442 (+11/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=673 delta=17 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_VitalityDrain.G1.cast; fire_fx=FC_WI_VitalityDrain.G1.fire; hit_fx=FC_WI_VitalityDrain.G1.hit
24. **Animations and sound effects:** motion=VitalityDrain; voice=b_attack_sfire_a; sounds=vattack3
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2290"`); `skill_tree.xml` (`skillId="2290"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=0ms, cd=30000ms, MP 442 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2291] Summon Whirlwind I (`WI_Light_SummonTornado_G1`)

1. **Skill ID:** `2291`
2. **Original name:** `WI_Light_SummonTornado_G1`
3. **Client display name:** Summon Whirlwind I
4. **Original description:** Summons a tornado for 10 sec. which continuously deals magical wind damage to a target within [%First_Target_Valid_Distance]m and other enemies within 10m of them. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=15m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=14`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 644 (+14/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=1, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SummonTornado.G1.cast; fire_fx=FC_WI_SummonTornado.G1.fire; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_debuff_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2291"`); `skill_tree.xml` (`skillId="2291"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 644 (+14/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2292] Summon Whirlwind I (`WI_Dark_SummonTornado_G1`)

1. **Skill ID:** `2292`
2. **Original name:** `WI_Dark_SummonTornado_G1`
3. **Client display name:** Summon Whirlwind I
4. **Original description:** Summons a tornado for 10 sec. which continuously deals magical wind damage to a target within [%First_Target_Valid_Distance]m and other enemies within 10m of them. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=15m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=14`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 644 (+14/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=1, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SummonTornado.G1.cast; fire_fx=FC_WI_SummonTornado.G1.fire; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_debuff_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2292"`); `skill_tree.xml` (`skillId="2292"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 644 (+14/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2293] Summon Whirlwind II (`WI_Light_SummonTornado_G2`)

1. **Skill ID:** `2293`
2. **Original name:** `WI_Light_SummonTornado_G2`
3. **Client display name:** Summon Whirlwind II
4. **Original description:** Summons a tornado for 10 sec. which continuously deals magical wind damage to a target within [%First_Target_Valid_Distance]m and other enemies within 10m of them. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=15m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=14`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 835 (+18/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=1, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SummonTornado.G1.cast; fire_fx=FC_WI_SummonTornado.G1.fire; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_debuff_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2293"`); `skill_tree.xml` (`skillId="2293"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 835 (+18/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2294] Summon Whirlwind II (`WI_Dark_SummonTornado_G2`)

1. **Skill ID:** `2294`
2. **Original name:** `WI_Dark_SummonTornado_G2`
3. **Client display name:** Summon Whirlwind II
4. **Original description:** Summons a tornado for 10 sec. which continuously deals magical wind damage to a target within [%First_Target_Valid_Distance]m and other enemies within 10m of them. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=15m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=14`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 835 (+18/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=1, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SummonTornado.G1.cast; fire_fx=FC_WI_SummonTornado.G1.fire; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_debuff_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2294"`); `skill_tree.xml` (`skillId="2294"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 835 (+18/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2316] Sleep: Scarecrow I (`WI_Sleep_Scarecrow_G1`)

1. **Skill ID:** `2316`
2. **Original name:** `WI_Sleep_Scarecrow_G1`
3. **Client display name:** Sleep: Scarecrow I
4. **Original description:** Transforms a target within a [%First_Target_Valid_Distance] m radius of you into a scarecrow. The target is put to sleep for [%e1.Sleep.RemainTime]. If the target is a player, the duration is reduced.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep, e2=Deform.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 10 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `15000 ms` (`delay_id=374`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 110 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=40%
17. **Applied buffs and debuffs:** e1 Sleep(:)
18. **Secondary effects:** e2 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 20000ms; e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=-50, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_debuff.debuff.debuff_normal; fire_fx=fire_debuff.debuff.debuff_normal; hit_fx=sts_sleep.sleep.hit; status_fx=sts_sleep.sleep.status
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2316"`); `skill_tree.xml` (`skillId="2316"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep, e2=Deform according to client 5.0 (cast=2000ms, cd=15000ms, MP 110 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: removed obsolete Classic 4.x effects e2:statup; effects: removed obsolete Classic 4.x effects e2:deform; effects: restored e2 Deform (model=217386, 20s)
30. **Corrections made:** effects: removed obsolete Classic 4.x effects e2:statup; effects: removed obsolete Classic 4.x effects e2:deform; effects: restored e2 Deform (model=217386, 20s)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2317] Sleep: Frightcorn I (`WI_Sleep_Corn_G1`)

1. **Skill ID:** `2317`
2. **Original name:** `WI_Sleep_Corn_G1`
3. **Client display name:** Sleep: Frightcorn I
4. **Original description:** Transforms a target within a [%First_Target_Valid_Distance]m radius of you into a Frightcorn. The target is put to sleep for [%e1.Sleep.RemainTime]. If the target is a player, the duration is reduced.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep, e2=Deform.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 10 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `15000 ms` (`delay_id=374`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 110 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=40%
17. **Applied buffs and debuffs:** e1 Sleep(:)
18. **Secondary effects:** e2 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 20000ms; e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=-50, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_debuff.debuff.debuff_normal; fire_fx=fire_debuff.debuff.debuff_normal; hit_fx=sts_sleep.sleep.hit; status_fx=sts_sleep.sleep.status
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2317"`); `skill_tree.xml` (`skillId="2317"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep, e2=Deform according to client 5.0 (cast=2000ms, cd=15000ms, MP 110 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: removed obsolete Classic 4.x effects e2:statup; effects: removed obsolete Classic 4.x effects e2:deform; effects: restored e2 Deform (model=212995, 20s)
30. **Corrections made:** effects: removed obsolete Classic 4.x effects e2:statup; effects: removed obsolete Classic 4.x effects e2:deform; effects: restored e2 Deform (model=212995, 20s)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2533] Hurricane Strike I (`WI_StormStrike_G1`)

1. **Skill ID:** `2533`
2. **Original name:** `WI_StormStrike_G1`
3. **Client display name:** Hurricane Strike I
4. **Original description:** Inflicts [%e1.SpellATKDrain_Instant.FixDamage] wind damage on a target within [%First_Target_Valid_Distance]m. Also drains [%e1.SpellATKDrain_Instant.HPHeal]%% of the damage as HP and [%e1.SpellATKDrain_Instant.MPHeal]%% as MP. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3500 ms`
12. **Cooldown:** `120000 ms` (`delay_id=747`)
13. **Motion time:** motion=CycloneStrike (instant=False, speed=100); min=0.36s / max=0.36s / anim=1.5000005s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 58 (+2/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=3688 delta=33 elem=Air
16. **Multipliers and attributes involved:** PvE=163%; PvP=53%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_CycloneStrike.G1.cast; fire_fx=FC_WI_CycloneStrike.G1.fire; hit_fx=FC_WI_CycloneStrike.G1.hit; ammo_fx=FC_WI_CycloneStrike.G1.ammo
24. **Animations and sound effects:** motion=CycloneStrike; voice=b_attack_swater_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2533"`); `skill_tree.xml` (`skillId="2533"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=3500ms, cd=120000ms, MP 58 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; pvp_damage: 50 -> 53; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; pvp_damage: 50 -> 53; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2534] Dark Illusions I (`WI_TurnedMirror_G1`)

1. **Skill ID:** `2534`
2. **Original name:** `WI_TurnedMirror_G1`
3. **Client display name:** Dark Illusions I
4. **Original description:** Instantly move backwards [%e1.RandomMoveLoc.Distance]m, restoring mobility and full movement speed. The next magic attack has a very high chance to hit and it inflicts 20%% more damage. Stigma Skill
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=RandomMoveLoc, e2=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `90000 ms` (`delay_id=748`)
13. **Motion time:** motion=none (instant=True, speed=100); instantaneous
14. **MP, HP, or other resource cost:** MP 322 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RandomMoveLoc(r1=0, r2=15, r17=); e2 Dispel(r1=Effect_Type, r2=Root, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** penalty=WI_TurnedMirror_G1_sys
23. **Visual effects:** hit_fx=FC_WI_CrystalMirror.G1.hit
24. **Animations and sound effects:** motion=none; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2534"`); `skill_tree.xml` (`skillId="2534"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RandomMoveLocEffect.java`
27. **Expected behavior on the official client:** execute e1=RandomMoveLoc, e2=Dispel according to client 5.0 (cast=0ms, cd=90000ms, MP 322 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: removed colliding duplicate e1 statup (fixed RandomMoveLoc collision; penalty 8771 handles buff)
30. **Corrections made:** effects: removed colliding duplicate e1 statup (fixed RandomMoveLoc collision; penalty 8771 handles buff)
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [2561] Robe of Nature I (`WI_WizardrySeal_UP_G1`)

1. **Skill ID:** `2561`
2. **Original name:** `WI_WizardrySeal_UP_G1`
3. **Client display name:** Robe of Nature I
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] and [%e2.StatUp.StatName] by [%e2.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 243 (+3/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(mpRegen:73); e2 StatUp(ElementalDefendall:100)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.WizardryArmor.fire; hit_fx=aura_dexup.dexup.status1
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2561"`); `skill_tree.xml` (`skillId="2561"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 243 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2570] Temperature Drop I (`WI_Hibernation_UP_G1`)

1. **Skill ID:** `2570`
2. **Original name:** `WI_Hibernation_UP_G1`
3. **Client display name:** Temperature Drop I
4. **Original description:** Freezes a target within [%First_Target_Valid_Distance]m. This stuns them for [%e1.Stun.RemainTime] and prevents them being attacked.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=stun, e2=AlwaysResist, e3=ConvertHeal.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=15m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=68`)
13. **Motion time:** motion=hellcurse (instant=False, speed=100); min=0.33333334s / max=0.33333334s / anim=1.0999999s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 446 (+18/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 stun(:); e2 AlwaysResist(2:); e3 ConvertHeal(hp:0)
18. **Secondary effects:** none
19. **Effect duration:** e1: 2000ms; e2: 2000ms; e3: 2000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=EveryHit prob=1000
21. **Resistances and resistance conditions:** e1: noresist=False, elem=earth, accMod=100, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_Hibernation.G1.fire; hit_fx=FC_WI_Hibernation.G1.hit; status_fx=FC_WI_Hibernation.G1.sts
24. **Animations and sound effects:** motion=hellcurse; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2570"`); `skill_tree.xml` (`skillId="2570"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/AlwaysResistEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ConvertHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=stun, e2=AlwaysResist, e3=ConvertHeal according to client 5.0 (cast=0ms, cd=60000ms, MP 446 (+18/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_WI_Hibernation_UP_G1 -> Temperature Drop I; name_pt: STR_WI_Hibernation_UP_G1 -> Temperature Drop I
30. **Corrections made:** name_en: STR_WI_Hibernation_UP_G1 -> Temperature Drop I; name_pt: STR_WI_Hibernation_UP_G1 -> Temperature Drop I
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2610] Boost Maximum MP III (`P_StatBoostMaxMP_G3`)

1. **Skill ID:** `2610`
2. **Original name:** `P_StatBoostMaxMP_G3`
3. **Client display name:** Boost Maximum MP III
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 56 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=355`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxMp:)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2610"`); `skill_tree.xml` (`skillId="2610"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2611] Flame Bolt VI (`MA_FlameBolt_G6`)

1. **Skill ID:** `2611`
2. **Original name:** `MA_FlameBolt_G6`
3. **Client display name:** Flame Bolt VI
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1000 ms` (`delay_id=111`)
13. **Motion time:** motion=Pointfire (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 187 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=602 delta=10 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_1h_lv3; fire_fx=FC_fire_evopoint.pointfire1.fire_lv3; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv2
24. **Animations and sound effects:** motion=Pointfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_9.ogg, Sounds/motion/swishverb2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2611"`); `skill_tree.xml` (`skillId="2611"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1000ms, MP 187 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2612] Absorb Energy V (`MA_RefreshMind_G5`)

1. **Skill ID:** `2612`
2. **Original name:** `MA_RefreshMind_G5`
3. **Client display name:** Absorb Energy V
4. **Original description:** Restores your MP by [%e1.MPHeal_Instant.Heal].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 56 (WIZARD, race=ALL, auto=False, stigma=False), Lv 57 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=120`)
13. **Motion time:** motion=heal (instant=True, speed=50); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=651 delta=6 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=cast_conjnormal.conjnormal.cast_heal; fire_fx=fire_conjnormal.conjnormal.fire_heal; hit_fx=skill_refreshmind.refreshmind.hit_lv2
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2612"`); `skill_tree.xml` (`skillId="2612"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant according to client 5.0 (cast=0ms, cd=30000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2613] Aetheric Spell V (`MA_CeletialOdd_G5`)

1. **Skill ID:** `2613`
2. **Original name:** `MA_CeletialOdd_G5`
3. **Client display name:** Aetheric Spell V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 58 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 59 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 60 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 61 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 62 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 63 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 64 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 65 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 66 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=545`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=2601 delta=37 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2613"`); `skill_tree.xml` (`skillId="2613"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2614] Pandaemonium Focus V (`MA_PandemoniumFocus_G5`)

1. **Skill ID:** `2614`
2. **Original name:** `MA_PandemoniumFocus_G5`
3. **Client display name:** Pandaemonium Focus V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 58 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 59 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 60 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 61 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 62 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 63 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 64 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 65 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 66 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=546`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 2000
15. **Damage or healing values:** e1 SpellATK_Instant: base=2601 delta=37 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_elementalmix.elementalmix.cast; fire_fx=FC_wi_elementalmix.elementalmix.fire; hit_fx=FC_wi_elementalmix.elementalmix.hit; ammo_fx=FC_wi_elementalmix.elementalmix.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2614"`); `skill_tree.xml` (`skillId="2614"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, DP 2000)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2615] Flame Fusion III (`WI_MeltDown_G3`)

1. **Skill ID:** `2615`
2. **Original name:** `WI_MeltDown_G3`
3. **Client display name:** Flame Fusion III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to a target within [%First_Target_Valid_Distance]m, and decreases their [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Statdown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `10000 ms` (`delay_id=603`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 165 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=486 delta=7 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Statdown(ElementalDefendFire:170)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.fire_lv3; hit_fx=FC_WI_MagmaBlazing.G1.hit; pre_fx=FC_WI_MagmaBlazing.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2615"`); `skill_tree.xml` (`skillId="2615"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Statdown according to client 5.0 (cast=800ms, cd=10000ms, MP 165 (+2/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2616] Gain Mana III (`WI_GainMana_G3`)

1. **Skill ID:** `2616`
2. **Original name:** `WI_GainMana_G3`
3. **Client display name:** Gain Mana III
4. **Original description:** Immediately restores [%e1.MPHeal_Instant.Heal] MP and then [%e2.MPHeal.CheckTimeHeal] MP every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=BUFF (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=576`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=340 delta=2 elem=Water; e2 MPHeal (DoT/HoT): val=0 tick=1000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 5000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_wi_gainmana.G1.fire; status_fx=FC_wi_gainmana.G1.sts; interval_hit_fx=skill_healing.healing.hit_normal
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2616"`); `skill_tree.xml` (`skillId="2616"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=0ms, cd=60000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2617] Cometfall II (`WI_Napalm_G2`)

1. **Skill ID:** `2617`
2. **Original name:** `WI_Napalm_G2`
3. **Client display name:** Cometfall II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage on a ground target within [%First_Target_Valid_Distance]m and to up to 5 enemies within a 10m radius of the target.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=5, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `15000 ms` (`delay_id=613`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 561 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=801 delta=11 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_F_WI_GroundBurst.G1.cast; fire_fx=FC_F_WI_GroundBurst.G1.fire; hit_fx=FC_F_WI_GroundBurst.G1.hit; ammo_fx=FC_F_WI_GroundBurst.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_sfire_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2617"`); `skill_tree.xml` (`skillId="2617"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=15000ms, MP 561 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2618] Big Magma Eruption II (`WI_Light_Stigma_VolcanicFlame_G2`)

1. **Skill ID:** `2618`
2. **Original name:** `WI_Light_Stigma_VolcanicFlame_G2`
3. **Client display name:** Big Magma Eruption II
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=570`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 572 (+8/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1855 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_VolcanicFlame.G1.cast; fire_fx=FC_wi_VolcanicFlame.G1.fire; hit_fx=FC_wi_VolcanicFlame.G1.hit; interval_hit_fx=FC_wi_VolcanicFlame.G1.interval; pre_fx=skill_wi_VolcanicFlame.VolcanicFlame.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2618"`); `skill_tree.xml` (`skillId="2618"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 572 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2619] Lava Tempest II (`WI_Dark_Stigma_LavaWave_G2`)

1. **Skill ID:** `2619`
2. **Original name:** `WI_Dark_Stigma_LavaWave_G2`
3. **Client display name:** Lava Tempest II
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=571`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 572 (+8/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=1855 delta=23 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_LavaWave.G1.cast; fire_fx=FC_wi_LavaWave.G1.fire; hit_fx=FC_wi_LavaWave.G1.hit; interval_hit_fx=FC_wi_LavaWave.G1.interval; pre_fx=skill_wi_LavaWave.LavaWave.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2619"`); `skill_tree.xml` (`skillId="2619"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 572 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2620] Ice Harpoon III (`WI_Stigma_IceLance_G3`)

1. **Skill ID:** `2620`
2. **Original name:** `WI_Stigma_IceLance_G3`
3. **Client display name:** Ice Harpoon III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2500 ms`
12. **Cooldown:** `6000 ms` (`delay_id=591`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 362 (+8/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1387 delta=30 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_IceLance.G1.cast; fire_fx=FC_WI_IceLance.G1.fire; hit_fx=FC_WI_IceLance.G1.hit; ammo_fx=FC_WI_IceLance.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2620"`); `skill_tree.xml` (`skillId="2620"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2500ms, cd=6000ms, MP 362 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2621] Fire Burst IV (`WI_MassExplosion_G4`)

1. **Skill ID:** `2621`
2. **Original name:** `WI_MassExplosion_G4`
3. **Client display name:** Fire Burst IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m of you and on up to 6 enemies within a 7m radius of the target. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=7m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `12000 ms` (`delay_id=371`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 298 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1149 delta=24 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.fire_lv3; hit_fx=skill_areadd.areadd.hit_fire_1; pre_fx=skill_areadd.areadd.pre_fire2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_sfire_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2621"`); `skill_tree.xml` (`skillId="2621"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=12000ms, MP 298 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2658] Unwavering Devotion (`WA_Steadiness_pvp`)

1. **Skill ID:** `2658`
2. **Original name:** `WA_Steadiness_pvp`
3. **Client display name:** Unwavering Devotion
4. **Original description:** You wear armour which protects you from debilitating effects in battle.  Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=156`)
13. **Motion time:** motion=PhBurst (instant=True, speed=70); min=0.8666667s / max=0.8666667s / anim=1.6666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 8 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(arStunLike:1000)
18. **Secondary effects:** none
19. **Effect duration:** e1: 90000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_defenseup.defenseup.cast; fire_fx=FC_KN_Steadness.G1.fire
24. **Animations and sound effects:** motion=PhBurst; voice=N/A; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_1.ogg, Sounds/motion/stepnoise1.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2658"`); `skill_tree.xml` (`skillId="2658"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=180000ms, MP 8 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Crafting and furniture crafting skill increases are raised by 50 %% while this effect lasts. -> Unwavering Devotion; instant_skill: None -> true
30. **Corrections made:** name_pt (English translation): Crafting and furniture crafting skill increases are raised by 50 %% while this effect lasts. -> Unwavering Devotion; instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2659] Capture (`KN_StunningSnacher_pvp`)

1. **Skill ID:** `2659`
2. **Original name:** `KN_StunningSnacher_pvp`
3. **Client display name:** Capture
4. **Original description:** Draws a distant enemy closer.  Grabs an enemy within [%First_Target_Valid_Distance]m of you, pulling them to you, increasing their enmity towards you, and decreasing their movement speed for [%e2.Snare.RemainTime].
5. **Technical behavior description:** `Physical/Attack` (`Active`), effects: e1=SkillATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Physical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=219`)
13. **Motion time:** motion=SnatchATK2 (instant=False, speed=100); min=0.9666666s / max=0.9666666s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 8 (+0/lv)
15. **Damage or healing values:** e1 SkillATK_Instant: base=0 delta=0
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:50)
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=3000, critMod=100; e2: noresist=False, elem=Earth, accMod=3000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=skill_FgtStSnacher.FgtStSnacher.fire; hit_fx=skill_FgtStSnacher.FgtStSnacher.hit_fix; status_fx=sts_snare.snare.hit
24. **Animations and sound effects:** motion=SnatchATK2; voice=N/A; sounds=vattack2
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2659"`); `skill_tree.xml` (`skillId="2659"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SkillAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=SkillATK_Instant, e2=Snare according to client 5.0 (cast=0ms, cd=30000ms, MP 8 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Crafting and furniture crafting skill increases are raised by 50 %% while this effect lasts. -> Capture; name: None -> SnatchATK2
30. **Corrections made:** name_pt (English translation): Crafting and furniture crafting skill increases are raised by 50 %% while this effect lasts. -> Capture; name: None -> SnatchATK2
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2660] Mau Form (`RA_WildRoar_pvp`)

1. **Skill ID:** `2660`
2. **Original name:** `RA_WildRoar_pvp`
3. **Client display name:** Mau Form
4. **Original description:** You instantly transform into a powerful Mau Warrior.  The transformation lasts [%e1.ShapeChange.RemainTime]. During the transformation, [%e2.StatUp.StatName] is increased by [%e2.StatUp.Value]%%, [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value]%% and [%e4.StatUp.StatName] by [%e4.StatUp.Value]%%.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=ShapeChange, e2=StatUp, e3=StatUp, e4=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=PC_LIGHT, auto=False, stigma=False), Lv 60 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=2)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=311`)
13. **Motion time:** motion=PHBurst (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.6666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 5 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatUp(PhyAttack:27, hitaccuracy:50); e3 StatUp(AttackDelay:26); e4 StatUp(Speed:39)
18. **Secondary effects:** e1 ShapeChange(r1=, r2=, r17=)
19. **Effect duration:** e1: 40000ms; e2: 40000ms; e3: 40000ms; e4: 40000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-; e4: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_F_RA_Powerbow.Powerbow.fire
24. **Animations and sound effects:** motion=PHBurst; voice=N/A; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_1.ogg, Sounds/motion/stepnoise1.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2660"`); `skill_tree.xml` (`skillId="2660"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/PolymorphEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=ShapeChange, e2=StatUp, e3=StatUp, e4=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 5 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Crafting and furniture crafting skill increases are raised by 50 %% while this effect lasts. -> Mau Form
30. **Corrections made:** name_pt (English translation): Crafting and furniture crafting skill increases are raised by 50 %% while this effect lasts. -> Mau Form
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2661] Mau Form (`RA_SabageRoar_pvp`)

1. **Skill ID:** `2661`
2. **Original name:** `RA_SabageRoar_pvp`
3. **Client display name:** Mau Form
4. **Original description:** You instantly transform into a powerful Mau Warrior.  The transformation lasts [%e1.ShapeChange.RemainTime]. During the transformation, [%e2.StatUp.StatName] is increased by [%e2.StatUp.Value]%%, [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value]%% and [%e4.StatUp.StatName] by [%e4.StatUp.Value]%%.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=ShapeChange, e2=StatUp, e3=StatUp, e4=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=PC_DARK, auto=False, stigma=False), Lv 60 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=2)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=305`)
13. **Motion time:** motion=PHBurst (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.6666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 5 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatUp(PhyAttack:27, hitaccuracy:50); e3 StatUp(AttackDelay:26); e4 StatUp(Speed:39)
18. **Secondary effects:** e1 ShapeChange(r1=, r2=, r17=)
19. **Effect duration:** e1: 40000ms; e2: 40000ms; e3: 40000ms; e4: 40000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-; e4: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_F_RA_Powerbow.Powerbow.fire
24. **Animations and sound effects:** motion=PHBurst; voice=N/A; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_1.ogg, Sounds/motion/stepnoise1.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2661"`); `skill_tree.xml` (`skillId="2661"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/PolymorphEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=ShapeChange, e2=StatUp, e3=StatUp, e4=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 5 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2662] Shadow Walk (`AS_Stigma_ShadowWalk_pvp`)

1. **Skill ID:** `2662`
2. **Original name:** `AS_Stigma_ShadowWalk_pvp`
3. **Client display name:** Shadow Walk
4. **Original description:** You are in stealth mode and hidden from the eyes of your enemies.  You are in advanced stealth mode for [%e1.Hide.RemainTime]. Your movement speed decreases by [%e1.Hide.Speed]%% while the skill is in effect. Not available in battle.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Hide.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Outside combat
9. **Restrictions:** CancelRate=20; DispelCat=Extra (reqLv=0)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=346`)
13. **Motion time:** motion=asdpatk (instant=True, speed=100); min=0.7s / max=0.7s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 8 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Hide(:80)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_SC_hide.G2.fire
24. **Animations and sound effects:** motion=asdpatk; voice=N/A; sounds=vattack3, Sounds/motion/swing03.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2662"`); `skill_tree.xml` (`skillId="2662"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HideEffect.java`
27. **Expected behavior on the official client:** execute e1=Hide according to client 5.0 (cast=0ms, cd=180000ms, MP 8 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_AS_Stigma_ShadowWalk_pvp -> Shadow Walk; name_pt: STR_AS_Stigma_ShadowWalk_pvp -> Shadow Walk; instant_skill: None -> true; startconditions: added <combatcheck/>
30. **Corrections made:** name_en: STR_AS_Stigma_ShadowWalk_pvp -> Shadow Walk; name_pt: STR_AS_Stigma_ShadowWalk_pvp -> Shadow Walk; instant_skill: None -> true; startconditions: added <combatcheck/>
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2663] Sleeping Storm (`WI_SleepingStorm_pvp`)

1. **Skill ID:** `2663`
2. **Original name:** `WI_SleepingStorm_pvp`
3. **Client display name:** Sleeping Storm
4. **Original description:** Sends a large number of enemies to sleep.  Forces a target within a [%First_Target_Valid_Distance]m radius and up to 8 enemies within a 12m radius of the target to fall asleep for [%e1.Sleep.RemainTime] and increases their [%e2.StatUp.StatName].
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=12m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `90000 ms` (`delay_id=833`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 19 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Sleep(:); e2 StatUp(ElementalDefendAll:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms; e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=3000, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SleepingStorm.G1.cast; fire_fx=FC_WI_SleepingStorm.G1.fire; hit_fx=FC_WI_SleepingStorm.G1.hit; status_fx=sts_sleep.sleep.status; pre_fx=FC_WI_SleepingStorm.G1.pre
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2663"`); `skill_tree.xml` (`skillId="2663"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep, e2=StatUp according to client 5.0 (cast=1000ms, cd=90000ms, MP 19 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2664] Curse of Fire (`EL_FireFear_pvp`)

1. **Skill ID:** `2664`
2. **Original name:** `EL_FireFear_pvp`
3. **Client display name:** Curse of Fire
4. **Original description:** Transforms the target into a defenceless Fire Spirit.  Forces a target up to [%First_Target_Valid_Distance] m away to turn into a Cinder Spirit for [%e1.Deform.RandomTime]–[%e1.Deform.RemainTime], strikes it with Fear and reduces its Movement Speed. If the target is a player, the duration is reduced.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Deform, e2=Fear, e3=Snare.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `300000 ms` (`delay_id=661`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 12 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=80%
17. **Applied buffs and debuffs:** e2 Fear(:100); e3 Snare(:30)
18. **Secondary effects:** e1 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 8000ms (rand -2000ms); e2: 8000ms; e3: 8000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=3000, critMod=100; e2: noresist=False, elem=Fire, accMod=3000, critMod=100; e3: noresist=True, elem=Fire, accMod=3000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_debuff.cast_debuff.cast; fire_fx=FC_fire_debuff.fire_debuff.fire; hit_fx=FC_el_disenchantment.G1.hit; status_fx=sts_fear.fear.status
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2664"`); `skill_tree.xml` (`skillId="2664"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/FearEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=Deform, e2=Fear, e3=Snare according to client 5.0 (cast=0ms, cd=300000ms, MP 12 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_EL_FireFear_pvp -> Curse of Fire; name_pt: STR_EL_FireFear_pvp -> Curse of Fire; pvp_duration: None -> 80; randomtime: None -> 2000
30. **Corrections made:** name_en: STR_EL_FireFear_pvp -> Curse of Fire; name_pt: STR_EL_FireFear_pvp -> Curse of Fire; pvp_duration: None -> 80; randomtime: None -> 2000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2665] Purge (`PR_CureCondition_pvp`)

1. **Skill ID:** `2665`
2. **Original name:** `PR_CureCondition_pvp`
3. **Client display name:** Purge
4. **Original description:** Cleanses you and your allies of special status effects and makes you able to fight again.  Removes abnormal physical conditions of a target within [%First_Target_Valid_Distance]m of you.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=DispelDebuffPhysical.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=TargetorMe, Dist=23m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `500 ms` (`delay_id=289`)
13. **Motion time:** motion=buff (instant=True, speed=50); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 5 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 DispelDebuffPhysical(r1=0, r2=100, r17=0)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_conjnormal.conj.cast; fire_fx=FC_fire_conjnormal.conj.fire_2; hit_fx=skill_cure.cure.hit_physical
24. **Animations and sound effects:** motion=buff; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2665"`); `skill_tree.xml` (`skillId="2665"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelDebuffPhysicalEffect.java`
27. **Expected behavior on the official client:** execute e1=DispelDebuffPhysical according to client 5.0 (cast=0ms, cd=500ms, MP 5 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2666] Soul Strike (`CH_BrutalStrike_pvp`)

1. **Skill ID:** `2666`
2. **Original name:** `CH_BrutalStrike_pvp`
3. **Client display name:** Soul Strike
4. **Original description:** Deal heavy damage to a target and stun them from great distance.  Inflicts [%e1.SkillATK_Instant.MinDamage]–[%e1.SkillATK_Instant.MaxDamage] physical damage to a target within [%First_Target_Valid_Distance]m as well as stunning them for [%e2.Stun.RemainTime].
5. **Technical behavior description:** `Physical/Attack` (`Active`), effects: e1=SkillATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Physical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `12000 ms` (`delay_id=537`)
13. **Motion time:** motion=Normalfire (instant=False, speed=80); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 7 (+0/lv)
15. **Damage or healing values:** e1 SkillATK_Instant: base=464 delta=11
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 2000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=3000, critMod=100; e2: noresist=False, elem=Fire, accMod=3000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_CH_Strike.brutal.fire; hit_fx=FC_CH_Strike.brutal.hit; status_fx=sts_stun.stun.status; ammo_fx=FC_CH_Strike.brutal.ammo
24. **Animations and sound effects:** motion=Normalfire; voice=N/A; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2666"`); `skill_tree.xml` (`skillId="2666"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SkillAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SkillATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=12000ms, MP 7 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2668] Teleport (`WI_DimensionDoor_pvp`)

1. **Skill ID:** `2668`
2. **Original name:** `WI_DimensionDoor_pvp`
3. **Client display name:** Teleport
4. **Original description:** You zip forwards in the blink of an eye.  You move [%e1.RandomMoveLoc.Distance]m forward instantly, and all effects that cause immobilisation and movement speed reduction are removed. Also increases your movement speed for 7 sec.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=RandomMoveLoc, e2=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=755`)
13. **Motion time:** motion=none (instant=True, speed=50); instantaneous
14. **MP, HP, or other resource cost:** MP 4 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RandomMoveLoc(r1=0, r2=20, r17=); e2 Dispel(r1=Effect_Type, r2=Root, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** penalty=WI_DimensionDoor_pvp_sys
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2668"`); `skill_tree.xml` (`skillId="2668"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RandomMoveLocEffect.java`
27. **Expected behavior on the official client:** execute e1=RandomMoveLoc, e2=Dispel according to client 5.0 (cast=0ms, cd=10000ms, MP 4 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true; speed: None -> 50
30. **Corrections made:** instant_skill: None -> true; speed: None -> 50
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2674] Rolling Storm (`ALL_GlideATK_WI`)

1. **Skill ID:** `2674`
2. **Original name:** `ALL_GlideATK_WI`
3. **Client display name:** Rolling Storm
4. **Original description:** Charges at a target within [%First_Target_Valid_Distance]m, inflicts [%e2.SpellATK_Instant.FixDamage] fire damage to enemies within 3m, and immobilises them for 3 sec. even if they are attacked. Chain Skill Level 1
5. **Technical behavior description:** `Physical/Attack` (`Active`), effects: e1=MoveLocation, e2=SpellATK_Instant, e3=Root.
6. **Skill type:** `Active` / `Physical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 58 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Requires gliding
9. **Restrictions:** TargetFly=ground; CancelRate=10; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=3m, MaxCount=4, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=756`)
13. **Motion time:** motion=AirDash (instant=False, speed=100); min=0.1s / max=0.1s / anim=0.3333333s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e2 SpellATK_Instant: base=958 delta=11 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e3 Root(:100)
18. **Secondary effects:** e1 MoveLocation(r1=0, r2=35, r17=)
19. **Effect duration:** e3: 3000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100; e3: noresist=False, elem=earth, accMod=0, critMod=100
22. **Chains and related skills:** cat=WI_GlideATK_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** fire_fx=FC_AirDash.A.Fire; hit_fx=FC_AirDash.A.Hit; status_fx=sts_root.root.status
24. **Animations and sound effects:** motion=AirDash; voice=N/A; sounds=vattack1
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2674"`); `skill_tree.xml` (`skillId="2674"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MoveLocationEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MoveLocation, e2=SpellATK_Instant, e3=Root according to client 5.0 (cast=0ms, cd=60000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_ALL_GlideATK_WI -> Rolling Storm; name_pt: STR_ALL_GlideATK_WI -> Rolling Storm; glide_only: None -> true; name: None -> AirDash; Java Core: glide_only restriction in PlayerRestrictions + MoveLocationEffect AoE fix
30. **Corrections made:** name_en: STR_ALL_GlideATK_WI -> Rolling Storm; name_pt: STR_ALL_GlideATK_WI -> Rolling Storm; glide_only: None -> true; name: None -> AirDash; Java Core: glide_only restriction in PlayerRestrictions + MoveLocationEffect AoE fix
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2705] Area Explosion (`ALL_areaATK`)

1. **Skill ID:** `2705`
2. **Original name:** `ALL_areaATK`
3. **Client display name:** Area Explosion
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage to enemies within 10m. Multicast 3 times.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=757`)
13. **Motion time:** motion=Pointfire4 (instant=True, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 3 (+0/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2000 delta=0 elem=fire
16. **Multipliers and attributes involved:** PvP=120%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=fire, accMod=3000, critMod=100
22. **Chains and related skills:** cat=ALL_SEL_ChainA_1th (time=3000ms, prob=100%, alter=False, self=3)
23. **Visual effects:** fire_fx=FC_DP_L_fighter.G1.fire; hit_fx=FC_DP_L_fighter.G1.hit
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2705"`); `skill_tree.xml` (`skillId="2705"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=30000ms, MP 3 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pvp_damage: None -> 120; chain_skill_prob: 100 -> removed; instant_skill: None -> true
30. **Corrections made:** pvp_damage: None -> 120; chain_skill_prob: 100 -> removed; instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3103] Arcane Thunderbolt III (`WI_StormShock_G3`)

1. **Skill ID:** `3103`
2. **Original name:** `WI_StormShock_G3`
3. **Client display name:** Arcane Thunderbolt III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to the target within [%First_Target_Valid_Distance]m, and stuns them for a short time. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `40000 ms` (`delay_id=551`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 454 (+9/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=950 delta=18 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_StormShock.G1.cast; fire_fx=FC_WI_StormShock.G1.fire; hit_fx=FC_WI_StormShock.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3103"`); `skill_tree.xml` (`skillId="3103"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=stun according to client 5.0 (cast=1000ms, cd=40000ms, MP 454 (+9/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3104] Summon Stone V (`WI_RockFall_G5`)

1. **Skill ID:** `3104`
2. **Original name:** `WI_RockFall_G5`
3. **Client display name:** Summon Stone V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within a [%First_Target_Valid_Distance]m radius. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=561`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 535 (+11/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=927 delta=19 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_RockFall.G1.fire; hit_fx=FC_WI_RockFall.G1.hit; pre_fx=FC_WI_RockFall.G1.Pre
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3104"`); `skill_tree.xml` (`skillId="3104"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 535 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3105] Blaze VI (`MA_IgnicBurn_G6`)

1. **Skill ID:** `3105`
2. **Original name:** `MA_IgnicBurn_G6`
3. **Client display name:** Blaze VI
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Reduces the target’s [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. This debuff cannot be removed. Chain Skill Level 2 Flame Bolt – Blaze
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=118`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 244 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=617 delta=9 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(MagicalResist:200)
18. **Secondary effects:** none
19. **Effect duration:** e2: 30000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.fire_lv3; hit_fx=skill_ignicburn.ignicburn.hit_lv2
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3105"`); `skill_tree.xml` (`skillId="3105"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=0ms, cd=16000ms, MP 244 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3106] Boon of Peace II (`WI_AbsenceSoul_G2`)

1. **Skill ID:** `3106`
2. **Original name:** `WI_AbsenceSoul_G2`
3. **Client display name:** Boon of Peace II
4. **Original description:** Decreases the Enmity of all enemies within 5m.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=HostileUp.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`None`)
7. **Level and requirements:** Lv 59 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=5m, MaxCount=6, Relation=Enemy, Species=NPC
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=594`)
13. **Motion time:** motion=alterfire (instant=True, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 94 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 HostileUp(r1=0, r2=-100000, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_AbsenceSoul.G1.fire; hit_fx=FC_WI_AbsenceSoul.G1.hit
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3106"`); `skill_tree.xml` (`skillId="3106"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HostileUpEffect.java`
27. **Expected behavior on the official client:** execute e1=HostileUp according to client 5.0 (cast=0ms, cd=120000ms, MP 94 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3107] Flame Spray III (`WI_FlameStrike_G3`)

1. **Skill ID:** `3107`
2. **Original name:** `WI_FlameStrike_G3`
3. **Client display name:** Flame Spray III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3500 ms`
12. **Cooldown:** `30000 ms` (`delay_id=564`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 1033 (+24/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=3048 delta=67 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=70%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_FlameStrike.G1.cast; fire_fx=FC_WI_FlameStrike.G1.fire; hit_fx=FC_WI_FlameStrike.G1.hit; pre_fx=FC_WI_FlameStrike.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3107"`); `skill_tree.xml` (`skillId="3107"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=3500ms, cd=30000ms, MP 1033 (+24/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3108] Illusion Storm V (`WI_IllusionStorm_G5`)

1. **Skill ID:** `3108`
2. **Original name:** `WI_IllusionStorm_G5`
3. **Client display name:** Illusion Storm V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on up to 6 targets within a 10m radius. Targets are stunned for [%e2.Stun.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=558`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 712 (+15/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=619 delta=12 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IllusionStorm.G1.fire; hit_fx=FC_WI_IllusionStorm.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3108"`); `skill_tree.xml` (`skillId="3108"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=180000ms, MP 712 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3109] Lumiel’s Wrath II (`WI_AbysalSlayer_G2`)

1. **Skill ID:** `3109`
2. **Original name:** `WI_AbysalSlayer_G2`
3. **Client display name:** Lumiel’s Wrath II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within a [%First_Target_Valid_Distance]m radius and up to 5 enemies within a 10m radius of the target. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Elyos or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 60 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 61 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 62 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 63 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 64 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 65 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 66 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 67 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 68 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_DARK, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_DARK, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=5, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=568`)
13. **Motion time:** motion=elsummon3 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.6000001s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1961 delta=32 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AbysalSlayer.G1.cast; fire_fx=FC_WI_AbysalSlayer.G1.fire; hit_fx=FC_WI_AbysalSlayer.G1.hit; pre_fx=skill_WI_AbysalSlayer.AbysalSlayer_G1.pre
24. **Animations and sound effects:** motion=elsummon3; voice=b_attack_sfire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3109"`); `skill_tree.xml` (`skillId="3109"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3110] Kaisinel’s Wrath II (`WI_DivineSlayer_G2`)

1. **Skill ID:** `3110`
2. **Original name:** `WI_DivineSlayer_G2`
3. **Client display name:** Kaisinel’s Wrath II
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within a [%First_Target_Valid_Distance]m radius and up to 5 enemies within a 10m radius of the target. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Asmodian or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 60 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 61 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 62 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 63 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 64 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 65 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 66 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 67 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 68 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 71 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 72 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 73 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 74 (WIZARD, race=PC_LIGHT, auto=False, stigma=False), Lv 75 (WIZARD, race=PC_LIGHT, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=5, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=567`)
13. **Motion time:** motion=elsummon3 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.6000001s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1961 delta=32 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_DivineSlayer.G1.cast; fire_fx=FC_WI_DivineSlayer.G1.fire; hit_fx=FC_WI_DivineSlayer.G1.hit; interval_hit_fx=FC_WI_DivineSlayer.G1.interval; pre_fx=skill_WI_DivineSlayer.DivineSlayer.pre_beam
24. **Animations and sound effects:** motion=elsummon3; voice=b_attack_sfire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3110"`); `skill_tree.xml` (`skillId="3110"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3111] Flame Harpoon V (`WI_BurningSoul_G5`)

1. **Skill ID:** `3111`
2. **Original name:** `WI_BurningSoul_G5`
3. **Client display name:** Flame Harpoon V
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `6000 ms` (`delay_id=597`)
13. **Motion time:** motion=MaPointfire (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 234 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1113 delta=15 elem=Fire
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_firebolt.firebolt.cast; fire_fx=FC_wi_firebolt.firebolt.fire; hit_fx=skill_fireammodd.fireammodd.hit_lv2; ammo_fx=FC_wi_firebolt.firebolt.ammo_lv3
24. **Animations and sound effects:** motion=MaPointfire; voice=b_attack_fire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3111"`); `skill_tree.xml` (`skillId="3111"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=6000ms, MP 234 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** enchant_add_dmg: None -> 2; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3112] Glacial Shard II (`WI_ZeroPoint_G2`)

1. **Skill ID:** `3112`
2. **Original name:** `WI_ZeroPoint_G2`
3. **Client display name:** Glacial Shard II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=556`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 1274 (+25/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=4160 delta=78 elem=Water
16. **Multipliers and attributes involved:** PvE=163%; PvP=45%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_ZeroPoint.G1.cast; fire_fx=FC_WI_ZeroPoint.G1.fire; hit_fx=FC_WI_ZeroPoint.G1.hit; pre_fx=FC_WI_ZeroPoint.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_swater_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3112"`); `skill_tree.xml` (`skillId="3112"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 1274 (+25/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; pvp_damage: 65 -> 45; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; pvp_damage: 65 -> 45; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3113] Hurricane Strike II (`WI_StormStrike_G2`)

1. **Skill ID:** `3113`
2. **Original name:** `WI_StormStrike_G2`
3. **Client display name:** Hurricane Strike II
4. **Original description:** Inflicts [%e1.SpellATKDrain_Instant.FixDamage] wind damage on a target within [%First_Target_Valid_Distance]m. Also drains [%e1.SpellATKDrain_Instant.HPHeal]%% of the damage as HP and [%e1.SpellATKDrain_Instant.MPHeal]%% as MP. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3500 ms`
12. **Cooldown:** `120000 ms` (`delay_id=747`)
13. **Motion time:** motion=CycloneStrike (instant=False, speed=100); min=0.36s / max=0.36s / anim=1.5000005s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 63 (+2/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=3983 delta=33 elem=Air
16. **Multipliers and attributes involved:** PvE=163%; PvP=53%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_CycloneStrike.G1.cast; fire_fx=FC_WI_CycloneStrike.G1.fire; hit_fx=FC_WI_CycloneStrike.G1.hit; ammo_fx=FC_WI_CycloneStrike.G1.ammo
24. **Animations and sound effects:** motion=CycloneStrike; voice=b_attack_swater_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3113"`); `skill_tree.xml` (`skillId="3113"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=3500ms, cd=120000ms, MP 63 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; pvp_damage: 50 -> 53; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; pvp_damage: 50 -> 53; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3114] Wind Spear I (`WI_WindSpear_G1`)

1. **Skill ID:** `3114`
2. **Original name:** `WI_WindSpear_G1`
3. **Client display name:** Wind Spear I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m. Also reduces the target’s movement speed. Multicast 3 times.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=816`)
13. **Motion time:** motion=hellcurse (instant=False, speed=100); min=0.33333334s / max=0.33333334s / anim=1.0999999s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 172 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=405 delta=5 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:20)
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=200, critMod=100; e2: noresist=False, elem=air, accMod=200, critMod=100
22. **Chains and related skills:** cat=MWE_ChainJ_1th (time=3000ms, prob=100%, alter=False, self=3)
23. **Visual effects:** fire_fx=FC_WI_WindSpear.G1.fire; hit_fx=FC_WI_WindSpear.G1.hit; ammo_fx=FC_WI_WindSpear.G1.ammo
24. **Animations and sound effects:** motion=hellcurse; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3114"`); `skill_tree.xml` (`skillId="3114"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=0ms, cd=60000ms, MP 172 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3115] Wind Robes I (`WI_DefendSeal_G1`)

1. **Skill ID:** `3115`
2. **Original name:** `WI_DefendSeal_G1`
3. **Client display name:** Wind Robes I
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value] and [%e1.StatUp.StatName2] by [%e1.StatUp.Value2]%% for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 271 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoostResist:200, Speed:7)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.DefendArmor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3115"`); `skill_tree.xml` (`skillId="3115"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 271 (+6/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3116] Meteorite I (`WI_RaisingStorm_G1`)

1. **Skill ID:** `3116`
2. **Original name:** `WI_RaisingStorm_G1`
3. **Client display name:** Meteorite I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] earth damage to enemies within a 10m radius and knocks them back with a certain probability. Multicast 4 times. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=815`)
13. **Motion time:** motion=RaisingStorm (instant=False, speed=100); min=0.3s / max=0.3s / anim=0.70000005s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 326 (+10/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=694 delta=9 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainK_1th (time=3000ms, prob=100%, alter=False, self=4)
23. **Visual effects:** cast_fx=FC_WI_RaisingStorm.G1.cast; fire_fx=FC_WI_RaisingStorm.G1.fire; hit_fx=FC_WI_RaisingStorm.G1.hit
24. **Animations and sound effects:** motion=RaisingStorm; voice=b_attack_sfire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3116"`); `skill_tree.xml` (`skillId="3116"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 326 (+10/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3149] Ice Harpoon IV (`WI_Stigma_IceLance_G4`)

1. **Skill ID:** `3149`
2. **Original name:** `WI_Stigma_IceLance_G4`
3. **Client display name:** Ice Harpoon IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2500 ms`
12. **Cooldown:** `6000 ms` (`delay_id=591`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 392 (+8/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1511 delta=30 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_IceLance.G1.cast; fire_fx=FC_WI_IceLance.G1.fire; hit_fx=FC_WI_IceLance.G1.hit; ammo_fx=FC_WI_IceLance.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3149"`); `skill_tree.xml` (`skillId="3149"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2500ms, cd=6000ms, MP 392 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3162] Storm Cover (`WI_GlideBackDash`)

1. **Skill ID:** `3162`
2. **Original name:** `WI_GlideBackDash`
3. **Client display name:** Storm Cover
4. **Original description:** Teleports you backwards [%e1.RandomMoveLoc.Distance]m, restoring mobility and full movement speed. Chain Skill Level 2 Rolling Storm – Storm Cover
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=RandomMoveLoc, e2=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: WI_GlideATK_1th (count=1)
9. **Restrictions:** SelfFly=Ground; CancelRate=30
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=376`)
13. **Motion time:** motion=none (instant=True, speed=50); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RandomMoveLoc(r1=0, r2=15, r17=); e2 Dispel(r1=Effect_Type, r2=Root, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=WI_GlideATK_2th (time=0ms, prob=100%, alter=False, self=1); pre=WI_GlideATK_1th (precount=1)
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3162"`); `skill_tree.xml` (`skillId="3162"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RandomMoveLocEffect.java`
27. **Expected behavior on the official client:** execute e1=RandomMoveLoc, e2=Dispel according to client 5.0 (cast=0ms, cd=60000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true; speed: None -> 50
30. **Corrections made:** instant_skill: None -> true; speed: None -> 50
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3163] Electric Armour I (`EN_TH_ElectricBody_pvp`)

1. **Skill ID:** `3163`
2. **Original name:** `EN_TH_ElectricBody_pvp`
3. **Client display name:** Electric Armour I
4. **Original description:** Provides powerful resistance to movement effects.  [%e1.StatUp.StatName] and [%e1.StatUp.StatName2] are increased by [%e1.StatUp.Value] and [%e1.StatUp.StatName3] by [%e1.StatUp.Value3] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=5)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=True), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `150000 ms` (`delay_id=826`)
13. **Motion time:** motion=PhBurst (instant=True, speed=70); min=0.8666667s / max=0.8666667s / anim=1.6666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(arSnare:1000, arRoot:1000)
18. **Secondary effects:** none
19. **Effect duration:** e1: 60000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_TH_ElectricBody.G01.Fire; hit_fx=FC_TH_ElectricBody.G01.Hit
24. **Animations and sound effects:** motion=PhBurst; voice=N/A; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_1.ogg, Sounds/motion/stepnoise1.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3163"`); `skill_tree.xml` (`skillId="3163"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=150000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3164] Eternal Corridor (`ST_reflect_pvp`)

1. **Skill ID:** `3164`
2. **Original name:** `ST_reflect_pvp`
3. **Client display name:** Eternal Corridor
4. **Original description:** Reflects the enemy’s attack.  When you are attacked, the effect of attack skills is reflected back on the enemy for [%e1.Reflector.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Reflector.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=True), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `90000 ms` (`delay_id=827`)
13. **Motion time:** motion=BMref (instant=True, speed=100); min=0.8333s / max=0.8333s / anim=2s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Reflector(:0)
18. **Secondary effects:** none
19. **Effect duration:** e1: 4000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=skill prob=1000
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_ST_reflect.G1.fire; hit_fx=FC_ST_reflect.G1.hit; status_fx=FC_ST_reflect.G1.sts
24. **Animations and sound effects:** motion=BMref; voice=N/A; sounds=vattack1
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3164"`); `skill_tree.xml` (`skillId="3164"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReflectorEffect.java`
27. **Expected behavior on the official client:** execute e1=Reflector according to client 5.0 (cast=0ms, cd=90000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> BMref; instant_skill: None -> true
30. **Corrections made:** name: None -> BMref; instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3178] Shriek of Terror (`EL_TerrorSpirit_pvp`)

1. **Skill ID:** `3178`
2. **Original name:** `EL_TerrorSpirit_pvp`
3. **Client display name:** Shriek of Terror
4. **Original description:** Multiple enemies are transformed into defenceless ghosts.  Transforms enemies within a 15m radius of you into Fire Spirits for [%e1.Fear.RandomTime] to [%e1.Fear.RemainTime], and the target becomes afraid and its movement speed is reduced. If the target is a player, the duration is reduced.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Fear, e2=Deform, e3=Snare.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=15m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `1500 ms`
12. **Cooldown:** `90000 ms` (`delay_id=831`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 19 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=50%
17. **Applied buffs and debuffs:** e1 Fear(:100); e3 Snare(:40)
18. **Secondary effects:** e2 Deform(r1=, r2=, r17=)
19. **Effect duration:** e1: 15000ms (rand -3000ms); e2: 15000ms (rand -3000ms); e3: 15000ms (rand -3000ms)
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=3000, critMod=100; e2: noresist=False, elem=Fire, accMod=3000, critMod=100; e3: noresist=True, elem=Earth, accMod=3000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_el_TerrorSpirit.G1.cast; fire_fx=FC_el_TerrorSpirit.G1.fire; hit_fx=FC_el_TerrorSpirit.G1.hit; status_fx=sts_fear.fear.status
24. **Animations and sound effects:** motion=debuff; voice=b_debuff_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3178"`); `skill_tree.xml` (`skillId="3178"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/FearEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=Fear, e2=Deform, e3=Snare according to client 5.0 (cast=1500ms, cd=90000ms, MP 19 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_EL_TerrorSpirit_pvp_G1 -> Shriek of Terror; name_pt: STR_EL_TerrorSpirit_pvp_G1 -> Shriek of Terror; pvp_duration: None -> 50; randomtime: None -> 3000
30. **Corrections made:** name_en: STR_EL_TerrorSpirit_pvp_G1 -> Shriek of Terror; name_pt: STR_EL_TerrorSpirit_pvp_G1 -> Shriek of Terror; pvp_duration: None -> 50; randomtime: None -> 3000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3179] Mithril Shield (`MA_StoneSkin_pvp`)

1. **Skill ID:** `3179`
2. **Original name:** `MA_StoneSkin_pvp`
3. **Client display name:** Mithril Shield
4. **Original description:** You create a shield.  Every time you suffer a [%e1.Shield.Condition] there is a [%e1.Shield.ConditionProb]%% chance of the shield absorbing [%e1.Shield.ShieldValue] damage for [%e1.Shield.RemainTime]. Increases [%e2.StatUp.StatName] by [%e2.StatUp.Value] and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=832`)
13. **Motion time:** motion=heal (instant=True, speed=50); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 5 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:3000); e2 StatUp(PhysicalDefend:800, ElementalDefendAll:200)
18. **Secondary effects:** none
19. **Effect duration:** e1: 60000ms; e2: 60000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3179"`); `skill_tree.xml` (`skillId="3179"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=30000ms, MP 5 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3181] Uncontrollable (`CH_Control_pvp`)

1. **Skill ID:** `3181`
2. **Original name:** `CH_Control_pvp`
3. **Client display name:** Uncontrollable
4. **Original description:** Causes a large number of enemies to lose control.  Inflicts an Uncontrollable debuff on a target within [%First_Target_Valid_Distance]m and up to 3 enemies within 5m of them for [%e2.Deform.RemainTime]. This debuff cannot be purged. This effect has no impact on players.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=control, e2=Deform.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 60 (MAGE, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffMen (reqLv=5)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=5m, MaxCount=3, Relation=Enemy, Species=PC
11. **Cast time:** `2000 ms`
12. **Cooldown:** `180000 ms` (`delay_id=834`)
13. **Motion time:** motion=normalfireC (instant=False, speed=100); min=0.4666s / max=0.4666s / anim=2s (52 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 control(r1=, r2=100, r17=); e2 Deform(r1=, r2=, r17=1)
19. **Effect duration:** e1: 4000ms; e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=3000, critMod=100; e2: noresist=False, elem=Fire, accMod=3000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_Brainwashing.Brain.Cast; fire_fx=FC_Brainwashing.Brain.Fire; hit_fx=FC_Brainwashing.Brain.Hit; status_fx=FC_Brainwashing.Brain.sts; pre_fx=FC_Brainwashing.Brain.pre
24. **Animations and sound effects:** motion=normalfireC; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3181"`); `skill_tree.xml` (`skillId="3181"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ControlEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeformEffect.java`
27. **Expected behavior on the official client:** execute e1=control, e2=Deform according to client 5.0 (cast=2000ms, cd=180000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_CH_Control_pvp_G1 -> Uncontrollable; name_pt: STR_CH_Control_pvp_G1 -> Uncontrollable; name: None -> normalfireC; e1: changed <deform> to <control> (4000ms, accmod2=3000)
30. **Corrections made:** name_en: STR_CH_Control_pvp_G1 -> Uncontrollable; name_pt: STR_CH_Control_pvp_G1 -> Uncontrollable; name: None -> normalfireC; e1: changed <deform> to <control> (4000ms, accmod2=3000)
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3185] Rage of Destruction (`WI_HellFlame_G1`)

1. **Skill ID:** `3185`
2. **Original name:** `WI_HellFlame_G1`
3. **Client display name:** Rage of Destruction
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m of you and on up to 12 enemies within a 10m radius of the target and causes them to become [%e1.SpellATK_Instant.AddEffect].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=12, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=839`)
13. **Motion time:** motion=normalfireC (instant=False, speed=100); min=0.4666s / max=0.4666s / anim=2s (52 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 228 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2407 delta=26 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=1000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_Skill_Arc.Haetae.Cast; fire_fx=FC_Skill_Arc.Haetae.Fire; hit_fx=FC_Skill_Arc.Haetae.Hit; pre_fx=FC_Skill_Arc.Haetae.Pre
24. **Animations and sound effects:** motion=normalfireC; voice=b_attack_sfire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3185"`); `skill_tree.xml` (`skillId="3185"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 228 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> normalfireC
30. **Corrections made:** name: None -> normalfireC
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3449] Sleeping Storm I (Forte) (`WI_SleepingStorm_forte_G1`)

1. **Skill ID:** `3449`
2. **Original name:** `WI_SleepingStorm_forte_G1`
3. **Client display name:** Sleeping Storm I (Forte)
4. **Original description:** Forces a target up to [%First_Target_Valid_Distance]m away and up to 10 enemies within a 15m radius of the target to fall asleep for [%e1.Sleep.RemainTime]. If the target is a player, the duration is reduced. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=Sleep.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffMen (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=15m, MaxCount=10, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `120000 ms` (`delay_id=949`)
13. **Motion time:** motion=debuff (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 512 (+10/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** PvPDuration=40%
17. **Applied buffs and debuffs:** e1 Sleep(:)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=200, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_SleepingStorm.G1.cast; fire_fx=FC_WI_SleepingStorm.G1.fire; hit_fx=FC_WI_SleepingStorm.G1.hit; status_fx=sts_sleep.sleep.status; pre_fx=FC_WI_SleepingStorm.G1.pre
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3449"`); `skill_tree.xml` (`skillId="3449"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SleepEffect.java`
27. **Expected behavior on the official client:** execute e1=Sleep according to client 5.0 (cast=1000ms, cd=120000ms, MP 512 (+10/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3450] Magic Assist I (Forte) (`WI_ManaBoost_forte_G1`)

1. **Skill ID:** `3450`
2. **Original name:** `WI_ManaBoost_forte_G1`
3. **Client display name:** Magic Assist I (Forte)
4. **Original description:** For [%e1.BoostSkillCastingTime.RemainTime], reduces the casting time of your magical skills by [%e1.BoostSkillCastingTime.CastingBonus]%% and increases [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e3.StatUp.StatName] by [%e3.StatUp.Value] and [%e4.StatUp.StatName] by [%e4.StatUp.Value].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 55 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=950`)
13. **Motion time:** motion=debuff2 (instant=False, speed=100); min=0.76666665s / max=0.76666665s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 734 (+15/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:10); e2 statup(MagicalSkillBoost:300); e3 StatUp(MagicalHitAccuracy:300); e4 statup(MagicalCritical:100)
18. **Secondary effects:** none
19. **Effect duration:** e1: 60000ms; e2: 60000ms; e3: 60000ms; e4: 60000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-; e4: pre=e3 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100; e3: noresist=True, elem=Fire, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_ManaBoost.G1.fire
24. **Animations and sound effects:** motion=debuff2; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3450"`); `skill_tree.xml` (`skillId="3450"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup according to client 5.0 (cast=0ms, cd=180000ms, MP 734 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3596] Stone Skin VI (`MA_StoneSkin_G6`)

1. **Skill ID:** `3596`
2. **Original name:** `MA_StoneSkin_G6`
3. **Client display name:** Stone Skin VI
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 412 (+10/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:1788); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3596"`); `skill_tree.xml` (`skillId="3596"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 412 (+10/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3626] Winter Binding V (`WI_FrozenField_G5`)

1. **Skill ID:** `3626`
2. **Original name:** `WI_FrozenField_G5`
3. **Client display name:** Winter Binding V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] water damage on the enemies within a 15m radius of you, and immobilises them for [%e2.Root.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Root.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=15m, MaxCount=8, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=373`)
13. **Motion time:** motion=Areafire2 (instant=False, speed=100); min=0.4s / max=0.4s / anim=1.0666666s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 212 (+5/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=62 delta=5 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Root(:30)
18. **Secondary effects:** none
19. **Effect duration:** e2: 14000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainN_1th (time=3000ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h; fire_fx=FC_WI_frozenfield.G2.fire; hit_fx=skill_areadd.areadd.hit_water1; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Areafire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3626"`); `skill_tree.xml` (`skillId="3626"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RootEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Root according to client 5.0 (cast=0ms, cd=60000ms, MP 212 (+5/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3627] Aether’s Hold IV (`WI_WizardryHook_G4`)

1. **Skill ID:** `3627`
2. **Original name:** `WI_WizardryHook_G4`
3. **Client display name:** Aether’s Hold IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magic damage to a target within [%First_Target_Valid_Distance]m, and causes it to become [%e1.SpellATK_Instant.AddEffect].
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2800 ms`
12. **Cooldown:** `60000 ms` (`delay_id=435`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 249 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=587 delta=40 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=skill_wizardryhook.wizardryhook.fire; hit_fx=FC_WI_wizardryhook.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3627"`); `skill_tree.xml` (`skillId="3627"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2800ms, cd=60000ms, MP 249 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3628] Magic Fist III (`WI_MagicFist_G3`)

1. **Skill ID:** `3628`
2. **Original name:** `WI_MagicFist_G3`
3. **Client display name:** Magic Fist III
4. **Original description:** Strikes down a target immobilized in mid-air that is within [%First_Target_Valid_Distance]m of you and inflicts [%e1.SpellATK_Instant.FixDamage] damage.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=SpellATK_Instant, e2=CloseAerial.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: OpenAerial
9. **Restrictions:** CancelRate=5
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=436`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 301 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1666 delta=45 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e2 CloseAerial(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=skill_magicfist.magicfist.fire; hit_fx=FC_wi_MagicFist.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3628"`); `skill_tree.xml` (`skillId="3628"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/CloseAerialEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=CloseAerial according to client 5.0 (cast=0ms, cd=10000ms, MP 301 (+3/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3629] Arcane Thunderbolt IV (`WI_StormShock_G4`)

1. **Skill ID:** `3629`
2. **Original name:** `WI_StormShock_G4`
3. **Client display name:** Arcane Thunderbolt IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to the target within [%First_Target_Valid_Distance]m, and stuns them for a short time. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `40000 ms` (`delay_id=551`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 467 (+9/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1092 delta=20 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_StormShock.G1.cast; fire_fx=FC_WI_StormShock.G1.fire; hit_fx=FC_WI_StormShock.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_fire_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3629"`); `skill_tree.xml` (`skillId="3629"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=stun according to client 5.0 (cast=1000ms, cd=40000ms, MP 467 (+9/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3630] Freezing Wind IV (`WI_HydroImpact_G4`)

1. **Skill ID:** `3630`
2. **Original name:** `WI_HydroImpact_G4`
3. **Client display name:** Freezing Wind IV
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m. Deals additional damage when the target is an NPC.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=5m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `2000 ms` (`delay_id=602`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=50); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 329 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=911 delta=30 elem=Water
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2; PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_F_WI_IceLance.G1.cast; fire_fx=FC_F_WI_IceLance.G1.fire; hit_fx=FC_F_WI_IceLance.G1.hit
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3630"`); `skill_tree.xml` (`skillId="3630"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=2000ms, MP 329 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3631] Frozen Shock VI (`MA_FrozenShock_G6`)

1. **Skill ID:** `3631`
2. **Original name:** `MA_FrozenShock_G6`
3. **Client display name:** Frozen Shock VI
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m; the target receives the status [%e1.SpellATK_Instant.AddEffect]. Chain Skill Level 2 Ice Chain, Frost – Frozen Shock
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainB_1th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `20000 ms` (`delay_id=115`)
13. **Motion time:** motion=pointfire3 (instant=False, speed=100); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 252 (+6/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=491 delta=35 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainB_1th (precount=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire3.water_lv3; hit_fx=skill_frozenshock.frozenshock.hit_lv2
24. **Animations and sound effects:** motion=pointfire3; voice=b_attack_swater_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3631"`); `skill_tree.xml` (`skillId="3631"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=20000ms, MP 252 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3632] Soul Absorption III (`WI_SoulEater_G3`)

1. **Skill ID:** `3632`
2. **Original name:** `WI_SoulEater_G3`
3. **Client display name:** Soul Absorption III
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you, and absorbs MP equal to [%e1.SpellATKDrain_Instant.MPHeal]%% of the inflicted damage.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=605`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** HP_RATIO 10 (+0/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=857 delta=40 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_water_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.water_lv3; hit_fx=FC_WI_SoulEater.G1.hit
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_swater_a; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3632"`); `skill_tree.xml` (`skillId="3632"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=2000ms, cd=60000ms, HP_RATIO 10 (+0/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3633] Wind Cut Down VI (`WI_WindCutter_G6`)

1. **Skill ID:** `3633`
2. **Original name:** `WI_WindCutter_G6`
3. **Client display name:** Wind Cut Down VI
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] wind damage to a target within [%First_Target_Valid_Distance]m and reduces [%e2.StatDown.StatName] by [%e2.StatDown.Value] for [%e2.StatDown.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=StatDown.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `800 ms`
12. **Cooldown:** `16000 ms` (`delay_id=557`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 359 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1052 delta=20 elem=Air
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 StatDown(ElementalDefendAll:150)
18. **Secondary effects:** none
19. **Effect duration:** e2: 20000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=False, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_WindCutter.G1.cast; fire_fx=FC_WI_WindCutter.G1.fire; hit_fx=FC_WI_WindCutter.G1.hit; interval_hit_fx=FC_STS.sts.Bleed_int; pre_fx=FC_WI_WindCutter.G1.pre
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_water_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3633"`); `skill_tree.xml` (`skillId="3633"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatdownEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=StatDown according to client 5.0 (cast=800ms, cd=16000ms, MP 359 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3634] Wintry Armour II (`Wi_IcyShield_G2`)

1. **Skill ID:** `3634`
2. **Original name:** `Wi_IcyShield_G2`
3. **Client display name:** Wintry Armour II
4. **Original description:** You reflect [%e1.Reflector.FixedDamage] damage back to the enemy for [%e1.Reflector.RemainTime] when an enemy within [%e1.Reflector.MaxRange]m attacks you with [%e1.Reflector.Condition]. Also decreases their movement and attack speed for [%e2.Provoker.OtherSkill.e1.Snare.RemainTime] and the casting time of magic skills increases. Stigma Skill
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Reflector, e2=Provoker.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=555`)
13. **Motion time:** motion=elsummon2 (instant=True, speed=100); min=0.6333333s / max=0.6333333s / anim=1.3333333s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 759 (+15/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Reflector(:1200)
18. **Secondary effects:** e2 Provoker(r1=, r2=, r17=WI_IcyShield_G1_Proc)
19. **Effect duration:** e1: 30000ms; e2: 15000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=EveryHit prob=1000
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_Wi_IcyShield.G1.fire
24. **Animations and sound effects:** motion=elsummon2; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3634"`); `skill_tree.xml` (`skillId="3634"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ProvokerEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReflectorEffect.java`
27. **Expected behavior on the official client:** execute e1=Reflector, e2=Provoker according to client 5.0 (cast=0ms, cd=180000ms, MP 759 (+15/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true; e1: set hittype=EVERYHIT; e2: set hittype=EVERYHIT
30. **Corrections made:** instant_skill: None -> true; e1: set hittype=EVERYHIT; e2: set hittype=EVERYHIT
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [3635] Ice Sheet V (`WI_Light_FrostPillar_G5`)

1. **Skill ID:** `3635`
2. **Original name:** `WI_Light_FrostPillar_G5`
3. **Client display name:** Ice Sheet V
4. **Original description:** Deals magical water damage to up to 6 enemies within a selected area of effect and reduces their movement speeds for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 328 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3635"`); `skill_tree.xml` (`skillId="3635"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 328 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3636] Ice Sheet V (`WI_Dark_FrostPillar_G5`)

1. **Skill ID:** `3636`
2. **Original name:** `WI_Dark_FrostPillar_G5`
3. **Client display name:** Ice Sheet V
4. **Original description:** Inflicts magical water damage on up to 6 enemies within a selected area and reduces their movement speed for 20 seconds. Stigma Skill.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SummonSkillArea.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Point, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=572`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 328 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SummonSkillArea(r1=0, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3
24. **Animations and sound effects:** motion=Pointfire2; voice=b_debuff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3636"`); `skill_tree.xml` (`skillId="3636"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SummonSkillAreaEffect.java`
27. **Expected behavior on the official client:** execute e1=SummonSkillArea according to client 5.0 (cast=0ms, cd=60000ms, MP 328 (+6/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3637] Glacial Shard III (`WI_ZeroPoint_G3`)

1. **Skill ID:** `3637`
2. **Original name:** `WI_ZeroPoint_G3`
3. **Client display name:** Glacial Shard III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical water damage to a target within [%First_Target_Valid_Distance]m of you. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=10
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=556`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 1355 (+25/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=4364 delta=80 elem=Water
16. **Multipliers and attributes involved:** PvE=163%; PvP=45%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_ZeroPoint.G1.cast; fire_fx=FC_WI_ZeroPoint.G1.fire; hit_fx=FC_WI_ZeroPoint.G1.hit; pre_fx=FC_WI_ZeroPoint.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_swater_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3637"`); `skill_tree.xml` (`skillId="3637"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 1355 (+25/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; pvp_damage: 65 -> 45; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; pvp_damage: 65 -> 45; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3638] Curse of Weakness IV (`WI_CounterMagic_G4`)

1. **Skill ID:** `3638`
2. **Original name:** `WI_CounterMagic_G4`
3. **Client display name:** Curse of Weakness IV
4. **Original description:** Curses a target within [%First_Target_Valid_Distance]m. For [%e1.MagicCounterATK.RemainTime], each time they use magical skills, they take magic damage equal to [%e1.MagicCounterATK.Damage]%% of their Max HP. This damage will not exceed [%e1.MagicCounterATK.MaxDamage]. Stigma Skill
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=MagicCounterATK.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=598`)
13. **Motion time:** motion=debuff (instant=True, speed=100); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 201 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 MagicCounterATK(r1=0, r2=14, r17=)
19. **Effect duration:** e1: 60000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_CounterMagic.G1.cast; fire_fx=FC_WI_CounterMagic.G1.fire; hit_fx=FC_WI_CounterMagic.G1.hit
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3638"`); `skill_tree.xml` (`skillId="3638"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MagicCounterAtkEffect.java`
27. **Expected behavior on the official client:** execute e1=MagicCounterATK according to client 5.0 (cast=0ms, cd=180000ms, MP 201 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3639] Lightburst III (`WI_DivineStalker_G3`)

1. **Skill ID:** `3639`
2. **Original name:** `WI_DivineStalker_G3`
3. **Client display name:** Lightburst III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Asmodian or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=608`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=80); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2356 delta=60 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_DivineStalker.G1.cast; fire_fx=FC_WI_DivineStalker.G1.fire; hit_fx=FC_WI_DivineStalker.G1.hit; ammo_fx=FC_WI_DivineStalker.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3639"`); `skill_tree.xml` (`skillId="3639"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3640] Summon Stone VI (`WI_RockFall_G6`)

1. **Skill ID:** `3640`
2. **Original name:** `WI_RockFall_G6`
3. **Client display name:** Summon Stone VI
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within a [%First_Target_Valid_Distance]m radius. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=561`)
13. **Motion time:** motion=alterfire (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 559 (+11/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1015 delta=23 elem=Earth
16. **Multipliers and attributes involved:** PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_RockFall.G1.fire; hit_fx=FC_WI_RockFall.G1.hit; pre_fx=FC_WI_RockFall.G1.Pre
24. **Animations and sound effects:** motion=alterfire; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3640"`); `skill_tree.xml` (`skillId="3640"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=60000ms, MP 559 (+11/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3641] Shadowburst III (`WI_AbysalStalker_G3`)

1. **Skill ID:** `3641`
2. **Original name:** `WI_AbysalStalker_G3`
3. **Client display name:** Shadowburst III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional [%e1.SpellATK_Instant.AddDamage] damage if the target is an Elyos or a Balaur.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=608`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=80); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** DP 4000 (consumes all DP)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2356 delta=60 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_AbysalStalker.G1.cast; fire_fx=FC_WI_AbysalStalker.G1.fire; hit_fx=FC_WI_AbysalStalker.G1.hit; ammo_fx=FC_WI_AbysalStalker.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_swater_a; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3641"`); `skill_tree.xml` (`skillId="3641"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=2000ms, cd=1800000ms, DP 4000 (consumes all DP))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
30. **Corrections made:** ultra_skill: None -> true; Java Core: consumo total of DP + ultra_damage_boost=0% in DpUseAction/DamageEffect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3642] Ice Chain VI (`MA_IceGrab_G6`)

1. **Skill ID:** `3642`
2. **Original name:** `MA_IceGrab_G6`
3. **Client display name:** Ice Chain VI
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical water damage on a target within [%First_Target_Valid_Distance]m of you, and reduces its movement speed for [%e2.Snare.RemainTime]. Chain Skill Level 1.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Snare.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `10000 ms` (`delay_id=116`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 198 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=461 delta=30 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Snare(:60)
18. **Secondary effects:** none
19. **Effect duration:** e2: 12000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=100, critMod=100; e2: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainB_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire4.water_lv3; hit_fx=FC_WI_icegrap.G2.hit; status_fx=skill_areadd.areadd.status_water1
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_water_b; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3642"`); `skill_tree.xml` (`skillId="3642"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Snare according to client 5.0 (cast=2000ms, cd=10000ms, MP 198 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3643] Soul Freeze III (`WI_SoulFreeze_G3`)

1. **Skill ID:** `3643`
2. **Original name:** `WI_SoulFreeze_G3`
3. **Client display name:** Soul Freeze III
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical damage on a target within [%First_Target_Valid_Distance]m as well as silencing it for [%e2.Silence.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Silence.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=30; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `1000 ms`
12. **Cooldown:** `30000 ms` (`delay_id=389`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 325 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=912 delta=40 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Silence(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 8000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_water_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.water_lv3; hit_fx=FC_WI_SoulFreeze.G1.hit; status_fx=FC_WI_SoulFreeze.G1.sts
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_water_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3643"`); `skill_tree.xml` (`skillId="3643"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SilenceEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Silence according to client 5.0 (cast=1000ms, cd=30000ms, MP 325 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3644] Lava Tempest III (`WI_Dark_Stigma_LavaWave_G3`)

1. **Skill ID:** `3644`
2. **Original name:** `WI_Dark_Stigma_LavaWave_G3`
3. **Client display name:** Lava Tempest III
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_DARK, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=571`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 601 (+8/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=2043 delta=25 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_LavaWave.G1.cast; fire_fx=FC_wi_LavaWave.G1.fire; hit_fx=FC_wi_LavaWave.G1.hit; interval_hit_fx=FC_wi_LavaWave.G1.interval; pre_fx=skill_wi_LavaWave.LavaWave.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3644"`); `skill_tree.xml` (`skillId="3644"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 601 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3645] Stamina Absorption III (`WI_VitalityDrain_G3`)

1. **Skill ID:** `3645`
2. **Original name:** `WI_VitalityDrain_G3`
3. **Client display name:** Stamina Absorption III
4. **Original description:** Deals [%e1.SpellATKDrain_Instant.FixDamage] water damage to a target at a distance of up to [%First_Target_Valid_Distance]m away and absorbs [%e1.SpellATKDrain_Instant.HPHeal]%% of the damage dealt as HP and [%e1.SpellATKDrain_Instant.MPHeal]%% as MP.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATKDrain_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=610`)
13. **Motion time:** motion=VitalityDrain (instant=True, speed=100); min=0.16666667s / max=0.16666667s / anim=1.3s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 487 (+11/lv)
15. **Damage or healing values:** e1 SpellATKDrain_Instant: base=925 delta=20 elem=Water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_VitalityDrain.G1.cast; fire_fx=FC_WI_VitalityDrain.G1.fire; hit_fx=FC_WI_VitalityDrain.G1.hit
24. **Animations and sound effects:** motion=VitalityDrain; voice=b_attack_sfire_a; sounds=vattack3
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3645"`); `skill_tree.xml` (`skillId="3645"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAtkDrainInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATKDrain_Instant according to client 5.0 (cast=0ms, cd=30000ms, MP 487 (+11/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3646] Boon of Peace III (`WI_AbsenceSoul_G3`)

1. **Skill ID:** `3646`
2. **Original name:** `WI_AbsenceSoul_G3`
3. **Client display name:** Boon of Peace III
4. **Original description:** Decreases the Enmity of all enemies within 5m.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=HostileUp.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`None`)
7. **Level and requirements:** Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=5m, MaxCount=6, Relation=Enemy, Species=NPC
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=594`)
13. **Motion time:** motion=alterfire (instant=True, speed=100); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 105 (+2/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 HostileUp(r1=0, r2=-120000, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_AbsenceSoul.G1.fire; hit_fx=FC_WI_AbsenceSoul.G1.hit
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3646"`); `skill_tree.xml` (`skillId="3646"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HostileUpEffect.java`
27. **Expected behavior on the official client:** execute e1=HostileUp according to client 5.0 (cast=0ms, cd=120000ms, MP 105 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3647] Big Magma Eruption III (`WI_Light_Stigma_VolcanicFlame_G3`)

1. **Skill ID:** `3647`
2. **Original name:** `WI_Light_Stigma_VolcanicFlame_G3`
3. **Client display name:** Big Magma Eruption III
4. **Original description:** Deals [%e1.DelayedSpellATK_Instant.Damage] magical fire damage to a target within [%First_Target_Valid_Distance]m and up to 6 enemies within a 10m radius of the target after [%e1.DelayedSpellATK_Instant.DelayedTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=DelayedSpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=PC_LIGHT, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `2000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=570`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 592 (+8/lv)
15. **Damage or healing values:** e1 DelayedSpellATK_Instant: base=2043 delta=25 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_VolcanicFlame.G1.cast; fire_fx=FC_wi_VolcanicFlame.G1.fire; hit_fx=FC_wi_VolcanicFlame.G1.hit; interval_hit_fx=FC_wi_VolcanicFlame.G1.interval; pre_fx=skill_wi_VolcanicFlame.VolcanicFlame.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3647"`); `skill_tree.xml` (`skillId="3647"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DelayedSpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=DelayedSpellATK_Instant according to client 5.0 (cast=2000ms, cd=60000ms, MP 592 (+8/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3648] Flame Cage V (`WI_FlameCage_G5`)

1. **Skill ID:** `3648`
2. **Original name:** `WI_FlameCage_G5`
3. **Client display name:** Flame Cage V
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] magical fire damage on a target within [%First_Target_Valid_Distance]m of you, and deals further [%e2.SpellATK.Damage] damage every [%e2.SpellATK.CheckTime] for [%e2.SpellATK.RemainTime]. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=SpellATK.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=DebuffPhy (reqLv=1)
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `5000 ms` (`delay_id=114`)
13. **Motion time:** motion=Normalfire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 102 (+2/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=295 delta=7 elem=Fire; e2 SpellATK (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 15000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evonormal.cast_evonormal.cast_fire_lv3; fire_fx=FC_fire_evonormal.fire_evonormal.fire_lv3; hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2; interval_hit_fx=skill_dimensionalclow.dimensionalclow.hit_fire2
24. **Animations and sound effects:** motion=Normalfire; voice=b_attack_fire_b; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3648"`); `skill_tree.xml` (`skillId="3648"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=SpellATK according to client 5.0 (cast=0ms, cd=5000ms, MP 102 (+2/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3649] Flame Spray IV (`WI_FlameStrike_G4`)

1. **Skill ID:** `3649`
2. **Original name:** `WI_FlameStrike_G4`
3. **Client display name:** Flame Spray IV
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on a target within a [%First_Target_Valid_Distance]m radius. Deals additional damage when the target is an NPC. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3500 ms`
12. **Cooldown:** `30000 ms` (`delay_id=564`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 1105 (+24/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=3259 delta=70 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=70%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_FlameStrike.G1.cast; fire_fx=FC_WI_FlameStrike.G1.fire; hit_fx=FC_WI_FlameStrike.G1.hit; pre_fx=FC_WI_FlameStrike.G1.pre
24. **Animations and sound effects:** motion=Pointfire4; voice=b_attack_sfire_a; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3649"`); `skill_tree.xml` (`skillId="3649"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=3500ms, cd=30000ms, MP 1105 (+24/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3650] Flaming Meteor III (`WI_Meteor_G3`)

1. **Skill ID:** `3650`
2. **Original name:** `WI_Meteor_G3`
3. **Client display name:** Flaming Meteor III
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] magical fire damage to enemies around 5m from a point within [%First_Target_Valid_Distance]m of you, and also has a chance to stun them for [%e2.Stun.RemainTime].
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Point, Dist=25m (awr=False), Range=Area, Opt1=5m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `1500 ms`
12. **Cooldown:** `60000 ms` (`delay_id=606`)
13. **Motion time:** motion=Pointfire2 (instant=False, speed=100); min=0.73333335s / max=0.73333335s / anim=1.3333334s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 298 (+7/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=782 delta=17 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 3000ms
20. **Activation probabilities:** e2: pre=e1 (30%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_evopoint.cast_evopoint.cast_fire_2h_lv3; fire_fx=FC_fire_evopoint.pointfire2.fire_lv3; hit_fx=FC_WI_Meteor.G1.hit; pre_fx=skill_wi_meteor.meteor.pre
24. **Animations and sound effects:** motion=Pointfire2; voice=b_attack_fire_a; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3650"`); `skill_tree.xml` (`skillId="3650"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=1500ms, cd=60000ms, MP 298 (+7/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3651] Illusion Storm VI (`WI_IllusionStorm_G6`)

1. **Skill ID:** `3651`
2. **Original name:** `WI_IllusionStorm_G6`
3. **Client display name:** Illusion Storm VI
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] fire damage on up to 6 targets within a 10m radius. Targets are stunned for [%e2.Stun.RemainTime]. Stigma Skill
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant, e2=Stun.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`Debuff`)
7. **Level and requirements:** Lv 45 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Stun (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=Area, Opt1=10m, MaxCount=6, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `180000 ms` (`delay_id=558`)
13. **Motion time:** motion=Pointfire4 (instant=False, speed=100); min=0.46666s / max=0.46666s / anim=1.1666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 759 (+15/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=624 delta=13 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e2 Stun(:)
18. **Secondary effects:** none
19. **Effect duration:** e2: 4000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100; e2: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_IllusionStorm.G1.fire; hit_fx=FC_WI_IllusionStorm.G1.hit; status_fx=sts_stun.stun.status
24. **Animations and sound effects:** motion=Pointfire4; voice=N/A; sounds=Sounds/motion/swish_2.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3651"`); `skill_tree.xml` (`skillId="3651"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StunEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Stun according to client 5.0 (cast=0ms, cd=180000ms, MP 759 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3796] Boost Magic Suppression I (`P_StatBoostMSBR_G1`)

1. **Skill ID:** `3796`
2. **Original name:** `P_StatBoostMSBR_G1`
3. **Client display name:** Boost Magic Suppression I
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 10 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3796`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoostResist:100)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3796"`); `skill_tree.xml` (`skillId="3796"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3797] Boost Magic Suppression II (`P_StatBoostMSBR_G2`)

1. **Skill ID:** `3797`
2. **Original name:** `P_StatBoostMSBR_G2`
3. **Client display name:** Boost Magic Suppression II
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 22 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3797`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoostResist:120)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3797"`); `skill_tree.xml` (`skillId="3797"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3798] Boost Magic Suppression III (`P_StatBoostMSBR_G3`)

1. **Skill ID:** `3798`
2. **Original name:** `P_StatBoostMSBR_G3`
3. **Client display name:** Boost Magic Suppression III
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 34 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3798`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoostResist:140)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3798"`); `skill_tree.xml` (`skillId="3798"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3799] Boost Magic Suppression IV (`P_StatBoostMSBR_G4`)

1. **Skill ID:** `3799`
2. **Original name:** `P_StatBoostMSBR_G4`
3. **Client display name:** Boost Magic Suppression IV
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 48 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3799`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoostResist:160)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3799"`); `skill_tree.xml` (`skillId="3799"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3800] Boost Magic Suppression V (`P_StatBoostMSBR_G5`)

1. **Skill ID:** `3800`
2. **Original name:** `P_StatBoostMSBR_G5`
3. **Client display name:** Boost Magic Suppression V
4. **Original description:** Boosts [%e1.StatBoost.StatName].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 60 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3800`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoostResist:180)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3800"`); `skill_tree.xml` (`skillId="3800"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3803] Graspbreaker I (`WI_CrystalMirror_G1`)

1. **Skill ID:** `3803`
2. **Original name:** `WI_CrystalMirror_G1`
3. **Client display name:** Graspbreaker I
4. **Original description:** Teleports you backwards [%e1.RandomMoveLoc.Distance]m, restoring mobility and full movement speed. Chain Skill Level 2 Winter Binding – Graspbreaker
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=RandomMoveLoc, e2=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 58 (WIZARD, race=ALL, auto=False, stigma=False), Lv 59 (WIZARD, race=ALL, auto=False, stigma=False), Lv 60 (WIZARD, race=ALL, auto=False, stigma=False), Lv 61 (WIZARD, race=ALL, auto=False, stigma=False), Lv 62 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainN_1th (count=1)
9. **Restrictions:** CancelRate=30
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=925`)
13. **Motion time:** motion=none (instant=True, speed=100); instantaneous
14. **MP, HP, or other resource cost:** MP 100 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RandomMoveLoc(r1=0, r2=10, r17=); e2 Dispel(r1=Effect_Type, r2=Root, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainN_2th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainN_1th (precount=1)
23. **Visual effects:** hit_fx=FC_WI_CrystalMirror.G1.hit
24. **Animations and sound effects:** motion=none; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3803"`); `skill_tree.xml` (`skillId="3803"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/RandomMoveLocEffect.java`
27. **Expected behavior on the official client:** execute e1=RandomMoveLoc, e2=Dispel according to client 5.0 (cast=0ms, cd=60000ms, MP 100 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed; instant_skill: None -> true
30. **Corrections made:** chain_skill_prob: 100 -> removed; instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3804] Fire of Magic Power I (`WI_MagicalFlame_G1`)

1. **Skill ID:** `3804`
2. **Original name:** `WI_MagicalFlame_G1`
3. **Client display name:** Fire of Magic Power I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m and knocks them back. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=926`)
13. **Motion time:** motion=MagicalFlame (instant=False, speed=100); min=0.36s / max=0.36s / anim=1.5000005s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 1133 (+33/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=2840 delta=62 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=-60, critMod=50
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_MagicalFlame.G1.cast; fire_fx=FC_WI_MagicalFlame.G1.fire; hit_fx=FC_WI_MagicalFlame.G1.hit; status_fx=sts_stun.stun.status; ammo_fx=FC_WI_MagicalFlame.G1.ammo
24. **Animations and sound effects:** motion=MagicalFlame; voice=b_attack_sfire_a; sounds=Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3804"`); `skill_tree.xml` (`skillId="3804"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=4000ms, cd=60000ms, MP 1133 (+33/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3805] Embers I (`WI_ChainBurn_G1`)

1. **Skill ID:** `3805`
2. **Original name:** `WI_ChainBurn_G1`
3. **Client display name:** Embers I
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m. Chain Skill Level 3 Blaze – Embers
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False), Lv 63 (WIZARD, race=ALL, auto=False, stigma=False), Lv 64 (WIZARD, race=ALL, auto=False, stigma=False), Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** Prechain: MWE_ChainA_2th (count=1)
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `16000 ms` (`delay_id=927`)
13. **Motion time:** motion=ChainBurn (instant=False, speed=100); min=0.7s / max=0.7s / anim=1.8000001s (60 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 113 (+3/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=986 delta=26 elem=Fire
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** cat=MWE_ChainA_3th (time=3000ms, prob=100%, alter=False, self=1); pre=MWE_ChainA_2th (precount=1)
23. **Visual effects:** cast_fx=FC_WI_ChainBurn.G1.cast; fire_fx=FC_WI_ChainBurn.G1.fire; hit_fx=FC_WI_ChainBurn.G1.hit
24. **Animations and sound effects:** motion=ChainBurn; voice=b_attack_sfire_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3805"`); `skill_tree.xml` (`skillId="3805"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=16000ms, MP 113 (+3/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** chain_skill_prob: 100 -> removed
30. **Corrections made:** chain_skill_prob: 100 -> removed
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3828] Vaizel's Wisdom I (`WI_ArcaneBoost_new_G1`)

1. **Skill ID:** `3828`
2. **Original name:** `WI_ArcaneBoost_new_G1`
3. **Client display name:** Vaizel's Wisdom I
4. **Original description:** Spell casting time decreased by [%e1.BoostSkillCastingTime.CastingBonus]%% for [%e1.BoostSkillCastingTime.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 13 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `30000 ms` (`delay_id=595`)
13. **Motion time:** motion=Buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 229 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:25)
18. **Secondary effects:** none
19. **Effect duration:** e1: 20000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_wi_QuickCasting.G1.cast; fire_fx=FC_wi_QuickCasting.G1.fire
24. **Animations and sound effects:** motion=Buff; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3828"`); `skill_tree.xml` (`skillId="3828"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime according to client 5.0 (cast=0ms, cd=30000ms, MP 229 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_SKILL_WI_ArcaneBoost_G1 -> Vaizel's Wisdom I; name_pt: STR_SKILL_WI_ArcaneBoost_G1 -> Vaizel's Wisdom I; instant_skill: None -> true
30. **Corrections made:** name_en: STR_SKILL_WI_ArcaneBoost_G1 -> Vaizel's Wisdom I; name_pt: STR_SKILL_WI_ArcaneBoost_G1 -> Vaizel's Wisdom I; instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3849] Breath of the Wind (`WI_DefendSeal_AD_G1`)

1. **Skill ID:** `3849`
2. **Original name:** `WI_DefendSeal_AD_G1`
3. **Client display name:** Breath of the Wind
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value], [%e1.StatUp.StatName2] by [%e1.StatUp.Value2]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value] and [%e4.StatUp.StatName] by [%e4.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp, e3=StatUp, e4=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 276 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoostResist:200, Speed:7); e2 StatUp(MagicalSkillBoost:150, MagicalHItAccuracy:100); e3 StatUp(mpRegen:90); e4 StatUp(ElementalDefendall:100)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms; e3: 1800000ms; e4: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-; e4: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.DefendArmor.fire_N
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3849"`); `skill_tree.xml` (`skillId="3849"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp, e3=StatUp, e4=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 276 (+6/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3987] Zikel’s Eye (`WI_ArcanePower_AD_G1`)

1. **Skill ID:** `3987`
2. **Original name:** `WI_ArcanePower_AD_G1`
3. **Client display name:** Zikel’s Eye
4. **Original description:** Your [%e1.StatUp.StatName] has been increased by [%e1.StatUp.Value]. Passive Skill
5. **Technical behavior description:** `Magical/Buff` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 69 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=596`)
13. **Motion time:** motion=Buff (instant=False, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoost:350)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_arcane.Power.fire
24. **Animations and sound effects:** motion=Buff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3987"`); `skill_tree.xml` (`skillId="3987"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4237] Remove Shock – Tornado (`SkillSkin_ALL_ShockReflect_G1`)

1. **Skill ID:** `4237`
2. **Original name:** `SkillSkin_ALL_ShockReflect_G1`
3. **Client display name:** Remove Shock – Tornado
4. **Original description:** Removes all Stun, Knockback, Stumble, Spin, and Aether's Hold conditions and increases [%e2.StatUp.StatName] by [%e2.StatUp.Value] for [%e2.StatUp.RemainTime]. Chain Skill Level 1
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Evade, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 40 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** TargetStatus: stunlike
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=688`)
13. **Motion time:** motion=none (instant=True, speed=100); instantaneous
14. **MP, HP, or other resource cost:** MP 81 (+0/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Evade(0:stunlike, 255:); e2 StatUp(arstunlike:2000)
18. **Secondary effects:** none
19. **Effect duration:** e2: 7000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** cat=ALL_ChainA_1th (time=0ms, prob=100%, alter=False, self=1)
23. **Visual effects:** hit_fx=FC_ALL_ShockReflect.shockreflect.fire; status_fx=FC_BM_Hemicycle.Tornado.Fire
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4237"`); `skill_tree.xml` (`skillId="4237"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/EvadeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Evade, e2=StatUp according to client 5.0 (cast=0ms, cd=60000ms, MP 81 (+0/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** cancel_rate: None -> 20; instant_skill: None -> true; e2 StatUp arStunLike: 1000 -> 2000 per Classic 5.0 client
30. **Corrections made:** cancel_rate: None -> 20; instant_skill: None -> true; e2 StatUp arStunLike: 1000 -> 2000 per Classic 5.0 client
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4248] Frost Orb (`WI_HydroImpact_AD_G1`)

1. **Skill ID:** `4248`
2. **Original name:** `WI_HydroImpact_AD_G1`
3. **Client display name:** Frost Orb
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m. Reduces the cooldown of Glacial Shard, Flame Spray, Fire of Magic Power, Inferno, Hurricane Strike and Magic Explosion (Magic Boost) by 2%%.  Deals additional damage when the target is an NPC.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `2000 ms` (`delay_id=602`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=50); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 329 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1331 delta=0 elem=Water
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2; PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** penalty=WI_HydroImpact_AD_Proc
23. **Visual effects:** cast_fx=FC_F_WI_IceLance.G1.cast; fire_fx=FC_F_WI_IceLance.G1.fire; hit_fx=FC_F_WI_IceLance.G1.hit_N; ammo_fx=FC_F_WI_IceLance.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4248"`); `skill_tree.xml` (`skillId="4248"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=2000ms, MP 329 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4249] Magic Boost (`WI_ManaBoost_AD_G1`)

1. **Skill ID:** `4249`
2. **Original name:** `WI_ManaBoost_AD_G1`
3. **Client display name:** Magic Boost
4. **Original description:** For [%e1.BoostSkillCastingTime.RemainTime], you reduce the casting time of your magical skills by [%e1.BoostSkillCastingTime.CastingBonus]%% and increase [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e4.StatUp.StatName] by [%e4.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 1 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=554`)
13. **Motion time:** motion=debuff2 (instant=False, speed=100); min=0.76666665s / max=0.76666665s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 734 (+15/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:20); e2 statup(MagicalSkillBoost:400, PVEAttackRatio:200); e3 StatUp(MagicalHitAccuracy:400); e4 statup(MagicalCritical:200)
18. **Secondary effects:** none
19. **Effect duration:** e1: 60000ms; e2: 60000ms; e3: 60000ms; e4: 60000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-; e4: pre=e3 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100; e3: noresist=True, elem=Fire, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_ManaBoost.G1.fire_N
24. **Animations and sound effects:** motion=debuff2; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4249"`); `skill_tree.xml` (`skillId="4249"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup according to client 5.0 (cast=0ms, cd=120000ms, MP 734 (+15/lv))
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4258] Stone Skin VII (`MA_StoneSkin_G7`)

1. **Skill ID:** `4258`
2. **Original name:** `MA_StoneSkin_G7`
3. **Client display name:** Stone Skin VII
4. **Original description:** Forms a protective shield for [%e1.Shield.RemainTime] that has a [%e1.Shield.ConditionProb]%% chance to absorb damage when you receive [%e1.Shield.Condition]. If attacked by another PC, you will suffer less damage. The protective shield remains until it absorbs a total of [%e1.Shield.ShieldValue] damage.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Shield, e2=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=544`)
13. **Motion time:** motion=alterfire (instant=True, speed=50); min=0.7s / max=0.7s / anim=1.6666667s (64 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 412 (+10/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Shield(:2146); e2 StatUp(PVPDefendRatio:500)
18. **Secondary effects:** none
19. **Effect duration:** e1: 300000ms; e2: 300000ms
20. **Activation probabilities:** e1: pre=- (100%) cond=EveryHit prob=1000; e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_fire_alterfire.fire_alterfire.fire_speed50; hit_fx=skill_dmgshield.dmgshield.hit_shield_a; interval_hit_fx=skill_dmgshield.dmgshield.hit_absorb_b
24. **Animations and sound effects:** motion=alterfire; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4258"`); `skill_tree.xml` (`skillId="4258"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ShieldEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Shield, e2=StatUp according to client 5.0 (cast=0ms, cd=120000ms, MP 412 (+10/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4259] Fire of Magic Power II (`WI_MagicalFlame_G2`)

1. **Skill ID:** `4259`
2. **Original name:** `WI_MagicalFlame_G2`
3. **Client display name:** Fire of Magic Power II
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] fire damage to a target within [%First_Target_Valid_Distance]m and knocks them back. Deals additional damage when the target is an NPC.
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 65 (WIZARD, race=ALL, auto=False, stigma=False), Lv 66 (WIZARD, race=ALL, auto=False, stigma=False), Lv 67 (WIZARD, race=ALL, auto=False, stigma=False), Lv 68 (WIZARD, race=ALL, auto=False, stigma=False), Lv 69 (WIZARD, race=ALL, auto=False, stigma=False), Lv 70 (WIZARD, race=ALL, auto=False, stigma=False), Lv 71 (WIZARD, race=ALL, auto=False, stigma=False), Lv 72 (WIZARD, race=ALL, auto=False, stigma=False), Lv 73 (WIZARD, race=ALL, auto=False, stigma=False), Lv 74 (WIZARD, race=ALL, auto=False, stigma=False), Lv 75 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `60000 ms` (`delay_id=926`)
13. **Motion time:** motion=MagicalFlame (instant=False, speed=100); min=0.36s / max=0.36s / anim=1.5000005s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 1133 (+33/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=3160 delta=68 elem=Fire
16. **Multipliers and attributes involved:** PvE=163%; PvP=80%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Fire, accMod=-60, critMod=50
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_WI_MagicalFlame.G1.cast; fire_fx=FC_WI_MagicalFlame.G1.fire; hit_fx=FC_WI_MagicalFlame.G1.hit; status_fx=sts_stun.stun.status; ammo_fx=FC_WI_MagicalFlame.G1.ammo
24. **Animations and sound effects:** motion=MagicalFlame; voice=b_attack_sfire_a; sounds=Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4259"`); `skill_tree.xml` (`skillId="4259"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=4000ms, cd=60000ms, MP 1133 (+33/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
30. **Corrections made:** pve_damage: None -> 163; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4511] Breath of the Wind (`WI_DefendSeal_AD_G1_EVT`)

1. **Skill ID:** `4511`
2. **Original name:** `WI_DefendSeal_AD_G1_EVT`
3. **Client display name:** Breath of the Wind
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value], [%e1.StatUp.StatName2] by [%e1.StatUp.Value2]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value] and [%e4.StatUp.StatName] by [%e4.StatUp.Value] for [%e1.StatUp.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=StatUp, e2=StatUp, e3=StatUp, e4=StatUp.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`Buff`)
7. **Level and requirements:** Lv 66 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `10000 ms` (`delay_id=600`)
13. **Motion time:** motion=heal (instant=True, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 276 (+6/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalSkillBoostResist:200, Speed:7); e2 StatUp(MagicalSkillBoost:150, MagicalHItAccuracy:100); e3 StatUp(mpRegen:90); e4 StatUp(ElementalDefendall:100)
18. **Secondary effects:** none
19. **Effect duration:** e1: 1800000ms; e2: 1800000ms; e3: 1800000ms; e4: 1800000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-; e4: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_cast_alterfire.cast_alterfire.cast; fire_fx=FC_WI_Armor.DefendArmor.fire_N
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4511"`); `skill_tree.xml` (`skillId="4511"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp, e2=StatUp, e3=StatUp, e4=StatUp according to client 5.0 (cast=0ms, cd=10000ms, MP 276 (+6/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** instant_skill: None -> true
30. **Corrections made:** instant_skill: None -> true
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4529] Frost Orb (`WI_HydroImpact_AD_G1_EVT`)

1. **Skill ID:** `4529`
2. **Original name:** `WI_HydroImpact_AD_G1_EVT`
3. **Client display name:** Frost Orb
4. **Original description:** Deals [%e1.SpellATK_Instant.FixDamage] water damage to a target within [%First_Target_Valid_Distance]m. Reduces the cooldown of Glacial Shard, Flame Spray, Fire of Magic Power, Inferno, Hurricane Strike and Magic Explosion (Magic Boost) by 2%%.  Deals additional damage when the target is an NPC.  Higher total enchantment levels also increase magic damage. (Fabled or higher equipment only, from level 50) Current magic damage: +[%e1.SpellATK_Instant.EnchantAddDmg]
5. **Technical behavior description:** `Magical/Attack` (`Active`), effects: e1=SpellATK_Instant.
6. **Skill type:** `Active` / `Magical` / `Attack` (slot=`None`)
7. **Level and requirements:** Lv 66 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=25m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `2000 ms` (`delay_id=602`)
13. **Motion time:** motion=Pointfire3 (instant=False, speed=50); min=0.9s / max=0.9s / anim=1.3000001s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** MP 329 (+4/lv)
15. **Damage or healing values:** e1 SpellATK_Instant: base=1331 delta=0 elem=Water
16. **Multipliers and attributes involved:** e1 EnchantAddDmg x2; PvE=163%
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** penalty=WI_HydroImpact_AD_Proc
23. **Visual effects:** cast_fx=FC_F_WI_IceLance.G1.cast; fire_fx=FC_F_WI_IceLance.G1.fire; hit_fx=FC_F_WI_IceLance.G1.hit_N; ammo_fx=FC_F_WI_IceLance.G1.ammo
24. **Animations and sound effects:** motion=Pointfire3; voice=b_attack_water_b; sounds=vattack2, Sounds/motion/swishverb3.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4529"`); `skill_tree.xml` (`skillId="4529"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant according to client 5.0 (cast=0ms, cd=2000ms, MP 329 (+4/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
30. **Corrections made:** pve_damage: None -> 163; enchant_add_dmg: None -> 2; Java Core: support for pve_damage=163% in SkillTemplate/Effect/AttackUtil/StatFunctions; Java Core: official EnchantAddDmg formula (synergy * multiplier) in EnchantSynergyService/AttackUtil
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4530] Magic Boost (`WI_ManaBoost_AD_G1_EVT`)

1. **Skill ID:** `4530`
2. **Original name:** `WI_ManaBoost_AD_G1_EVT`
3. **Client display name:** Magic Boost
4. **Original description:** For [%e1.BoostSkillCastingTime.RemainTime], you reduce the casting time of your magical skills by [%e1.BoostSkillCastingTime.CastingBonus]%% and increase [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e4.StatUp.StatName] by [%e4.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%.
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 66 (WIZARD, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20; DispelCat=Buff (reqLv=1)
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `120000 ms` (`delay_id=554`)
13. **Motion time:** motion=debuff2 (instant=False, speed=100); min=0.76666665s / max=0.76666665s / anim=1.0666667s (44 weapon/race entries)
14. **MP, HP, or other resource cost:** MP 734 (+15/lv)
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 BoostSkillCastingTime(:20); e2 statup(MagicalSkillBoost:400, PVEAttackRatio:200); e3 StatUp(MagicalHitAccuracy:400); e4 statup(MagicalCritical:200)
18. **Secondary effects:** none
19. **Effect duration:** e1: 60000ms; e2: 60000ms; e3: 60000ms; e4: 60000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-; e4: pre=e3 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=Fire, accMod=0, critMod=100; e3: noresist=True, elem=Fire, accMod=0, critMod=100; e4: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_WI_ManaBoost.G1.fire_N
24. **Animations and sound effects:** motion=debuff2; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4530"`); `skill_tree.xml` (`skillId="4530"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=BoostSkillCastingTime, e2=statup, e3=StatUp, e4=statup according to client 5.0 (cast=0ms, cd=120000ms, MP 734 (+15/lv))
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_SKILL_WI_ManaBoost_AD_G1 -> Magic Boost; name_pt: STR_SKILL_WI_ManaBoost_AD_G1 -> Magic Boost
30. **Corrections made:** name_en: STR_SKILL_WI_ManaBoost_AD_G1 -> Magic Boost; name_pt: STR_SKILL_WI_ManaBoost_AD_G1 -> Magic Boost
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8224] Aether's Hold (`OpenAerial`)

1. **Skill ID:** `8224`
2. **Original name:** `OpenAerial`
3. **Client display name:** Aether's Hold
4. **Original description:** Test
5. **Technical behavior description:** `Physical/None` (`Active`), effects: e1=OpenAerial.
6. **Skill type:** `Active` / `Physical` / `None` (slot=`debuff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=1503 (effect1_reserved14)
8. **Use conditions:** Weapons: SWORD, DAGGER, MACE, GREATSWORD, POLEARM, STAFF, BOW, ORB, SPELLBOOK, CHAINBLADE, GAUNTLET, DIMENSIONSWORD, GUN, RUNESWORD
9. **Restrictions:** CancelRate=5; DispelCat=Stun (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=10m (awr=True), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3000 ms`
12. **Cooldown:** `0 ms` (`delay_id=8224`)
13. **Motion time:** motion=PhBurst (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.6666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 OpenAerial(:)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=FC_STS.STS.Oaerial_STS
24. **Animations and sound effects:** motion=PhBurst; voice=N/A; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_1.ogg, Sounds/motion/stepnoise1.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8224"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/OpenAerialEffect.java`
27. **Expected behavior on the official client:** execute e1=OpenAerial according to client 5.0 (cast=3000ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** duration1: 2000 -> 1000
30. **Corrections made:** duration1: 2000 -> 1000
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8441] Capture (`Pulled`)

1. **Skill ID:** `8441`
2. **Original name:** `Pulled`
3. **Client display name:** Capture
4. **Original description:** Can't use skills and items and can't move or attack.
5. **Technical behavior description:** `Physical/None` (`Active`), effects: e1=Pulled.
6. **Skill type:** `Active` / `Physical` / `None` (slot=`debuff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=2659 (effect1_reserved14)
8. **Use conditions:** Weapons: SWORD, DAGGER, MACE, GREATSWORD, POLEARM, STAFF, BOW, ORB, SPELLBOOK, CHAINBLADE, GAUNTLET, DIMENSIONSWORD, GUN, RUNESWORD
9. **Restrictions:** CancelRate=5
10. **Target and range:** FirstTarget=Target, Dist=10m (awr=True), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `3000 ms`
12. **Cooldown:** `0 ms` (`delay_id=8441`)
13. **Motion time:** motion=PhBurst (instant=False, speed=100); min=0.8666667s / max=0.8666667s / anim=1.6666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Pulled(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=Skill_FgtStSnacher.FgtStSnacher.Sts_Snacher
24. **Animations and sound effects:** motion=PhBurst; voice=N/A; sounds=Sounds/motion/stepnoise2.ogg, Sounds/motion/swish_1.ogg, Sounds/motion/stepnoise1.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8441"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/PulledEffect.java`
27. **Expected behavior on the official client:** execute e1=Pulled according to client 5.0 (cast=3000ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8471] Robe of Cold I Effect (`WI_FrozenSeal_G1_Proc`)

1. **Skill ID:** `8471`
2. **Original name:** `WI_FrozenSeal_G1_Proc`
3. **Client display name:** Robe of Cold I Effect
4. **Original description:** without a textual description in the client
5. **Technical behavior description:** `Magical/Debuff` (`Provoked`), effects: e1=Snare.
6. **Skill type:** `Provoked` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=1566 (effect2_reserved17)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=DebuffPhy (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8471`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Snare(:30)
18. **Secondary effects:** none
19. **Effect duration:** e1: 4000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=Skill_FgtStSnacher.FgtStSnacher.Sts_Snacher
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8471"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=Snare according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8526] Robe of Cold II Effect (`WI_FrozenSeal_G2_Proc`)

1. **Skill ID:** `8526`
2. **Original name:** `WI_FrozenSeal_G2_Proc`
3. **Client display name:** Robe of Cold II Effect
4. **Original description:** without a textual description in the client
5. **Technical behavior description:** `Magical/Debuff` (`Provoked`), effects: e1=Snare.
6. **Skill type:** `Provoked` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=1586 (effect2_reserved17)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=DebuffPhy (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8526`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Snare(:30)
18. **Secondary effects:** none
19. **Effect duration:** e1: 4000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=Skill_FgtStSnacher.FgtStSnacher.Sts_Snacher
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8526"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=Snare according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8590] Wintry Armour I Effect (`WI_IcyShield_G1_Proc`)

1. **Skill ID:** `8590`
2. **Original name:** `WI_IcyShield_G1_Proc`
3. **Client display name:** Wintry Armour I Effect
4. **Original description:** without a textual description in the client
5. **Technical behavior description:** `Magical/Debuff` (`Provoked`), effects: e1=Snare, e2=slow, e3=BoostSkillCastingTime.
6. **Skill type:** `Provoked` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=1433 (effect2_reserved17)
8. **Use conditions:** Weapons: SWORD, DAGGER, MACE, GREATSWORD, POLEARM, STAFF, BOW, ORB, SPELLBOOK, CHAINBLADE, GAUNTLET, DIMENSIONSWORD, GUN, RUNESWORD
9. **Restrictions:** DispelCat=DebuffPhy (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8590`)
13. **Motion time:** motion=NormalFire (instant=False, speed=100); min=0.66666s / max=0.66666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Snare(:30); e2 slow(:-30); e3 BoostSkillCastingTime(:-20)
18. **Secondary effects:** none
19. **Effect duration:** e1: 2000ms; e2: 2000ms; e3: 2000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Air, accMod=0, critMod=100; e2: noresist=True, elem=Air, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=Skill_FgtStSnacher.FgtStSnacher.Sts_Snacher
24. **Animations and sound effects:** motion=NormalFire; voice=N/A; sounds=Sounds/motion/stepnoise1.ogg, Sounds/motion/swing07.ogg
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8590"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/BoostSkillCastingTimeEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SlowEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=Snare, e2=slow, e3=BoostSkillCastingTime according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** effects: added missing e3 BoostSkillCastingTime BOOST_CASTING_TIME -20% (2000ms)
30. **Corrections made:** effects: added missing e3 BoostSkillCastingTime BOOST_CASTING_TIME -20% (2000ms)
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [8674] Signet Silence Effect (`ALL_StunLike_G1_Dispel`)

1. **Skill ID:** `8674`
2. **Original name:** `ALL_StunLike_G1_Dispel`
3. **Client display name:** Signet Silence Effect
4. **Original description:** without a textual description in the client
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=Dispel.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=1430 (penalty_skill_succ)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8674`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Dispel(0:119682, 255:)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Fire, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8674"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelEffect.java`
27. **Expected behavior on the official client:** execute e1=Dispel according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8690] Robe of Cold III Effect (`WI_FrozenSeal_G3_Proc`)

1. **Skill ID:** `8690`
2. **Original name:** `WI_FrozenSeal_G3_Proc`
3. **Client display name:** Robe of Cold III Effect
4. **Original description:** without a textual description in the client
5. **Technical behavior description:** `Magical/Debuff` (`Provoked`), effects: e1=Snare.
6. **Skill type:** `Provoked` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=2210 (effect2_reserved17)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=DebuffPhy (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8690`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Snare(:30)
18. **Secondary effects:** none
19. **Effect duration:** e1: 4000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=Air, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=Skill_FgtStSnacher.FgtStSnacher.Sts_Snacher
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8690"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SnareEffect.java`
27. **Expected behavior on the official client:** execute e1=Snare according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [8771] Dark Illusions I (Effect) (`WI_TurnedMirror_G1_sys`)

1. **Skill ID:** `8771`
2. **Original name:** `WI_TurnedMirror_G1_sys`
3. **Client display name:** Dark Illusions I (Effect)
4. **Original description:** Dark Illusions I (Effect)
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=OneTimeBoostSkillAttack.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=2534 (penalty_skill_succ)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=Buff (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8771`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 OneTimeBoostSkillAttack(r1=0, r2=20, r17=)
19. **Effect duration:** e1: 10000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** status_fx=FC_WI_TurnedMirror.G1.sts
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8771"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/OneTimeBoostSkillAttackEffect.java`
27. **Expected behavior on the official client:** execute e1=OneTimeBoostSkillAttack according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** e1 OneTimeBoostSkillAttack: added missing MAGICAL_ACCURACY +3000 (reserved11=3000)
30. **Corrections made:** e1 OneTimeBoostSkillAttack: added missing MAGICAL_ACCURACY +3000 (reserved11=3000)
31. **Validation result:** VALIDATED (XSD + JUnit automatizado; live client runtime validation pending)

### [8860] Teleport Effect (`WI_DimensionDoor_pvp_sys`)

1. **Skill ID:** `8860`
2. **Original name:** `WI_DimensionDoor_pvp_sys`
3. **Client display name:** Teleport Effect
4. **Original description:** Teleport Effect
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Statup.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=2668 (penalty_skill_succ)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=Buff (reqLv=0)
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=8860`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 Statup(Allspeed:30)
18. **Secondary effects:** none
19. **Effect duration:** e1: 7000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** interval_hit_fx=FC_ST_spinK_high.G1.interval
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="8860"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=Statup according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Your physical and magical attack increased significantly as your confidence in victory grew. -> Teleport Effect
30. **Corrections made:** name_pt (English translation): Your physical and magical attack increased significantly as your confidence in victory grew. -> Teleport Effect
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [9252] Frost Orb Bonus Effect (`WI_HydroImpact_AD_Proc`)

1. **Skill ID:** `9252`
2. **Original name:** `WI_HydroImpact_AD_Proc`
3. **Client display name:** Frost Orb Bonus Effect
4. **Original description:** Frost Orb Bonus Effect
5. **Technical behavior description:** `Magical/Heal` (`Active`), effects: e1=SkillCooltimeReset.
6. **Skill type:** `Active` / `Magical` / `Heal` (slot=`None`)
7. **Level and requirements:** Subskill/Proc referenciada by skill_id=4248 (penalty_skill_succ)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Target, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=9252`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 SkillCooltimeReset(r1=Delay_ID, r2=554, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=0, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** hit_fx=skill_healing.healing.hit_ranger; interval_hit_fx=skill_healing.healing.hit_ranger
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="9252"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SkillCooltimeResetEffect.java`
27. **Expected behavior on the official client:** execute e1=SkillCooltimeReset according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Taunts up to 6 enemies within 7m of the spirit, increasing its enmity. If the target is a player, their enmity will likely be directed at you. -> Frost Orb Bonus Effect; delay_ids: None -> 554 556 564 926 601 747
30. **Corrections made:** name_pt (English translation): Taunts up to 6 enemies within 7m of the spirit, increasing its enmity. If the target is a player, their enmity will likely be directed at you. -> Frost Orb Bonus Effect; delay_ids: None -> 554 556 564 926 601 747
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)
