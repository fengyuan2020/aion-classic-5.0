[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/relatorio_atualizacao_skills_50.md)

# Classic 5.0 Skill Template Update

Source: `Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/data/skills/client_skills.xml`.

The review covers complete templates as well as skills that previous generators filled in as stubs. Compared with the previous state, 10,017 templates changed; 3,053 received effect changes.

## Corrections

- 139 cooldowns: the client expresses `delay_time` in milliseconds; the server uses tenths of a second. The correct divisor is 100. The player-skill generator used 1,000, including for copies of earlier grades.
- 662 subtypes, 319 cancellation rates, 79 PvP damage ratios, six PvP duration ratios, and 54 chain probabilities.
- Costs and consumption conditions were updated together, including removal of costs explicitly set to zero in the client.
- Range, target relation, and target type were updated where the enums have a server-side mapping.
- Physical damage uses the R1/R2 or R3/R4 pair, keeping value and growth from the same pair, including when growth is zero.
- Periodic damage and healing use R8/R9 and `checktime` in milliseconds.
- Effect duration, ID and base level, resistance, critical, pre-effects, and shield parameters were reviewed against official fields.
- Effect order and positions were aligned only when every official effect had a confirmed mapping; legacy effects absent from the client were removed in those cases.
- Legacy stats were replaced when every official token had a known translation. Modifiers and specific conditions remain preserved.
- Translated names and templates without a client definition remain preserved.

Reviewed examples:

| Skill | Before | After |
|---|---|---|
| 151 — `WA_ArmorBreak_G1` | Base damage 11 | Base damage 22, growth 1 |
| 234 — `FI_Burserklance_G1` | Damage 2,356, growth 42 | Damage 1,649, growth 29 |
| 2570 — `WI_Hibernation_UP_G1` | Cooldown 60 | Cooldown 600 = 60 seconds |
| 2703 — `TH_ReturnShadow_new_G1` | Cooldown 12, displacement 100 | Cooldown 120 = 12 seconds, displacement 15 |

## Update Limitations

The `relatorio_refresh_skills_50.txt` report identifies 169 cases without a safe structural mapping, including NPCs, items, tests, and special client enums. These cases affect 62 skills in the player tree. Special effects include Soul Reaper Blending, StatSynergy, character-model transformations, RadarAngle, FlyBoost, and dodge triggers. They are not considered fixed: existing effects without a confirmed translation remain pending engine-specific and official-protocol review.

This structural review is not a complete behavioral audit. The expanded audit in `auditoria_legado_skills_50.md` also checks restrictions, stat functions, text identifiers, and Java implementations; therefore, the 62 skills above do not represent every pending migration issue.

A partial rebuild does not reorder other effects or apply values from one type to another effect type.

## Validation and Distribution

- Complete XML validates against `skills.xsd`.
- Ten generator regression tests passed.
- Idempotent update verified across the 12,139 existing templates.
- Source and final-product XMLs are identical.
- Maven build completed with Java 25; game-server and commons JARs synchronized with the product.
- No interactive in-game validation was performed; restart the GameServer to load the new data.

To audit or reapply, run from the `Classic` root:

```text
python "Doc and Tools (Also some Scripts)/Ferramentas Python e PowerShell/parsersXML/refresh_50_skills.py"
python "Doc and Tools (Also some Scripts)/Ferramentas Python e PowerShell/parsersXML/refresh_50_skills.py" --aplicar
```
