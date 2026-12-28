[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/TextEngine.dll/FUNCTIONS/scrt_initialize_crt_180009520.md)

# __scrt_initialize_crt

- Address: `180009520`
- Decompiled signature: `undefined8 __scrt_initialize_crt(int param_1)`
- Binary SHA-256: `c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8.json`

## Observed callers and callees

- No callers listed.
- Callee: `thunk_FUN_18000aac4`
- Callee: `thunk_FUN_18000aad0`
- Callee: `__isa_available_init`
- Callee: `thunk_FUN_18000aac4`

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
    DAT_1800121d0 = 1;
  }
  __isa_available_init();
  cVar1 = thunk_FUN_18000aac4();
  uVar2 = extraout_var;
  if (cVar1 != '\0') {
    cVar1 = thunk_FUN_18000aac4();
    if (cVar1 != '\0') {
      return CONCAT71(extraout_var_00,1);
    }
    thunk_FUN_18000aad0();
    uVar2 = extraout_var_01;
  }
  return (ulonglong)uVar2 << 8;
}


```
