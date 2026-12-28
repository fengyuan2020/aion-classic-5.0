[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/scrt_initialize_crt_180129514.md)

# __scrt_initialize_crt

- Address: `180129514`
- Decompiled signature: `undefined __scrt_initialize_crt()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- Caller: `FUN_180129a08`
- Callee: `FUN_18012b494`
- Callee: `FUN_18012b488`
- Callee: `__isa_available_init`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_initialize_crt
   
   Library: Visual Studio 2017 Release */

undefined8 __scrt_initialize_crt(int param_1)

{
  char cVar1;
  
  if (param_1 == 0) {
    DAT_18034d690 = 1;
  }
  __isa_available_init();
  cVar1 = FUN_18012b488();
  if (cVar1 != '\0') {
    cVar1 = FUN_18012b488();
    if (cVar1 != '\0') {
      return 1;
    }
    FUN_18012b494(0);
  }
  return 0;
}


```
