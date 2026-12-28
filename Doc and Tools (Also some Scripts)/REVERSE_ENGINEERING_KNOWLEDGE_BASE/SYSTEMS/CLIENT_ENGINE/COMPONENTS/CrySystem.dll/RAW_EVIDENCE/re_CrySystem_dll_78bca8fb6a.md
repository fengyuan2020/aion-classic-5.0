[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CrySystem.dll/RAW_EVIDENCE/re_CrySystem_dll_78bca8fb6a.md)

# Reverse engineering report — CrySystem.dll

- **Session:** `re-234fee50b7be498da3d7393577ed7dc7`
- **File:** `\\?\D:\GameForge\aionclassic\bin64\CrySystem.dll`
- **SHA-256:** `78bca8fb6a0067d52ffd151e3d2987bdaa534f7d7961afee1890fc56c3962224`
- **Size:** 8079136 bytes
- **Architecture:** `x86_64` (PE64=true)
- **Global entropy:** `6.3713`
- **Protected/Packed:** `true`
- **Ghidra run:** `false` (version `12.1.4`)
- **Extracted totals:** functions=0, symbols=0, strings=0, xrefs=0, structs=0, call_edges=0, decompiled_fns=0, packet_flows=0, opcodes=0

> **Packing limitation:** Binary 'CrySystem.dll' is protected/packed on disk (PE section with anomalous/obfuscated name: '   ' (entropy 6.32); PE section with anomalous/obfuscated name: 'uacpcrod' (entropy 6.23); PE section with anomalous/obfuscated name: 'rsxihxgf' (entropy 3.84); Standard section '.text' missing (indication of a packer/protector); Extremely small import table (110 bytes) for binary of 8079136 bytes (IAT possibly protected)). Ghidra Headless was automatically skipped to avoid incomplete results; provide an unpacked dump or use PCAP/CSV/Java AST correlation.

## Protection warnings and evidence
- Binary 'CrySystem.dll' shows signs of protection/packing: PE section with anomalous/obfuscated name: '   ' (entropy 6.32); PE section with anomalous/obfuscated name: 'uacpcrod' (entropy 6.23); PE section with anomalous/obfuscated name: 'rsxihxgf' (entropy 3.84); Standard section '.text' missing (indication of a packer/protector); Extremely small import table (110 bytes) for binary of 8079136 bytes (IAT possibly protected)
- For complete extraction of internal functions and opcodes, an unpacked dump or opcode table in the profile is also recommended.

## PE sections
| Section | VirtualAddr | RawSize | Entropy |
|---|---|---:|---:|
| `   ` | `0x1000` | 2895872 | 6.3222 |
| `.rsrc` | `0x2C4000` | 52736 | 4.4952 |
| `.idata  ` | `0x2D1000` | 512 | 0.8175 |
| `uacpcrod` | `0x2D2000` | 5001216 | 6.2262 |
| `rsxihxgf` | `0x797000` | 512 | 3.8405 |
| `.pdata` | `0x798000` | 99840 | 6.2656 |
| `.taggant` | `0x7B1000` | 8704 | 3.6899 |
