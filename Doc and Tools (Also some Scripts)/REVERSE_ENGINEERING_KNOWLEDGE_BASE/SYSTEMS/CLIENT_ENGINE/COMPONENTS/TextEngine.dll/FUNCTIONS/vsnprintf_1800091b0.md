[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/TextEngine.dll/FUNCTIONS/vsnprintf_1800091b0.md)

# vsnprintf

- Address: `1800091b0`
- Decompiled signature: `int vsnprintf(char * _DstBuf, size_t _MaxCount, char * _Format, va_list _ArgList)`
- Binary SHA-256: `c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/c967552a52992dc6a44e51bf1ce79365add151b7e237e5ddc8ca1fb43858abf8.json`

## Observed callers and callees

- No callers listed.
- Callee: `thunk_FUN_180009110`
- Callee: `__stdio_common_vswprintf`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    vsnprintf
   
   Library: Visual Studio 2019 Release */

int __cdecl vsnprintf(char *_DstBuf,size_t _MaxCount,char *_Format,va_list _ArgList)

{
  int iVar1;
  ulonglong *puVar2;
  
  puVar2 = (ulonglong *)thunk_FUN_180009110();
  iVar1 = __stdio_common_vswprintf(*puVar2 | 1,_DstBuf,_MaxCount,_Format,0,_ArgList);
  if (iVar1 < 0) {
    iVar1 = -1;
  }
  return iVar1;
}


```
