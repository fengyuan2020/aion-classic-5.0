[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/TextEngine.dll/FUNCTIONS/scrt_dllmain_after_initialize_c_1800093a0.md)

# __scrt_dllmain_after_initialize_c

- Address: `1800093a0`
- Decompiled signature: `undefined8 __scrt_dllmain_after_initialize_c(void)`
- Binary SHA-256: `c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8.json`

## Observed callers and callees

- No callers listed.
- Callee: `_configure_narrow_argv`
- Callee: `__isa_available_init`
- Callee: `thunk_FUN_180009f98`
- Callee: `_initialize_narrow_environment`
- Callee: `__scrt_is_ucrt_dll_in_use`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_dllmain_after_initialize_c
   
   Library: Visual Studio 2017 Release */

undefined8 __scrt_dllmain_after_initialize_c(void)

{
  bool bVar1;
  undefined7 extraout_var;
  undefined8 uVar2;
  ulonglong uVar3;
  
  bVar1 = __scrt_is_ucrt_dll_in_use();
  if ((int)CONCAT71(extraout_var,bVar1) == 0) {
    uVar3 = thunk_FUN_180009f98();
    uVar3 = _configure_narrow_argv(uVar3 & 0xffffffff);
    if ((int)uVar3 != 0) {
      return uVar3 & 0xffffffffffffff00;
    }
    uVar2 = _initialize_narrow_environment();
  }
  else {
    uVar2 = __isa_available_init();
  }
  return CONCAT71((int7)((ulonglong)uVar2 >> 8),1);
}


```
