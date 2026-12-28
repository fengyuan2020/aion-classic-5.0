[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/scrt_dllmain_uninitialize_c_18009f498.md)

# __scrt_dllmain_uninitialize_c

- Address: `18009f498`
- Decompiled signature: `undefined __scrt_dllmain_uninitialize_c(void)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- Caller: `FUN_18009f9a0`
- Callee: `__scrt_is_ucrt_dll_in_use`
- Callee: `_execute_onexit_table`
- Callee: `FUN_1800a03f0`
- Callee: `_cexit`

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
    _execute_onexit_table(&DAT_1800c2250);
    return;
  }
  uVar2 = FUN_1800a03f0();
  if ((int)uVar2 == 0) {
    _cexit();
  }
  return;
}


```
