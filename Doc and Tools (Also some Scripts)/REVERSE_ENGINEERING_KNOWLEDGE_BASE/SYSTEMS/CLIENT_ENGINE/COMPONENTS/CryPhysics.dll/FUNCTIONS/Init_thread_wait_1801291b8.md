[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryPhysics.dll/FUNCTIONS/Init_thread_wait_1801291b8.md)

# _Init_thread_wait

- Address: `1801291b8`
- Decompiled signature: `undefined _Init_thread_wait()`
- Binary SHA-256: `e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/e53062aa39caedf01297dfb67f87980288186f8601ac65aee4a6a513d8f934d0.json`

## Observed callers and callees

- Caller: `_Init_thread_header`
- Callee: `WaitForSingleObjectEx`
- Callee: `LeaveCriticalSection`

## Ghidra pseudocode

```c

/* WARNING: Switch with 1 destination removed at 0x0001801291f6 */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */
/* Library Function - Single Match
    _Init_thread_wait
   
   Library: Visual Studio 2017 Release */

void _Init_thread_wait(DWORD param_1)

{
  byte bVar1;
  
  if (DAT_18034d660 != (HANDLE)0x0) {
    LeaveCriticalSection((LPCRITICAL_SECTION)&DAT_18034d630);
    WaitForSingleObjectEx(DAT_18034d660,param_1,0);
                    /* WARNING: Could not recover jumptable at 0x000180129228. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    EnterCriticalSection((LPCRITICAL_SECTION)&DAT_18034d630);
    return;
  }
  bVar1 = (byte)DAT_18013e7e8 & 0x3f;
                    /* WARNING: Could not recover jumptable at 0x00018012b4b0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)((DAT_18013e7e8 ^ _DAT_18034d668) >> bVar1 |
            (DAT_18013e7e8 ^ _DAT_18034d668) << 0x40 - bVar1))
            (&DAT_18034d658,&DAT_18034d630,param_1);
  return;
}


```
