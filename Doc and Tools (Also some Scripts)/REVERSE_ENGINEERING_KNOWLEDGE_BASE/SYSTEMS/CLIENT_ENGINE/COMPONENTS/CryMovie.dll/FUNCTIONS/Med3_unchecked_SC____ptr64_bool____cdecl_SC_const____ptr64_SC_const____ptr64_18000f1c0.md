[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/Med3_unchecked_SC____ptr64_bool____cdecl_SC_const____ptr64_SC_const____ptr64_18000f1c0.md)

# _Med3_unchecked<SC*___ptr64,bool_(__cdecl*)(SC_const&___ptr64,SC_const&___ptr64)>

- Address: `18000f1c0`
- Decompiled signature: `void _Med3_unchecked<SC*___ptr64,bool_(__cdecl*)(SC_const&___ptr64,SC_const&___ptr64)>(SC * param_1, SC * param_2, SC * param_3, _func_bool_SC_ptr_SC_ptr * param_4)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- Caller: `FUN_1800275a0`
- Callee: `FUN_180039040`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    void __cdecl std::_Med3_unchecked<struct SC * __ptr64,bool (__cdecl*)(struct SC const &
   __ptr64,struct SC const & __ptr64)>(struct SC * __ptr64,struct SC * __ptr64,struct SC *
   __ptr64,bool (__cdecl*)(struct SC const & __ptr64,struct SC const & __ptr64))
   
   Library: Visual Studio 2019 Release */

void __cdecl
std::_Med3_unchecked<SC*___ptr64,bool_(__cdecl*)(SC_const&___ptr64,SC_const&___ptr64)>
          (SC *param_1,SC *param_2,SC *param_3,_func_bool_SC_ptr_SC_ptr *param_4)

{
  bool bVar1;
  
  bVar1 = (*param_4)(param_2,param_1);
  if (bVar1) {
    FUN_180039040((undefined4 *)param_2,(undefined4 *)param_1);
  }
  bVar1 = (*param_4)(param_3,param_2);
  if (bVar1) {
    FUN_180039040((undefined4 *)param_3,(undefined4 *)param_2);
    bVar1 = (*param_4)(param_2,param_1);
    if (bVar1) {
      FUN_180039040((undefined4 *)param_2,(undefined4 *)param_1);
    }
  }
  return;
}


```
