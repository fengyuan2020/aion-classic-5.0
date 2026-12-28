[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/scrt_uninitialize_crt_18009f6c0.md)

# __scrt_uninitialize_crt

- Address: `18009f6c0`
- Decompiled signature: `undefined1 __scrt_uninitialize_crt(undefined8 param_1, char param_2)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- Caller: `FUN_18009f9a0`
- Callee: `FUN_1800a03e8`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_uninitialize_crt
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release */

undefined1 __scrt_uninitialize_crt(undefined8 param_1,char param_2)

{
  if ((DAT_1800c2248 == '\0') || (param_2 == '\0')) {
    FUN_1800a03e8();
    FUN_1800a03e8();
  }
  return 1;
}


```
