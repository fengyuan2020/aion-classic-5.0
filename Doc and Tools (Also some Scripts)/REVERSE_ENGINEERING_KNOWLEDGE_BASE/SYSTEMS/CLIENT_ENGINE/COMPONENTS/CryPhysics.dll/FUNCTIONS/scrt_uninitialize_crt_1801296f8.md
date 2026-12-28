[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/scrt_uninitialize_crt_1801296f8.md)

# __scrt_uninitialize_crt

- Address: `1801296f8`
- Decompiled signature: `undefined __scrt_uninitialize_crt()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- Caller: `FUN_180129b24`
- Callee: `FUN_18012b494`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_uninitialize_crt
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release */

undefined1 __scrt_uninitialize_crt(undefined1 param_1,char param_2)

{
  if ((DAT_18034d690 == '\0') || (param_2 == '\0')) {
    FUN_18012b494(param_1);
    FUN_18012b494(param_1);
  }
  return 1;
}


```
