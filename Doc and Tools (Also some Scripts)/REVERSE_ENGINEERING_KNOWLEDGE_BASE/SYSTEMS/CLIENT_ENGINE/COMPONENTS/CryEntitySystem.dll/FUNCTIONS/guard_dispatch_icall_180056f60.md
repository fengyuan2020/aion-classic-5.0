[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/guard_dispatch_icall_180056f60.md)

# _guard_dispatch_icall

- Address: `180056f60`
- Decompiled signature: `undefined _guard_dispatch_icall(void)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- Caller: `FUN_180056cfc`
- Caller: `FUN_180056d38`
- Caller: `FUN_180056034`
- Caller: `FUN_18005646c`
- Caller: `dllmain_dispatch`
- Caller: `FUN_180055e64`
- Caller: `__scrt_dllmain_exception_filter`
- No callees listed.

## Ghidra pseudocode

```c

/* WARNING: This is an inlined function */

void _guard_dispatch_icall(void)

{
  code *UNRECOVERED_JUMPTABLE;
  
                    /* WARNING: Could not recover jumptable at 0x000180056f60. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}


```
