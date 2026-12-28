[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryScriptSystem.dll/FUNCTIONS/scrt_is_ucrt_dll_in_use_180022b00.md)

# __scrt_is_ucrt_dll_in_use

- Address: `180022b00`
- Decompiled signature: `bool __scrt_is_ucrt_dll_in_use(void)`
- Binary SHA-256: `45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59.json`

## Observed callers and callees

- Caller: `FUN_180021dc4`
- Caller: `__scrt_dllmain_after_initialize_c`
- Caller: `__scrt_release_startup_lock`
- Caller: `__scrt_dllmain_uninitialize_c`
- Caller: `__scrt_dllmain_exception_filter`
- Caller: `__scrt_acquire_startup_lock`
- No callees listed.

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_is_ucrt_dll_in_use
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

bool __scrt_is_ucrt_dll_in_use(void)

{
  return DAT_18002d0b0 != 0;
}


```
