[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/CryModuleGetMemoryInfo_18006ded0.md)

# CryModuleGetMemoryInfo

- Address: `18006ded0`
- Decompiled signature: `undefined CryModuleGetMemoryInfo(undefined8 * param_1)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- No callers listed.
- No callees listed.

## Ghidra pseudocode

```c

void CryModuleGetMemoryInfo(undefined8 *param_1)

{
                    /* 0x6ded0  2  CryModuleGetMemoryInfo */
  *param_1 = DAT_1800be000;
  param_1[1] = DAT_1800be008;
  *(undefined4 *)(param_1 + 2) = DAT_1800be010;
  return;
}


```
