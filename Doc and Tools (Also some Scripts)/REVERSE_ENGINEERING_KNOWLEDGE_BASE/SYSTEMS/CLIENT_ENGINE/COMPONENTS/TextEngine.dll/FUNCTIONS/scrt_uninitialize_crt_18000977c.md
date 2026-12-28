[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/TextEngine.dll/FUNCTIONS/scrt_uninitialize_crt_18000977c.md)

# __scrt_uninitialize_crt

- Address: `18000977c`
- Decompiled signature: `undefined1 __scrt_uninitialize_crt(undefined8 param_1, char param_2)`
- Binary SHA-256: `c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8.json`

## Observed callers and callees

- No callers listed.
- Callee: `thunk_FUN_18000aad0`
- Callee: `thunk_FUN_18000aad0`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    __scrt_uninitialize_crt
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release */

undefined1 __scrt_uninitialize_crt(undefined8 param_1,char param_2)

{
  if ((DAT_1800121d0 == '\0') || (param_2 == '\0')) {
    thunk_FUN_18000aad0();
    thunk_FUN_18000aad0();
  }
  return 1;
}


```
