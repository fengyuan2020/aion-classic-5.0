[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/scrt_is_ucrt_dll_in_use_180129fb8.md)

# __scrt_is_ucrt_dll_in_use

- Address: `180129fb8`
- Decompiled signature: `undefined __scrt_is_ucrt_dll_in_use()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- Caller: `__scrt_release_startup_lock`
- Caller: `__scrt_dllmain_after_initialize_c`
- Caller: `__scrt_dllmain_uninitialize_c`
- Caller: `FUN_180129560`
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
  return DAT_18013e7f0 != 0;
}


```
