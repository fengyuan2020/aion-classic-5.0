[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/Init_thread_header_180056228.md)

# _Init_thread_header

- Address: `180056228`
- Decompiled signature: `undefined _Init_thread_header(int * param_1)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- Caller: `FUN_180034360`
- Caller: `FUN_180046a00`
- Caller: `FUN_180014370`
- Caller: `FUN_180036a00`
- Caller: `FUN_180052ad0`
- Caller: `FUN_180032200`
- Caller: `FUN_180008720`
- Caller: `FUN_18000f7b0`
- Caller: `FUN_18000f190`
- Caller: `FUN_180012fe0`
- Caller: `FUN_180002c20`
- Caller: `FUN_18000b3a0`
- Caller: `FUN_18001d6c0`
- Caller: `FUN_180043a80`
- Caller: `FUN_180045890`
- Caller: `FUN_180036720`
- Caller: `FUN_18002f070`
- Caller: `FUN_180008510`
- Caller: `FUN_180051720`
- Caller: `FUN_1800043c0`
- Callee: `EnterCriticalSection`
- Callee: `_Init_thread_wait`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    _Init_thread_header
   
   Library: Visual Studio 2017 Release */

void _Init_thread_header(int *param_1)

{
  EnterCriticalSection((LPCRITICAL_SECTION)&DAT_180075080);
  do {
    if (*param_1 == 0) {
      *param_1 = -1;
LAB_18005627c:
                    /* WARNING: Could not recover jumptable at 0x000180056288. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      LeaveCriticalSection((LPCRITICAL_SECTION)&DAT_180075080);
      return;
    }
    if (*param_1 != -1) {
      *(undefined4 *)
       (*(longlong *)((longlong)ThreadLocalStoragePointer + (ulonglong)_tls_index * 8) + 4) =
           DAT_18006dc84;
      goto LAB_18005627c;
    }
    _Init_thread_wait(100);
  } while( true );
}


```
