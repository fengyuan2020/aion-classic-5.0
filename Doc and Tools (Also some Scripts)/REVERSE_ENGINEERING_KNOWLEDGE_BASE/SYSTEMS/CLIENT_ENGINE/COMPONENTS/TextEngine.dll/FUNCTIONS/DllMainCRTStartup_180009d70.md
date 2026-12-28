[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/TextEngine.dll/FUNCTIONS/DllMainCRTStartup_180009d70.md)

# _DllMainCRTStartup

- Address: `180009d70`
- Decompiled signature: `undefined _DllMainCRTStartup(HINSTANCE__ * param_1, ulong param_2, void * param_3)`
- Binary SHA-256: `c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8.json`

## Observed callers and callees

- No callers listed.
- Callee: `__security_init_cookie`
- Callee: `dllmain_dispatch`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    _DllMainCRTStartup
   
   Library: Visual Studio 2017 Release */

void _DllMainCRTStartup(HINSTANCE__ *param_1,ulong param_2,void *param_3)

{
  if (param_2 == 1) {
    __security_init_cookie();
  }
  dllmain_dispatch(param_1,param_2,param_3);
  return;
}


```
