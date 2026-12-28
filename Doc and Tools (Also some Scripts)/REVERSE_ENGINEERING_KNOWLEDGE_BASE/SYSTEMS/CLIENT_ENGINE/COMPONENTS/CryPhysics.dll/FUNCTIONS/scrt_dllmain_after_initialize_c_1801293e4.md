[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/scrt_dllmain_after_initialize_c_1801293e4.md)

# __scrt_dllmain_after_initialize_c

- Address: `1801293e4`
- Decompiled signature: `undefined __scrt_dllmain_after_initialize_c()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- Caller: `FUN_180129a08`
- Callee: `_configure_narrow_argv`
- Callee: `__scrt_is_ucrt_dll_in_use`
- Callee: `_initialize_narrow_environment`
- Callee: `__isa_available_init`
- Callee: `FUN_180129fb0`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_dllmain_after_initialize_c
   
   Library: Visual Studio 2017 Release */

undefined4 __scrt_dllmain_after_initialize_c(void)

{
  int iVar1;
  undefined4 uVar2;
  
  iVar1 = __scrt_is_ucrt_dll_in_use();
  if (iVar1 == 0) {
    uVar2 = FUN_180129fb0();
    iVar1 = _configure_narrow_argv(uVar2);
    if (iVar1 != 0) {
      return 0;
    }
    _initialize_narrow_environment();
  }
  else {
    __isa_available_init();
  }
  return 1;
}


```
