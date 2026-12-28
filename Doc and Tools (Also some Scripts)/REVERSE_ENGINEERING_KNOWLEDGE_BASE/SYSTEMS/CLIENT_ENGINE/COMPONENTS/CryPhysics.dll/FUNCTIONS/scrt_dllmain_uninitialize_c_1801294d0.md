[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/scrt_dllmain_uninitialize_c_1801294d0.md)

# __scrt_dllmain_uninitialize_c

- Address: `1801294d0`
- Decompiled signature: `undefined __scrt_dllmain_uninitialize_c()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- Caller: `FUN_180129b24`
- Callee: `__scrt_is_ucrt_dll_in_use`
- Callee: `FUN_18012b49c`
- Callee: `_execute_onexit_table`
- Callee: `_cexit`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_dllmain_uninitialize_c
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

void __scrt_dllmain_uninitialize_c(void)

{
  int iVar1;
  
  iVar1 = __scrt_is_ucrt_dll_in_use();
  if (iVar1 != 0) {
    _execute_onexit_table(&DAT_18034d698);
    return;
  }
  iVar1 = FUN_18012b49c();
  if (iVar1 == 0) {
    _cexit();
  }
  return;
}


```
