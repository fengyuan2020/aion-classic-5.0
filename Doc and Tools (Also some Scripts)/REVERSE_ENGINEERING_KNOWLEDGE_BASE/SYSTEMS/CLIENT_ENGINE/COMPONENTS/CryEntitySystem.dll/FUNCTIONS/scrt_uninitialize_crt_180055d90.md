[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/scrt_uninitialize_crt_180055d90.md)

# __scrt_uninitialize_crt

- Address: `180055d90`
- Decompiled signature: `undefined1 __scrt_uninitialize_crt(undefined8 param_1, char param_2)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- Caller: `FUN_180056588`
- Callee: `FUN_180056f38`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_uninitialize_crt
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release */

undefined1 __scrt_uninitialize_crt(undefined8 param_1,char param_2)

{
  if ((DAT_180075048 == '\0') || (param_2 == '\0')) {
    FUN_180056f38();
    FUN_180056f38();
  }
  return 1;
}


```
