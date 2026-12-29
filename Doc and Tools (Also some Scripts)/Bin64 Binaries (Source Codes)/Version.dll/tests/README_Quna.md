[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/tests/README_Quna.md)

# Quna: Balance Displayed by the Client

In the Classic 5.0 x64 client, every Quna balance field (inventory, “Funds owned” in Quna Market, Auction House purchases, and Wardrobe expansion) displays the sum of two 64-bit globals in `Game.dll`: Quna and free Quna (RVAs `0x15E3A40` and `0x15E3A48` in this build). Both initialize to `-1`, so the field displays “-”. Only the NCSoft STS XML response parser (port 6600) writes to them, and the emulator client does not connect to STS (`-noweb -nowebshop`).

The emulator sends the account balance in S 0x11B `[H code][Q balance]`, at login and whenever it changes. The `version.dll` hook enters the function that receives each already-decrypted server packet (`[H raw opcode][C][H checksum][payload]`). When the raw opcode is `0x10B` (S 0x11B) and the checksum is valid, it writes the balance to the Quna global and `0` to the free Quna global. The packet then continues to the client unchanged.

Installation searches for two unique signatures in executable sections: the packet-delivery call in the receive loop, and the function that writes the balance in the Quna Market header (which provides the global addresses). The change is not installed on different client builds. It exists only in **bin64**. The original `Game.dll` is not modified.

Native tests:

```powershell
msbuild tests/quna_fix_checks.vcxproj /p:Configuration=Release /p:Platform=x64
& ./src/x64/QunaChecks/quna_fix_checks.exe
```

They cover the official 0x11B packet (balance 438), the emulator login packet, other opcodes, an invalid checksum, a short payload, a negative balance, and a client without the globals.
