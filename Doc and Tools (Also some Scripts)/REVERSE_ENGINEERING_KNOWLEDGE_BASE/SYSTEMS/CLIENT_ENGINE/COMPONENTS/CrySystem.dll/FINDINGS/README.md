[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/SYSTEMS/CLIENT_ENGINE/COMPONENTS/CrySystem.dll/FINDINGS/README.md)

# Findings — CrySystem.dll

- Limitation: Binary 'CrySystem.dll' shows signs of protection/packing: PE section with anomalous/obfuscated name: '   ' (entropy 6.32); PE section with anomalous/obfuscated name: 'uacpcrod' (entropy 6.23); PE section with anomalous/obfuscated name: 'rsxihxgf' (entropy 3.84); Standard section '.text' missing (indication of a packer/protector); Extremely small import table (110 bytes) for binary of 8079136 bytes (IAT possibly protected)
- Limitation: The binary is protected/packed on disk; the evidence does not establish unpacked internal behavior.
- Limitation: Ghidra was not run for this record; the evidence covers only the existing scanner.
- Limitation: For complete extraction of internal functions and opcodes, an unpacked dump or opcode table in the profile is also recommended.
