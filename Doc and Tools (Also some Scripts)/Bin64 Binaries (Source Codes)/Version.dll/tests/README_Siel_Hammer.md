[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/tests/README_Siel_Hammer.md)

# Siel Hammer: Suppress the Local Cancellation Message on Success

In the Classic 5.0 x64 client, the `SM_SIEL_HAMMER_RESULT` result (internal opcode `0x1A2`, status zero) opens `DlgItemCrushResult` and closes `DlgItemCrush`. Closing it automatically sends `CM_SIEL_HAMMER_CANCEL` (`0x152`) and calls `ResetProgress`, which emits `STR_MSG_DECOMPOSE_ITEM_CRUSH_STOP` (1404452) while the dialog progress byte at offset `0x524` is still active. This message originates in the client; it is not an `SM_SYSTEM_MESSAGE` sent by the emulator.

The `version.dll` hook marks the presentation scope for a successful result and clears that byte only when `ResetProgress` is called within that scope. The automatic cancellation packet is preserved. The Stop button continues to emit the message, and the state is restored even if an exception occurs in the dialog. The scope is thread-local.

Installation requires unique signatures in executable sections and RTTI confirmation of `DlgItemCrushResult`. The change is not installed on different client builds. This fix is exclusive to the **bin64** patch; there is no equivalent hook in bin32. The original `Game.dll` is not modified. Close and reopen the client after replacing `bin64/version.dll` with the file from the patch distribution.

Build the main project in Release/x64 with the Detours 4.0.1 dependency restored. To run the native tests:

```powershell
msbuild tests/siel_hammer_fix_checks.vcxproj /p:Configuration=Release /p:Platform=x64
& ./src/x64/HammerChecks/siel_hammer_fix_checks.exe
```

The tests exercise success, Stop, nested results, thread isolation, a UI exception, and repeated resets. Visual verification in game should include a completed dismantling operation and the Stop button during the two-second progress period.

The inventory ordering implemented by the server remains aligned with the official PCAP, but that ordering alone does not remove the client-side message.
