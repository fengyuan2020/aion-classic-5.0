[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Game.dll/README.md)

# Aion Classic 5.0 — Reconstructed Source Code (Game.dll x64)

> [!CAUTION]
> ### MANDATORY RULE: THIS DLL IS INCOMPLETE AND MUST NEVER BE USED IN THE CLIENT
> 1. **CURRENT STATUS:** The source in this repository is the result of advanced reverse engineering with **Ghidra** and **REA MCP**. Although 1,977 RTTI classes, 1,833 VTables, and export signatures have been mapped, **`Game.dll` is NOT complete** in its internal routines and operational logic.
> 2. **ABSOLUTE PROHIBITION ON DEPLOYMENT/USE:** This DLL **MUST NEVER BE USED** or placed in the operational game client (`bin64\Game.dll`) **until it is demonstrably 100% IDENTICAL to the original** (throughout its approximately 31.8 MB contents).
> 3. **OPERATIONAL CLIENT:** The official game client (`<caminho-do-cliente-aion-classic>`) must use **only the original `Game.dll`** supplied by the distributor (NCSoft / Gameforge).
> 4. The `Build64.bat deploy` command **MUST NOT** be run against the real game environment, as it can corrupt `Aion.bin` execution.

---

## 1. Architecture Overview and Source of Truth

- **Original canonical binary (sole source of truth):** `<caminho-do-cliente-aion-classic>\bin64\Game.dll`
- **Official binary size:** `31,805,208 bytes` (~30.3 MB)
- **PE header timestamp:** `2026-09-16 11:50:39 UTC` (Epoch: 1789559439)
- **Architecture:** AMD64 (native 64-bit x64)
- **Total canonical RTTI classes:** `1,977 classes` (cataloged through Ghidra/REA in `rtti_classes.txt`)
- **Total mapped VTables:** `1,833 VTables` (up to 252 virtual methods per dialog)
- **Functions registered in .pdata:** `47,623 functions` native machine functions
- **C++ standard:** Native C++17 (`/std:c++17 /GR /EHsc /MD /O2`)
- **Canonical PE exports:**
  1. `CreateGameInstance` (Ordinal 1, RVA `0x00757E30`) — entry point called by `CrySystem.dll` / `Aion.bin` to instantiate the `IGame` interface.
  2. `CryModuleGetMemoryInfo` (Ordinal 2, RVA `0x0085BC60`) — CryEngine subsystem memory-allocation report.
- **Research status:** Structural mapping of classes and interfaces completed; implementation of low-level routines in progress. **Not approved for real execution.**

---

## 2. Fundamental Principle: Strict Parity and Zero Mock Data

The research project for Aion Classic 5.0 `Game.dll` aims for full fidelity to the canonical systems:

1. **Network (GameServer & LoginServer):** Direct TCP socket connections to GameServer (`Port 7777`) and LoginServer (`Port 2106`). Real packets include `0x0000 S_VERSION_CHECK`, `0x0001 S_STATUS`, `0x000E S_PUT_NPC`, `0x001A S_LOAD_INVENTORY`, `0x0021 S_USE_SKILL`, `0x0036 S_ATTACK`, `0x0037 S_MOVE_NEW`, etc., with stream encryption (Blowfish/XOR).
2. **Local client files:** Direct reads of compiled tables in `Data/` (`.pak`), mesh files, and 3D navigation maps in `Data/Strings/` and `Data/Mesh/` (`.path` sectors).

> **Integrity warning:** The historical report warns that running an experimental `Game.dll` without 100% parity with the original 31.8 MB binary will cause CryEngine allocation failures, CryMemoryManager crashes, and protocol disconnects.

---

## 3. Reverse Engineering Methodology (Ghidra & REA MCP)

The source structure was obtained through a systematic static and dynamic analysis pipeline:

### Tools used

1. **REA MCP + Ghidra 12.1.4 (NSA Research Suite):** Static x64 decompilation, function-call analysis, recovery of 1,833 VTables, and dispatch control flow.
2. **MSVC Dumpbin & PE Parser:** Mapping of the PE header, section table (`IMAGE_SECTION_HEADER`), export table (`IMAGE_EXPORT_DIRECTORY`), and dynamic dependencies.
3. **RTTI Type Descriptor Extractor:** Direct extraction of all 1,977 polymorphic C++ symbols (`.?AV...@@` and `.?AU...@@`) present in the original binary's `.rdata` section.
4. **Network traffic captures (PCAP/Wire Opcodes):** Analysis of actual Classic 5.0 packets cataloged in `Doc and Tools (Also some Scripts)\Wireshark - Oficial Classic 5.0\`.

---

## 4. Source Directory Structure

```text
Game.dll/
|-- core/                  # GameGlobals, GameLog, Game (IGame), DllMain
|-- exports/               # PE exports: CreateGameInstance, CryModuleGetMemoryInfo
|-- framework/             # CryEngine interfaces: ISystem, IGame, ILog, IConsole, IRenderer, etc.
|-- net/                   # Official protocol, routers (ClientToServerRouter, etc.)
|-- ai/                    # Canonical state machines, AIObject, AIToyPet, creature flocks
|-- tables/                # 453 official Classic 5.0 data tables and TableLib engine
|-- path/                  # 3D navigation, CPathFileReader, simple and complex sectors
|-- game/                  # Player, Items, Quests, Combat, Skills, Inventory, BattlePass
|-- ui/                    # 538 Dlg* dialogs, Addon* widgets, and CEF subsystem
|-- resources/             # Win32 version information and resources (.rc)
|-- Build64.bat            # Build script for an MSVC 2022 x64 laboratory environment
|-- Game.def               # Canonical PE export definition
|-- ROADMAP.md             # Full reconstruction roadmap
|-- rtti_classes.txt       # Complete list of 1,977 canonical classes extracted from the binary
|-- CONTEXT.md             # In-depth technical and architectural guide
\-- README.md              # This document
```

---

## 5. Compilation (Laboratory and Research Only)

> [!WARNING]
> **A local build produces an incomplete experimental DLL. Do not use it to play or in the main client.**

### Prerequisites

- **Compiler:** Microsoft Visual Studio 2022 (MSVC v143 x64).

### Build command

Open Command Prompt or PowerShell in the source directory and run:

```bat
Build64.bat
```

The script builds the modules in laboratory mode into the local `Release64\` directory.
