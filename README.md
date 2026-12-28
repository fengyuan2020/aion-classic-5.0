[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/README.md)

# Aion Classic 5.0 — Lost Academy Group

<div align="center">

<img src="Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Banner/logo-512x512.png" alt="Aion Classic 5.0" width="180" height="180" />

</div>

<p align="center">
  <img src="https://img.shields.io/badge/Aion_Classic-5.0_EU-0ea5e9?style=for-the-badge" alt="Aion Classic 5.0" />
  <img src="https://img.shields.io/badge/Java-25_LTS-f97316?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 25 LTS" />
  <img src="https://img.shields.io/badge/Documentation-English-10b981?style=for-the-badge" alt="Documentation in English" />
  <img src="https://img.shields.io/badge/Reference-GameForge_GSID_1-3b82f6?style=for-the-badge" alt="GameForge GSID 1" />
</p>

An independent **Aion Classic 5.0** emulator maintained as open source by the **Lost Academy Group** for research, technical preservation, and faithful reproduction of the official European version published by Gameforge.

> [!NOTE]
> This repository maintains its primary documentation in **English**, with **Brazilian Portuguese (PT-BR)** translations organized in the documentation tree. Only the GameForge game server is published on GitHub; Remake, Battle Royale, and Aion Emulator Generator remain under local development only. Read [`CONTRIBUTING.md`](./CONTRIBUTING.md), [`SUPPORT.md`](./SUPPORT.md), and [`CONTEXT.md`](./CONTEXT.md) before using or contributing to the project.

> [!IMPORTANT]
> **The project's client patch and `version.dll` are required for full compatibility with the emulator.** Install both following the [client patch guide](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Patch%20final%20-%20Client%205.0/README.md) before connecting the official client.

---

## Current Development Status

The indicators below reflect the known development stage of the emulator's main functional areas:

| Development area | Current progress | Notes |
| :--- | :---: | :--- |
| **PvE** | **95% complete** | Maps, quests, systems, NPCs, skills, objectives, Aion Look, Siel's Anvil, Auction House, Wardrobe, Daeva Pass, Siege, and other features. |
| **Full PvP** | **100% complete** | PvP mechanics and flows operate within the server architecture. |
| **Bard class** | **99.3% complete** | The class is fully implemented and functional; only real PvP testing remains. |

> [!WARNING]
> These percentages are **general indicators of the project's current status** and **do not guarantee** that every individual feature is free from bugs or discrepancies.

**Screenshots of the game running through the emulator:**

<p align="center">
  <img src="https://github.com/user-attachments/assets/17be89b1-0cbe-4f20-840b-b765b522f3c9" width="49%" />
  <img src="https://github.com/user-attachments/assets/c05a49d7-052e-478f-b140-2fea698a9ac1" width="49%" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/e25ff55b-37f0-4b07-bce7-1d73c431a2d7" width="49%" />
  <img src="https://github.com/user-attachments/assets/101a6157-17c4-496b-9ce2-0a6d721ff0ae" width="49%" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/33f79ad0-62a5-43f6-9e73-6b42f9c5538e" width="49%" />
  <img src="https://github.com/user-attachments/assets/027e7779-5a44-4e9c-9563-34994f51a38c" width="49%" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/7cd5d746-b083-463c-8874-7f475065fd16" width="49%" />
  <img src="https://github.com/user-attachments/assets/3abd1cd7-3eaa-4b89-8a52-0da6f210821f" width="49%" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/686ba66c-54a8-43d2-a3c3-2284153a60c9" width="49%" />
  <img src="https://github.com/user-attachments/assets/4b859cac-d4db-4f65-b46c-5aaf6010b188" width="49%" />
</p>

---

## Primary Objective

The primary objective of this project is to achieve **100% PvE fidelity to the official Aion Classic 5.0 EU published by Gameforge**.

The sole reference server used for open-source development is:

**GameServer 1 — GameForge (`GSID 1`)** (`Código Fonte - Source Code/game-server-gameforge`).

Every implementation must be **identical to the official Gameforge reference**; improvements are accepted only to fix a bug demonstrably present on the official server.

---

## Project Structure and Modules

```text
.
├── .github/                                      # Issue/PR templates, CODEOWNERS, and CI pipelines
├── Código Fonte - Source Code/                   # Java 25 LTS Maven project
│   ├── commons/                                  # NIO core, HikariCP pools, cryptography, GeoIP, and utilities
│   ├── login-server/                             # Authentication server (port 2106) and account management
│   ├── chat-server/                              # Real-time chat server (port 10241)
│   ├── game-server-gameforge/                    # GameServer 1 (GameForge GSID 1 | port 7777), enabled by default
│   ├── game-server-remake/                       # README only on GitHub; implementation maintained locally
│   └── game-server-battleroyale/                 # README only on GitHub; implementation maintained locally
├── Emulador Compilado - Compiled Emulator (For Use)/ # Distribution with example local configs and synchronized libraries
├── Doc and Tools (Also some Scripts)/
│   ├── Auditorias e Relatórios/                  # Technical audit reports and matrices
│   ├── Blender - Plugins/                        # Blender map and 3D model plugins (folders and ZIP files)
│   ├── Bin64 Binaries (Source Codes)/            # Native C/C++ modules, including version.dll and RTTI research
│   ├── Documentação/                             # Modular Portuguese documentation
│   ├── Geo and Nav Builder - Official Client/    # Java geodata (.geo/.mesh/.png) and BANV v2 navigation (.nav) generator
│   ├── Opcodes Oficiais - Classic 5.0/           # Official 5.0 client opcode references
│   ├── Patch final - Client 5.0/                 # Client patch and version guide in README.md
│   └── docs/                                     # Audit, PR, vulnerability, and final validation reports
```

By default, the distribution and launcher configuration (`Emulador Compilado - Compiled Emulator (For Use)/Config/config-example.json`) enables **only GameServer GameForge (`GSID 1`)** together with `ChatServer` and `LoginServer`.

---

## Requirements, Database Configuration, and Building

### Prerequisites

- **Java Development Kit (JDK) 25 LTS** (the build sets `<maven.compiler.release>25</maven.compiler.release>`).
- **Apache Maven 3.9+**.
- **MySQL 8.x** or **MariaDB 10.x** running locally or on the configured network.

### Database Configuration and Automatic Fallback

The Java servers (`ChatServer`, `LoginServer`, `GameServer-GameForge`, `GameServer-Remake`, and `GameServer-BattleRoyale`) and the Rust desktop launcher (`Aion Classic - EMULADOR.exe`) use a unified strategy with **two configuration sources**, strictly in this order:

1. **First attempt (primary source):** each server's `config/network/database.properties`.
   - Repository copies of `database.properties` contain generic reference credentials only (`127.0.0.1:3306`, user `LostAcademyGroup`, password `LostAcademyGroup`), preserving each server's schema: `aionclassic_cs`, `aionclassic_ls`, `aionclassic_gs`, `aionclassic_gs2`, and `aionclassic_gs3`.
2. **Second attempt (automatic fallback):** `Emulador Compilado - Compiled Emulator (For Use)/Config/config.json`.
   - This file is strictly **local and private** (ignored by `.gitignore` and never tracked on GitHub).
   - HikariCP initialization (`DatabaseFactory`) falls back automatically when `database.properties` is missing, empty, incomplete, or fails to connect or authenticate with MySQL.
   - Fallback credentials are used together and in isolation: the system never mixes a username from one source with a password from another or maintains two simultaneous pools.

### Installing and Configuring Local Credentials (Required)

Before starting the emulator with your own MySQL credentials:

1. Open:
   ```text
   Emulador Compilado - Compiled Emulator (For Use)/Config/
   ```
2. Rename the file, or copy it while keeping `config-example.json` intact for future repository updates:
   ```text
   config-example.json  --->  config.json
   ```
3. Open `Emulador Compilado - Compiled Emulator (For Use)/Config/config.json` and set your MySQL credentials (`url`, `host`, `port`, `user`, `password`) in the `database` and `databases` blocks.
4. **Never publish or commit `Config/config.json`.** The root `.gitignore` protects this file; `config-example.json` remains available as a public template.

> [!IMPORTANT]
> The generic credentials in `database.properties` and `config-example.json` (`127.0.0.1:3306`, user `LostAcademyGroup`, password `LostAcademyGroup`) are **for local examples and development only**. Never use default credentials in network-exposed or production environments.

### Starting Servers and Rust Launcher Behavior

- **Desktop launcher (`Emulador Compilado - Compiled Emulator (For Use)/Aion Classic - EMULADOR.exe`):**
  - The Rust executable reads `Config/config.json` automatically, using high-performance asynchronous startup without blocking the window on MySQL or synchronous process scanning, and a persistent WebView2 profile. If `Config/config.json` does not exist, it loads `Config/config-example.json` in read-only mode, without creating or overwriting `database.properties`, and asks the user to rename it to `config.json`.
  - Enabled game servers are controlled **exclusively** by the `"enabled": true` / `false` property in the `servers` block of `Config/config.json`, editable directly or through the panel's **Architecture & Ports** tab with live reload. When one or more game servers are enabled, the orchestrator prepares their databases and migrations and registers their GSIDs with `LoginServer` automatically, without additional manual steps.
  - Database checks and schema/migration preparation use the same priority as the Java servers (`database.properties` -> fallback `Config/config.json`).
  - Automatic startup order is `ChatServer` (`10241`) -> `LoginServer` (`2106`) -> enabled game servers in GSID order (open-source default: `GameServer-GameForge` on port `7777`).
- **Command line (individual servers):**
  - Run each server from its directory under `Emulador Compilado - Compiled Emulator (For Use)/<Server>` using the runtime in `../Config/java-deployment/bin/java.exe` and classpath `./libs/*`. Each instance automatically resolves `../Config/config.json` if the primary `database.properties` attempt fails.

### Troubleshooting Connection Failures

- Java server and Rust launcher startup logs identify which source connected (`database.properties` or `Config/config.json`) and the sanitized JDBC target, **never displaying passwords or tokens**.
- If both attempts fail, the system logs a unified error separately identifying the cause of **Attempt 1 (`database.properties`)** and **Attempt 2 (`Config/config.json`)**, including guidance when `Config/config.json` has not yet been created from `config-example.json`.

### Maven Build

Set `JAVA_HOME` to JDK 25 before running Maven:

```bash
mvn clean package --file "Código Fonte - Source Code/pom.xml"
```

The main generated artifacts use the `LostAcademyGroup` naming convention:

- `commons-LostAcademyGroup.jar`
- `login-server-LostAcademyGroup.jar`
- `chat-server-LostAcademyGroup.jar`
- `game-server-LostAcademyGroup.jar`

### Modules Required for the Official Client

- The project's **client patch and `version.dll` are both required for full emulator compatibility**. The `version.dll` proxy connects the client to the emulator; its source is documented in [`Version.dll`](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/README.md).
- The client patch package and its version history are documented in the [Client 5.0 patch guide](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Patch%20final%20-%20Client%205.0/README.md).

Download the official client from [Gameforge](https://gameforge.com/en-GB/play/aion_classic), download the patch from the guide above, then **copy all patch folders and files into the official client directory and replace the existing files**.

If you still have problems, consider asking an AI model such as Gemini, GPT, or Claude for help.

---

## Pull Request Policy

**Only pull requests that directly contribute to the project's primary objective will be accepted.**

Contributions must target **GameServer 1 — GameForge (`GSID 1`)**, the shared services essential to its operation (`commons`, `login-server`, `chat-server`, `version.dll`), or multilingual support.

### Contributions That Will Not Be Accepted

Pull requests will be rejected if they:

- Change the scope to other game servers;
- Introduce or mention references to **GSID 2** or **GSID 3**;
- Change the behavior of secondary servers;
- Depart from **GameForge GSID 1** compatibility;
- Introduce features incompatible with the project's purpose or depend on local paths or private credentials.

### Documentation Language and Multilingual Support

- Primary documentation on GitHub is written in **English**, with a styled link at the top to its **Brazilian Portuguese (PT-BR)** translation in the modular documentation tree.
- Only **GameForge** is published on GitHub. Remake, Battle Royale, and Aion Emulator Generator code and artifacts are maintained locally only; the game server directories may retain a public README.
- Improvements to multilingual support that let users choose their preferred language are welcome.

For the full evidence requirements, commit standards, and review criteria, read [`CONTRIBUTING.md`](./CONTRIBUTING.md).

---

## Support and Governance

This project is distributed **AS IS**, under the terms of [`LICENSE`](./LICENSE) and [`SUPPORT.md`](./SUPPORT.md). **Individual technical support is not provided** for installation, MySQL configuration, obtaining a client, or custom adjustments.

See also:

- [`CONTEXT.md`](./CONTEXT.md) — technical architecture and main flows;
- [`SECURITY.md`](./SECURITY.md) — security model and responsible disclosure;
- [`CODE_OF_CONDUCT.md`](./CODE_OF_CONDUCT.md) — community code of conduct.

---

## Aion Remake Website

**Website:** [https://aionlostacademy.com/](https://aionlostacademy.com/)

**Aion Remake** is a separate project under development by the **Lost Academy Group**.

It combines **Aion Retail** and **Aion Classic 5.0**, with modifications and restructuring intended to create a new game experience that will be made available for the community to explore and play in the future.

> [!NOTE]
> **Aion Remake is separate** from this open-source repository (**Aion Classic 5.0 — Lost Academy Group**). Pull requests here must remain aligned with the official PvE objective of **GameServer 1 (GameForge GSID 1)**.

---

## Origins and Credits

**POC Variant:** [https://github.com/acottis/aion](https://github.com/acottis/aion)

**Beyond Aion:** [https://github.com/beyond-aion/aion-server](https://github.com/beyond-aion/aion-server)

This emulator originated directly from **PoC Variant**, integrated with the **Beyond Aion Emulator** codebase, through the following evolution:

```text
Creation of the first 3.0 version, "PoC Rust Emulator".
↓
Update and adaptation into the first functional Rust 4.5 emulator.
↓
Stable, partially playable Rust emulator for 4.5 EU GameForge.
↓
Update of the Rust emulator to the partially playable 5.0 EU GameForge version.
↓
Stabilization of OPCODES and OFFSETS, making the Rust emulator compatible with the official 5.0 client.
↓
Complete port of the Rust 5.0 emulator into Beyond Aion's Java Retail 4.8 codebase.
↓
Restructuring of chat and login architecture to match Classic behavior.
↓
Packet-by-packet corrections across all servers to establish 1:1 client/server matching.
↓
Integration of all Classic 5.0 features and services.
↓
Aion Classic 5.0 — Lost Academy Group (Java 25 LTS).
↓
[PENDING] -> Conversion to a current Rust release, removing all Java code and returning the finished emulator to 100% Rust.
```

The project began as a Rust proof of concept, which we adapted and corrected for Classic 4.5. We developed the initial foundation for login, character creation, entering the game, and basic functions. When Gameforge updated to 5.0, we updated our Rust emulator as well, adapting protocols, routing, and features. We then downloaded Beyond Aion's Retail 4.8 emulator and ported the Rust emulator into it, making substantial changes, particularly to the radically different ChatServer and LoginServer structures. Many game-server behaviors had remained intact over the years, but every CM and SM packet relationship required individual auditing and testing against the EU 5.0 packet scope. The project now provides an Aion Classic 5.0 emulator with a solid, optimized structure. The planned final version will be entirely in Rust; Java is used to facilitate development until completion, when the code will be converted back to Rust class by class.

### Credits and Legal Notices

- Credit is retained for the original authors of **Rust POC - Acottis** and **Beyond Aion**, and contributors from the Aion emulation community (`LICENSE`).
- **Aion Classic 5.0 development:** Lost Academy Group.
- **Non-affiliation notice:** This independent open-source project **is not affiliated with, endorsed by, or officially connected to Gameforge 4D GmbH, NCSOFT Corporation, or Beyond Aion**. All trademarks belong to their respective owners.
