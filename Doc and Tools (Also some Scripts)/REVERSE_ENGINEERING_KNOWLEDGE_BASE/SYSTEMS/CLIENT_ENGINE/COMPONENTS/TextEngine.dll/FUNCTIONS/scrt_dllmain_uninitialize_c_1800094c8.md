[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/TextEngine.dll/FUNCTIONS/scrt_dllmain_uninitialize_c_1800094c8.md)

# __scrt_dllmain_uninitialize_c

- Address: `1800094c8`
- Decompiled signature: `undefined __scrt_dllmain_uninitialize_c(void)`
- Binary SHA-256: `c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8.json`

## Observed callers and callees

- No callers listed.
- Callee: `thunk_FUN_18000aad8`
- Callee: `_cexit`
- Callee: `_execute_onexit_table`
- Callee: `__scrt_is_ucrt_dll_in_use`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_dllmain_uninitialize_c
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

void __scrt_dllmain_uninitialize_c(void)

{
  bool bVar1;
  undefined7 extraout_var;
  undefined8 uVar2;
  
  bVar1 = __scrt_is_ucrt_dll_in_use();
  if ((int)CONCAT71(extraout_var,bVar1) != 0) {
    _execute_onexit_table(&DAT_1800121d8);
    return;
  }
  uVar2 = thunk_FUN_18000aad8();
  if ((int)uVar2 == 0) {
    _cexit();
  }
  return;
}


```
