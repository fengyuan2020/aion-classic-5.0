[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/snwprintf_s_18009b1e0.md)

# _snwprintf_s

- Address: `18009b1e0`
- Decompiled signature: `int _snwprintf_s(wchar_t * _DstBuf, size_t _SizeInWords, size_t _MaxCount, wchar_t * _Format, ...)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- Caller: `FUN_18009a650`
- Caller: `FUN_18009aaf0`
- Caller: `FUN_18009a970`
- Caller: `FUN_18009a2d0`
- Callee: `__stdio_common_vsnprintf_s`
- Callee: `FUN_180064200`

## Ghidra pseudocode

```c

/* Library Function - Single Match
    _snwprintf_s
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

int __cdecl _snwprintf_s(wchar_t *_DstBuf,size_t _SizeInWords,size_t _MaxCount,wchar_t *_Format,...)

{
  int iVar1;
  undefined8 *puVar2;
  
  puVar2 = (undefined8 *)FUN_180064200();
  iVar1 = __stdio_common_vsnprintf_s
                    (*puVar2,_DstBuf,_SizeInWords,_MaxCount,_Format,0,&stack0x00000028);
  if (iVar1 < 0) {
    iVar1 = -1;
  }
  return iVar1;
}


```
