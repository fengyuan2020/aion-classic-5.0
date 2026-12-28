[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/SUPPORT.md)

# Support Guide and Scope — Aion Classic 5.0 (Lost Academy Group)

<p align="center">
  <a href="./README.md"><img src="https://img.shields.io/badge/README-Main-3b82f6?style=for-the-badge" alt="README" /></a>
  <a href="./CONTRIBUTING.md"><img src="https://img.shields.io/badge/Contributing-CONTRIBUTING.md-0ea5e9?style=for-the-badge" alt="CONTRIBUTING" /></a>
</p>

> [!CAUTION]
> # NO INDIVIDUAL TECHNICAL SUPPORT
> **Aion Classic 5.0 — Lost Academy Group** is distributed strictly **AS IS** for educational, research, and technical preservation purposes (see [`LICENSE`](./LICENSE)).
> **We do not provide individual technical support, installation consulting, local environment troubleshooting, or private assistance.**

---

## 1. What Is NOT Supported

Please do not open issues requesting personal assistance or support for:

1. Installing or configuring MySQL / MariaDB or recovering access to it;
2. Configuring JDK 25 / Maven or operating system environment variables;
3. Providing or downloading commercial game clients (the project follows a strict *Bring Your Own Client* model);
4. Errors caused by third-party antivirus software, Visual C++ redistributables, or local firewall blocks;
5. Customization requests for commercial private servers or support for secondary servers outside the scope of **GameServer 1 — GameForge GSID 1**.

---

## 2. Basic Self-Service Checks (Technical Reference)

To run the emulator locally in its default configuration (**GameServer 1 — GameForge GSID 1**):

1. **JDK 25 and build:** Check that `JAVA_HOME` points to JDK 25 and build with `mvn clean package --file "Código Fonte - Source Code/pom.xml"`.
2. **Local database (default example):** Make sure the `aionclassic_ls`, `aionclassic_cs`, and `aionclassic_gs` schemas are accessible according to your configuration at `127.0.0.1:3306` (local example user/password: `LostAcademyGroup` / `LostAcademyGroup`).
3. **Service order:** `ChatServer` (10241) $\to$ `LoginServer` (2106) $\to$ `GameServer-GameForge` (7777 / GSID 1). Secondary modules are disabled by default in `Emulador Compilado - Compiled Emulator (For Use)/Config/config-example.json` (rename it to `config.json` to set local fallback credentials).
4. **Client and `version.dll` proxy:** The project patch and `version.dll` are required for full compatibility. See the [`version.dll` guide](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/README.md) and the [Client 5.0 patch guide](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Patch%20final%20-%20Client%205.0/README.md) for instructions, including how to build the DLL for your local client.

---

## 3. Filing Valid Bug Reports

Use public issues only for reproducible bugs related to the official PvE objective (**GameForge GSID 1**). Use the [bug report form](.github/ISSUE_TEMPLATE/bug_report.yml), provide an objective comparison with official Gameforge EU behavior, and include reproduction records.
