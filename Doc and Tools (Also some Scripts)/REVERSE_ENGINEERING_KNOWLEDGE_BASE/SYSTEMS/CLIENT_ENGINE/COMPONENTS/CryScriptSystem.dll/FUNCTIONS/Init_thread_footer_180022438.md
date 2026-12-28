[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryScriptSystem.dll/FUNCTIONS/Init_thread_footer_180022438.md)

# _Init_thread_footer

- Address: `180022438`
- Decompiled signature: `undefined _Init_thread_footer(int * param_1)`
- Binary SHA-256: `45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/45cffb70e2733c01c47d9d6b7c8a93fef125aaf26a42dedae2dd2d10473b8c59.json`

## Observed callers and callees

- Caller: `FUN_180009010`
- Callee: `EnterCriticalSection`
- Callee: `_Init_thread_notify`
- Callee: `LeaveCriticalSection`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    _Init_thread_footer
   
   Library: Visual Studio 2017 Release */

void _Init_thread_footer(int *param_1)

{
  ulonglong uVar1;
  
  EnterCriticalSection((LPCRITICAL_SECTION)&DAT_18002d380);
  uVar1 = (ulonglong)_tls_index;
  DAT_18002d080 = DAT_18002d080 + 1;
  *param_1 = DAT_18002d080;
  *(int *)(*(longlong *)((longlong)ThreadLocalStoragePointer + uVar1 * 8) + 4) = DAT_18002d080;
  LeaveCriticalSection((LPCRITICAL_SECTION)&DAT_18002d380);
  _Init_thread_notify();
  return;
}


```
