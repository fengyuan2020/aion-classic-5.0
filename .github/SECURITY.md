[🇧🇷 **Português**](../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/.github/SECURITY.md)

# Security Policy and Vulnerability Disclosure — Aion Classic 5.0 (Lost Academy Group)

The security of the **Aion Classic 5.0 — Lost Academy Group** ecosystem is based on server-authoritative architecture (**Zero-Trust Client Architecture**) and strict sanitation of version-controlled configuration.

---

## 1. Actively Supported Versions and Components

| Component | Technology | Support status |
| :--- | :--- | :---: |
| **Java 25 backend (`commons`, `login-server`, `chat-server`)** | Java 25 LTS (jdk-25.0.2) | Supported |
| **GameServer GameForge (`game-server-gameforge` - GSID 1)** | Java 25 LTS / DB `aionclassic_gs` | Supported (default) |
| **Standalone proxy hook (`version.dll`)** | C/C++ (MSVC v143 x64/x86) | Supported |
| **Legacy Java versions (8 / 11 / 17 / 21) or Javolution dependencies** | — | Discontinued |

---

## 2. Reporting Vulnerabilities

**NEVER open a public issue to report exploitable security vulnerabilities.**

To report security problems:

1. Use the official private GitHub channel: **[Report a Vulnerability (GitHub Security Advisories)](https://github.com/kamidaki/aion-classic-5.0/security/advisories/new)**.
2. Provide a detailed description, exact reproduction steps, and the observed impact.
3. Avoid publishing credentials, sensitive memory dumps, or attack payloads in public comments.

---

## 3. Repository Security Guidelines

* **No real credentials in the repository:** `database.properties`, `network.properties`, and `config-example.json` use local example values only (`127.0.0.1:3306`, username/password `LostAcademyGroup`). The local `Emulador Compilado - Compiled Emulator (For Use)/Config/config.json`, real credentials, tokens, and private keys must never be submitted.
* **Local network isolation:** the control panel and local administrative endpoints must remain restricted to loopback (`127.0.0.1`).
* **NIO network and GeoIP validation:** `GeoIPFilterService` and packet deserializers maintain strict buffer bounds checks.
* **Mitigated vulnerability record:** consult `AUDITORIA_VULNERABILIDADES.md`.
