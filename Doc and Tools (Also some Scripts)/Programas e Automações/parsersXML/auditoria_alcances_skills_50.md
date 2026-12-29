[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/auditoria_alcances_skills_50.md)

# Skill Range Audit — Classic 5.0

**12,114 official IDs** were compared with **12,139 templates**.
The `special`/`special2` variants have **0 range divergences** from the base.
Synchronization corrected **8,349 Skills**.

| Server attribute | Corrections | Official source |
|---|---:|---|
| `awr` | 51 | `add_wpn_range` |
| `direction` | 3 | `target_range_area_type + opt4` |
| `effective_altitude` | 163 | `target_range_area_type + opt3` |
| `effective_angle` | 54 | `target_range_area_type + opt2` |
| `effective_dist` | 11 | `target_range_area_type + opt1/opt2` |
| `effective_range` | 180 | `target_range_area_type + opt1` |
| `first_target` | 897 | `first_target` |
| `first_target_range` | 7,718 | `first_target_valid_distance` |
| `revision_distance` | 447 | `revision_distance` |
| `target_distance` | 485 | `target_range_opt1` |
| `target_type` | 1,515 | `target_range` |

The `add_wpn_range` flag means addition: official base range + current weapon range. The legacy workaround that replaced longer ranges with weapon range reduced, for example, 15 m to approximately 2 m.

**0 Skills** remain whose area shape disagrees with `target_type`; they are listed in the JSON without an inferred conversion.

---