[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/scrt_initialize_crt_180055bac.md)

# __scrt_initialize_crt

- Address: `180055bac`
- Decompiled signature: `undefined8 __scrt_initialize_crt(int param_1)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- Caller: `FUN_18005646c`
- Callee: `__isa_available_init`
- Callee: `FUN_180056f2c`
- Callee: `FUN_180056f38`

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
    DAT_180075048 = 1;
  }
  __isa_available_init();
  cVar1 = FUN_180056f2c();
  uVar2 = extraout_var;
  if (cVar1 != '\0') {
    cVar1 = FUN_180056f2c();
    if (cVar1 != '\0') {
      return CONCAT71(extraout_var_00,1);
    }
    FUN_180056f38();
    uVar2 = extraout_var_01;
  }
  return (ulonglong)uVar2 << 8;
}


```
