[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/scrt_initialize_crt_18009f4dc.md)

# __scrt_initialize_crt

- Address: `18009f4dc`
- Decompiled signature: `undefined8 __scrt_initialize_crt(int param_1)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- Caller: `FUN_18009f884`
- Callee: `FUN_1800a03dc`
- Callee: `FUN_1800a03e8`
- Callee: `__isa_available_init`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_initialize_crt
   
   Library: Visual Studio 2017 Release */

longlong __scrt_initialize_crt(int param_1)

{
  char cVar1;
  uint7 extraout_var;
  uint7 uVar2;
  undefined7 extraout_var_00;
  uint7 extraout_var_01;
  
  if (param_1 == 0) {
    DAT_1800c2248 = 1;
  }
  __isa_available_init();
  cVar1 = FUN_1800a03dc();
  uVar2 = extraout_var;
  if (cVar1 != '\0') {
    cVar1 = FUN_1800a03dc();
    if (cVar1 != '\0') {
      return CONCAT71(extraout_var_00,1);
    }
    FUN_1800a03e8();
    uVar2 = extraout_var_01;
  }
  return (ulonglong)uVar2 << 8;
}


```
