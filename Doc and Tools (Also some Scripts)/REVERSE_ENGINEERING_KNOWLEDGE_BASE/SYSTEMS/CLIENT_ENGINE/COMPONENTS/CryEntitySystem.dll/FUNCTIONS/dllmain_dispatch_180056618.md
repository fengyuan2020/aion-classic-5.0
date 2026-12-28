[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryEntitySystem.dll/FUNCTIONS/dllmain_dispatch_180056618.md)

# dllmain_dispatch

- Address: `180056618`
- Decompiled signature: `int dllmain_dispatch(HINSTANCE__ * param_1, ulong param_2, void * param_3)`
- Binary SHA-256: `a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/a65807f4160c029900363a84b6ca1ec600251040f5afd38ce3adea592272cf22.json`

## Observed callers and callees

- Caller: `entry`
- Callee: `FUN_1800012c0`
- Callee: `_guard_dispatch_icall`
- Callee: `FUN_18005641c`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    int __cdecl dllmain_dispatch(struct HINSTANCE__ * __ptr64 const,unsigned long,void * __ptr64
   const)
   
   Library: Visual Studio 2017 Release */

int __cdecl dllmain_dispatch(HINSTANCE__ *param_1,ulong param_2,void *param_3)

{
  ulonglong uVar1;
  undefined8 uVar2;
  int iVar3;
  
  if ((param_2 == 0) && (DAT_1800750cc < 1)) {
    iVar3 = 0;
  }
  else {
    if (param_2 - 1 < 2) {
      if ((PTR_180060b08 != (undefined *)0x0) &&
         (iVar3 = (*(code *)PTR__guard_dispatch_icall_18005a2f8)(), iVar3 == 0)) {
        return 0;
      }
      uVar1 = FUN_18005641c(param_1,param_2,(longlong)param_3);
      if ((int)uVar1 == 0) {
        return 0;
      }
    }
    uVar2 = FUN_1800012c0();
    iVar3 = (int)uVar2;
    if ((param_2 == 1) && (iVar3 == 0)) {
      FUN_1800012c0();
      FUN_18005641c(param_1,0,(longlong)param_3);
      if (PTR_180060b08 != (undefined *)0x0) {
        (*(code *)PTR__guard_dispatch_icall_18005a2f8)(param_1,0,param_3);
      }
    }
    if ((param_2 == 0) || (param_2 == 3)) {
      uVar1 = FUN_18005641c(param_1,param_2,(longlong)param_3);
      iVar3 = 0;
      if ((int)uVar1 != 0) {
        if (PTR_180060b08 == (undefined *)0x0) {
          iVar3 = 1;
        }
        else {
          iVar3 = (*(code *)PTR__guard_dispatch_icall_18005a2f8)(param_1,param_2,param_3);
        }
      }
    }
  }
  return iVar3;
}


```
