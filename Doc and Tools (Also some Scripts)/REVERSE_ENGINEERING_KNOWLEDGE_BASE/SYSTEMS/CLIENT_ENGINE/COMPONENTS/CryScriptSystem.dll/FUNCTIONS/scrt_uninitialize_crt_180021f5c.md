[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryScriptSystem.dll/FUNCTIONS/scrt_uninitialize_crt_180021f5c.md)

# __scrt_uninitialize_crt

- Address: `180021f5c`
- Decompiled signature: `undefined1 __scrt_uninitialize_crt(undefined8 param_1, char param_2)`
- Binary SHA-256: `45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59.json`

## Observed callers and callees

- Caller: `FUN_180022754`
- Callee: `FUN_180023240`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_uninitialize_crt
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release */

undefined1 __scrt_uninitialize_crt(undefined8 param_1,char param_2)

{
  if ((DAT_18002d348 == '\0') || (param_2 == '\0')) {
    FUN_180023240();
    FUN_180023240();
  }
  return 1;
}


```
