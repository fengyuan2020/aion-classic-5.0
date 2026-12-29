[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_Skills_Classic_5_0/ALL_SHARED.md)

# Technical Skill Inventory — ALL_SHARED (shared skills ALL / GlideATK / Remove Shock) (Aion Classic 5.0)

## A. Class Identification

- **Name:** ALL_SHARED (shared skills ALL / GlideATK / Remove Shock)
- **Class ID:** `26`
- **Reference classes in the official client:** `ALL`
- **Total skills (direct + subskills/procs/penalties):** `120` (`120` direct + `0` related)
- **Passive skills:** `69`
- **Active skills (Active/Toggle/Maintain/Charge/Provoked):** `51`
- **Chains:** `0`
- **Skills with Java-specific behavior:** `6`
- **Skills fixed:** `36`
- **Skills that were already correct:** `84`
- **Skills that required new Java behavior:** `0`

> **References:** Official source extracted from `Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/data/skills/client_skills.xml` (confirmed through reverse engineering of the official binary using profile `BASE` / `g_ServerType=1`); reference server: `Código Fonte - Source Code/game-server-gameforge/`.

- Java/XML: `SkillTreeData` deduplicates `ALL`; `glide_only` is enforced in `PlayerRestrictions`; fixed `MoveLocationEffect` AoE behavior; `1968`/`4237` `+2000`; 12 `ALL_GlideATK_*`; populated `4273 ALL_START_DISPEL` in `DispelEffect.java` and `8844 ALL_GLIDEATK_EL_SYS` (`SPEED`/`FLY_SPEED PERCENT -60`).

---

## B. Individual Skill Inventory

### [12] Advanced Leather Armour Proficiency I (`P_EQUIP_Leather_G1`)

1. **Skill ID:** `12`
2. **Original name:** `P_EQUIP_Leather_G1`
3. **Client display name:** Advanced Leather Armour Proficiency I
4. **Original description:** Grants Advanced Leather Armour Proficiency.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 80 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=12`)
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
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="12"`); `skill_tree.xml` (`skillId="12"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [13] Advanced Chain Armour Proficiency I (`P_EQUIP_Chain_G1`)

1. **Skill ID:** `13`
2. **Original name:** `P_EQUIP_Chain_G1`
3. **Client display name:** Advanced Chain Armour Proficiency I
4. **Original description:** Grants Advanced Chain Armour Proficiency.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 80 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=13`)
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
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="13"`); `skill_tree.xml` (`skillId="13"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ArmorMasteryEffect.java`
27. **Expected behavior on the official client:** execute e1=Amr_Mastery according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [18] Advanced Plate Armour Proficiency I (`P_EQUIP_Plate_G1`)

1. **Skill ID:** `18`
2. **Original name:** `P_EQUIP_Plate_G1`
3. **Client display name:** Advanced Plate Armour Proficiency I
4. **Original description:** Grants Advanced Plate Armour Proficiency.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=Amr_Mastery.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 80 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=18`)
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
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="18"`); `skill_tree.xml` (`skillId="18"`)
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
7. **Level and requirements:** Lv 80 (ALL, race=ALL, auto=False, stigma=False)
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

### [1801] Return (`Returnhome1`)

1. **Skill ID:** `1801`
2. **Original name:** `Returnhome1`
3. **Client display name:** Return
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.recall.cast; fire_fx=sys_recall.recall.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1801"`); `skill_tree.xml` (`skillId="1801"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1803] Bandage Heal (`Mending_G1`)

1. **Skill ID:** `1803`
2. **Original name:** `Mending_G1`
3. **Client display name:** Bandage Heal
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False), Lv 2 (ALL, race=ALL, auto=False, stigma=False), Lv 3 (ALL, race=ALL, auto=False, stigma=False), Lv 4 (ALL, race=ALL, auto=False, stigma=False), Lv 5 (ALL, race=ALL, auto=False, stigma=False), Lv 6 (ALL, race=ALL, auto=False, stigma=False), Lv 7 (ALL, race=ALL, auto=False, stigma=False), Lv 8 (ALL, race=ALL, auto=False, stigma=False), Lv 9 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=178 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast
24. **Animations and sound effects:** motion=mending; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1803"`); `skill_tree.xml` (`skillId="1803"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1804] Herb Treatment I (`Mending_G2`)

1. **Skill ID:** `1804`
2. **Original name:** `Mending_G2`
3. **Client display name:** Herb Treatment I
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False), Lv 2 (ALL, race=ALL, auto=False, stigma=False), Lv 3 (ALL, race=ALL, auto=False, stigma=False), Lv 4 (ALL, race=ALL, auto=False, stigma=False), Lv 5 (ALL, race=ALL, auto=False, stigma=False), Lv 6 (ALL, race=ALL, auto=False, stigma=False), Lv 7 (ALL, race=ALL, auto=False, stigma=False), Lv 8 (ALL, race=ALL, auto=False, stigma=False), Lv 9 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=262 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_odela
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1804"`); `skill_tree.xml` (`skillId="1804"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1805] Herb Treatment II (`Mending_G3`)

1. **Skill ID:** `1805`
2. **Original name:** `Mending_G3`
3. **Client display name:** Herb Treatment II
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 22 (ALL, race=ALL, auto=False, stigma=False), Lv 23 (ALL, race=ALL, auto=False, stigma=False), Lv 24 (ALL, race=ALL, auto=False, stigma=False), Lv 25 (ALL, race=ALL, auto=False, stigma=False), Lv 26 (ALL, race=ALL, auto=False, stigma=False), Lv 27 (ALL, race=ALL, auto=False, stigma=False), Lv 28 (ALL, race=ALL, auto=False, stigma=False), Lv 29 (ALL, race=ALL, auto=False, stigma=False), Lv 30 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=366 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_odela
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1805"`); `skill_tree.xml` (`skillId="1805"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1823] Mana Treatment I (`Aromatherapy_G1`)

1. **Skill ID:** `1823`
2. **Original name:** `Aromatherapy_G1`
3. **Client display name:** Mana Treatment I
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False), Lv 2 (ALL, race=ALL, auto=False, stigma=False), Lv 3 (ALL, race=ALL, auto=False, stigma=False), Lv 4 (ALL, race=ALL, auto=False, stigma=False), Lv 5 (ALL, race=ALL, auto=False, stigma=False), Lv 6 (ALL, race=ALL, auto=False, stigma=False), Lv 7 (ALL, race=ALL, auto=False, stigma=False), Lv 8 (ALL, race=ALL, auto=False, stigma=False), Lv 9 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=103 delta=6 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_MP
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1823"`); `skill_tree.xml` (`skillId="1823"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1824] Mana Treatment II (`Aromatherapy_G2`)

1. **Skill ID:** `1824`
2. **Original name:** `Aromatherapy_G2`
3. **Client display name:** Mana Treatment II
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 22 (ALL, race=ALL, auto=False, stigma=False), Lv 23 (ALL, race=ALL, auto=False, stigma=False), Lv 24 (ALL, race=ALL, auto=False, stigma=False), Lv 25 (ALL, race=ALL, auto=False, stigma=False), Lv 26 (ALL, race=ALL, auto=False, stigma=False), Lv 27 (ALL, race=ALL, auto=False, stigma=False), Lv 28 (ALL, race=ALL, auto=False, stigma=False), Lv 29 (ALL, race=ALL, auto=False, stigma=False), Lv 30 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=185 delta=6 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_MP
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1824"`); `skill_tree.xml` (`skillId="1824"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1825] Herb Treatment III (`Mending_G4`)

1. **Skill ID:** `1825`
2. **Original name:** `Mending_G4`
3. **Client display name:** Herb Treatment III
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 34 (ALL, race=ALL, auto=False, stigma=False), Lv 35 (ALL, race=ALL, auto=False, stigma=False), Lv 36 (ALL, race=ALL, auto=False, stigma=False), Lv 37 (ALL, race=ALL, auto=False, stigma=False), Lv 38 (ALL, race=ALL, auto=False, stigma=False), Lv 39 (ALL, race=ALL, auto=False, stigma=False), Lv 40 (ALL, race=ALL, auto=False, stigma=False), Lv 41 (ALL, race=ALL, auto=False, stigma=False), Lv 42 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=485 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_odela
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1825"`); `skill_tree.xml` (`skillId="1825"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1826] Mana Treatment III (`Aromatherapy_G3`)

1. **Skill ID:** `1826`
2. **Original name:** `Aromatherapy_G3`
3. **Client display name:** Mana Treatment III
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 34 (ALL, race=ALL, auto=False, stigma=False), Lv 35 (ALL, race=ALL, auto=False, stigma=False), Lv 36 (ALL, race=ALL, auto=False, stigma=False), Lv 37 (ALL, race=ALL, auto=False, stigma=False), Lv 38 (ALL, race=ALL, auto=False, stigma=False), Lv 39 (ALL, race=ALL, auto=False, stigma=False), Lv 40 (ALL, race=ALL, auto=False, stigma=False), Lv 41 (ALL, race=ALL, auto=False, stigma=False), Lv 42 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=274 delta=8 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_MP
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1826"`); `skill_tree.xml` (`skillId="1826"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1827] Herb Treatment IV (`Mending_G5`)

1. **Skill ID:** `1827`
2. **Original name:** `Mending_G5`
3. **Client display name:** Herb Treatment IV
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=613 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_odela
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1827"`); `skill_tree.xml` (`skillId="1827"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [1828] Mana Treatment IV (`Aromatherapy_G4`)

1. **Skill ID:** `1828`
2. **Original name:** `Aromatherapy_G4`
3. **Client display name:** Mana Treatment IV
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=369 delta=8 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_MP
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="1828"`); `skill_tree.xml` (`skillId="1828"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2336] Retreat (`EM_Returnhome1`)

1. **Skill ID:** `2336`
2. **Original name:** `EM_Returnhome1`
3. **Client display name:** Retreat
4. **Original description:** Return to Landing.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=Escape.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `20000 ms`
12. **Cooldown:** `1800000 ms` (`delay_id=725`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Escape(r1=, r2=0, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.recall.cast; fire_fx=sys_recall.recall.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2336"`); `skill_tree.xml` (`skillId="2336"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/EscapeEffect.java`
27. **Expected behavior on the official client:** execute e1=Escape according to client 5.0 (cast=20000ms, cd=1800000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2355] Herb Treatment: Harp Sounds V (`Mending_G5_skin_01`)

1. **Skill ID:** `2355`
2. **Original name:** `Mending_G5_skin_01`
3. **Client display name:** Herb Treatment: Harp Sounds V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingHarp (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.harp.cast
24. **Animations and sound effects:** motion=mendingHarp; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2355"`); `skill_tree.xml` (`skillId="2355"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2356] Mana Treatment: Harp Sounds V (`Aromatherapy_G4_skin_01`)

1. **Skill ID:** `2356`
2. **Original name:** `Aromatherapy_G4_skin_01`
3. **Client display name:** Mana Treatment: Harp Sounds V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingHarp (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.harp.cast
24. **Animations and sound effects:** motion=mendingHarp; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2356"`); `skill_tree.xml` (`skillId="2356"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2357] Return: Purga (`Returnhome1_skin_01`)

1. **Skill ID:** `2357`
2. **Original name:** `Returnhome1_skin_01`
3. **Client display name:** Return: Purga
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.Snowrecall.Cast; fire_fx=sys_recall.Snowrecall.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2357"`); `skill_tree.xml` (`skillId="2357"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2360] Herb Treatment : Blow Bubbles V (`Mending_G5_skin_02`)

1. **Skill ID:** `2360`
2. **Original name:** `Mending_G5_skin_02`
3. **Client display name:** Herb Treatment : Blow Bubbles V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Bubble.cast
24. **Animations and sound effects:** motion=mendingT2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2360"`); `skill_tree.xml` (`skillId="2360"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2361] Mana Treatment: Bubbles V (`Aromatherapy_G4_skin_02`)

1. **Skill ID:** `2361`
2. **Original name:** `Aromatherapy_G4_skin_02`
3. **Client display name:** Mana Treatment: Bubbles V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Bubble.cast
24. **Animations and sound effects:** motion=mendingT2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2361"`); `skill_tree.xml` (`skillId="2361"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2362] Return: Petals (`Returnhome1_skin_02`)

1. **Skill ID:** `2362`
2. **Original name:** `Returnhome1_skin_02`
3. **Client display name:** Return: Petals
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.blossomCall.cast; fire_fx=sys_recall.blossomCall.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2362"`); `skill_tree.xml` (`skillId="2362"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): You are absorbing concentrated heat, increasing your attack power and attack speed while significantly weakening your defense. -> Return: Petals
30. **Corrections made:** name_pt (English translation): You are absorbing concentrated heat, increasing your attack power and attack speed while significantly weakening your defense. -> Return: Petals
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2363] Herb Treatment: Energy Concentration V (`Mending_G5_skin_03`)

1. **Skill ID:** `2363`
2. **Original name:** `Mending_G5_skin_03`
3. **Client display name:** Herb Treatment: Energy Concentration V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT3 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.EnergyBomb.Cast
24. **Animations and sound effects:** motion=mendingT3; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2363"`); `skill_tree.xml` (`skillId="2363"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2364] Mana Treatment: Energy Concentration V (`Aromatherapy_G4_skin_03`)

1. **Skill ID:** `2364`
2. **Original name:** `Aromatherapy_G4_skin_03`
3. **Client display name:** Mana Treatment: Energy Concentration V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT3 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.EnergyBomb.Cast
24. **Animations and sound effects:** motion=mendingT3; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2364"`); `skill_tree.xml` (`skillId="2364"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2365] Return: Bubbles (`Returnhome1_skin_03`)

1. **Skill ID:** `2365`
2. **Original name:** `Returnhome1_skin_03`
3. **Client display name:** Return: Bubbles
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.water drop.Cast; fire_fx=sys_recall.water drop.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2365"`); `skill_tree.xml` (`skillId="2365"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): The pyramid head is enraged. Its attack power and attack speed increase. -> Return: Bubbles
30. **Corrections made:** name_pt (English translation): The pyramid head is enraged. Its attack power and attack speed increase. -> Return: Bubbles
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2366] Herb Treatment: Meditate V (`Mending_G5_skin_04`)

1. **Skill ID:** `2366`
2. **Original name:** `Mending_G5_skin_04`
3. **Client display name:** Herb Treatment: Meditate V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT4 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.meditation.cast
24. **Animations and sound effects:** motion=mendingT4; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2366"`); `skill_tree.xml` (`skillId="2366"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2367] Mana Treatment: Meditate V (`Aromatherapy_G4_skin_04`)

1. **Skill ID:** `2367`
2. **Original name:** `Aromatherapy_G4_skin_04`
3. **Client display name:** Mana Treatment: Meditate V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT4 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.meditation.cast
24. **Animations and sound effects:** motion=mendingT4; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2367"`); `skill_tree.xml` (`skillId="2367"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2368] Return: Colourful Leaves (`Returnhome1_skin_04`)

1. **Skill ID:** `2368`
2. **Original name:** `Returnhome1_skin_04`
3. **Client display name:** Return: Colourful Leaves
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.MapleLeaf.cast; fire_fx=sys_recall.MapleLeaf.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2368"`); `skill_tree.xml` (`skillId="2368"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2369] Herb Treatment: Opera V (`Mending_G5_skin_05`)

1. **Skill ID:** `2369`
2. **Original name:** `Mending_G5_skin_05`
3. **Client display name:** Herb Treatment: Opera V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT5 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Opera.cast
24. **Animations and sound effects:** motion=mendingT5; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2369"`); `skill_tree.xml` (`skillId="2369"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2370] Mana Treatment: Opera V (`Aromatherapy_G4_skin_05`)

1. **Skill ID:** `2370`
2. **Original name:** `Aromatherapy_G4_skin_05`
3. **Client display name:** Mana Treatment: Opera V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT5 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Opera.cast
24. **Animations and sound effects:** motion=mendingT5; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2370"`); `skill_tree.xml` (`skillId="2370"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2371] Return: Sweetheart (`Returnhome1_skin_05`)

1. **Skill ID:** `2371`
2. **Original name:** `Returnhome1_skin_05`
3. **Client display name:** Return: Sweetheart
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.LovelyHeart.cast; fire_fx=sys_recall.LovelyHeart.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2371"`); `skill_tree.xml` (`skillId="2371"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2372] Herb Treatment: Scatter Petals V (`Mending_G5_skin_06`)

1. **Skill ID:** `2372`
2. **Original name:** `Mending_G5_skin_06`
3. **Client display name:** Herb Treatment: Scatter Petals V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT6 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Medicinal.Cast
24. **Animations and sound effects:** motion=mendingT6; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2372"`); `skill_tree.xml` (`skillId="2372"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2373] Mana Treatment: Scatter Petals V (`Aromatherapy_G4_skin_06`)

1. **Skill ID:** `2373`
2. **Original name:** `Aromatherapy_G4_skin_06`
3. **Client display name:** Mana Treatment: Scatter Petals V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT6 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Medicinal.Cast
24. **Animations and sound effects:** motion=mendingT6; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2373"`); `skill_tree.xml` (`skillId="2373"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2374] Return: Dandelion (`Returnhome1_skin_06`)

1. **Skill ID:** `2374`
2. **Original name:** `Returnhome1_skin_06`
3. **Client display name:** Return: Dandelion
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.Dandelion.Cast; fire_fx=sys_recall.Dandelion.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2374"`); `skill_tree.xml` (`skillId="2374"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2375] Herb Treatment: Fireworks V (`Mending_G5_skin_07`)

1. **Skill ID:** `2375`
2. **Original name:** `Mending_G5_skin_07`
3. **Client display name:** Herb Treatment: Fireworks V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT7 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Fireworks.Cast
24. **Animations and sound effects:** motion=mendingT7; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2375"`); `skill_tree.xml` (`skillId="2375"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2376] Mana Treatment: Fireworks V (`Aromatherapy_G4_skin_07`)

1. **Skill ID:** `2376`
2. **Original name:** `Aromatherapy_G4_skin_07`
3. **Client display name:** Mana Treatment: Fireworks V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT7 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Fireworks.Cast
24. **Animations and sound effects:** motion=mendingT7; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2376"`); `skill_tree.xml` (`skillId="2376"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2377] Return: Angel Feathers (`Returnhome1_skin_07`)

1. **Skill ID:** `2377`
2. **Original name:** `Returnhome1_skin_07`
3. **Client display name:** Return: Angel Feathers
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.Anglefeather.Cast; fire_fx=sys_recall.Anglefeather.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2377"`); `skill_tree.xml` (`skillId="2377"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): The space-time was opened, and the alter ego of Tiamat was sent to a future n archit portal. -> Return: Angel Feathers
30. **Corrections made:** name_pt (English translation): The space-time was opened, and the alter ego of Tiamat was sent to a future n archit portal. -> Return: Angel Feathers
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2378] Herb Treatment: Play Guitar V (`Mending_G5_skin_08`)

1. **Skill ID:** `2378`
2. **Original name:** `Mending_G5_skin_08`
3. **Client display name:** Herb Treatment: Play Guitar V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT8 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Guitar.cast
24. **Animations and sound effects:** motion=mendingT8; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2378"`); `skill_tree.xml` (`skillId="2378"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 613 -> 746
30. **Corrections made:** value: 613 -> 746
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2379] Mana Treatment: Play Guitar V (`Aromatherapy_G4_skin_08`)

1. **Skill ID:** `2379`
2. **Original name:** `Aromatherapy_G4_skin_08`
3. **Client display name:** Mana Treatment: Play Guitar V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT8 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.40000004s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Guitar.cast
24. **Animations and sound effects:** motion=mendingT8; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2379"`); `skill_tree.xml` (`skillId="2379"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** value: 369 -> 465; delta: 8 -> 10
30. **Corrections made:** value: 369 -> 465; delta: 8 -> 10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2380] Return: Milky Way (`Returnhome1_skin_08`)

1. **Skill ID:** `2380`
2. **Original name:** `Returnhome1_skin_08`
3. **Client display name:** Return: Milky Way
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.Galaxy.Cast; fire_fx=sys_recall.Galaxy.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2380"`); `skill_tree.xml` (`skillId="2380"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2521] Gathering: Feeling of Success (`SB_Gather_Success_G1`)

1. **Skill ID:** `2521`
2. **Original name:** `SB_Gather_Success_G1`
3. **Client display name:** Gathering: Feeling of Success
4. **Original description:** The chance of successful gathering is increased by 10%% for [%e1.Utility.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Utility.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=Buff (reqLv=100); Retained after death
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `1000 ms` (`delay_id=2521`)
13. **Motion time:** motion=buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Utility(r1=gather_success, r2=90, r17=)
19. **Effect duration:** e1: 3600000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** hit_fx=skill_regen.regen.hit
24. **Animations and sound effects:** motion=buff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2521"`); `skill_tree.xml` (`skillId="2521"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/UtilityEffect.java`
27. **Expected behavior on the official client:** execute e1=Utility according to client 5.0 (cast=0ms, cd=1000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Removes all movement-restricting states and increases your resistance to movement-restricting states by 800 points for 10 seconds. Stigma skill. -> Gathering: Feeling of Success
30. **Corrections made:** name_pt (English translation): Removes all movement-restricting states and increases your resistance to movement-restricting states by 800 points for 10 seconds. Stigma skill. -> Gathering: Feeling of Success
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2522] Gathering: Propitious Moment (`SB_Gather_Double_G1`)

1. **Skill ID:** `2522`
2. **Original name:** `SB_Gather_Double_G1`
3. **Client display name:** Gathering: Propitious Moment
4. **Original description:** You have a [%e1.Utility.Value]%% chance to collect twice as many items for [%e1.Utility.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Utility.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=Buff (reqLv=100); Retained after death
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `1000 ms` (`delay_id=2522`)
13. **Motion time:** motion=buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Utility(r1=gather_double, r2=15, r17=)
19. **Effect duration:** e1: 3600000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** hit_fx=skill_regen.regen.hit
24. **Animations and sound effects:** motion=buff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2522"`); `skill_tree.xml` (`skillId="2522"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/UtilityEffect.java`
27. **Expected behavior on the official client:** execute e1=Utility according to client 5.0 (cast=0ms, cd=1000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Your resistance to movement-restriction states increased by 800 points. -> Gathering: Propitious Moment
30. **Corrections made:** name_pt (English translation): Your resistance to movement-restriction states increased by 800 points. -> Gathering: Propitious Moment
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2523] Gathering: Speed Matters Most! (`SB_Gather_Speed_G1`)

1. **Skill ID:** `2523`
2. **Original name:** `SB_Gather_Speed_G1`
3. **Client display name:** Gathering: Speed Matters Most!
4. **Original description:** Gathering speed is increased by [%e1.Utility.Value]%% for [%e1.Utility.RemainTime].
5. **Technical behavior description:** `Magical/Buff` (`Active`), effects: e1=Utility.
6. **Skill type:** `Active` / `Magical` / `Buff` (slot=`buff`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** DispelCat=Buff (reqLv=100); Retained after death
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `1000 ms` (`delay_id=2523`)
13. **Motion time:** motion=buff (instant=True, speed=100); min=0.666666s / max=0.666666s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 Utility(r1=gather_speed, r2=20, r17=)
19. **Effect duration:** e1: 3600000ms
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** hit_fx=skill_regen.regen.hit
24. **Animations and sound effects:** motion=buff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2523"`); `skill_tree.xml` (`skillId="2523"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/UtilityEffect.java`
27. **Expected behavior on the official client:** execute e1=Utility according to client 5.0 (cast=0ms, cd=1000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [2669] Quick Glide I (`ALL_FlyBoost_G1`)

1. **Skill ID:** `2669`
2. **Original name:** `ALL_FlyBoost_G1`
3. **Client display name:** Quick Glide I
4. **Original description:** Consumes flight time and accelerates your gliding.\nPress the Ascend/Sprint button (R) twice to use the item.
5. **Technical behavior description:** `Magical/None` (`Passive`), effects: e1=flyboost.
6. **Skill type:** `Passive` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 58 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=2669`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 flyboost(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_sys_EvoFlight.Dark.Dash
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="2669"`); `skill_tree.xml` (`skillId="2669"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/FlyBoostEffect.java`
27. **Expected behavior on the official client:** execute e1=flyboost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_ALL_FlyBoost_G1 -> Quick Glide I; name_pt: STR_ALL_FlyBoost_G1 -> Quick Glide I
30. **Corrections made:** name_en: STR_ALL_FlyBoost_G1 -> Quick Glide I; name_pt: STR_ALL_FlyBoost_G1 -> Quick Glide I
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3146] Herb Treatment V (`Mending_G6`)

1. **Skill ID:** `3146`
2. **Original name:** `Mending_G6`
3. **Client display name:** Herb Treatment V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 58 (ALL, race=ALL, auto=False, stigma=False), Lv 59 (ALL, race=ALL, auto=False, stigma=False), Lv 60 (ALL, race=ALL, auto=False, stigma=False), Lv 61 (ALL, race=ALL, auto=False, stigma=False), Lv 62 (ALL, race=ALL, auto=False, stigma=False), Lv 63 (ALL, race=ALL, auto=False, stigma=False), Lv 64 (ALL, race=ALL, auto=False, stigma=False), Lv 65 (ALL, race=ALL, auto=False, stigma=False), Lv 66 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_odela
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3146"`); `skill_tree.xml` (`skillId="3146"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3147] Mana Treatment V (`Aromatherapy_G5`)

1. **Skill ID:** `3147`
2. **Original name:** `Aromatherapy_G5`
3. **Client display name:** Mana Treatment V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 58 (ALL, race=ALL, auto=False, stigma=False), Lv 59 (ALL, race=ALL, auto=False, stigma=False), Lv 60 (ALL, race=ALL, auto=False, stigma=False), Lv 61 (ALL, race=ALL, auto=False, stigma=False), Lv 62 (ALL, race=ALL, auto=False, stigma=False), Lv 63 (ALL, race=ALL, auto=False, stigma=False), Lv 64 (ALL, race=ALL, auto=False, stigma=False), Lv 65 (ALL, race=ALL, auto=False, stigma=False), Lv 66 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_MP
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3147"`); `skill_tree.xml` (`skillId="3147"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3150] Herb Treatment: Stars V (`Mending_G5_skin_09`)

1. **Skill ID:** `3150`
2. **Original name:** `Mending_G5_skin_09`
3. **Client display name:** Herb Treatment: Stars V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT9 (instant=False, speed=100); min=0s / max=0s / anim=0.3333333s (68 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.astrology.cast
24. **Animations and sound effects:** motion=mendingT9; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3150"`); `skill_tree.xml` (`skillId="3150"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> mendingT9
30. **Corrections made:** name: None -> mendingT9
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3151] Mana Treatment: Astrology V (`Aromatherapy_G4_skin_09`)

1. **Skill ID:** `3151`
2. **Original name:** `Aromatherapy_G4_skin_09`
3. **Client display name:** Mana Treatment: Astrology V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT9 (instant=False, speed=100); min=0s / max=0s / anim=0.3333333s (68 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.astrology.cast
24. **Animations and sound effects:** motion=mendingT9; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3151"`); `skill_tree.xml` (`skillId="3151"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> mendingT9
30. **Corrections made:** name: None -> mendingT9
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3152] Return: Space Explosion (`Returnhome1_skin_09`)

1. **Skill ID:** `3152`
2. **Original name:** `Returnhome1_skin_09`
3. **Client display name:** Return: Space Explosion
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.SpaceBomb.Cast; fire_fx=sys_recall.SpaceBomb.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3152"`); `skill_tree.xml` (`skillId="3152"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3153] Herb Treatment: Rocking Chair V (`Mending_G5_skin_10`)

1. **Skill ID:** `3153`
2. **Original name:** `Mending_G5_skin_10`
3. **Client display name:** Herb Treatment: Rocking Chair V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT10 (instant=False, speed=100); min=0s / max=0s / anim=0.3333333s (68 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_Social.Rockingchair.Chair
24. **Animations and sound effects:** motion=mendingT10; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3153"`); `skill_tree.xml` (`skillId="3153"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> mendingT10
30. **Corrections made:** name: None -> mendingT10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3154] Mana Treatment: Rocking Chair V (`Aromatherapy_G4_skin_10`)

1. **Skill ID:** `3154`
2. **Original name:** `Aromatherapy_G4_skin_10`
3. **Client display name:** Mana Treatment: Rocking Chair V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT10 (instant=False, speed=100); min=0s / max=0s / anim=0.3333333s (68 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_Social.Rockingchair.Chair
24. **Animations and sound effects:** motion=mendingT10; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3154"`); `skill_tree.xml` (`skillId="3154"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> mendingT10
30. **Corrections made:** name: None -> mendingT10
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3155] Return: Corridor (`Returnhome1_skin_10`)

1. **Skill ID:** `3155`
2. **Original name:** `Returnhome1_skin_10`
3. **Client display name:** Return: Corridor
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.corridor.cast; fire_fx=sys_recall.corridor.fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3155"`); `skill_tree.xml` (`skillId="3155"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3156] Herb Treatment: Rainbow V (`Mending_G5_skin_11`)

1. **Skill ID:** `3156`
2. **Original name:** `Mending_G5_skin_11`
3. **Client display name:** Herb Treatment: Rainbow V
4. **Original description:** Heals you for [%e1.Heal_Instant.Heal] of your HP.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`None`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT11 (instant=False, speed=100); min=0s / max=0s / anim=0.3333333s (68 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=746 delta=9 elem=water
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Rainbow.Cast
24. **Animations and sound effects:** motion=mendingT11; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3156"`); `skill_tree.xml` (`skillId="3156"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> mendingT11
30. **Corrections made:** name: None -> mendingT11
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3157] Mana Treatment: Rainbow V (`Aromatherapy_G4_skin_11`)

1. **Skill ID:** `3157`
2. **Original name:** `Aromatherapy_G4_skin_11`
3. **Client display name:** Mana Treatment: Rainbow V
4. **Original description:** Restores [%e1.MPHeal_Instant.Heal] MP immediately. Subsequently, [%e2.MPHeal.CheckTimeHeal] MP is restored every [%e2.MPHeal.CheckTime] for [%e2.MPHeal.RemainTime].
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=MPHeal_Instant, e2=MPHeal.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 46 (ALL, race=ALL, auto=False, stigma=False), Lv 47 (ALL, race=ALL, auto=False, stigma=False), Lv 48 (ALL, race=ALL, auto=False, stigma=False), Lv 49 (ALL, race=ALL, auto=False, stigma=False), Lv 50 (ALL, race=ALL, auto=False, stigma=False), Lv 51 (ALL, race=ALL, auto=False, stigma=False), Lv 52 (ALL, race=ALL, auto=False, stigma=False), Lv 53 (ALL, race=ALL, auto=False, stigma=False), Lv 54 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mendingT11 (instant=False, speed=100); min=0s / max=0s / anim=0.3333333s (68 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 MPHeal_Instant: base=465 delta=10 elem=water; e2 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** none
19. **Effect duration:** e2: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=FC_mending.Rainbow.Cast
24. **Animations and sound effects:** motion=mendingT11; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3157"`); `skill_tree.xml` (`skillId="3157"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=MPHeal_Instant, e2=MPHeal according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name: None -> mendingT11
30. **Corrections made:** name: None -> mendingT11
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3158] Return: UFO (`Returnhome1_skin_11`)

1. **Skill ID:** `3158`
2. **Original name:** `Returnhome1_skin_11`
3. **Client display name:** Return: UFO
4. **Original description:** Returns to the bind point %0.
5. **Technical behavior description:** `Magical/None` (`Active`), effects: e1=ReturnHome.
6. **Skill type:** `Active` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** SelfFly=Ground; CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `6000 ms`
12. **Cooldown:** `1200000 ms` (`delay_id=447`)
13. **Motion time:** motion=heal (instant=False, speed=100); min=0.5s / max=0.5s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 ReturnHome(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=sys_recall.UFO.Cast; fire_fx=sys_recall.UFO.Fire
24. **Animations and sound effects:** motion=heal; voice=b_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3158"`); `skill_tree.xml` (`skillId="3158"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/ReturnEffect.java`
27. **Expected behavior on the official client:** execute e1=ReturnHome according to client 5.0 (cast=6000ms, cd=1200000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3180] Quick Glide II (`ALL_FlyBoost_G2`)

1. **Skill ID:** `3180`
2. **Original name:** `ALL_FlyBoost_G2`
3. **Client display name:** Quick Glide II
4. **Original description:** Consumes flight time and accelerates your gliding.\nPress the Ascend/Sprint button (R) twice to use the item.
5. **Technical behavior description:** `Magical/None` (`Passive`), effects: e1=flyboost.
6. **Skill type:** `Passive` / `Magical` / `None` (slot=`None`)
7. **Level and requirements:** Lv 58 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3180`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 flyboost(r1=, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** fire_fx=FC_sys_EvoFlight.Dark.Dash_EX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3180"`); `skill_tree.xml` (`skillId="3180"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/FlyBoostEffect.java`
27. **Expected behavior on the official client:** execute e1=flyboost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_ALL_FlyBoost_G2 -> Quick Glide II; name_pt: STR_ALL_FlyBoost_G2 -> Quick Glide II
30. **Corrections made:** name_en: STR_ALL_FlyBoost_G2 -> Quick Glide II; name_pt: STR_ALL_FlyBoost_G2 -> Quick Glide II
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3183] Flight Blessing (`ALL_SeraphicGift_G1`)

1. **Skill ID:** `3183`
2. **Original name:** `ALL_SeraphicGift_G1`
3. **Client display name:** Flight Blessing
4. **Original description:** Greatly increases max. flight time and restores flight time every 6 seconds.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 80 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3183`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxfp:86400); e2 StatUp(FPRegen:86400)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3183"`); `skill_tree.xml` (`skillId="3183"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3184] Free Fall (`ALL_DarknessWeb_G1`)

1. **Skill ID:** `3184`
2. **Original name:** `ALL_DarknessWeb_G1`
3. **Client display name:** Free Fall
4. **Original description:** Inflicts [%e1.SpellATK_Instant.FixDamage] earth damage on a target within [%First_Target_Valid_Distance]m and interrupts their flight. Also increases the target’s resistances to abnormal effects for 3 seconds.
5. **Technical behavior description:** `Magical/Debuff` (`Active`), effects: e1=SpellATK_Instant, e2=Fall, e3=StatUp.
6. **Skill type:** `Active` / `Magical` / `Debuff` (slot=`Debuff`)
7. **Level and requirements:** Lv 80 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=20
10. **Target and range:** FirstTarget=Target, Dist=20m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Enemy, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `60000 ms` (`delay_id=838`)
13. **Motion time:** motion=debuff (instant=False, speed=50); min=0.8666667s / max=0.8666667s / anim=1.3333334s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 SpellATK_Instant: base=106 delta=2 elem=Earth
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e3 StatUp(arAll:10000)
18. **Secondary effects:** e2 Fall(r1=, r2=, r17=)
19. **Effect duration:** e3: 3000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=Earth, accMod=5000, critMod=100; e2: noresist=True, elem=earth, accMod=5000, critMod=0; e3: noresist=False, elem=None, accMod=5000, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=Skill_FGTPHealth.FGTPHealth.cast_a; fire_fx=FC_FI_DarkWeb.G1.fire; hit_fx=FC_FI_DarkWeb.G1.hit
24. **Animations and sound effects:** motion=debuff; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3184"`); `skill_tree.xml` (`skillId="3184"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/FallEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/SpellAttackInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=SpellATK_Instant, e2=Fall, e3=StatUp according to client 5.0 (cast=0ms, cd=60000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3851] Vital Instinct I (`New_Mending_G1`)

1. **Skill ID:** `3851`
2. **Original name:** `New_Mending_G1`
3. **Client display name:** Vital Instinct I
4. **Original description:** Cures one of your special physical conditions and instantly restores [%e1.Heal_Instant.Heal] of your HP and [%e2.MPHeal_Instant.Heal] MP, then continues to regenerate MP over [%e3.MPHeal.RemainTime] in intervals of [%e3.MPHeal.CheckTime], restoring [%e3.MPHeal.CheckTimeHeal] each time.
5. **Technical behavior description:** `Physical/Heal` (`Active`), effects: e1=Heal_Instant, e2=MPHeal_Instant, e3=MPHeal, e4=DispelDebuffPhysical.
6. **Skill type:** `Active` / `Physical` / `Heal` (slot=`Buff`)
7. **Level and requirements:** Lv 65 (ALL, race=ALL, auto=False, stigma=False), Lv 66 (ALL, race=ALL, auto=False, stigma=False), Lv 67 (ALL, race=ALL, auto=False, stigma=False), Lv 68 (ALL, race=ALL, auto=False, stigma=False), Lv 69 (ALL, race=ALL, auto=False, stigma=False), Lv 70 (ALL, race=ALL, auto=False, stigma=False), Lv 71 (ALL, race=ALL, auto=False, stigma=False), Lv 72 (ALL, race=ALL, auto=False, stigma=False), Lv 73 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** CancelRate=100000
10. **Target and range:** FirstTarget=Me, Dist=1m (awr=False), Range=OnlyOne, Opt1=0m, MaxCount=1, Relation=Friend, Species=All
11. **Cast time:** `4000 ms`
12. **Cooldown:** `16000 ms` (`delay_id=449`)
13. **Motion time:** motion=mending2 (instant=False, speed=100); min=0.0s / max=0.0s / anim=0.16666667s (80 entradas weapon/race)
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** e1 Heal_Instant: base=818 delta=9 elem=water; e2 MPHeal_Instant: base=545 delta=10 elem=water; e3 MPHeal (DoT/HoT): val=0 tick=3000ms
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e4 DispelDebuffPhysical(r1=0, r2=1, r17=10)
19. **Effect duration:** e3: 10000ms
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e1 (100%) cond=- prob=-; e4: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=True, elem=water, accMod=0, critMod=100; e2: noresist=False, elem=water, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** cast_fx=skill_mending.mending.cast_odela
24. **Animations and sound effects:** motion=mending2; voice=s_buff_b; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3851"`); `skill_tree.xml` (`skillId="3851"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DispelDebuffPhysicalEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/HealInstantEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/MPHealInstantEffect.java`
27. **Expected behavior on the official client:** execute e1=Heal_Instant, e2=MPHeal_Instant, e3=MPHeal, e4=DispelDebuffPhysical according to client 5.0 (cast=4000ms, cd=16000ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3880] [Level 1] Destruction Incarnate (`All_P_Physical_G1`)

1. **Skill ID:** `3880`
2. **Original name:** `All_P_Physical_G1`
3. **Client display name:** [Level 1] Destruction Incarnate
4. **Original description:** Boosts [%e1.StatBoost.StatName] by [%e1.StatBoost.RateValue]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3880`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3880"`); `skill_tree.xml` (`skillId="3880"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3881] [Level 2] Destruction Incarnate (`All_P_Physical_G2`)

1. **Skill ID:** `3881`
2. **Original name:** `All_P_Physical_G2`
3. **Client display name:** [Level 2] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%% and [%e2.StatUp.StatName] by[%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3881`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:30)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3881"`); `skill_tree.xml` (`skillId="3881"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3882] [Level 3] Destruction Incarnate (`All_P_Physical_G3`)

1. **Skill ID:** `3882`
2. **Original name:** `All_P_Physical_G3`
3. **Client display name:** [Level 3] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%% and [%e2.StatUp.StatName] by[%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3882`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:40)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3882"`); `skill_tree.xml` (`skillId="3882"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3883] [Level 4] Destruction Incarnate (`All_P_Physical_G4`)

1. **Skill ID:** `3883`
2. **Original name:** `All_P_Physical_G4`
3. **Client display name:** [Level 4] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%% and [%e2.StatUp.StatName] by[%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3883`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:50)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3883"`); `skill_tree.xml` (`skillId="3883"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3884] [Level 5] Destruction Incarnate (`All_P_Physical_G5`)

1. **Skill ID:** `3884`
2. **Original name:** `All_P_Physical_G5`
3. **Client display name:** [Level 5] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3884`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:50, AllAttackRatio:2)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3884"`); `skill_tree.xml` (`skillId="3884"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3885] [Level 6] Destruction Incarnate (`All_P_Physical_G6`)

1. **Skill ID:** `3885`
2. **Original name:** `All_P_Physical_G6`
3. **Client display name:** [Level 6] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3885`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:50, AllAttackRatio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3885"`); `skill_tree.xml` (`skillId="3885"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3886] [Level 7] Destruction Incarnate (`All_P_Physical_G7`)

1. **Skill ID:** `3886`
2. **Original name:** `All_P_Physical_G7`
3. **Client display name:** [Level 7] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3886`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:60, AllAttackRatio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3886"`); `skill_tree.xml` (`skillId="3886"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3887] [Level 8] Destruction Incarnate (`All_P_Physical_G8`)

1. **Skill ID:** `3887`
2. **Original name:** `All_P_Physical_G8`
3. **Client display name:** [Level 8] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3887`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:60, AllAttackRatio:10)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3887"`); `skill_tree.xml` (`skillId="3887"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3888] [Level 9] Destruction Incarnate (`All_P_Physical_G9`)

1. **Skill ID:** `3888`
2. **Original name:** `All_P_Physical_G9`
3. **Client display name:** [Level 9] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3888`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:70, AllAttackRatio:20)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3888"`); `skill_tree.xml` (`skillId="3888"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3889] [Level 10] Destruction Incarnate (`All_P_Physical_G10`)

1. **Skill ID:** `3889`
2. **Original name:** `All_P_Physical_G10`
3. **Client display name:** [Level 10] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%, and your attack range is increased by 1m. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=WeaponStatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3889`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:70, AllAttackRatio:20); e3 WeaponStatBoost(AttackRange:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3889"`); `skill_tree.xml` (`skillId="3889"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=WeaponStatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3890] [Level 1] Abyssal Oath (`All_P_Magical_G1`)

1. **Skill ID:** `3890`
2. **Original name:** `All_P_Magical_G1`
3. **Client display name:** [Level 1] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3890`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:14)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3890"`); `skill_tree.xml` (`skillId="3890"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3891] [Level 2] Abyssal Oath (`All_P_Magical_G2`)

1. **Skill ID:** `3891`
2. **Original name:** `All_P_Magical_G2`
3. **Client display name:** [Level 2] Abyssal Oath
4. **Original description:** Increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue] and [%e2.StatUp.StatName] by [%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3891`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:29); e2 StatUp(MagicalHItAccuracy:30)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3891"`); `skill_tree.xml` (`skillId="3891"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3892] [Level 3] Abyssal Oath (`All_P_Magical_G3`)

1. **Skill ID:** `3892`
2. **Original name:** `All_P_Magical_G3`
3. **Client display name:** [Level 3] Abyssal Oath
4. **Original description:** Increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue] and [%e2.StatUp.StatName] by [%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3892`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:58); e2 StatUp(MagicalHItAccuracy:40)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3892"`); `skill_tree.xml` (`skillId="3892"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3893] [Level 4] Abyssal Oath (`All_P_Magical_G4`)

1. **Skill ID:** `3893`
2. **Original name:** `All_P_Magical_G4`
3. **Client display name:** [Level 4] Abyssal Oath
4. **Original description:** Increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue] and [%e2.StatUp.StatName] by [%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3893`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:58); e2 StatUp(MagicalHItAccuracy:50)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3893"`); `skill_tree.xml` (`skillId="3893"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3894] [Level 5] Abyssal Oath (`All_P_Magical_G5`)

1. **Skill ID:** `3894`
2. **Original name:** `All_P_Magical_G5`
3. **Client display name:** [Level 5] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3894`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:70); e2 StatUp(MagicalHItAccuracy:50, AllAttackRatio:2)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3894"`); `skill_tree.xml` (`skillId="3894"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3895] [Level 6] Abyssal Oath (`All_P_Magical_G6`)

1. **Skill ID:** `3895`
2. **Original name:** `All_P_Magical_G6`
3. **Client display name:** [Level 6] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3895`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:85); e2 StatUp(MagicalHItAccuracy:50, AllAttackRatio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3895"`); `skill_tree.xml` (`skillId="3895"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3896] [Level 7] Abyssal Oath (`All_P_Magical_G7`)

1. **Skill ID:** `3896`
2. **Original name:** `All_P_Magical_G7`
3. **Client display name:** [Level 7] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3896`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:98); e2 StatUp(MagicalHItAccuracy:60, AllAttackRatio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3896"`); `skill_tree.xml` (`skillId="3896"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3897] [Level 8] Abyssal Oath (`All_P_Magical_G8`)

1. **Skill ID:** `3897`
2. **Original name:** `All_P_Magical_G8`
3. **Client display name:** [Level 8] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3897`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:127); e2 StatUp(MagicalHItAccuracy:60, AllAttackRatio:10)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3897"`); `skill_tree.xml` (`skillId="3897"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3898] [Level 9] Abyssal Oath (`All_P_Magical_G9`)

1. **Skill ID:** `3898`
2. **Original name:** `All_P_Magical_G9`
3. **Client display name:** [Level 9] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3898`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:156); e2 StatUp(MagicalHItAccuracy:70, AllAttackRatio:20)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3898"`); `skill_tree.xml` (`skillId="3898"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3899] [Level 10] Abyssal Oath (`All_P_Magical_G10`)

1. **Skill ID:** `3899`
2. **Original name:** `All_P_Magical_G10`
3. **Client display name:** [Level 10] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Also increases your attack and casting speed by 3%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3899`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:171); e2 StatUp(MagicalHItAccuracy:70, AllAttackRatio:20); e3 StatUp(attackdelay:3, BoostCastingTime:3)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3899"`); `skill_tree.xml` (`skillId="3899"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3928] [Level 1] Guardian’s Will (`All_P_Defense_G1`)

1. **Skill ID:** `3928`
2. **Original name:** `All_P_Defense_G1`
3. **Client display name:** [Level 1] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3928`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:80)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3928"`); `skill_tree.xml` (`skillId="3928"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3929] [Level 2] Guardian’s Will (`All_P_Defense_G2`)

1. **Skill ID:** `3929`
2. **Original name:** `All_P_Defense_G2`
3. **Client display name:** [Level 2] Guardian’s Will
4. **Original description:** Increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue] and [%e2.StatUp.StatName] by [%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3929`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:165); e2 StatUp(physicaldefend:80)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3929"`); `skill_tree.xml` (`skillId="3929"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3930] [Level 3] Guardian’s Will (`All_P_Defense_G3`)

1. **Skill ID:** `3930`
2. **Original name:** `All_P_Defense_G3`
3. **Client display name:** [Level 3] Guardian’s Will
4. **Original description:** Increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue] and [%e2.StatUp.StatName] by [%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3930`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:250); e2 StatUp(physicaldefend:100)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3930"`); `skill_tree.xml` (`skillId="3930"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3931] [Level 4] Guardian’s Will (`All_P_Defense_G4`)

1. **Skill ID:** `3931`
2. **Original name:** `All_P_Defense_G4`
3. **Client display name:** [Level 4] Guardian’s Will
4. **Original description:** Increases [%e1.StatBoost.StatName] by [%e1.StatBoost.FixValue] and [%e2.StatUp.StatName] by [%e2.StatUp.Value]. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3931`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:250); e2 StatUp(physicaldefend:120)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3931"`); `skill_tree.xml` (`skillId="3931"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3932] [Level 5] Guardian’s Will (`All_P_Defense_G5`)

1. **Skill ID:** `3932`
2. **Original name:** `All_P_Defense_G5`
3. **Client display name:** [Level 5] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3932`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:410); e2 StatUp(physicaldefend:120, MagicalSkillBoostResist:105); e3 StatUp(Critical:40, MagicalCritical:12)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3932"`); `skill_tree.xml` (`skillId="3932"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3933] [Level 6] Guardian’s Will (`All_P_Defense_G6`)

1. **Skill ID:** `3933`
2. **Original name:** `All_P_Defense_G6`
3. **Client display name:** [Level 6] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3933`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:525); e2 StatUp(physicaldefend:120, MagicalSkillBoostResist:105); e3 StatUp(Critical:40, MagicalCritical:12)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3933"`); `skill_tree.xml` (`skillId="3933"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3934] [Level 7] Guardian’s Will (`All_P_Defense_G7`)

1. **Skill ID:** `3934`
2. **Original name:** `All_P_Defense_G7`
3. **Client display name:** [Level 7] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3934`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:630); e2 StatUp(physicaldefend:250, MagicalSkillBoostResist:163); e3 StatUp(Critical:40, MagicalCritical:12)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3934"`); `skill_tree.xml` (`skillId="3934"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3935] [Level 8] Guardian’s Will (`All_P_Defense_G8`)

1. **Skill ID:** `3935`
2. **Original name:** `All_P_Defense_G8`
3. **Client display name:** [Level 8] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3935`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:810); e2 StatUp(physicaldefend:250, MagicalSkillBoostResist:201); e3 StatUp(Critical:50, MagicalCritical:16)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3935"`); `skill_tree.xml` (`skillId="3935"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3936] [Level 9] Guardian’s Will (`All_P_Defense_G9`)

1. **Skill ID:** `3936`
2. **Original name:** `All_P_Defense_G9`
3. **Client display name:** [Level 9] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3936`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:905); e2 StatUp(physicaldefend:400, MagicalSkillBoostResist:201); e3 StatUp(Critical:50, MagicalCritical:16)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3936"`); `skill_tree.xml` (`skillId="3936"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3937] [Level 10] Guardian’s Will (`All_P_Defense_G10`)

1. **Skill ID:** `3937`
2. **Original name:** `All_P_Defense_G10`
3. **Client display name:** [Level 10] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%, and your recovery effect is increased by 20 %%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp, e4=DeboostHealAmount.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=True)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3937`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:1000); e2 StatUp(physicaldefend:450, MagicalSkillBoostResist:252); e3 StatUp(Critical:50, MagicalCritical:16); e4 DeboostHealAmount(:-20)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-; e4: pre=e3 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3937"`); `skill_tree.xml` (`skillId="3937"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp, e4=DeboostHealAmount according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3938] Radar Expansion I (`All_P_Rader_180`)

1. **Skill ID:** `3938`
2. **Original name:** `All_P_Rader_180`
3. **Client display name:** Radar Expansion I
4. **Original description:** Extends the radar viewing angle by [%e1.RadarAngle.Value] degrees.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=RadarAngle.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3938`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RadarAngle(r1=180, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3938"`); `skill_tree.xml` (`skillId="3938"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=RadarAngle according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_All_P_Rader_180 -> Radar Expansion I; name_pt: STR_All_P_Rader_180 -> Radar Expansion I
30. **Corrections made:** name_en: STR_All_P_Rader_180 -> Radar Expansion I; name_pt: STR_All_P_Rader_180 -> Radar Expansion I
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3939] Radar Expansion II (`All_P_Rader_240`)

1. **Skill ID:** `3939`
2. **Original name:** `All_P_Rader_240`
3. **Client display name:** Radar Expansion II
4. **Original description:** Extends the radar viewing angle by [%e1.RadarAngle.Value] degrees.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=RadarAngle.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3939`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RadarAngle(r1=240, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3939"`); `skill_tree.xml` (`skillId="3939"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=RadarAngle according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_All_P_Rader_240 -> Radar Expansion II; name_pt: STR_All_P_Rader_240 -> Radar Expansion II
30. **Corrections made:** name_en: STR_All_P_Rader_240 -> Radar Expansion II; name_pt: STR_All_P_Rader_240 -> Radar Expansion II
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3940] Radar Expansion III (`All_P_Rader_300`)

1. **Skill ID:** `3940`
2. **Original name:** `All_P_Rader_300`
3. **Client display name:** Radar Expansion III
4. **Original description:** Extends the radar viewing angle by [%e1.RadarAngle.Value] degrees.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=RadarAngle.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3940`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RadarAngle(r1=300, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3940"`); `skill_tree.xml` (`skillId="3940"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=RadarAngle according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_All_P_Rader_300 -> Radar Expansion III; name_pt: STR_All_P_Rader_300 -> Radar Expansion III
30. **Corrections made:** name_en: STR_All_P_Rader_300 -> Radar Expansion III; name_pt: STR_All_P_Rader_300 -> Radar Expansion III
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [3941] Radar Expansion IV (`All_P_Rader_360`)

1. **Skill ID:** `3941`
2. **Original name:** `All_P_Rader_360`
3. **Client display name:** Radar Expansion IV
4. **Original description:** Extends the radar viewing angle by [%e1.RadarAngle.Value] degrees.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=RadarAngle.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=3941`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** none
18. **Secondary effects:** e1 RadarAngle(r1=360, r2=, r17=)
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="3941"`); `skill_tree.xml` (`skillId="3941"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=RadarAngle according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_All_P_Rader_360 -> Radar Expansion IV; name_pt: STR_All_P_Rader_360 -> Radar Expansion IV
30. **Corrections made:** name_en: STR_All_P_Rader_360 -> Radar Expansion IV; name_pt: STR_All_P_Rader_360 -> Radar Expansion IV
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4534] [Level 10] Destruction Incarnate (`All_P_Physical_G10_EVT`)

1. **Skill ID:** `4534`
2. **Original name:** `All_P_Physical_G10_EVT`
3. **Client display name:** [Level 10] Destruction Incarnate
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.RateValue]%%, [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%, and your attack range is increased by 1m. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=WeaponStatBoost.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 66 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4534`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(phyattack:0); e2 StatUp(hitAccuracy:70, AllAttackRatio:20); e3 WeaponStatBoost(AttackRange:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4534"`); `skill_tree.xml` (`skillId="4534"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/WeaponStatboostEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=WeaponStatBoost according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_All_P_Physical_G10 -> [Level 10] Destruction Incarnate; name_pt: STR_All_P_Physical_G10 -> [Level 10] Destruction Incarnate
30. **Corrections made:** name_en: STR_All_P_Physical_G10 -> [Level 10] Destruction Incarnate; name_pt: STR_All_P_Physical_G10 -> [Level 10] Destruction Incarnate
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4535] [Level 10] Abyssal Oath (`All_P_Magical_G10_EVT`)

1. **Skill ID:** `4535`
2. **Original name:** `All_P_Magical_G10_EVT`
3. **Client display name:** [Level 10] Abyssal Oath
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], and [%e2.StatUp.StatName2] by [%e2.StatUp.Value2_type2]%%. Also increases your attack and casting speed by 3%%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 66 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4535`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(MagicalSkillBoost:171); e2 StatUp(MagicalHItAccuracy:70, AllAttackRatio:20); e3 StatUp(attackdelay:3, BoostCastingTime:3)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4535"`); `skill_tree.xml` (`skillId="4535"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4536] [Level 10] Guardian’s Will (`All_P_Defense_G10_EVT`)

1. **Skill ID:** `4536`
2. **Original name:** `All_P_Defense_G10_EVT`
3. **Client display name:** [Level 10] Guardian’s Will
4. **Original description:** [%e1.StatBoost.StatName] is increased by [%e1.StatBoost.FixValue], [%e2.StatUp.StatName] by [%e2.StatUp.Value], [%e2.StatUp.StatName2] by [%e2.StatUp.Value2], [%e3.StatUp.StatName] by [%e3.StatUp.Value], [%e3.StatUp.StatName2] by [%e3.StatUp.Value2], [%e2.StatUp.StatName3] by [%e2.StatUp.Value3_type2]%%, and your recovery effect is increased by 20 %%. Stigma Skill
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatBoost, e2=StatUp, e3=StatUp, e4=DeboostHealAmount.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 66 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4536`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatBoost(maxHp:1000); e2 StatUp(physicaldefend:450, MagicalSkillBoostResist:252); e3 StatUp(Critical:50, MagicalCritical:16); e4 DeboostHealAmount(:-20)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** e2: pre=e1 (100%) cond=- prob=-; e3: pre=e2 (100%) cond=- prob=-; e4: pre=e3 (100%) cond=- prob=-
21. **Resistances and resistance conditions:** e1: noresist=False, elem=None, accMod=0, critMod=100; e2: noresist=True, elem=None, accMod=0, critMod=100; e3: noresist=True, elem=None, accMod=0, critMod=100; e4: noresist=True, elem=Water, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4536"`); `skill_tree.xml` (`skillId="4536"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/DeboostHealEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatboostEffect.java`, `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatBoost, e2=StatUp, e3=StatUp, e4=DeboostHealAmount according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_en: STR_All_P_Defense_G10 -> [Level 10] Guardian’s Will; name_pt: STR_All_P_Defense_G10 -> [Level 10] Guardian’s Will
30. **Corrections made:** name_en: STR_All_P_Defense_G10 -> [Level 10] Guardian’s Will; name_pt: STR_All_P_Defense_G10 -> [Level 10] Guardian’s Will
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4599] (미사용) 생명력 I (`All_passive_maxHP_G1`)

1. **Skill ID:** `4599`
2. **Original name:** `All_passive_maxHP_G1`
3. **Client display name:** (미사용) 생명력 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4599`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(maxHP:70)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4599"`); `skill_tree.xml` (`skillId="4599"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4600] (미사용) 마법 증폭력 I (`All_passive_magicalskillboost_G1`)

1. **Skill ID:** `4600`
2. **Original name:** `All_passive_magicalskillboost_G1`
3. **Client display name:** (미사용) 마법 증폭력 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4600`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(magicalskillboost:22)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4600"`); `skill_tree.xml` (`skillId="4600"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4601] (미사용) 마법 적중 I (`All_passive_magicalhitAccuracy_G1`)

1. **Skill ID:** `4601`
2. **Original name:** `All_passive_magicalhitAccuracy_G1`
3. **Client display name:** (미사용) 마법 적중 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4601`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(magicalhitAccuracy:10)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4601"`); `skill_tree.xml` (`skillId="4601"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4602] (미사용) 마법 저항 I (`All_passive_MagicalResist_G1`)

1. **Skill ID:** `4602`
2. **Original name:** `All_passive_MagicalResist_G1`
3. **Client display name:** (미사용) 마법 저항 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4602`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalResist:10)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4602"`); `skill_tree.xml` (`skillId="4602"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4603] (미사용) 공격력 I (`All_passive_phyattack_G1`)

1. **Skill ID:** `4603`
2. **Original name:** `All_passive_phyattack_G1`
3. **Client display name:** (미사용) 공격력 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4603`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(phyattack:3)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4603"`); `skill_tree.xml` (`skillId="4603"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4604] (미사용) 마법 치명타 I (`All_passive_magicalCritical_G1`)

1. **Skill ID:** `4604`
2. **Original name:** `All_passive_magicalCritical_G1`
3. **Client display name:** (미사용) 마법 치명타 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4604`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(magicalCritical:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4604"`); `skill_tree.xml` (`skillId="4604"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4605] (미사용) 물리 치명타 I (`All_passive_Critical_G1`)

1. **Skill ID:** `4605`
2. **Original name:** `All_passive_Critical_G1`
3. **Client display name:** (미사용) 물리 치명타 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4605`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(Critical:14)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4605"`); `skill_tree.xml` (`skillId="4605"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4606] (미사용) 비행 속도 I (`All_passive_flyspped_G1`)

1. **Skill ID:** `4606`
2. **Original name:** `All_passive_flyspped_G1`
3. **Client display name:** (미사용) 비행 속도 I
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value_type2]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4606`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(flyspeed:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4606"`); `skill_tree.xml` (`skillId="4606"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4607] Walk on Wings (`All_passive_speed_G1`)

1. **Skill ID:** `4607`
2. **Original name:** `All_passive_speed_G1`
3. **Client display name:** Walk on Wings
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value_type2]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4607`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(speedratio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4607"`); `skill_tree.xml` (`skillId="4607"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** Discrepancies found in the audit before the fix (see item 29).
29. **Identified discrepancies:** name_pt (English translation): Movement is slowed. You can remove special states with magic or physical healing potions. -> Walk on Wings
30. **Corrections made:** name_pt (English translation): Movement is slowed. You can remove special states with magic or physical healing potions. -> Walk on Wings
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4608] Lightning Attack (`All_passive_attackDelay_G1`)

1. **Skill ID:** `4608`
2. **Original name:** `All_passive_attackDelay_G1`
3. **Client display name:** Lightning Attack
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value_type2]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4608`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(attackDelayratio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4608"`); `skill_tree.xml` (`skillId="4608"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4609] Mental Block (`All_passive_BoostCastingTime_G1`)

1. **Skill ID:** `4609`
2. **Original name:** `All_passive_BoostCastingTime_G1`
3. **Client display name:** Mental Block
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value_type2]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4609`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(boostCastingTimeratio:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4609"`); `skill_tree.xml` (`skillId="4609"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4610] Battle-Hardened (`All_passive_allattackratio_G1`)

1. **Skill ID:** `4610`
2. **Original name:** `All_passive_allattackratio_G1`
3. **Client display name:** Battle-Hardened
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value_type2]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4610`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(allattackratio:10)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4610"`); `skill_tree.xml` (`skillId="4610"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4611] Defensive Instinct (`All_passive_alldefendratio_G1`)

1. **Skill ID:** `4611`
2. **Original name:** `All_passive_alldefendratio_G1`
3. **Client display name:** Defensive Instinct
4. **Original description:** Increases [%e1.StatUp.StatName] by [%e1.StatUp.Value_type2]%%.
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4611`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(alldefendratio:10)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4611"`); `skill_tree.xml` (`skillId="4611"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4612] (미사용) 명중 I (`All_passive_hitAccuracy_G1`)

1. **Skill ID:** `4612`
2. **Original name:** `All_passive_hitAccuracy_G1`
3. **Client display name:** (미사용) 명중 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4612`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(hitAccuracy:22)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4612"`); `skill_tree.xml` (`skillId="4612"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4613] (미사용) 회피 I (`All_passive_dodge_G1`)

1. **Skill ID:** `4613`
2. **Original name:** `All_passive_dodge_G1`
3. **Client display name:** (미사용) 회피 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4613`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(dodge:14)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4613"`); `skill_tree.xml` (`skillId="4613"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4614] (미사용) 방패방어 I (`All_passive_block_G1`)

1. **Skill ID:** `4614`
2. **Original name:** `All_passive_block_G1`
3. **Client display name:** (미사용) 방패방어 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4614`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(block:22)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4614"`); `skill_tree.xml` (`skillId="4614"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4615] (미사용) 치유량 증가 I (`All_passive_healskillboost_G1`)

1. **Skill ID:** `4615`
2. **Original name:** `All_passive_healskillboost_G1`
3. **Client display name:** (미사용) 치유량 증가 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4615`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(healskillboost:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4615"`); `skill_tree.xml` (`skillId="4615"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4616] (미사용) 마법 상쇄 I (`All_passive_magicalskillboostresist_G1`)

1. **Skill ID:** `4616`
2. **Original name:** `All_passive_magicalskillboostresist_G1`
3. **Client display name:** (미사용) 마법 상쇄 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4616`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(magicalskillboostresist:14)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4616"`); `skill_tree.xml` (`skillId="4616"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4617] (미사용) 속성 방어력 I (`All_passive_elementalDefendAll_G1`)

1. **Skill ID:** `4617`
2. **Original name:** `All_passive_elementalDefendAll_G1`
3. **Client display name:** (미사용) 속성 방어력 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4617`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(elementalDefendAll:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4617"`); `skill_tree.xml` (`skillId="4617"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4618] (미사용) 정신력 I (`All_passive_maxMP_G1`)

1. **Skill ID:** `4618`
2. **Original name:** `All_passive_maxMP_G1`
3. **Client display name:** (미사용) 정신력 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4618`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(maxMP:70)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4618"`); `skill_tree.xml` (`skillId="4618"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4619] (미사용) 무기방어 I (`All_passive_parry_G1`)

1. **Skill ID:** `4619`
2. **Original name:** `All_passive_parry_G1`
3. **Client display name:** (미사용) 무기방어 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4619`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(parry:22)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4619"`); `skill_tree.xml` (`skillId="4619"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4620] (미사용) 최대 비행시간 I (`All_passive_maxFP_G1`)

1. **Skill ID:** `4620`
2. **Original name:** `All_passive_maxFP_G1`
3. **Client display name:** (미사용) 최대 비행시간 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4620`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(maxFP:5)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4620"`); `skill_tree.xml` (`skillId="4620"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4621] (미사용) 집중 I (`All_passive_concentration_G1`)

1. **Skill ID:** `4621`
2. **Original name:** `All_passive_concentration_G1`
3. **Client display name:** (미사용) 집중 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4621`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(concentration:6)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4621"`); `skill_tree.xml` (`skillId="4621"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4622] (미사용) 물리 치명타 저항 I (`All_passive_PhysicalCriticalReduceRate_G1`)

1. **Skill ID:** `4622`
2. **Original name:** `All_passive_PhysicalCriticalReduceRate_G1`
3. **Client display name:** (미사용) 물리 치명타 저항 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4622`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(PhysicalCriticalReduceRate:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4622"`); `skill_tree.xml` (`skillId="4622"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)

### [4623] (미사용) 마법 치명타 저항 I (`All_passive_MagicalCriticalReduceRate_G1`)

1. **Skill ID:** `4623`
2. **Original name:** `All_passive_MagicalCriticalReduceRate_G1`
3. **Client display name:** (미사용) 마법 치명타 저항 I
4. **Original description:** [%e1.StatUp.StatName] is increased by [%e1.StatUp.Value_type2].
5. **Technical behavior description:** `Physical/None` (`Passive`), effects: e1=StatUp.
6. **Skill type:** `Passive` / `Physical` / `None` (slot=`NoShow`)
7. **Level and requirements:** Lv 1 (ALL, race=ALL, auto=False, stigma=False)
8. **Use conditions:** No special conditions beyond range/target
9. **Restrictions:** Standard combat rules
10. **Target and range:** FirstTarget=Me, Dist=0m (awr=False), Range=None, Opt1=0m, MaxCount=1, Relation=None, Species=All
11. **Cast time:** `0 ms`
12. **Cooldown:** `0 ms` (`delay_id=4623`)
13. **Motion time:** motion=none (instant=False, speed=100); instantaneous
14. **MP, HP, or other resource cost:** No cost
15. **Damage or healing values:** N/A
16. **Multipliers and attributes involved:** Standard physical/magical (AttackUtil/StatFunctions)
17. **Applied buffs and debuffs:** e1 StatUp(MagicalCriticalReduceRate:1)
18. **Secondary effects:** none
19. **Effect duration:** instantaneous / passive
20. **Activation probabilities:** 100% (default)
21. **Resistances and resistance conditions:** e1: noresist=True, elem=None, accMod=0, critMod=100
22. **Chains and related skills:** none
23. **Visual effects:** No dedicated FX
24. **Animations and sound effects:** motion=none; voice=N/A; sounds=N/A
25. **Corresponding XML implementation:** `Código Fonte - Source Code/game-server-gameforge/data/static_data/skills/skill_templates.xml` (`skill_id="4623"`); `skill_tree.xml` (`skillId="4623"`)
26. **Corresponding Java implementation:** `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/skillengine/effect/StatupEffect.java`
27. **Expected behavior on the official client:** execute e1=StatUp according to client 5.0 (cast=0ms, cd=0ms, No cost)
28. **Behavior found in GameForge:** XML definition and Java handlers are compatible with the audited parameters of the 5.0 client.
29. **Identified discrepancies:** No discrepancies were detected in the audited parameters.
30. **Corrections made:** No changes required.
31. **Validation result:** STATICALLY VALIDATED (XSD + field-by-field audit; live runtime validation pending)
