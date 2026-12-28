[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryScriptSystem.dll/FUNCTIONS/scrt_initialize_crt_180021d78.md)

# __scrt_initialize_crt

- Address: `180021d78`
- Decompiled signature: `undefined8 __scrt_initialize_crt(int param_1)`
- Binary SHA-256: `45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59.json`

## Observed callers and callees

- Caller: `FUN_180022638`
- Callee: `__isa_available_init`
- Callee: `FUN_180023234`
- Callee: `FUN_180023240`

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
    DAT_18002d348 = 1;
  }
  __isa_available_init();
  cVar1 = FUN_180023234();
  uVar2 = extraout_var;
  if (cVar1 != '\0') {
    cVar1 = FUN_180023234();
    if (cVar1 != '\0') {
      return CONCAT71(extraout_var_00,1);
    }
    FUN_180023240();
    uVar2 = extraout_var_01;
  }
  return (ulonglong)uVar2 << 8;
}


```
