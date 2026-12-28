[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/Game.dll/RAW_EVIDENCE/re_Game_dll_26dc343465.md)

# Reverse engineering report — Game.dll

- **Session:** `re-7545088696214bd2b150b3bc594ae13b`
- **File:** `\\?\D:\GameForge\aionclassic\bin64\Game.dll`
- **SHA-256:** `26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`
- **Size:** 31753496 bytes
- **Architecture:** `x86_64` (PE64=true)
- **Global entropy:** `5.0910`
- **Protected/Packed:** `true`
- **Ghidra run:** `false` (version `12.1.4`)
- **Extracted totals:** functions=0, symbols=0, strings=603, xrefs=0, structs=0, call_edges=0, decompiled_fns=0, packet_flows=0, opcodes=603

> **Packing limitation:** Binary 'Game.dll' is protected/packed on disk (PE section with anomalous/obfuscated name: '   ' (entropy 4.83); PE section with anomalous/obfuscated name: 'vdzakmlo' (entropy 5.54); PE section with anomalous/obfuscated name: 'ixwinryb' (entropy 5.14); Standard section '.text' missing (indication of a packer/protector); Extremely small import table (128 bytes) for binary of 31753496 bytes (IAT possibly protected)). Ghidra Headless was automatically skipped to avoid incomplete results; provide an unpacked dump or use PCAP/CSV/Java AST correlation.

## Protection warnings and evidence
- Binary 'Game.dll' shows signs of protection/packing: PE section with anomalous/obfuscated name: '   ' (entropy 4.83); PE section with anomalous/obfuscated name: 'vdzakmlo' (entropy 5.54); PE section with anomalous/obfuscated name: 'ixwinryb' (entropy 5.14); Standard section '.text' missing (indication of a packer/protector); Extremely small import table (128 bytes) for binary of 31753496 bytes (IAT possibly protected)
- For complete extraction of internal functions and opcodes, an unpacked dump or opcode table in the profile is also recommended.

## PE sections
| Section | VirtualAddr | RawSize | Entropy |
|---|---|---:|---:|
| `   ` | `0x1000` | 24518656 | 4.8298 |
| `.rsrc` | `0x1763000` | 4608 | 4.4301 |
| `.idata  ` | `0x1765000` | 512 | 1.2149 |
| `vdzakmlo` | `0x1766000` | 6628864 | 5.5414 |
| `ixwinryb` | `0x1DB9000` | 512 | 5.1365 |
| `.pdata` | `0x1DBA000` | 571904 | 6.5706 |
| `.taggant` | `0x1E46000` | 8704 | 3.6906 |
