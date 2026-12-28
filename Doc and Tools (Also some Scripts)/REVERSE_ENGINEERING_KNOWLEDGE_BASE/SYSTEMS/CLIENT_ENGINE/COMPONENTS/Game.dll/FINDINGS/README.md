[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/Game.dll/FINDINGS/README.md)

# Findings — Game.dll

- Limitation: Binary 'Game.dll' shows signs of protection/packing: PE section with anomalous/obfuscated name: '   ' (entropy 4.83); PE section with anomalous/obfuscated name: 'vdzakmlo' (entropy 5.54); PE section with anomalous/obfuscated name: 'ixwinryb' (entropy 5.14); Standard section '.text' missing (indication of a packer/protector); Extremely small import table (128 bytes) for binary of 31753496 bytes (IAT possibly protected)
- Limitation: The binary is protected/packed on disk; the evidence does not establish unpacked internal behavior.
- Limitation: Ghidra was not run for this record; the evidence covers only the existing scanner.
- Limitation: For complete extraction of internal functions and opcodes, an unpacked dump or opcode table in the profile is also recommended.
