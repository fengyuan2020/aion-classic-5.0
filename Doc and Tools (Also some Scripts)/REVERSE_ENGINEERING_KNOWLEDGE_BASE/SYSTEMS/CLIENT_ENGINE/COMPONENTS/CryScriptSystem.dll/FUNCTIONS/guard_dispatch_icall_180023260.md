[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryScriptSystem.dll/FUNCTIONS/guard_dispatch_icall_180023260.md)

# _guard_dispatch_icall

- Address: `180023260`
- Decompiled signature: `undefined _guard_dispatch_icall(void)`
- Binary SHA-256: `45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59.json`

## Observed callers and callees

- Caller: `FUN_180022638`
- Caller: `FUN_1800220d4`
- Caller: `FUN_180022f04`
- Caller: `FUN_1800222a4`
- Caller: `dllmain_dispatch`
- Caller: `__scrt_dllmain_exception_filter`
- Caller: `FUN_180022ec8`
- No callees listed.

## Ghidra pseudocode

```c

/* WARNING: This is an inlined function */

void _guard_dispatch_icall(void)

{
  code *UNRECOVERED_JUMPTABLE;
  
                    /* WARNING: Could not recover jumptable at 0x000180023260. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}


```
