[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/CryModuleGetMemoryInfo_180001290.md)

# CryModuleGetMemoryInfo

- Address: `180001290`
- Decompiled signature: `undefined CryModuleGetMemoryInfo(undefined8 * param_1)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- No callers listed.
- No callees listed.

## Ghidra pseudocode

```c

void CryModuleGetMemoryInfo(undefined8 *param_1)

{
                    /* 0x1290  2  CryModuleGetMemoryInfo */
  *param_1 = DAT_18006d000;
  param_1[1] = DAT_18006d008;
  *(undefined4 *)(param_1 + 2) = DAT_18006d010;
  return;
}


```
