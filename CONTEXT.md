[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/CONTEXT.md)

# Aion Classic 5.0 EU — Java Emulator (Java 25 LTS)

The **Lost Academy Group** **Aion Classic 5.0 EU** multi-server ecosystem is built in **Java 25 (LTS)** with a native **Rust** supervisor, a **`Version.dll` client connector (C++/MASM x64/x86)**, a protocol aligned with the official `Game.dll` binary and Classic 5.0 Wireshark captures, XSD-validated 5.0 static data, high availability with automatic SQLite fallback, a GeoIP firewall, and 3D navigation (**BANV v2 Navigation + GeoEngine**).

---

> [!CAUTION]
> # MANDATORY GUIDELINES AND NON-NEGOTIABLE DEVELOPMENT RULES
> **THESE RULES ARE STRICTLY MANDATORY FOR ALL DEVELOPERS AND AI AGENTS IN THIS PROJECT.**
> **ANY VIOLATION OR WORKAROUND BREAKS THE ARCHITECTURE AND WILL NOT BE TOLERATED.**

### 1. Absolute Isolation Between GameServers (Non-Negotiable Server Rule)

* **Mandatory prior validation:** Before any change or reading related to a GameServer, identify the specific GameServer affected (`game-server-gameforge`, `game-server-remake`, or `game-server-battleroyale`). **Reading or changing all GameServers generically is unacceptable.**
* **Completely isolated and independent servers:** Each GameServer is fully isolated and independent, with its own current and future systems, business rules, and mechanics.
* **Absolute prohibition on cross-reference:** NEVER fix a problem in one GameServer by consulting another unless the user explicitly requests it.
* **Required user question:** Always ask which server is affected when the user has not explicitly specified it, **even under maximum autonomy and change permissions**.
* **Integrity audit at the end of each task:** On completion, formally confirm that files belonging to other GameServers were not changed or deleted without authorization.
* **Shared service architecture (`chat-server`, `login-server`, and `Version.dll`):** Design every change to these shared components for operation with each GameServer independently, ensuring that it does not break the others. If a change affects the other GameServers, this is the **only authorized occasion** to change them for compatibility, **provided the changes affect connectivity and communication only, NEVER gameplay**.
* **No global GameServer commits:** NEVER publish changes to every GameServer simultaneously. Each change must be isolated, atomic, and targeted at the correct server.
* **Local-only publication rule:** `.gitignore` excludes Remake and Battle Royale source and compiled server content, except their respective `README.md` files. The source directories include `Código Fonte - Source Code/game-server-battleroyale/*`; the compiled directories include `Emulador Compilado - Compiled Emulator (For Use)/GameServer-BattleRoyale/*`. `Aion Emulator Generator - Lost Academy Group` is also local only. GameForge is the only GameServer published on GitHub.

---

### 2. Concrete Evidence from the Official Server, Ghidra, and Wireshark

* **No pull requests without tests and images:** Pull requests must include practical tests and screenshots or captures demonstrating actual behavior, following the reverse-engineering documentation standard.
* **Mandatory validation against the official Aion Classic Gameforge server:** Every mechanic, packet, damage formula, calculation, or behavior must be tested and validated against the **official Gameforge server**, rather than secondary emulators or conjecture.
* **Mandatory concrete evidence:** A correction or adjustment is unacceptable without concrete evidence that its value and logic match the official behavior.
* **Mandatory reverse-engineering tools:** Use **Ghidra** / **REA** to analyze and decompile 64-bit PE32+ modules in `bin64`, and **Wireshark** for official packet captures in `Doc and Tools (Also some Scripts)/Client e Coletas/Wireshark - Oficial Classic 5.0/`, to confirm opcodes, structures, and data.
* **Small, minimal, atomic pull requests:** Each pull request must be small, minimal, and limited to one scope. **Do not mix changes to several systems and mechanics in one pull request.**

---

### 3. Absolute Portability and Prohibition of Hardcoded Paths

* **This repository is shared and run across multiple environments, computers, disks, and operating systems.**
* **Hardcoding drive letters (such as `<drive>:\...`) or local absolute paths in any project file is STRICTLY PROHIBITED**, including Java, C++, Rust, Python, `.bat`, `.ps1`, `.json`, `.xml`, and `.md` files.
* All references must be **strictly relative** or resolved dynamically from the project root (for example, `Código Fonte - Source Code`, `Emulador Compilado - Compiled Emulator (For Use)`, and `Doc and Tools (Also some Scripts)`).
* **NEVER USE WORKAROUNDS OR TEMPORARY SHORTCUTS.**
* The project's current **Java 25 LTS** state is definitive and consolidated. **NEVER restore obsolete legacy files, data, or references.**
* Use only the network captures in `Doc and Tools (Also some Scripts)/Client e Coletas/Wireshark - Oficial Classic 5.0/` and extracted data in `Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/`.

---

### 4. The Main Architectural Rule

Emulator development and evolution follow this causal event chain strictly:

$$\mathbf{Capture\ (PCAP)} \longrightarrow \mathbf{Protocol\ (Wire)} \longrightarrow \mathbf{Event} \longrightarrow \mathbf{State\ (World/Entity)} \longrightarrow \mathbf{System\ (Gameplay\ Service)} \longrightarrow \mathbf{Response\ (Broadcast)}$$

> [!IMPORTANT]
> ### Non-Negotiable Engineering Principles
> 1. **Do not implement packets in isolation:** Each packet received from the client must feed a domain event, update persistent or in-memory state, and trigger the corresponding system, which generates the required responses and broadcasts.
> 2. **Real evidence from PCAPs and memory:** Do not assume behavior when information can be extracted directly from official captures (`Doc and Tools (Also some Scripts)/Client e Coletas/Wireshark - Oficial Classic 5.0/`) or official client data (`Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/`).
> 3. **Complete removal of Javolution and native Java 25 adoption:** The whole emulator stack uses native Java 25 collections (`java.util`, `java.util.concurrent`), eliminating legacy classes (`javolution.*`).
> 4. **Source-to-distribution synchronization:** Whenever a specific GameServer is changed under `Código Fonte - Source Code`, build, test, and synchronize its JAR (`game-server-LostAcademyGroup.jar` for GameForge, `game-server-remake-LostAcademyGroup.jar` for Remake, or `game-server-battleroyale-LostAcademyGroup.jar` for BattleRoyale), plus its `data/` and `sql/` files, with the corresponding instance in `Emulador Compilado - Compiled Emulator (For Use)`.

---

### 5. Strict XML Data Rule — NEVER Bypass Missing Data in Code

> [!WARNING]
> **CREATING JAVA BYPASSES TO COMPENSATE FOR MISSING STATIC DATA IS STRICTLY PROHIBITED!**
> When items, NPCs, monsters, spells, skills, or attributes are missing from XML:
> - **DO NOT create hardcoded fallbacks, fictional magic values, or bridges that ignore templates.**
> - **The ONLY correct and mandatory approach is to FIX THE XML.**
> - Use the actual scripts and utilities in `Doc and Tools (Also some Scripts)/Programas e Automações/parsersXML/` and `Doc and Tools (Also some Scripts)/Programas e Automações/Ferramentas Python/aion_bxml.py` for all XML fixes.
> - The canonical official 5.0 client data source is `Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/data`.
> - Keep Java templates synchronized in the specific server's `Código Fonte - Source Code/game-server-<instancia>/data/static_data` and `Emulador Compilado - Compiled Emulator (For Use)/GameServer-<Instancia>/data/static_data` directories.

---

### 6. Commit and Documentation Standards

To keep repository history organized, traceable, and consistent:

- **Documentation:** Primary Markdown documentation is in English and includes a prominent link to the corresponding Brazilian Portuguese version in the modular `Documentação/pt-BR/` tree.
- **Publication:** GitHub contains GameForge and shared components. Remake and Battle Royale are maintained locally with only their READMEs published; the Aion Emulator Generator is local only.
- **Commit message language:** Commit messages must be written in Portuguese.
- **One line per change:** Describe each relevant change concisely, technically, and objectively, without emoji.
- **Explicit scope:** GameServer commits must identify the affected server (for example, `fix(gameforge): ...`, `feat(remake): ...`, `docs: ...`). NEVER group changes to multiple GameServers into the same commit.

---

## Official Repository Structure

```text
./
├── .github/                                   # GitHub Actions governance, templates, and automation
│   ├── workflows/                             # ci-backend.yml, commitlint.yml, pr-autofix.yml, pr-bot-reviewer.yml, pr-review-checks.yml, release.yml
│   ├── scripts/                               # pr_analyzer.py, pr_autofix.py, pr_bot.js
│   ├── ISSUE_TEMPLATE/                        # bug_report.yml, feature_request.yml, security_vulnerability.yml, config.yml
│   └── CODEOWNERS, dependabot.yml, pull_request_template.md
├── Código Fonte - Source Code/                # Java 25 LTS multi-module Maven source
│   ├── pom.xml                                # Parent POM (default: commons, chat-server, login-server, game-server-gameforge; profiles: -Premake, -Pbattleroyale, -Pall-servers)
│   ├── commons/                               # 99 .java | 4 tests — NIO, Blowfish/RSA, GeoIPFilterService, DatabaseFactory, SQLite HA (com.lostacademy.ha)
│   ├── login-server/                          # 91 .java — RSA/Blowfish authentication, HWID telemetry (port 2107), server list
│   ├── chat-server/                           # 65 .java — Multi-GS real-time chat channels (client 10241, GS 9021)
│   ├── game-server-gameforge/                 # 2,600 .java | 54 tests | 699 XMLs — GameServer 1: GameForge (GSID 1, port 7777, WS 2130)
│   ├── game-server-remake/                    # 2,600 .java | 53 tests | 699 XMLs — GSID 2, port 7778, WS 2131; local only, README on GitHub
│   └── game-server-battleroyale/              # 2,193 .java | 54 tests | 394 XMLs — GSID 3, port 7779, WS 2132; local only, README on GitHub
├── Emulador Compilado - Compiled Emulator (For Use)/ # Ready-to-run distribution
│   ├── Aion Classic - EMULADOR.exe            # Native Rust supervisor and launcher (WebView/HTTP panel on 18080)
│   ├── Config/                                # Central configuration and bundled runtime
│   │   ├── config-example.json                # Tracked template with generic credentials and five service definitions
│   │   ├── config.json                        # [LOCAL / GITIGNORED] Private credentials and supervisor overrides
│   │   ├── GeoIP/                             # IPv4/IPv6 GeoIP firewall tables
│   │   ├── java-deployment/                   # Bundled Java 25 LTS runtime for deterministic execution
│   │   └── sqlite_ha/                         # [LOCAL / GITIGNORED] SQLite HA mirrors (auth_security, chat_messaging, gs1_gameforge, gs2_remake, gs3_battleroyale)
│   ├── ChatServer/                            # config/, libs/, log/, sql/ (aion_cs.sql)
│   ├── LoginServer/                           # config/, libs/, log/, sql/ (aion_ls.sql)
│   ├── GameServer-GameForge/                  # config/, data/, libs/, log/, sql/ (aion_gs.sql + 13 migration/rollback scripts)
│   ├── GameServer-Remake/                     # Local only: config/, data/, libs/, log/, sql/ (aion_gs.sql + 13 migration/rollback scripts); README on GitHub
│   └── GameServer-BattleRoyale/               # Local only: config/, data/, libs/, log/, sql/; README on GitHub
└── Doc and Tools (Also some Scripts)/          # Reverse engineering, generators, plugins, patches, and reports
    ├── Aion Emulator Generator - Lost Academy Group/  # Local-only Rust v3.1.0 desktop/CLI platform (16 crates), 30-domain audits, RTTI/Ghidra, and isolated generation
    ├── Auditorias e Relatórios/               # Consolidated reports, CSV matrices, and JSON summaries of Classic 5.0 and EGM audits
    ├── Banner/                                # logo-512x512.png
    ├── Blender - Plugins/                     # Native Python Blender 4.0–5.2+ map and model importers (+ .zip)
    ├── Client e Coletas/                      # [LOCAL / GITIGNORED] Client 5.0 - Dados Extraidos/, Tradução - Português Brasil/, Wireshark - Oficial Classic 5.0/, Wireshark - Emulador/, Outros/
    ├── Bin64 Binaries (Source Codes)/         # C++/MASM native modules reconstructed with Ghidra/REA
    │   ├── README.md                          # Mandatory bin64 binary parity rules
    │   ├── Version.dll/                       # Official client-emulator connector (AionVersionDll.sln/.vcxproj + tests/)
    │   ├── Game.dll (INCOMPLETO - 3%)/       # [INCOMPLETE — NEVER USE IN CLIENT UNTIL 100% PARITY WITH 31.8 MB]
    │   └── Cry*.dll/ (10 DLLs)               # Cry3DEngine, CryAnimation, CryEntitySystem, CryFont, CryInput, CryMovie, CryPhysics, CryScriptSystem, CrySoundSystem, Crysystem [USE ONLY IF 100% IDENTICAL]
    ├── Documentação/                          # Portuguese documentation and guia_daeva_pass_e_aion_look_static_data.md
    ├── Geo and Nav Builder - Official Client/ # Native Java 25 + oxipng generator for grouped .geo/.mesh/.png and BANV v2 .nav (without Blender)
    ├── Opcodes Oficiais - Classic 5.0/        # Historical CSV/MD opcode references (Java code + Game.dll are authoritative)
    ├── Patch final - Client 5.0/              # bin32/, bin64/ (compiled version.dll), and README.md
    └── Programas e Automações/                # Support and automation tools
        ├── Código Fonte - Executável Rust do Emulador/  # Supervisor Rust workspace (Cargo.toml, src/*.rs, Build.bat)
        ├── Ferramentas Python/                # 73 items (aion_bxml.py, aion_pak.py, aion_unpak.py, aion_pcap.py, pathdat/, etc.)
        ├── parsersXML/                        # 223 static_data audit, synchronization, and generation scripts/utilities
        └── scratch/                           # Supporting analysis scripts
```

---

## Maven Build (Java 25 LTS)

The `Código Fonte - Source Code/pom.xml` aggregator sets `<maven.compiler.release>25</maven.compiler.release>`:

- **Default build (`commons`, `chat-server`, `login-server`, `game-server-gameforge`):** `mvn test package` inside `Código Fonte - Source Code/`.
- **Isolated build for a specific GameServer** (recommended by Rule 1):
  - GameForge: `cd "Código Fonte - Source Code/game-server-gameforge" && mvn test package`
  - Remake: `cd "Código Fonte - Source Code/game-server-remake" && mvn test package` (or the `-Premake` profile at the root; local only).
  - BattleRoyale: `cd "Código Fonte - Source Code/game-server-battleroyale" && mvn test package "-Dtest=!NpcAttackReplayTest"` (or the `-Pbattleroyale` profile at the root; local only).
- **Artifacts generated by GameServer:** `target/game-server-LostAcademyGroup.jar` (GameForge), `target/game-server-remake-LostAcademyGroup.jar` (Remake), and `target/game-server-battleroyale-LostAcademyGroup.jar` (BattleRoyale). Copy the appropriate JAR to `Emulador Compilado - Compiled Emulator (For Use)/GameServer-<Instancia>/libs/` and verify its SHA-256.

---

## Multi-GameServer Architecture and Port Mapping

The ecosystem runs up to **five Java processes** orchestrated by the Rust supervisor (`Aion Classic - EMULADOR.exe`):

| TCP port | Service / source | Protocol | Purpose |
| :---: | :--- | :---: | :--- |
| **2106** | LoginServer (client) | Aion TCP (Blowfish/RSA) | Account authentication, GameGuard handshake, and GameServer listing and selection. |
| **2107** | LoginServer (HWID) | Internal TCP (`hwid_collector.h`) | Hardware fingerprint telemetry sent by `Version.dll` (`loginserver.security.hwid.port`). |
| **9014** | LoginServer (GS -> LS) | Internal TCP | Session control and validation channel between GameServers and LoginServer. |
| **10241** | ChatServer (client) | Aion TCP | Real-time chat channels (region, trade, LFG, class) for all GameServers. |
| **9021** | ChatServer (GS -> CS) | Internal TCP | Chat token authentication and moderation (gag/logout) between GameServers and ChatServer. |
| **7777** | GameServer-GameForge (`GSID 1`) | Aion TCP (Rolling XOR) | Main official Classic 5.0 world (`enabled: true` by default in `config-example.json`). |
| **7778** | GameServer-Remake (`GSID 2`) | Aion TCP (Rolling XOR) | Balanced Remake server (`enabled: false` by default in `config-example.json`; local only). |
| **7779** | GameServer-BattleRoyale (`GSID 3`) | Aion TCP (Rolling XOR) | Competitive Battle Royale server in Tiamaranta Mesa (`enabled: false` by default; local only). |
| **2130** | WebSocket telemetry — GameForge | WS | `gameserver.telemetry.websocket.port` in `GameServer-GameForge/config/main/custom.properties`. |
| **2131** | WebSocket telemetry — Remake | WS | `gameserver.telemetry.websocket.port` in `GameServer-Remake/config/main/custom.properties`. |
| **2132** | WebSocket telemetry — BattleRoyale | WS | `gameserver.telemetry.websocket.port` in `GameServer-BattleRoyale/config/main/custom.properties`. |
| **18080** | Rust supervisor (`Aion Classic - EMULADOR.exe`) | HTTP / WebView2 | Local administrative panel and process control (`gui.http_port`). |
| **3306** | MySQL / MariaDB | SQL TCP | Primary relational database, with automatic fallback to local SQLite HA. |

### Strict Startup Order (Rust Supervisor)

`ChatServer (10241/9021)` -> `LoginServer (2106/2107/9014)` -> `GameServer-GameForge (7777)` (and optionally `Remake (7778)` and `BattleRoyale (7779)` when enabled locally).

---

## Databases, Migrations, and High Availability (MySQL + SQLite HA)

The emulator operates with **five isolated MySQL/MariaDB schemas** and **five local SQLite HA mirrors** (`Emulador Compilado - Compiled Emulator (For Use)/Config/sqlite_ha/`):

| Service | MySQL schema | SQLite HA mirror | Base script (`Emulador Compilado - Compiled Emulator (For Use)/.../sql/`) | Base tables (MySQL) / HA (SQLite) |
| :--- | :--- | :--- | :--- | :---: |
| **LoginServer** | `aionclassic_ls` | `auth_security.db` | `LoginServer/sql/aion_ls.sql` | **8** MySQL / **13** SQLite (`schema_ls.sql`) |
| **ChatServer** | `aionclassic_cs` | `chat_messaging.db` | `ChatServer/sql/aion_cs.sql` | **1** MySQL / **5** SQLite (`schema_cs.sql`) |
| **GameForge (`GSID 1`)** | `aionclassic_gs` | `gs1_gameforge.db` | `GameServer-GameForge/sql/aion_gs.sql` | **67** MySQL / **78** SQLite (`schema_gs.sql`) |
| **Remake (`GSID 2`)** | `aionclassic_gs2` | `gs2_remake.db` | `GameServer-Remake/sql/aion_gs.sql` | **67** MySQL / **78** SQLite (`schema_gs.sql`) |
| **BattleRoyale (`GSID 3`)** | `aionclassic_gs3` | `gs3_battleroyale.db` | `GameServer-BattleRoyale/sql/aion_gs.sql` | **67** MySQL / **78** SQLite (`schema_gs.sql`) |

### Schema Details

1. **LoginServer (`aion_ls.sql` — 8 tables):** `account_data`, `account_login_history`, `account_time`, `banned_hdd`, `banned_ip`, `banned_mac`, `gameservers`, `player_transfers`. (SQLite `commons/resources/sqlite/schema_ls.sql` adds `account_creation_log`, `local_outbox`, `reconcile_conflicts`, `schema_meta`, `sync_checkpoint`.)
2. **ChatServer (`aion_cs.sql` — 1 table):** `chatlog`. (SQLite `schema_cs.sql` adds four HA control tables.)
3. **GameServers (`aion_gs.sql` — 67 base tables):**
   - **Core:** `players`, `player_appearance`, `player_life_stats`, `inventory`, `item_stones`, `player_skills`, `player_quests`, `player_titles`, `player_recipes`, `player_settings`, `player_macrosses`, `player_motions`, `player_emotions`, `player_effects`, `player_cooldowns`, `item_cooldowns`, `craft_cooldowns`, `portal_cooldowns`, `player_bind_point`, `player_pets`, `player_punishments`, `player_passkey`, `player_equipment_setting`, `player_npc_factions`, `friends`, `blocks`, `mail`, `broker`, `abyss_rank`, `siege_locations`, `legions`, `legion_members`, `legion_emblems`, `legion_announcement_list`, `legion_history`, `legion_applicant`, `legion_craft`, `legion_donation`, `legion_growth`, `legion_mission`, `player_legion_donation`, `announcements`, `bookmark`, `commands_access`, `custom_instance`, `custom_instance_records`, `event`, `old_names`, `server_variables`, `surveys`.
   - **Classic 5.0 systems in the base schema:** `account_blackcloud_goods`, `account_quna`, `global_trade_listings`, `legion_buff_trees`, `player_battle_pass`, `player_battle_pass_quest`, `player_battle_pass_reward`, `player_combat_power`, `player_combat_talent_rewards`, `player_legion_buffs`, `player_login_event`, `player_moros`, `player_siel_anvil`, `player_storybook_finished`, `player_storybook_items`, `player_wardrobe`, `ranking_comments`.
   - **Migration scripts in `GameServer-*/sql/`:** `update_2026-09-14_player_life_stats_sp_ep.sql` (SP/EP columns in `player_life_stats`), `update_2026-09-17_siel_anvil.sql`, `update_2026-09-19_combat_talent_rewards.sql`, `update_2026-09-21_blackcloud_goods.sql`, `update_2026-09-21_global_trade.sql`, `update_2026-09-21_quna.sql`, `update_2026-09-21_wardrobe.sql`, `update_2026-09-27_classic_titles.sql` (+ `rollback_2026-09-27_classic_titles.sql`), `update_2026-09-30_face_expression.sql`, `update_2026-10-01_custom_systems.sql`, `update_2026-12-03_main_menu_systems.sql` (consolidates the eight Main Menu 5.0 system tables), and `update_static_data_daevapass_shop.sql` (removes retired `daeva_pass_*` and `aionlook_shop*` tables while preserving individual player progress).
   - **SQLite HA mirror (`commons/resources/sqlite/schema_gs.sql` — 78 tables):** Consolidates the `67` base tables, `7` custom-system tables (`appearance_cooldown`, `br_appearance_cooldown`, `player_alter_stats`, `player_appearance_cooldown`, `player_hairstyle`, `player_hits`, `player_secure_area_log`), and `4` HA control tables (`local_outbox`, `reconcile_conflicts`, `schema_meta`, `sync_checkpoint`).
4. **Automatic fallback and reconciliation (`DatabaseFactory` + `com.lostacademy.ha` + Rust `db_manager.rs`):**
   - Priority: `config/network/database.properties` -> automatic fallback to `Emulador Compilado - Compiled Emulator (For Use)/Config/config.json` -> if MySQL is unavailable, transparent SQLite HA fallback with dialect translation, ACID journal (`local_outbox`), and idempotent reconciliation when MySQL returns.

---

## Client Native Module Architecture (C/C++ — `Bin64 Binaries (Source Codes)`)

### 1. CryEngine and `Game.dll` Reconstruction with Ghidra 12.1.4 and REA

- **Strict rule for the 10 CryEngine DLLs (`Cry3DEngine`, `CryAnimation`, `CryEntitySystem`, `CryFont`, `CryInput`, `CryMovie`, `CryPhysics`, `CryScriptSystem`, `CrySoundSystem`, `Crysystem`):** NEVER replace a CryEngine DLL in an operational client until binary and functional parity with the original is guaranteed to be 100% identical.
- **Inviolable rule for `Game.dll (INCOMPLETO - 3%)`:** It is only approximately 3% reconstructed compared with the approximately 31.8 MB official binary (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`). **NEVER place it in an operational client.**

### 2. `Version.dll` (`Doc and Tools (Also some Scripts)/Bin64 Binaries (Source Codes)/Version.dll/`)

System proxy DLL (`AionVersionDll.sln` / `AionVersionDll.vcxproj`, buildable via `build.bat`, distributed in `Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64/`). It is the **only approved hub** for official client connection and customization:

- **Networking and stability core:** `ip_fix.cpp` (No-IP / WinSock redirection), `multiserver_fix.h` (multi-GameServer routing while preserving `SM_SERVER_LIST` IPs), `hwid_collector.h` (HWID telemetry on port `2107`), `shader_fix.cpp`, `stack_fix_x64.cpp` + `asmfix64.asm` (x64/Windows 11 VEH stability), `exports.cpp`/`version.cpp`.
- **Classic 5.0 fixes:** `charge_fix.h`, `globaltrade_fix.h`, `hair_color_fix.h`, `harp_fix.h`, `inventory_fix.h`, `quna_fix.h`, `siel_hammer_fix.h`.
- **Battle Royale and sync module (`battle-royale/`):** `br_module.h`, `hud/aion_today_fix.h`, `hud/battleroyale_hud.h`, `hud/br_black_smoke_tex.h` (native extraction of `deva_fountainwave01a.dds` from `deva_Textures.pak`), `hud/br_ui_cleanup.h` (HUD reflow and restoration of `default_exchange`/`default_highcraft` outside BR), `restrictions/br_packet_suppress.h`, `restrictions/br_restrictions_fix.h` (`BrApplyChatInputLock` respects `isStaff`), `shop/aionlook_shop_fix.h`, `sync/br_template_sync.h`, and `sync/daevapass_sync.h` (multi-chunk `SM_DAEVAPASS_SYNC` synchronization and recursive hiding of Daeva Pass Premium widgets).
- **C++ tests in `tests/`:** `globaltrade_fix_checks.cpp`, `multiserver_fix_checks.cpp`, `quna_fix_checks.cpp`, `siel_hammer_fix_checks.cpp`.

---

## Navigation, Geodata, and Pathfinding Subsystem (BANV v2)

Legacy **NavMesh Recast** (`com.lostacademy.nav`, `data/nav/`), **Eleanor** (`com.lostacademy.eleanor`), and **NativePath / PathDat** (`com.lostacademy.nativepath`, `data/native-path/`) systems were **completely removed** from every GameServer. Current 3D navigation uses only the unified **BANV v2 (`com.aionemu.gameserver.geoEngine.navigation`)** architecture integrated with `GeoService` and `NpcMoveController`, configured in `config/main/geodata.properties` (`GeoDataConfig.java`):

1. **BANV v2 graph navigation layer (`geoEngine.navigation.*` + `NavigationCache`):**
   - Consumes **BANV v2** binary `<worldId>.nav` files in `data/navigation/`, generated exclusively from the official **Aion Classic 5.0** client by `Doc and Tools (Also some Scripts)/Geo and Nav Builder - Official Client/`.
   - **Lazy loading with LRU cache + JDK 25 FFM (`NavigationLoader`):** At boot the server only indexes `data/navigation/` files without decoding them. When a real player enters a map (`PlayerEnterWorldService`, `CM_LEVEL_READY`, `TeleportService`, `World.setPosition`, `WorldMapInstance.addObject`), asynchronous single-flight loading decodes the `Graph` and `BlockedNodes` indices with zero-copy reads via `Arena.ofConfined()` + `FileChannel.map`, returning immutable `NavigationSnapshot` instances per call (no memory retained by NPCs after eviction).
   - **Lifecycle and automatic cleanup:** Maps without real players expire after `idle_unload_seconds` (with a 30-second protection window after preloading), subject to the `cache.max_maps` LRU limit; destroyed instances (`InstanceService.destroyInstance`) and dynamic events, doors, and objects automatically invalidate `BlockedNodes` through `GeoService`; `ShutdownHook` stops the navigation executor without orphan threads.
   - **Pathfinding and movement (`NpcMoveController`, `PathSearch`, `LinkWalk`, `FlightRoute`, `GeoGroundProbe`, `MovementCheck`):** A* search over a 0.5 m cell graph with graph line-of-sight smoothing (`LinkWalk`), height and slope checks (`getNavigationSurfaceZ` / `getBestGroundZ`), support for pulls and forced movement effects (`FearEffect`, `DashEffect`, `BackDashEffect`, `BlinkAtkEffect`, `PulledEffect`, `StumbleEffect`, `OpenAerialEffect`), patrols (`WalkManager`), combat (`AttackEventHandler`, `AttackManager`), and the `//navdebug` administrative diagnostic command (`NavDebug.java`).
   - Actual parameters in `config/main/geodata.properties` (`GeoDataConfig`):
     - `gameserver.navigation.enable = true`
     - `gameserver.navigation.directory = data/navigation`
     - `gameserver.navigation.lazy.enable = true`
     - `gameserver.navigation.cache.max_maps = 30`
     - `gameserver.navigation.cache.idle_unload_seconds = 300`
2. **Geometry and collision layer (`GeoService` in `com.aionemu.gameserver.world.geo` + `geoEngine/`):**
   - `.geo`, `models.mesh`, and `.png` heightmaps (`gameserver.geodata.enable`, `cansee.enable`, `fear.enable`, `npc.move`, `materials.enable`, `shields.enable`) support line of sight (`canSee`), Z height and surface normals (`Terrain.getBilinearZAt`, `GeoMap.getBestGroundZ`, `GeoMap.getSurfaceNormal`), dynamic doors, shields, and automatic `BlockedNodes` invalidation.

---

## GeoIP Firewall (`commons`)

Implemented in `com.aionemu.commons.network.GeoIPFilterService` (`GeoFirewallConfig`):

- Blocks TCP connections from outside allowed countries during the NIO handshake, before encryption.
- Loads IPv4/IPv6 tables from `Emulador Compilado - Compiled Emulator (For Use)/Config/GeoIP/`.
- Properties (`geo_firewall.properties`): `geo.firewall.enable`, `geo.firewall.allowed_countries`, `geo.firewall.manual_whitelist_ips`.

---

## Network Architecture, Cryptography, and Actual Opcodes (Classic 5.0)

### 1. Actual Cryptography by Server

- **LoginServer (`CryptEngine.java`):** **Blowfish** encryption with a static initial key, session key exchange, **RSA** encryption for `CM_LOGIN` credentials, and 32-bit checksum verification.
- **GameServers (`Crypt.java` and `EncryptionKeyPair.java`):** **They do NOT use Blowfish.** They use a **Rolling XOR stream cipher** with a 64-byte static key (`staticKey`) and 8-byte dynamic keys (`clientPacketKey` / `serverPacketKey`) initialized from the random seed sent in cleartext in `SM_KEY` (`(key ^ 0xCD92E451) + 0x3FF2CC87`).
  - **Framing:** `[u16 length (inclusive)][encrypted body]`
  - **Decrypted header (5 bytes):** `[u16 wireOp][1 byte staticCode][u16 ~wireOp]`
  - **Static code:** Client -> Server `staticClientPacketCode = 0x6F`; Server -> Client `staticServerPacketCode = 0x65`.
- **Exact GameServer opcode obfuscation formulas (`Game.dll` Classic 5.0):**
  - **Client -> Server (C -> S, exact `Game.dll 0x1801D32C0` formula):**
    $$\text{wireOp} = (((( \text{nativeOp} + \text{0xC4} ) \oplus \text{0xE5}) + \text{0x0C}) \oplus \text{0xDF}) \bmod \text{0x10000}$$
    *(Implemented as an exact bijection in `Crypt.encodeClientPacketOpcode` and `Crypt.decodeClientPacketOpcode` and used by `AionPacketHandler` for logging; dispatch still uses the exact `wireOp` registered in `AionPacketHandlerFactory`.)*
  - **Server -> Client (S -> C, exact in `Crypt.encodeOpcodec` and `Game.dll`, serialized as 16 bits in `writeH`):**
    $$\text{wireOp} = (\text{op} + \text{0xC4}) \oplus \text{0xD4}$$

---

### 2. Verified Opcodes: LoginServer (`login-server`)

| Direction | Opcode | Class | Description |
| :---: | :---: | :--- | :--- |
| C -> S | `0x00` / `0x0B` | `CM_LOGIN` | Send RSA-encrypted credentials |
| C -> S | `0x02` | `CM_PLAY` | Select GameServer and request entry key |
| C -> S | `0x05` | `CM_SERVER_LIST` | Request GameServer list |
| C -> S | `0x07` | `CM_AUTH_GG` | GameGuard handshake |
| C -> S | `0x08` | `CM_UPDATE_SESSION` | Session synchronization |
| S -> C | `0x00` | `SM_INIT` | Initial handshake (session ID + RSA key + Blowfish key) |
| S -> C | `0x01` | `SM_LOGIN_FAIL` | Authentication failure |
| S -> C | `0x02` | `SM_ACCOUNT_BANNED` | Banned account |
| S -> C | `0x03` | `SM_LOGIN_OK` | Login approved (`loginOk1`, `loginOk2`) |
| S -> C | `0x04` | `SM_SERVER_LIST` | GameServer list (ID, IP, port, population, status) |
| S -> C | `0x06` | `SM_PLAY_FAIL` | GameServer entry failure |
| S -> C | `0x07` | `SM_PLAY_OK` | GameServer entry authorization (`playOk1`, `playOk2`) |
| S -> C | `0x08` | `SM_ACCOUNT_KICK` | Duplicate session kick |
| S -> C | `0x09` | `SM_ACCOUNT_BANNED_2` | Extended ban notification |
| S -> C | `0x0B` | `SM_AUTH_GG` | GameGuard confirmation |
| S -> C | `0x0C` | `SM_UPDATE_SESSION` | Session confirmation |

*(Internal GS <-> LS channel on port `9014`: opcodes `0..13` in `GsPacketHandlerFactory`.)*

---

### 3. Verified Opcodes: ChatServer (`chat-server`)

| Direction | Opcode | Class | Description |
| :---: | :---: | :--- | :--- |
| C -> S | `0x30` | `CM_CHAT_INI` | Initialize chat TCP connection |
| C -> S | `0x05` | `CM_PLAYER_AUTH` | Authenticate player with GameServer token |
| C -> S | `0x0B` | `CM_CHANNEL_CREATE` | Create channel |
| C -> S | `0x0D` | `CM_CHANNEL_JOIN` | Join channel |
| C -> S | `0x10` | `CM_CHANNEL_REQUEST` | Request open channel |
| C -> S | `0x12` | `CM_CHANNEL_LEAVE` | Leave channel |
| C -> S | `0x18` | `CM_CHANNEL_MESSAGE` | Send channel message |
| C -> S | `0x2C` | `CM_PLAYER_INFO` | Update user game data |
| C -> S | `0xFF` | `CM_PING` | Chat keepalive |
| S -> C | `0x31` | `SM_CHAT_INI` | Chat initialization response |
| S -> C | `0x02` | `SM_PLAYER_AUTH_RESPONSE` | Chat authentication result |
| S -> C | `0x11` | `SM_CHANNEL_RESPONSE` | Channel confirmation |
| S -> C | `0x1A` | `SM_CHANNEL_MESSAGE` | Channel message broadcast |

*(Internal GS <-> CS channel on port `9021`: `0x00 CM_CS_AUTH`, `0x01 CM_PLAYER_AUTH`, `0x02 CM_PLAYER_LOGOUT`, `0x03 CM_PLAYER_GAG`.)*

---

### 4. Main Verified Opcodes: GameServer (`game-server-gameforge` & `game-server-remake`)

Actual audited totals: **271 unique CM opcodes** (`242` classes, `0` state collisions) and **359 SMs** in `ServerPacketsOpcodes`, including `Version.dll` extensions `0x01E2`/`0x01E3`/`0x01E5`.

#### Main `CM_*` (Client -> Server, by `wireOp` registered in `AionPacketHandlerFactory`)

| WireOp | Class | State(s) | Function |
| :---: | :--- | :---: | :--- |
| `0x00F2` | `CM_VERSION_CHECK` | `CONNECTED` | Classic 5.0 version validation |
| `0x00E0` | `CM_TIME_CHECK` | `CONNECTED`, `AUTHED`, `IN_GAME` | Clock synchronization (`C_SYNC_TIME`) |
| `0x0182` | `CM_L2AUTH_LOGIN_CHECK` | `CONNECTED` | LoginServer session authentication (`0x0117` alias) |
| `0x01AC` | `CM_MAC_ADDRESS` | `CONNECTED`, `AUTHED` | Machine / MAC information |
| `0x0114` | `CM_CHARACTER_LIST` | `AUTHED` | Account character list |
| `0x0115` | `CM_CREATE_CHARACTER` | `AUTHED` | Character creation |
| `0x011A` | `CM_DELETE_CHARACTER` | `AUTHED` | Character deletion |
| `0x011B` | `CM_RESTORE_CHARACTER` | `AUTHED` | Character restoration |
| `0x00E5` | `CM_CHARACTER_EDIT` | `AUTHED` | Appearance / gender editing (`0x00ED` legacy) |
| `0x0143` | `CM_CHECK_NICKNAME` | `AUTHED` | Name availability check |
| `0x01A0` | `CM_CHARACTER_PASSKEY` | `AUTHED` | Secondary password |
| `0x00EA` | `CM_ENTER_WORLD` | `AUTHED` | Enter world with character |
| `0x00EB` | `CM_LEVEL_READY` | `AUTHED`, `IN_GAME` | Map loading complete |
| `0x00FE` | `CM_PING` | `AUTHED`, `IN_GAME` | `C_ALIVE` keepalive (every 180s -> `SM_PONG`) |
| `0x00F1` | `CM_QUIT` | `AUTHED`, `IN_GAME` | Leave server (`C_ASK_QUIT`) |
| `0x0099` | `CM_CHAT_MESSAGE_PUBLIC` | `IN_GAME` | Public chat (`C_SAY`) |
| `0x00CE` | `CM_CHAT_MESSAGE_WHISPER` | `IN_GAME` | Private whisper |
| `0x00C2` | `CM_MOVE` | `IN_GAME` | 3D movement (`C_MOVE_NEW`) |
| `0x00C3` | `CM_MOVE_IN_AIR` | `IN_GAME` | Flight / Windstream |
| `0x0161` | `CM_SPIN` | `IN_GAME` | Rotate heading in place (`C_SPIN`) |
| `0x00D2` | `CM_ATTACK` | `IN_GAME` | Basic attack |
| `0x00D3` | `CM_CASTSPELL` | `IN_GAME` | Cast skill (`C_USE_SKILL`) |
| `0x00C6` | `CM_TURN_OFF_MAINTAIN_SKILL` | `IN_GAME` | Cancel maintained skill by index |
| `0x0160` | `CM_REJECT_REVIVE` | `IN_GAME` | Reject resurrection by another player |
| `0x00CD` | `CM_TARGET_SELECT` | `IN_GAME` | Target selection |
| `0x00F6` | `CM_SHOW_DIALOG` | `IN_GAME` | NPC / object interaction (`C_USE_OBJECT`) |
| `0x00F4` | `CM_DIALOG_SELECT` | `IN_GAME` | Select HTML dialog option |
| `0x00C1` | `CM_BUY_ITEM` | `IN_GAME` | Buy / sell at NPC merchant |
| `0x011F` | `CM_CRAFT` | `IN_GAME` | Classic 5.0 crafting / morph (`C_COMBINE`) |
| `0x0135` | `CM_PRIVATE_STORE` | `IN_GAME` | Personal store (4-byte price) |
| `0x02DE` | `CM_LEGION_WH_KINAH` | `IN_GAME` | Deposit / withdraw Kinah at Legion warehouse |
| `0x019C` | `CM_LEGION_BUY_BUFF` | `IN_GAME` | Buy Legion Buff Tree 5.0 buffs (`2,200` Mint Coins per tree) |
| `0x019D` | `CM_LEGION_ACTIVE_TREE` | `IN_GAME` | Activate Legion Buff Tree (`1` Legion Essence) |
| `0x019F` | `CM_LEGION_OPEN_BUFF` | `IN_GAME` | Open / enchant Legion Buff Tree node (16B: `tree/step/choice/enchant`) |
| `0x0181` | `CM_RANKING_SUBSCRIBE` | `AUTHED`, `IN_GAME` | Subscribe to Combat Power Ranking |
| `0x01B6` | `CM_RANKING_INFO` | `IN_GAME` | Ranking lookup (tabs `1000..1003`) |
| `0x022D` | `CM_REQ_LOGIN_EVENT_REWARD` | `IN_GAME` | Daily Login Reward Event claim (`nat 0x013F`, `Game.dll 0x1802B03A0 -> 0x1801D32C0`; `0x0232` inarow, `0x0233` replenish) |
| `0x03DD` | `CM_CHANGE_SKILL_SKIN` | `IN_GAME` | Change Skill Skin 5.0 |

#### Main `SM_*` (Server -> Client, by pre-obfuscation `op` in `ServerPacketsOpcodes`)

| Opcode (`op`) | Class | `Game.dll` name / function |
| :---: | :--- | :--- |
| `0x000E` (`14`) | `SM_NPC_INFO` | `S_PUT_NPC` — NPC spawn |
| `0x000F` (`15`) | `SM_PLAYER_SPAWN` | `S_WORLD` — World transition / entry |
| `0x0018` (`24`) | `SM_MESSAGE` | `S_MESSAGE` — Chat / system message |
| `0x0019` (`25`) | `SM_SYSTEM_MESSAGE` | `S_MESSAGE_CODE` — Message by string ID |
| `0x0020` (`32`) | `SM_PLAYER_INFO` | `S_PUT_USER` — Player spawn |
| `0x0021` (`33`) | `SM_CASTSPELL` | `S_USE_SKILL` — Cast start |
| `0x002B` (`43`) | `SM_CASTSPELL_RESULT` | `S_SKILL_SUCCEDED` — Skill result |
| `0x002F` (`47`) | `SM_ADD_MAINTAIN_SKILL` | `S_ADD_MAINTAIN_SKILL` — Register maintained skill (2B) |
| `0x0030` (`48`) | `SM_DELETE_MAINTAIN_SKILL` | `S_DELETE_MAINTAIN_SKILL` — Remove maintained skill (3B) |
| `0x0036` (`54`) | `SM_ATTACK` | `S_ATTACK` — Attack animation and result |
| `0x0037` (`55`) | `SM_MOVE` | `S_MOVE_NEW` — Entity movement |
| `0x003C` (`60`) | `SM_DIALOG_WINDOW` | `S_NPC_HTML_MESSAGE` — NPC HTML dialog |
| `0x0047` (`71`) | `SM_KEY` | `S_KEY` — Initial cryptographic seed (cleartext) |
| `0x005F` (`95`) | `SM_SPECIAL_CURRENCY_SLOTS` | `S_SPECIAL_CURRENCY_SLOTS` — Classic 5.0 special currencies |
| `0x008D` (`141`) | `SM_PONG` | `S_ALIVE` — Keepalive response |
| `0x00C6` (`198`) | `SM_L2AUTH_LOGIN_CHECK` | `S_L2AUTH_LOGIN_CHECK` — GameServer authentication response |
| `0x00C7` (`199`) | `SM_CHARACTER_LIST` | `S_CHARACTER_LIST` — Character list |
| `0x0110` (`272`) | `S_PROGRESS_ACHIEVEMENT` | `S_PROGRESS_ACHIEVEMENT` — Achievement / quest progress |
| `0x0117` (`279`) | `S_BATTLEPASS_LIST` | `S_BATTLEPASS_LIST` — Daeva Pass season state |
| `0x0118` (`280`) | `S_BATTLEPASS_UPDATED` | `S_BATTLEPASS_UPDATED` — Daeva Pass level / EXP update |
| `0x0130` (`304`) | `SM_RANK_LIST` | `S_RANK_LIST` — Paginated Combat Power Ranking list |
| `0x0131` (`305`) | `SM_RANK_INFO` | `S_RANK_INFO` — Player ranking position |
| `0x0133` (`307`) | `SM_ENTER_WORLD_CHECK` | `S_ENTER_WORLD_CHECK` — World entry confirmation |
| `0x019F` (`415`) | `S_DAEVA_PASS_DATA` | `S_COMBAT_POWER_BUFF_LIST` — Combat Power buff list (legacy class name `S_DAEVA_PASS_DATA`) |
| `0x01AA` (`426`) | `SM_LOGIN_EVENT_INFO` | `S_LOGIN_EVENT_INFO` (`Game.dll 0x1808D0240`) — Active Login Reward Events (`3 + 34*n` bytes) |
| `0x01AC` (`428`) | `SM_MAP_ZONE_BOUNDS` | `S_COMBAT_POWER_TOP_USER_LIST` (`Game.dll 0x1808D5FE0`) — Top Users list (legacy class name `SM_MAP_ZONE_BOUNDS` / comment `[S_MAP_ZONE_BOUNDS]` in `ServerPacketsOpcodes`) |
| `0x01BD` (`445`) | `SM_HUNT_OBJECTIVE_PROGRESS` | `S_HUNT_OBJECTIVE_PROGRESS` — Objective progress (exactly 27B) |
| `0x01E5` (`485`) | `SM_DAEVAPASS_SYNC` | `Version.dll` extension (wire `0x027D`) — Bilingual Daeva Pass sync |

---

## Consolidated Classic 5.0 Systems

1. **Database high availability (`com.lostacademy.ha`):** Automatic per-domain MySQL <-> SQLite fallback (`auth_security`, `chat_messaging`, `gs1_gameforge`, `gs2_remake`, `gs3_battleroyale`), with an ACID outbox and automatic reconciliation.
2. **Unified membership (no VIP/Premium):** `Account.DEFAULT_MEMBERSHIP = 5` on all servers; legacy VIP/Premium tiers have been completely removed.
3. **Daeva Pass (12 seasons) and Aion Look Shop entirely in `static_data`:** The single source of truth is `data/static_data/battle_pass/` (`battle_pass.xsd`, `policy.xml`, `actions.xml`, `temporada_01..12/{season,missions,rewards}.xml`) and `data/static_data/aion_look_shop/` (`1,640` items, 12-hour rotation in `America/Sao_Paulo`, automatic three-month lock in `CosmeticExclusivityIndex`). Daeva Pass is strictly `STANDARD` from level 1 (recursive hiding of Premium controls in `Version.dll` `daevapass_sync.h`) and has a Battle Royale-specific profile (no PvE/crafting/gathering/merchant, 9 Tiamaranta Mesa sectors, 60 unique skins, wings only at level 40, group revive support in `BR_WIN_NO_TRUE_DEATH`). See `Doc and Tools (Also some Scripts)/Documentação/guia_daeva_pass_e_aion_look_static_data.md`.
4. **Independent character-edit cooldowns:** `Modify Appearance` and `Change Gender` have separate five-hour cooldowns (`last_appearance_ms` and `last_gender_ms`) validated by `CM_CHARACTER_EDIT`.
5. **Interface, BRA localization, and Bard class:** Adjustments use official PAK XML files and `Version.dll` (HUD reflow, Quna `WHITE_CENTER` notice, BR bar hiding/adjustment).
6. **Battle Royale (`game-server-battleroyale`):** Safe Zone and route integrated with actual maps (`M`/`N`/Radar), volumetric 3D gas using the official `deva_fountainwave01a.dds` texture extracted in memory (`br_black_smoke_tex.h`), an air bus (`npc_id = 700639`), and chat blocked for regular players and enabled exclusively for `isStaff = true`.
7. **Complete Classic 5.0 audit (GameForge & Remake):** 100% parity for NPCs (`40,723`), shops (`1,015`), dialogs, `3,312` patrol routes, `6,124` quests, `94` cooldown times, `103` `@InstanceID` handlers, and `151/151` maps in `WorldMapType`; `.geo` recalibration of `4,448` `WALK_TEMPLATE` routes; cleanup of `Load Fail` dialogs; and Group/Alliance/League wire fixes. See `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/relatorio_auditoria_completa_classic_50.md`.
8. **Complete CM / SM protocol audit and EGM security hardening:** 100% coverage of named active EU 5.0 gameplay CMs in GameForge and Remake, plus the active shared subset in BR, including security hardening against exploits in `LegionBuffService`, `CraftService`, `CM_LEGION_UPLOAD_EMBLEM`/`LegionService`, `CM_LEGION_WH_KINAH`, `RankingService`, `CM_CAPTCHA`, `CM_PRIVATE_STORE`, `CM_LEGION_CLEAN_LOBBY`, and lifecycle fixes (`PlayerEffectController`, `PlayerReviveService`, `CM_REJECT_REVIVE`, `SkillSkinService`, `BlackCloudMailService`, `LegionApplicantService`). See `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/AUDITORIA_PACOTES_CM_SM_CLASSIC_5_0.md` and `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/AUDITORIA_EGM_CONSOLIDADA_CLASSIC_5_0.md`.
9. **Complete audit of all Classic 5.0 classes and skills (`15` classes, `12,532` skills, `153` skill boosters, `500` motion times):** End-to-end audit (XML + Java + formulas + effects + chains + animations) comparing all 15 playable classes, including Classic 5.0-exclusive Executioner, Brawler, Luminess, Soul Reaper, and Bard, against the official client and `Game.dll` (`REA ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`). This included implementation of `skill_boosters.xml/.xsd` (`SkillBoosterData`), complete synchronization of `skill_templates.xml`, `motion_times.xml`, and `skill_tree.xml`, propagation to the three servers (`GameForge`, `Remake`, and `BattleRoyale`), and 15 individual inventories in `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/Auditoria_Skills_Classic_5_0/`. See `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/RELATORIO_FINAL_AUDITORIA_SKILLS_CLASSIC_5_0.md`.
10. **Complete audit of all 17 Classic 5.0 Main Menu functions and live boot validation (Zero-ERROR / Zero-WARN):** End-to-end audit of the 17 Main Menu functions (`Rank/Competition`, `Reassign`, `Moreth`, `Book of Legends`, `Instance Queue Info`, `Siel's Anvil`, `Manastone/Godstone Removal`, `Altar of Transcendence`, `Abyss Ranking`, `Ranking`, `Combat Talent`, `Legion`, `Find Legion`, `Alliance`, `League`, `Macro`, `Login Reward Event`) with four new or updated canonical XSD-validated catalogs (`ranking_badges.xml` 53 badges, `legion_buffs.xml` 3×20×5, `legion_donation.xml` 6 milestones, `login_events.xml` 71 events). It includes corrected opcodes/wires verified in `Game.dll` (`C 0x022D` Login Event, `S 0x01AA` 34B/entry, `C 0x019F` 16B Legion Buff, `S 0x00F5` League 40B loot / `+0x47 leagueId`, `S 0x014C`/`0x014E` Storybook, `S 0x008C` 22B Instance Info, `S 0x013A` `BadgeEntry` order), dual MySQL (`68` tables) + SQLite HA (`80` tables / `118` statements) persistence, and a fix for a global `StaticData` `JAXBContext` `@XmlType` collision (`LegionDonationData$Reward` vs `SielHammerTable$Reward`) detected during live boot. The `MainMenuClassic50AuditTest` suite ran on both main servers and live validation of `ChatServer -> LoginServer -> GameServer-GameForge` reported **0 `ERROR` and 0 `WARN`**. See `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/RELATORIO_FINAL_AUDITORIA_MAIN_MENU_CLASSIC_5_0.md` and the 17 individual inventories in `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/Auditoria_MainMenu_Classic_5_0/`.
11. **Classic 5.0 systemic audit — GameForge, Remake, and applicable BattleRoyale subsystems (10 systems + `Game.dll` binary protocol + EGM):** Systemic `SM_TRADE_IN_LIST` fix (removal of 4.5 `writeD(100)` that caused crashes at Scobi `207019` and every `TRADE_IN` NPC) and validation of negative ObjectIds (`0x80000000+`, `SM_PET` / `CM_QUESTIONNAIRE` / `Info` fixes); cleanup of `21` opposite-race/reused spawn blocks across `9` maps and alignment of `48` templates in `npc_templates.xml`; elimination of cooldown/AutoCast desynchronization (`SM_SUMMON_PANEL_REMOVE` + `SM_SKILL_COOLDOWN` with ceiling rounding, isolated `PRIVATE_COOLDOWN_ID_OFFSET = 1_000_000` namespace fixing `63` collisions, self-healing resync in `Player.isSkillDisabled`, and skill `50052` fix); application of official minimum levels to `39` `portal_template2.xml` routes, `4` Teva hotspots (`Lv 65`), and `126` `npc_teleporter.xml` routes with consistent GM bypass (`AdminConfig.INSTANCE_ENTER_ALL`); fixes for the `2` unnamed Internet Cafe Trade shop items (`5234`/`5235`) and distribution of `Extra Coin` (`186000153`, GF/Remake) and `Stigma Shards` (`141000001` x20, GF/Remake/BattleRoyale) across all `12` Daeva Pass seasons; full activation of Rift `803571` (`IDED_Entrance_01_AI` -> Arena of Fate `330040000`, duration `180s`); complete fixes to campaigns `10153`/`20153` (Jucleas destination `1397, 1687, 573.123`, idempotent delivery of initial Stigma + Shards for all classes, and automatic opening of `DialogPage.STIGMA`); fix for `CM_REQ_LOGIN_EVENT_REWARD` (`0x022D`) and exact `Crypt.decodeClientPacketOpcode` bijection; fixes for `selfcount` on `26` skills (`4283 Bloodsword Slash I` = 3) and polymorph equipment (`202692..202717`) with thread-safe resolution in `NpcEquippedGear`, `WeaponCondition`, and `LeftHandCondition`; and selective propagation of all existing subsystems to `game-server-battleroyale` (excluding quests/tutorial, `TRADE_IN`/`goodslists`, `npc_teleporter`, `LoginEvent`, and Arena of Fate, which do not exist in BR), with EGM hardening of Daeva Pass reward persistence in the lobby (`BattlePassService`, `InventoryDAO`, `BrLoadoutSnapshotManager`, `Creature.skillCoolDowns`). See `Doc and Tools (Also some Scripts)/Auditorias e Relatórios/AUDITORIA_SISTEMICA_CLASSIC_5_0_GF_REMAKE.md`.
12. **Complete navigation-system migration to BANV v2 (removal of NavMesh/Eleanor/NativePath + full port + Classic 5.0 `.nav` regeneration):** The legacy `com.lostacademy.nav` (`data/nav/`), `com.lostacademy.eleanor`, `com.lostacademy.nativepath` (`data/native-path/`), and `NavGeometry` systems were completely removed from all three GameServers (source code and `Emulador Compilado - Compiled Emulator (For Use)`). The `geoEngine.navigation.*` subsystem was fully ported (`34` classes, including `NavigationCache` with lazy/LRU loading and zero-copy reads via JDK 25 FFM `NavigationLoader`, `NavigationSnapshot`, `BlockedNodes`, `PathSearch`, `LinkWalk`, `FlightRoute`, `GeoGroundProbe`, `MovementCheck`, and the `//navdebug` command) and integrated with `GeoService`, `GeoMap`, `Terrain`, `NpcMoveController`, `WalkManager`, `AttackEventHandler`, `AttackManager`, forced movement effects, and teleport/entry/exit/instance/shutdown hooks. All `136/136` BANV v2 `.nav` files were regenerated exclusively from the official Classic 5.0 client and fully validated (`959.19 MB`, `469,563,169` nodes, `4,925` dynamic obstacle keys, `0` FFM loader failures), using the updated `Geo and Nav Builder - Official Client` (6 commits from 2026 + connected-component packing + BFS pruning `-s/--spawns`), with `NavigationCacheAndPortTest` (`5/5` on each GameServer), `817` passing JUnit tests, and all dynamic handlers compiled in Java 25 (`1,826` GF, `1,826` Remake, `194` BR).

---

## Push Procedure for Repositories with Large Deltas (HTTP 408 Resolution)

If a standard `git push` fails with `HTTP 408 Request Timeout` when repacking large deltas:

1. List pending objects: `git rev-list --objects HEAD ^origin/main`.
2. Pack only the delta with `git pack-objects --stdout`.
3. Send the pack to the `/git-receive-pack` endpoint using Git Credential Manager credentials (`git credential fill`) and update `refs/remotes/origin/main` with `git update-ref`.
