[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/auditoria_skills_50_completa.md)

# Traceable Skill Audit — Aion Classic 5.0 EU

## Results for This Phase

The inventory contains **12,140 IDs** in the union of sources: 12,114 in the base client and 12,139 in the emulator.
There is **1 official ID missing from the emulator**, **26 templates without a definition in the base client**, and **241 Skills that differ between variants of the same client**.
None of these categories authorizes automatic removal or correction. The report records evidence and keeps gaps pending.

### Definition Gaps by ID

- Official ID without a template: `50068`.
- Official entry with no executable data and no template: `50068`.
- Template without a definition in the official base: `418`, `459`, `460`, `854`, `993`, `1120`, `1129`, `1264`, `1266`, `1514`, `2075`, `2381`, `2382`, `2383`, `2384`, `2385`, `2386`, `2387`, `2388`, `8397`, `21922`, `21923`, `21924`, `21925`, `21926`, `21927`.
Classifying an entry as non-executable requires activation, type, subtype, and effects to all be absent from the client. This documents the gap, but does not authorize inventing a template.

## Identified Source Gate

The `special2` overlay differs from the base in 234 Skills. Available captures contain **0 packets on port 2106**, so they do not prove which overlay was selected by the official server list.
The emulator announces the Classic bit, but that alone does not show whether the client uses `base`, `special`, or `special2`. Until selection is proven, the divergent values remain classified as `PENDENTE_VARIANTE_CLIENTE`.

## Verifiable Coverage

Sixty-eight PCAPs were read, with 66 gameplay sessions decoded. The captures contain 184 IDs cast by the client and 347 IDs announced by the server.
Presence in a PCAP proves that an ID was used; by itself, it does not prove damage, duration, priority, persistence, or every internal transition.
There are 218 unresolved item references in the main Skill namespace; they remain listed in the JSON and were not discarded.
There are 12,136 templates for which no direct or indirect reference was found in the current Java tests.

## Status by Classification

| Classification | Skills |
|---|---:|
| ALINHADO_ESTATICAMENTE_NAO_VALIDADO | 9322 |
| AUSENTE_EMULADOR | 1 |
| DIVERGENTE_ESTRUTURAL | 2703 |
| EFEITO_JAVA_STUB | 3 |
| EFEITO_SEM_REGISTRO_JAVA | 31 |
| ENTRADA_CLIENTE_NAO_EXECUTAVEL_SEM_TEMPLATE | 1 |
| OBSERVADA_EM_PCAP | 349 |
| PENDENTE_VARIANTE_CLIENTE | 241 |
| SEM_DEFINICAO_CLIENTE_BASE | 26 |

## Structural Divergences by Field

| Field | Skills |
|---|---:|
| effect1 | 1197 |
| tslot | 709 |
| properties.target_maxcount | 672 |
| pve_damage_ratio | 661 |
| skillsubtype | 620 |
| effect2 | 442 |
| effect3 | 160 |
| cooldown | 120 |
| pvp_damage | 79 |
| effect4 | 56 |
| effect0 | 2 |
| template_ausente | 1 |

## Categories (Overlapping)

| Category | Skills |
|---|---:|
| acao_cliente | 1 |
| ativa | 10765 |
| buff | 3267 |
| debuff | 1685 |
| especial | 1091 |
| especial_ou_interna | 103 |
| item_equipamento | 3852 |
| jogador | 3969 |
| npc_boss | 2769 |
| passiva | 1268 |
| stigma | 1953 |
| transformacao | 574 |

## Completion Criterion

`ALINHADO_ESTATICAMENTE_NAO_VALIDADO` does not mean functional compatibility. A Skill can be promoted to validated only after an execution test and, where applicable, comparison with an official PCAP. No Skill without evidence was counted as correct.

## Artifacts

- `auditoria_skills_50_completa.json`: complete evidence, including overlay differences.
- `matriz_rastreabilidade_skills_50.csv`: per-ID matrix for triage and tracking.
- `audit_50_skills_complete.py`: reproducible, read-only generator over the source data.
