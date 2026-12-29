[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/README.md)

# Native bin64 Module Source Code (CryEngine / Crytek and Injectors) — Aion Classic 5.0

This directory contains the C/C++ source code for the official **Aion Classic 5.0 (Gameforge / NCSoft)** client's native 64-bit (`bin64`) modules. It includes both the reconstructed CryEngine (Crytek) suite, derived through reverse engineering, and the connection and compatibility DLL for the emulator.

---

## 1. Overview of Included Modules

The directory contains three distinct project categories:

| Module / Directory | Technology / Origin | Purpose / Architectural Role | Readiness and Usage Status |
| :--- | :--- | :--- | :--- |
| **`Version.dll`** | C++17 (MSVC v143) / Native | **Client-to-emulator connection bridge**. Bypasses official checks, WinSock hooks, No-IP, dynamic support for multiple GameServers, and custom injection. | **APPROVED AND ACTIVE IN PRODUCTION** |
| **`Game.dll`** | C++17 (MSVC v143) / REA + Ghidra | Core game-client logic (1,977 RTTI classes, ~31.8 MB in the original). | **INCOMPLETE — NEVER USE IN GAME** |
| **`CrySystem.dll`** | C++ / REA + Ghidra | Core CryEngine system (memory, console, logs, startup). | **Research / strict parity required** |
| **`Cry3DEngine.dll`** | C++ / REA + Ghidra | 3D graphics engine, scene rendering, terrain, and lighting. | **Research / strict parity required** |
| **`CryAnimation.dll`** | C++ / REA + Ghidra | Skeletal animation subsystem and model interpolation. | **Research / strict parity required** |
| **`CryEntitySystem.dll`** | C++ / REA + Ghidra | Management of dynamic entities in the game world. | **Research / strict parity required** |
| **`CryFont.dll`** | C++ / REA + Ghidra | TrueType font and multilingual glyph rendering. | **Research / strict parity required** |
| **`CryInput.dll`** | C++ / REA + Ghidra | Peripheral input (keyboard, mouse, DirectInput). | **Research / strict parity required** |
| **`CryMovie.dll`** | C++ / REA + Ghidra | In-game cutscene and cinematic sequence subsystem. | **Research / strict parity required** |
| **`CryPhysics.dll`** | C++ / REA + Ghidra | Rigid-body physics engine, collisions, and gravity. | **Research / strict parity required** |
| **`CryScriptSystem.dll`** | C++ / REA + Ghidra | Integration with CryEngine Lua scripts. | **Research / strict parity required** |
| **`CrySoundSystem.dll`** | C++ / REA + Ghidra | Audio, sound effects, and ambience subsystem (FMOD). | **Research / strict parity required** |

---

## 2. Crytek Reconstruction Methodology (REA MCP + Ghidra)

The CryEngine module sources and `Game.dll` sources were assembled and cataloged through systematic reverse engineering of official Aion Classic 5.0 x64 binaries, using:
- **Ghidra 12.1.4 (NSA Research Suite):** Decompilation of native x64 routines and identification of logical and control-flow blocks.
- **REA MCP:** Static analysis, symbol mapping, call-graph correlation, and structural semantic analysis.
- **RTTI and VTable Extractors:** Full mapping of polymorphic C++ symbols (`.?AV...@@`) and virtual dispatch tables in `.rdata`.

---

## 3. Mandatory Guideline: Strict Rule for Crytek Modules

> [!CAUTION]
> ### CRITICAL RULE FOR CRYTEK / CRYENGINE DLLS:
> 1. Reconstructed Crytek source code is for in-depth analysis, architectural research, and progressive work toward technical parity.
> 2. **A developer or automation agent MUST ONLY USE a reconstructed Crytek DLL after guaranteeing that 100% of its contents are IDENTICAL to the original, with no issues or discrepancies.**
> 3. In practical use of the official client (`<client-path>`), **KEEP THE ORIGINAL DLLS** (`bin64\CrySystem.dll`, `bin64\Cry3DEngine.dll`, etc.) until perfect equivalence has been unambiguously certified.

---

## 4. Mandatory Guideline: Critical Status of `Game.dll`

> [!WARNING]
> ### `Game.dll` IS INCOMPLETE AND MUST NEVER BE USED IN THE CLIENT:
> - The canonical official binary (`bin64\Game.dll` from the Aion Classic 5.0 client) is **31,805,208 bytes (~30.3 MB)** and contains more than 47,600 compiled native functions and 1,977 gameplay, network, AI, and UI classes.
> - Although this repository's `Game.dll` source directory contains RTTI cataloging and mapped interface scaffolding, **the internal routine implementations are NOT complete**.
> - **INVIOLABLE RULE:** A file built from this source **MUST NEVER BE USED** to replace the production or development game client's DLL **until it is 100% identical to the original across all ~31 MB of content**.
> - Do **NOT** run `Build64.bat deploy` against an operational game client. Replacing the original `Game.dll` with an incomplete build will immediately break startup and game operation.

---

## 5. Central Role of `Version.dll` (Client-to-Emulator Connection and Customs)

**`version.dll`** is the only native library developed in-house that actively runs in the official client:

1. **Connects to the Emulator and Multiple GameServers:**
   - Acts as a system proxy DLL (`version.dll`), loaded natively by the `Aion.bin` process without intrusive launchers.
   - **Bypasses official systems:** Neutralizes official Gameforge/NCSoft authentication checks, suppresses the *“No game server is available to the authorization server (6)”* error, and redirects the WinSock layer (`connect`, `inet_ntoa`, `lstrcpynA`, `gethostbyname`).
   - **Dynamic Multi-GameServer Resolution:** Collects GameServer IPs delivered in the `SM_SERVER_LIST` packet through `zzinet_ntoa` and applies spoofing in `zzlstrcpynA`, preserving the server list and avoiding interception of the initial LoginServer handshake at startup (`127.0.0.1:2106`). The public repository tracks GameForge; Remake and Battle Royale server files remain local-only.
2. **Architecture Rule for `version.dll` Changes:**
   - Design every `version.dll` change to work with each GameServer independently, ensuring that a change does not break another server.
   - If a `version.dll` change requires GameServer adjustments, this is the only authorized case for changing them together, provided the change affects strictly **connectivity and network communication, NEVER game mechanics or gameplay**.
3. **Official Hub for Customizations (“Customs”):**
   - Ultra-HD graphics support up to 4096×4096 in `crysystem`.
   - x64 stack compatibility and mitigation for Windows 11 24H2+.
   - Portuguese (`BRA`) language injection and regional country bypass.
   - Classic 5.0 gameplay fixes (Quna balance and Siel's Hammer dismantling dialog).
