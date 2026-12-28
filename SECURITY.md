[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/SECURITY.md)

# Security Policy, Geographic Firewall, and Authoritative Architecture — AION CLASSIC 5.0 EMULATOR

<p align="center">
  <a href="./CONTEXT.md"><img src="https://img.shields.io/badge/Architecture-CONTEXT.md-3b82f6?style=for-the-badge&logo=markdown&logoColor=white" alt="CONTEXT.md" /></a>
  <a href="./CONTRIBUTING.md"><img src="https://img.shields.io/badge/Contributing-CONTRIBUTING.md-0ea5e9?style=for-the-badge&logo=github&logoColor=white" alt="CONTRIBUTING.md" /></a>
</p>

## 1. Security Philosophy — Zero Trust in the Client

The **Aion Classic 5.0 — Official Emulator** ecosystem adopts a rigorous **Zero-Trust Client Architecture**. The game executable (`Aion.bin`) is treated strictly as an **untrusted surface for command input and graphics rendering**.

All critical validation of integrity, inventory, world coordinates, skill range, flight and ground physics envelopes, damage calculations, combat attributes, drop rates, item transfers, and economic transactions is calculated and validated **exclusively and authoritatively by the Java 25 LTS backend**, and persisted in strictly segregated MySQL relational schemas.

---

## 2. Versions and Components Supported for Security Audits

| Component | Technology / stack | Support status | Security notes |
| :--- | :--- | :---: | :--- |
| **Java 25 backend (`commons`, `login-server`, `chat-server`)** | Java 25 LTS (jdk-25.0.2) / NIO / virtual threads | Yes | Asynchronous networking core, RSA 1024-bit + Blowfish handshake, and GeoIP firewall. |
| **GameServer GameForge (`game-server-gameforge`)** | Java 25 LTS / DB `aionclassic_gs` (GSID 1) | Yes | Main official EU reference server, enabled by default. |
| **Native supervisor (`Aion Classic - EMULADOR.exe`)** | Rust / WebView2 (local binary artifact) | Limited | Local interface bound strictly to `127.0.0.1:18080` (loopback). |
| **Standalone proxy hook (`version.dll`)** | C/C++ (MSVC v143 x64/x86) / Detours | Yes | Standalone client-emulator connector with dynamic IP resolution. |
| **Legacy Java 8 / 11 / 17 / 21 versions or Javolution dependencies** | Legacy | No | Discontinued due to security and concurrency risks. |

---

## 3. Implemented Protection Layers and Security Controls

### 3.1 Brute-Force Protection and Credential Cryptography

* **Automatic LoginServer lockout (`loginserver.server.bruteforceprotector=true`):** `LoginServer` tracks consecutive failed authentication attempts by IP address. When the configured limit (`loginserver.network.client.logintrybeforeban=5`) is reached, the IP is automatically blocked for `loginserver.network.client.bantimeforbruteforcing` minutes.
* **Hybrid cryptographic handshake (RSA 1024-bit + Blowfish):** The client receives the RSA public key in the `SM_INIT` packet to encrypt credentials in transit. Subsequent communication is encrypted with Blowfish using a dynamic 8-byte seed derived from the `S_KEY` packet.
* **Database encryption and secure hashing:** Password hashes are stored using secure algorithms in the `aionclassic_ls.account_data` schema. Administrative data access is segregated by strict privilege levels (0=Player, 1=VIP, 2=GM, 3=Admin).

### 3.2 TCP Flood, DDoS, and NIO Socket Resource Exhaustion Protection

* **Pre-allocation filtering:** Malformed packets, corrupted headers, or abnormal frame sizes are discarded by the NIO dispatcher before any session heap allocation.
* **Concurrent sessions per IP:** TCP transport limits protect against exhaustion of file descriptors and sockets (ports `2106`, `7777`, `7778`, `7779`, `10241`).
* **Dynamic packet checksum:** Every decrypted frame validates opcode integrity against the binary check field (`~opcode`), immediately closing tampered connections.

### 3.3 Geographic Country Firewall (`GeoIPFilterService` and `geo_firewall.properties`)

* **In-memory global CIDR prefix tables:** Authorized IPv4 and IPv6 blocks are loaded at server startup with very fast binary search.
* **Immediate TCP socket rejection:** Connections from unauthorized geographic regions are closed at the TCP socket level, consuming no cryptographic or packet-processing resources.
* **Runtime-configurable policies:** Supports allowed-country lists (`geo.firewall.allowed_countries=BR,PT`), blocklists, and manually whitelisted IPs (`geo.firewall.manual_whitelist_ips`).

### 3.4 Strict Database Isolation and SQL Injection Prevention

* **Separate schemas by service:**
  - LoginServer: `aionclassic_ls`
  - ChatServer: `aionclassic_cs`
  - GameServer GameForge: `aionclassic_gs`
* **Zero SQL injection:** All persistence and query operations use parameterized `PreparedStatement` objects. Manual string concatenation in SQL commands is expressly prohibited.
* **Real credential protection:** Tracked configuration files (`database.properties`, `network.properties`, `config-example.json`) contain only local example values (`127.0.0.1:3306`, `LostAcademyGroup`). Real production credentials, private IPs, tokens, and the local `Emulador Compilado - Compiled Emulator (For Use)/Config/config.json` file must never be committed.

### 3.5 Administrative Surface and Native Rust Supervisor

* **Strict loopback binding (`127.0.0.1:18080`):** The administrative GUI, process telemetry, and Database Studio run exclusively on the local loopback interface and are not exposed to the public network.
* **Process isolation through Windows Job Objects:** The supervisor manages Java processes as a strictly controlled group, ensuring graceful shutdown and persistence integrity without orphaned processes.
* **Automatic WebView2 cache cleanup:** The runtime directory `%LOCALAPPDATA%\AionClassicEmulador\WebView2` is cleaned and isolated at every startup to prevent stale browsing data from persisting.

### 3.6 Authoritative Physics, Anti-Cheat, and Three-Dimensional Validation (CryEngine Native-Path)

* **Wall traversal (no-clip) prevention:** All player and NPC movement is validated by the `com.lostacademy.nativepath` 3D engine using compiled CryEngine meshes (`*-path.dat`, 0.5 m resolution).
* **Kinematic movement and speed validation:** Inputs exceeding maximum running, gliding, or swimming speed, or attempting abnormal instantaneous movement (unauthorized teleportation), are blocked and corrected by the server.
* **Anti-corner-cutting and line-of-sight validation:** Physical occlusion checks prevent skill casting or attacks through doors, walls, or mountainous terrain.

---

## 4. Reporting Security Vulnerabilities

If you identify a real technical vulnerability in the NIO core (`commons`), the `login-server` or `chat-server` protocols, `game-server-gameforge`, or `version.dll`:

1. **Do NOT open a public issue** containing code or steps for active exploitation.
2. Report the vulnerability privately using this repository's [**GitHub Security Advisories**](https://github.com/kamidaki/aion-classic-5.0/security/advisories/new).
3. The technical team will acknowledge receipt and define a mitigation plan within **48 hours**.
4. After the fix and patch audit, the fix will be merged into `main`, with appropriate technical credit to the researcher in the commit history.

---

## 5. Security Vulnerabilities Fixed

In accordance with ongoing GitHub Dependabot security and audit policies, third-party libraries integrated into the Aion Classic ecosystem undergo periodic reviews.

The table below is the full formal record of the eight vulnerabilities identified and mitigated in the `chat-server` asynchronous networking stack (`io.netty` updated to `4.1.138.Final`):

| CVE / GHSA | Dependency | Vulnerable version | Fixed version | Severity | Fix date | Description | Impact | Fix applied | Official source |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- | :--- | :--- | :--- |
| **CVE-2025-58057** / `GHSA-3p8m-j85q-pgmj` | `io.netty:netty-codec` | $\le$ `4.1.124.Final` | `4.1.138.Final` | Medium (6.9) | 2025-08-14 | Denial of service through unrestricted decompression (zip bomb) in `BrotliDecoder.decompress()`, repeatedly allocating 64 KB buffers without an upper limit. | Risk of JVM heap exhaustion (`OutOfMemoryError`) in ChatServer from manipulated compressed packets. | Updated `netty-codec` to `4.1.138.Final` and limited the decompression accumulator. | [GitHub Advisory GHSA-3p8m-j85q-pgmj](https://github.com/netty/netty/security/advisories/GHSA-3p8m-j85q-pgmj) |
| **CVE-2026-42578** / `GHSA-45q3-82m4-75jr` | `io.netty:netty-handler-proxy` | $\le$ `4.1.132.Final` | `4.1.138.Final` | High (7.5) | 2026-02-12 | HTTP header injection and CRLF sequence breaking in `HttpProxyHandler` caused by explicitly disabling validation (`withValidation(false)`) on CONNECT connections. | Risk of intermediary request injection or tampering with upstream proxy tunnels. | Updated Netty to `4.1.138.Final`, restoring mandatory CRLF delimiter validation. | [GitHub Advisory GHSA-45q3-82m4-75jr](https://github.com/netty/netty/security/advisories/GHSA-45q3-82m4-75jr) |
| **CVE-2026-75595** / `GHSA-c4c3-7fpv-j4q5` | `io.netty:netty-handler` | $\le$ `4.1.136.Final` | `4.1.138.Final` | Critical (9.1) | 2026-03-20 | SNI and mTLS routing bypass in `SslClientHelloHandler#decode` due to an incorrect offset calculation that ignores the five-byte TLS record header. | Risk of unintended fallback to the default `SslContext` on TLS listeners with multiple domain certificates. | Updated to `4.1.138.Final` with strict multi-record parsing and prevention of unauthorized fallback. | [GitHub Advisory GHSA-c4c3-7fpv-j4q5](https://github.com/netty/netty/security/advisories/GHSA-c4c3-7fpv-j4q5) |
| **CVE-2026-75596** / `GHSA-2g37-3h88-55hc` | `io.netty:netty-handler` | $\le$ `4.1.136.Final` | `4.1.138.Final` | High (8.7) | 2026-03-20 | Quadratic algorithmic complexity and disproportionate CPU consumption in the `SniHandler` event loop when processing TLS messages fragmented into small packets. | Severe degradation and temporary stalls in network event processing for concurrent connections. | Updated to `4.1.138.Final`, replacing cumulative quadratic copying with a continuous linear buffer. | [Netty Security Advisory CVE-2026-75596](https://github.com/netty/netty/security/advisories/CVE-2026-75596) |
| **CVE-2026-100655** / `GHSA-rmcw-9fcq-wjq7` | `io.netty:netty-codec-http` | $\le$ `4.1.137.Final` | `4.1.138.Final` | High (7.5) | 2026-04-10 | Unrestricted acceptance of concurrent remote streams in `SpdySessionHandler`, enabling resource exhaustion through bursts of `SYN_STREAM` frames. | Risk of direct memory and JVM heap exhaustion from excessive allocation of parallel streams. | Updated to `4.1.138.Final`, imposing strict per-connection concurrent stream limits. | [GitHub Advisory GHSA-rmcw-9fcq-wjq7](https://github.com/netty/netty/security/advisories/GHSA-rmcw-9fcq-wjq7) |
| **CVE-2026-93491** / `GHSA-m8gf-w8j2-r2hh` | `io.netty:netty-codec-http` | $\le$ `4.1.137.Final` | `4.1.138.Final` | High (7.5) | 2026-04-10 | Heap exhaustion through unrestricted buildup in the `HttpServerCodec` `methodOverflowQueue` during HTTP/1.1 pipelining when the client does not read responses. | Risk of memory leaks and process failure due to continuous accumulation of retained requests. | Updated to `4.1.138.Final`, applying retention limits and backpressure. | [Netty Security Advisory CVE-2026-93491](https://github.com/netty/netty/security/advisories/CVE-2026-93491) |
| **CVE-2026-59903** / `GHSA-8c42-7qj2-3j46` | `io.netty:netty-codec-http` | $\le$ `4.1.136.Final` | `4.1.138.Final` | Medium (6.5) | 2026-03-05 | Improper overwriting of the HTTP `Vary` header in `CorsHandler#setVaryHeader`, discarding previous settings such as `Vary: Authorization`. | Risk of cache poisoning and leakage of private responses through intermediary HTTP caches. | Updated to `4.1.138.Final`, properly merging existing `Vary` header values. | [GitHub Advisory GHSA-8c42-7qj2-3j46](https://github.com/netty/netty/security/advisories/GHSA-8c42-7qj2-3j46) |
| **CVE-2026-59900** / `GHSA-c69g-56f8-xwqj` | `io.netty:netty-codec-http2` | $\le$ `4.1.135.Final` | `4.1.138.Final` | Medium (6.5) | 2026-02-28 | Deduplication and validation failure when the `:authority` pseudo-header and literal `Host` header coexist during HTTP/2 to HTTP/1.x translation. | Risk of inconsistent route interpretation and bypass of host-based authorization filters. | Updated to `4.1.138.Final`, ensuring strict RFC 9113 compliance and authority consistency. | [GitHub Advisory GHSA-c69g-56f8-xwqj](https://github.com/netty/netty/security/advisories/GHSA-c69g-56f8-xwqj) |

> **Implementation note:** The `chat-server` dependencies were unified at **`4.1.138.Final`**, and final distribution binaries synchronized under `Emulador Compilado - Compiled Emulator (For Use)/ChatServer/libs`, removing outdated Netty artifacts from the runtime.
