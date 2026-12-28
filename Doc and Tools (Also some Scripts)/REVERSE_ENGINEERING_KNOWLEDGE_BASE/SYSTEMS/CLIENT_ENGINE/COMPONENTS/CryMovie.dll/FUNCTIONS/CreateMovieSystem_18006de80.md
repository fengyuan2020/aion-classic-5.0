[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CryMovie.dll/FUNCTIONS/CreateMovieSystem_18006de80.md)

# CreateMovieSystem

- Address: `18006de80`
- Decompiled signature: `undefined CreateMovieSystem(longlong * param_1)`
- Binary SHA-256: `696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2`
- Evidence (recorded path): `Ferramentas e Documentos/REVERSE_ENGINEERING_KNOWLEDGE_BASE/GHIDRA/EXPORTS/696fec26b8571e6f30aa950dc4907d703decbd8404136dc1f499259fd68f00d2.json`

## Observed callers and callees

- No callers listed.
- Callee: `FUN_180088490`

## Ghidra pseudocode

```c

void CreateMovieSystem(longlong *param_1)

{
  undefined8 *puVar1;
  
                    /* 0x6de80  1  CreateMovieSystem */
  DAT_1800be000 = DAT_1800be000 + 0xd8;
  DAT_1800be010 = DAT_1800be010 + 1;
  puVar1 = (undefined8 *)(*DAT_1800be020)(0xd8);
  if (puVar1 != (undefined8 *)0x0) {
    FUN_180088490(puVar1,param_1);
    return;
  }
  return;
}


```
