[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/tests/README_MultiServer.md)

# Multi-GameServer Routing Fix and Validation Test Suite (`multiserver_fix_checks`)

## 1. Overview
This document describes the `multiserver_fix.h` module integrated into the x64 `version.dll` and the automated unit-test suite `multiserver_fix_checks.cpp`.

## 2. Reverse-Engineering Findings (`Game.dll` x64)
During initialization and display of the server list (`SM_SERVER_LIST`):
1. **IP Map Creation Loop (`0x18088dc10`–`0x18088dd5e`):**
   * The client inserts entries into a `std::map<std::string, ServerEntry*>` indexed by IP (`127.0.0.1`).
   * When two servers share the same IP (for example, GS ID 2 and GS ID 3), the `jle` instruction at `0x18088dcb4` discards the second entry, retaining only the entry with the lower `serverId` (GS ID 2).
2. **Grouping and Overwrite Loop (`0x18088ddb0`–`0x18088de19`):**
   * The client iterates over the servers and looks up the IP in the map (`0x18088ddd4`).
   * Instruction `0x18088de12: mov eax, [rax + 4]` obtains the mapped ID (2).
   * Instruction `0x18088de15: mov [r15 + 8], eax` overwrites field `+8` for every server with that IP with ID 2.
3. **Server Selection in the UI (`0x180647470`):**
   * When a server is clicked, the handler executes at `0x1806474a7`:
     `mov eax, dword ptr [rdx + 8]`
     `mov dword ptr [0x1815dc4a0], eax`
   * Instead of reading the legitimate `+4` field (which contained ID 3 from the network packet), it read field `+8`, forcing `CM_PLAY` to be sent with server 2.

## 3. Runtime Binary-Patch Fix (`multiserver_fix.h`)
To provide compatibility without changing the original binaries on disk, `version.dll` injects two micro-patches directly into the `Game.dll` address space after WinLicense decryption:
1. **Patch 1 (Read the UI Selection):**
   * Relative virtual address of the read instruction: offset +2 from the `selectSig` signature.
   * Replace byte `0x08` with `0x04` (`mov eax, [rdx + 8]` -> `mov eax, [rdx + 4]`).
2. **Patch 2 (Disable the IP Map Overwrite):**
   * Unconditional branch in the aggregation loop: replace `74 0C` (`je +0x0C`) with `EB 0C` (`jmp +0x0C`).
   * This skips instruction `mov [r15 + 8], eax`.

## 4. Automated Test Suite (`multiserver_fix_checks.cpp`)
The suite performs **222 automated checks**, including:
* Strict search and matching of binary signatures with masks (`QunaFindPattern`).
* Validation of safe writes with `VirtualProtect` and `FlushInstructionCache`.
* Buffer-integrity checks against adjacent memory corruption.
* Idempotence checks (repeated calls do not corrupt state).
* Defensive checks for calls with a null pointer (`nullptr`).

### Running the Tests
To build and run the suite with Visual Studio / MSVC x64:
```cmd
cd "Doc and Tools (Also some Scripts)\Bin64 Binaries (Source Codes)\Version.dll\tests"
msbuild multiserver_fix_checks.vcxproj /p:Configuration=Release /p:Platform=x64
x64\Release\multiserver_fix_checks.exe
```
Result: **222 assertions passed with 0 errors.**
