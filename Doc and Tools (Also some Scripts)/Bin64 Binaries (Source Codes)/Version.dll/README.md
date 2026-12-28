[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/README.md)

# Aion-Version-Dll — Standalone Emulator Connection Module and Customization Hub (x64 & x86)

Native DLL (`version.dll`) developed as a system proxy DLL for the **Aion Classic 5.0 (Gameforge / official)** client.

> [!NOTE]
> The implementation descriptions, reverse-engineering conclusions, and reported results below are historical records. This document alone does not establish their current status.

> [!IMPORTANT]
> ### FUNDAMENTAL ARCHITECTURAL ROLE
> 1. **Client-emulator and multi-GameServer connection:** `version.dll` is the sole component responsible for connecting the official client to the emulator. It bypasses the official validation and authentication systems (NCSoft / Gameforge) and directs all client network connections to the local/private emulator (`127.0.0.1:2106`, `127.0.0.1:7777`, `7778`, `7779`).
> 2. **Approved customization hub:** `version.dll` is the designated modular and safe architectural component for custom features and client adjustments without modifying the original CryEngine binaries.
> 3. **Complete independence:** It operates 100% autonomously and independently, without external service libraries or WebSocket infrastructure.
> 4. **Isolation and multi-GameServer compatibility:** Every `version.dll` change must be designed for operation with each GameServer independently (`game-server-gameforge`, `game-server-remake`, `game-server-battleroyale`), ensuring that a change does not break other servers.

---

## Features and Functionality

### 1. Official No-IP Connection and Server Validation Bypass

* Allows the official client to connect to local (`127.0.0.1`) or private servers without authorization errors (`No game server is available to the authorization server (6)`).
* **Network hooks (WinSock):**
  * `zzinet_ntoa`: records candidate IP addresses received in the server list (`SM_SERVER_LIST`) in the thread-safe dynamic `s_candidateIps` pool.
  * `zzlstrcpynA`: dynamically replaces the IP with `"70.5.0.18"` during internal client validation in `game.dll`, maintaining the flow without changing `hosts` files.
  * **Multiple GameServer preservation:** The `s_candidateIps` candidate pool is not cleared prematurely inside `zzlstrcpynA`, allowing all three GameServers (GameForge, Remake, and BattleRoyale) to be validated simultaneously.
  * **LoginServer boot protection:** `IsCandidateGameServerIp` is conditioned on the presence of candidates already deserialized from `SM_SERVER_LIST` (`s_candidateIpCount > 0`), preventing the client's startup argument (`-ip:127.0.0.1`) from being intercepted during boot and avoiding the *"Não tem servidor de autenticação disponível"* error.
  * `zzconnect`: connects directly to the requested IP and port, intercepting ports 80/443 for redirection to the local webshop (`127.0.0.1:8080`) and resetting the candidate pool when connecting to the world.
  * `zzgethostbyname`: redirects official domains (`plaync`, `ncsoft`, `gameforge`) to `127.0.0.1`.

### 2. High-Resolution Graphics Unlock (4096×4096)

* Removes default `crysystem` resolution limits (1920×1200 and 2560×1600), enabling all graphics options (shadows, water, effects) at Ultrawide and 4K resolutions.
* `shader_fix`: fixes flickering and rendering artifacts on NVIDIA and AMD cards under DirectX 9 / DXVK.

### 3. Windows 10/11 Stability and Compatibility (x64)

* **64-bit stack and VEH fix:** Stabilizes execution of the 64-bit binary (`Aion.bin`) under Themida protection on Windows 11 (24H2+) using hooks in `CloseHandle`, `RtlAddVectoredExceptionHandler`, `CreateFileA`, and `LoadLibraryA`. `Install64BitStackFix()` is applied in a separate second Detours transaction, keeping the assembly stub `asmfix64::zzLoadLibraryA` in the outer layer (aligning `RSP` before chaining to `version.cpp`'s `zzLoadLibraryA` without a collision in the same transaction).
* **High-performance CPU affinity (32+ threads):** Safely limits the affinity mask on processors with 32 or more logical cores to prevent known legacy CryEngine freezes.

### 4. Dynamic Language Injection (PT-BR) and Region Bypass

* Dynamically scans all committed PE-section memory subregions using iterative `VirtualQuery` in loaded modules (`Aion.bin` after unpacking, `CrySystem.dll`, `XRenderD3D9.dll`, `CryFont.dll`, `CryMovie.dll`, `CrySoundSystem.dll`, `Game.dll`, etc.) and synchronously injects `BRA` language support on load via `LoadLibraryA/W/Ex`.
* Bypasses 32-bit and 64-bit country checks (`3B C1 0F 85 ... 83 FB FF 0F 84` and `3B C1 0F 85 ... 41 83 FE FF 0F 84`) and suppresses country-block dialogs (`"unavailable in your country"`).
* Normalizes command-line arguments (`-lang:BRA`, `-cc:2`, `-classic`, `-probability`, etc.).

### 5. Client 5.0 Gameplay Fixes (Approved Customizations)

* **Quna Balance Fix & Early GSID Detection (`quna_fix.h`):** Intercepts Quna balance packets received from the emulator and detects `GSID` early in `SM_VERSION_CHECK` (`wire 0x0010`) to enable server-specific rules on the character creation screen.
* **Siel Hammer Fix (`siel_hammer_fix.h`):** Prevents freezing of the disassembly dialog and cancellation of item-breaking progress (`DlgItemCrushResult`).
* **Anti-abuse HWID telemetry (`hwid_collector.h`):** Sends hardware identifiers (MAC, volume serial number, MachineGuid) to `HardwareTelemetryServer` (`LoginServer:2107`) to support the daily automatic account creation limit.
* **Global FreeFly (`g_freefly = 1`):** Enables unrestricted flight alongside server-side authorization on all three GameServers.
* **Unified AION Look Static-Data Shop (`battle-royale/shop/aionlook_shop_fix.h`):** Replaces the external web catalog with the unified five-tab static catalog (`Skins`, `Stigmas`, `Candies`, `Pets`, `Foods & Scrolls`) loaded exclusively from `/data/static_data/aion_look_shop/`, with deterministic 12-hour rotation in `America/Sao_Paulo` and dynamic three-month Daeva Pass exclusivity via `SM_AIONLOOK_SHOP_LIST` (`0x1E2`). It immediately hides `HOME`, `AION Shop`, `+` (buy Quna), and `Bulk Purchase` on opening (`OnShow` + `UpdateTopBarLayout`) on all servers (`Class/Faction Change` hidden only in Battle Royale). It enables **Modify Appearance** and **Change Gender** on any map (Sanctum/Pandaemonium check patched at `0x31493C`), displays a live full-text 12-hour rotation countdown (`AionLookTile1/2::SetItem` + `PurchasePopup::SetItem` + one-second UI thread ticker), and includes 300 ms deduplication in `NP_Purchase`.
* **Standard-only Daeva Pass synchronization (`battle-royale/sync/daevapass_sync.h`):** Intercepts `SM_DAEVAPASS_SYNC` (`0x1E5` / wire `0x27D`), dynamically updates the in-memory `BattlePassSeason`, `BattlePassReward` (unconditionally clearing Premium/Unlock slots), `ScheduledMissionEvent`, and `ScheduledMissionAction` tables with localized ENG/BRA text from the 12 monthly seasons in `/data/static_data/battle_pass/`, and recursively walks the `DlgBattlePass` widget tree (`UIWidget::GetChildren` vtable `+0x2F8`) in `DlgBattlePass::Refresh` to hide and disable every Premium/monetization element (`btn_open_advanced`, `STR_DEVAPASS_DIALOG_UNLOCK_ACTIVATION`, `reward_list_p`, `buy_level_popup_btn`, `buy_personalpass_popup_btn`, `bp_charge`, `end_buypass_*`, `bp_tab_2..6`, and purchase popups) on all three GameServers.
* **Template and L10n synchronization (`battle-royale/sync/br_template_sync.h`):** Applies item/NPC names matching the client language (`-lang:ENG` / `-lang:BRA`) on all servers, restricts the Lv1 minimum-level override to Battle Royale, and synchronizes `BrApplyServerCapabilities(flags)` before `BrOnServerActivated()` with immediate `BrApplyChatInputLock`.
* **Official volumetric black smoke gas (`battle-royale/hud/br_black_smoke_tex.h` + `battleroyale_hud.h`):** Extracts the official `deva_fountainwave01a.dds` texture on demand (once per D3D9 device cycle, <200 KB read, no extra DLLs and no loose files on disk) directly from `Objects/npc/event_object/deva/deva_Textures.pak` (`A_E_Start01a.cgf`, `shiftspeedY = -0.20`), decodes DXT1 in memory, and renders the Battle Royale gas with five scaled concentric fronts, three horizontal canopies over the gas-covered zone, four camera-anchored 3D capsules (keeping an inner `7.5m` radius clear for legible combat), viewport vignette/swirls, and map `M`/`N` shading.
* **Global UI/HUD cleanup, gap-free reflow, and packet suppression (`battle-royale/hud/br_ui_cleanup.h`, `battle-royale/hud/aion_today_fix.h`, `battle-royale/hud/battleroyale_hud.h`, `battle-royale/restrictions/br_packet_suppress.h`):**
  * **Global (all three GameServers):** removes `AION Today` (`0x17F` + `NavigateUrl` blocking), `Use Level` (`0x17E`), `Change Channel` (`0x0EB`), `AION Shop` (`0x107`/`0x090`/`0x088`, `btn_web_shop`, `menu_quna`, `default_quna`, `item_shop`), and the `+` buy-Quna button (`DlgInventory`, `DlgAionLook`, `DlgBattlePass`); dynamically reorganizes the lower-right icons (`DlgGameMenuBookmark::UpdateButtons`) and Game Menu sections (`DlgGameMenu::RebuildButtons`) without gaps; explicitly restores `VISIBLE` + `ENABLED` on `default_exchange` and `default_highcraft` in GameForge/Remake (avoiding a grayed-out post-BR state historically validated with Ghidra at `0x180321dd0`); and suppresses the corresponding `CM_*` packets (`0x0146`, `0x0147`, `0x01B0`, `0x018C`, `0x018D`, `0x0192`).
  * **Battle Royale only (`GSID == 3`):** Hides and disables the **Bard** class (`class_14`) in `harp_fix.h`; restricts the lower-right HUD to **Daeva Pass**, **Aion Look**, and **Game Menu** while keeping `default_exchange` and `default_highcraft` strictly hidden in BR; keeps **Daeva Pass** active in the compact Game Menu; hides **Extra Cube** (`inv_to_coin` + `DlgInventoryCoin`) and the **Account Information** tab (`tabbtn_account_info`); unlocks chat typing and sending (`dlg`, `chat_input`, `chat_whisper`, `chat_emotion`, `chat_ime`) strictly for `isStaff = true` accounts while keeping it blocked for regular players; renders a transparent BR queue panel with integrated **Ping/Online** using the native TrueType font registered by `CryFont.dll` via a D3D9 texture cached in `CUIGraphic::Begin2D` (Z-order strictly **below** all windows and tooltips); and suppresses all `CM_*` packets removed from the BR server.

### 6. Dual Mode and WebPort Interoperability (`-webPort`)

* **Automatic mode detection:** The `GetCommandLineA/W` hook detects the `-webPort` flag and exposes the exported `IsWebPortClient()` function (ordinal 17).
* **Offscreen graphics redirection:** Intercepts `CreateWindowExA/W`, `ShowWindow`, and `SetWindowPos` to force coordinates `-32000, -32000` and the `SW_HIDE` style, enabling headless capture without an on-screen window.
* **Shared host process preservation:** Intercepts clean-exit calls (`ExitProcess(0)` and `TerminateProcess(0)`) originating from web logout or network timeout, ending the calling thread (`ExitThread(0)`) without terminating the `Aion.bin` host process. Abnormal failures (code != 0) are passed to the operating system.
* **Safe administrative shutdown:** Exports `RequestHostShutdown(UINT uExitCode)` (ordinal 18) for graceful shutdown via Node.js orchestrator RPC calls.
* **Windows desktop mode preservation:** Without `-webPort`, the client operates normally in windowed/full-screen mode with conventional shutdown.

---

## Mandatory Validation with Official Evidence (Ghidra & Wireshark)

> [!CAUTION]
> Every change to this DLL must be strictly validated and supported by evidence:
> 1. **Ghidra:** Static analysis of `Aion.bin` and `Game.dll` routines (PE32+ x64).
> 2. **Wireshark:** Analysis of official Aion Classic Gameforge network captures (`.pcap`).
> 3. **Supporting images:** Screenshots demonstrating the test in a real execution.
> 4. **Server isolation:** Changes affecting GameServers are allowed only for connectivity and network communication, never gameplay.

---

## How to Build

### Prerequisites

* Visual Studio 2022 Community with C++ build tools (v143).
* Microsoft Detours package (automatically restored through NuGet).

### Automated Command

Run the `build.bat` script at the root of the source directory:

```cmd
build.bat
```

Compiled binaries are generated in:

* `src\x64\Release\version.dll` (64-bit)
* `src\Release\version.dll` (32-bit)

They are synchronized automatically to:

* `Doc and Tools (Also some Scripts)\Patch final - Client 5.0\bin64\`
* `Doc and Tools (Also some Scripts)\Patch final - Client 5.0\bin32\`
* The Aion Classic client directory (`%AION_CLIENT_DIR%\bin64` and `bin32`, when defined).
