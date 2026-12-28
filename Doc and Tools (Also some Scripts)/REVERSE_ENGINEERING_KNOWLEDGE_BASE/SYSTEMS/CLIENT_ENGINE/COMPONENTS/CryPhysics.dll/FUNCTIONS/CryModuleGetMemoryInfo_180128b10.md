[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/CryModuleGetMemoryInfo_180128b10.md)

# CryModuleGetMemoryInfo

- Address: `180128b10`
- Decompiled signature: `undefined CryModuleGetMemoryInfo()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- No callers listed.
- No callees listed.

## Ghidra pseudocode

```c

void CryModuleGetMemoryInfo(undefined8 *param_1)

{
                    /* 0x128b10  2  CryModuleGetMemoryInfo */
  *param_1 = DAT_18013e750;
  param_1[1] = DAT_18013e758;
  *(undefined4 *)(param_1 + 2) = DAT_18013e760;
  return;
}


```
