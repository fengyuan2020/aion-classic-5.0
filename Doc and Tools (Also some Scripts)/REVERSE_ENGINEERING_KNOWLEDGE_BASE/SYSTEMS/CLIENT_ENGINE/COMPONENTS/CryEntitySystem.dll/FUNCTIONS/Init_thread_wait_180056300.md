[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/Init_thread_wait_180056300.md)

# _Init_thread_wait

- Address: `180056300`
- Decompiled signature: `undefined _Init_thread_wait(DWORD param_1)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- Caller: `_Init_thread_header`
- Callee: `LeaveCriticalSection`
- Callee: `WaitForSingleObjectEx`

## Ghidra pseudocode

```c

/* WARNING: Switch with 1 destination removed at 0x00018005633e */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    _Init_thread_wait
   
   Library: Visual Studio 2017 Release */

void _Init_thread_wait(DWORD param_1)

{
  byte bVar1;
  
  if (DAT_1800750b0 != (HANDLE)0x0) {
    LeaveCriticalSection((LPCRITICAL_SECTION)&DAT_180075080);
    WaitForSingleObjectEx(DAT_1800750b0,param_1,0);
                    /* WARNING: Could not recover jumptable at 0x000180056370. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    EnterCriticalSection((LPCRITICAL_SECTION)&DAT_180075080);
    return;
  }
  bVar1 = (byte)DAT_18006dcb0 & 0x3f;
                    /* WARNING: Could not recover jumptable at 0x000180056f60. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)((DAT_18006dcb0 ^ _DAT_1800750b8) >> bVar1 |
            (DAT_18006dcb0 ^ _DAT_1800750b8) << 0x40 - bVar1))
            (&DAT_1800750a8,&DAT_180075080,param_1);
  return;
}


```
