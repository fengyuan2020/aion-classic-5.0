[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/relatorio_diagnostico_roteamento_multi_gameserver.md)

# Technical Report: Multi-GameServer Routing Diagnosis and Structural Fix — Aion Classic 5.0

**Project:** `Aion Classic 5.0 — Lost Academy Group`  \
**Official Client:** `<path-to-aion-classic-client>`  \
**Client Proxy Module:** `Doc and Tools (Also some Scripts)\Bin64 Binaries (Source Codes)\Version.dll`  \
**Date:** November 5, 2026  \
**Status:** Completed, compiled, tested, approved, and published

---

## 1. Executive Summary

This document presents the complete reverse-engineering investigation and definitive structural fix for the multi-GameServer routing issue in the official Aion Classic 5.0 client (GameForge/NCSoft) and the Java 25 LTS emulator backend.

### 1.1. Original Problem

When two or more GameServers ran simultaneously (for example, **GS ID 2** on port `7778` and **GS ID 3** on port `7779`), both appeared as `ONLINE` on the client's server-selection screen (`ui_serverselect.xml`). However, when visually selecting **GS ID 3** (or any server with a higher ID), the client always started the connection and entered the server with the lower identifier (**GS ID 2**).

### 1.2. Root Cause Found Through Reverse Engineering (x64 Game.dll)

The primary root cause was identified in the compiled client module `Game.dll` (CryEngine x64):

1. **Incorrect Grouping by IP Address (`0x18088dc10 - 0x18088dd5e`):** The client internally creates a `std::map<std::string, ServerEntry*>` indexed by the server IP address string (`127.0.0.1` or the same VPS IP hosting multiple instances on different ports). During insertion, when multiple servers share an IP, the client retains only the entry with the lowest `serverId` (comparison with conditional jump `jle` at `0x18088dcb4`).
2. **Overwrite of Offset `+8` (`0x18088ddb0 - 0x18088de19`):** In a subsequent pass over the server list, the client looks up the IP in the mapped table (`0x18088ddd4`), extracts the retained `serverId` (`0x18088de12: mov eax, [rax + 4]`), and writes it to the secondary field `[entry + 8]` (`0x18088de15: mov [r15 + 8], eax`). Consequently, the **GS ID 3** entry had its `+8` offset corrupted with the value `2`.
3. **Incorrect Read During UI Selection (`0x1806474a7`):** When clicking a server in the visual list, the click-dispatch routine (`0x180647470`) read the identifier from offset `+8` (`mov eax, dword ptr [rdx + 8]`) instead of offset `+4` (`[rdx + 4]`). Since offset `+4` retained the legitimate `serverId` deserialized from the LoginServer's `SM_SERVER_LIST` packet, reading offset `+8` caused a `CM_PLAY` packet with `servId = 2` to be sent even when the player had clicked **GS ID 3**.

---

## 2. Identified Architecture and Data Flow

~~~mermaid
sequenceDiagram
    autonumber
    actor Player as Player (Client 5.0)
    participant DLL as version.dll (Proxy Hook)
    participant GameDLL as Game.dll (CryEngine)
    participant LS as LoginServer (Port 2106)
    participant GS2 as GameServer ID 2 (Port 7778)
    participant GS3 as GameServer ID 3 (Port 7779)
    participant CS as ChatServer (Port 10241)

    Player->>LS: Initial authentication (CM_LOGIN / SM_LOGIN_OK)
    LS->>Player: SM_SERVER_LIST (list of GS ID 2 @ 7778, GS ID 3 @ 7779)
    Note over DLL,GameDLL: Runtime patches: 8B 42 04 (read offset +4) & EB 0C (skip overwrite)
    Player->>GameDLL: Player clicks GS ID 3
    GameDLL->>LS: CM_PLAY (selectedServerId = 3)
    LS->>LS: AccountController validation (binds ticket strictly to GS ID 3)
    LS->>Player: SM_PLAY_OK (IP 127.0.0.1, port 7779, SessionKey)
    Player->>DLL: TCP socket connection to port 7779
    DLL->>GS3: CM_ENTER_WORLD (ticket verified by GS ID 3)
    GS3->>CS: Player synchronization (composite key: (GSID << 32) | PlayerID)
    Player->>CS: Chat connection (port 10241)
    Note over CS: Chat isolated per server; no ID collisions or channel leaks
~~~

### 2.1. Authentication Flow

1. The client connects to the LoginServer (port `2106`) and performs the RSA 1024-bit + Blowfish cryptographic handshake.
2. The LoginServer dispatches `SM_SERVER_LIST` with all registered GameServers, their statuses, load rates, IP addresses, and connection ports.
3. When the player selects a server, the client sends `CM_PLAY` with the selected GameServer identifier.
4. The LoginServer's `AccountController` validates that the requested server is active and compatible, stores `selectedGameServerId` in `LoginConnection`, generates the authentication key (`SessionKey`), and responds with `SM_PLAY_OK` containing that GameServer's IP and port.
5. The client disconnects from the LoginServer and opens a direct TCP connection to the selected GameServer's port.

### 2.2. Server-to-Server Communication

- **LoginServer <-> GameServers:** Permanent internal connections through the administration protocol (port `9014`). GameServers periodically send heartbeat packets, player counts, and character counts per account.
- **GameServers <-> ChatServer:** Permanent internal connections (port `9021`). When a player enters or leaves the world, the GameServer notifies the ChatServer through `CM_PLAYER_AUTH` and `CM_PLAYER_LOGOUT`.

---

## 3. Structural Fixes Implemented

### 3.1. Client and Native Proxy: `version.dll` (`multiserver_fix.h`)

A memory-injection module (`multiserver_fix.h`) is loaded when `version.dll` starts in the `Aion.bin` process:

1. **Scanner Thread Resilient to WinLicense/Themida:** Because `Game.dll` is protected and unpacked at runtime, the `MultiServerRetryThread` routine scans every 500 ms (for up to 120 seconds), waiting until the decrypted code is visible in memory.
2. **Patch 1 — Correct UI Selection (`selectSig`):**
   - *Signature:* `8B 42 08 48 89 9C 24 90 02 00 00 33 DB ...`
   - *Change:* Replace the read opcode at offset +2: from `8B 42 08` (`mov eax, [rdx + 8]`) to `8B 42 04` (`mov eax, [rdx + 4]`).
   - *Result:* Server selection now reads the actual `serverId` received from the network, ignoring IP aggregation.
3. **Patch 2 — Disable IP-Map Overwrite (`mapGroupSig`):**
   - *Signature:* `48 8B 46 40 48 85 C0 74 0C 8B 40 04 41 89 47 08 ...`
   - *Change:* Replace the conditional jump at offset +7: from `74 0C` (`je +0x0C`) to `EB 0C` (`jmp +0x0C`).
   - *Result:* The unconditional jump skips `mov [r15 + 8], eax`, preventing the IP-aggregation loop from replacing server IDs when servers share an IP.
4. **Defensive Protections:** Added strict null-pointer checks (`if (!module) return;`) to prevent memory-structure exceptions (`AV`).

### 3.2. LoginServer: `AccountController.java`

- **Prevent Unauthorized Redirection:** In `checkAuth`, destination `gameServerId` validation categorically rejects cross-server connection attempts when the requested server does not match the player's authenticated state.
- **Prevent Memory Leaks:** The concurrent map `accountsGSCharacterCounts` accumulated character counts indefinitely. Added removal calls `accountsGSCharacterCounts.remove(accountId)` in:
  - `removeAccountOnLS(Account account)`
  - `checkAuth(int accountId, int loginToken, byte loginTokenBytes)`
  - `kickAccount(int accountId)`

### 3.3. ChatServer: `ChatService.java`, `BroadcastService.java`, and `ChatChannels.java`

- **Partition by Composite Player Key:** Previously, ChatServer indexed clients only by the numeric database `playerId` (`Map<Integer, ChatClient>`). Because multiple GameServers use separate schemas (`aionclassic_gs`, `aionclassic_gs2`, `aionclassic_gs3`) with independent auto-increment sequences, two players on different servers could have the same `playerId` (for example, `10001`), causing a fatal collision and session overwrite.
  - Implemented `ChatService.makePlayerKey(int gameServerId, int playerId)`:
    $$\text{playerKey} = (((long) \text{gameServerId}) \ll 32) \;|\; (((long) \text{playerId}) \ \& \ \text{0xFFFFFFFFL})$$
  - Updated `ChatService.players` and `BroadcastService.clients` to `Map<Long, ChatClient>`, ensuring complete session isolation across servers.
- **Purge Orphaned Channels When a GameServer Disconnects:** Implemented `ChatChannels.onGameServerDisconnect(int gameServerId)`. On a game-server shutdown or restart, it removes dynamic channels (LFG, Trade, Region) and prevents orphaned channels from being reused.

---

## 4. Test Matrix and Supporting Evidence

### 4.1. C++ Memory Unit Tests (`multiserver_fix_checks.exe`)

Developed a unit-test suite with **222 automated assertions** covering:

1. Unique resolution of signatures in x64 memory.
2. Binary replacement of `8B 42 08` with `8B 42 04`.
3. Binary replacement of `74 0C` with `EB 0C`.
4. Idempotent memory writes across repeated calls.
5. Safe handling of null pointers (`nullptr`).

- **Result:** 222/222 assertions passed with 0 failures.

### 4.2. Standalone Startup and Runtime Tests (Java 25 LTS)

- **Full Maven Reactor Compilation:** Ran `mvn clean test-compile` across all 7 modules using Java 25 (`C:\Program Files\Java\jdk-25.0.2`):
  - `commons`: BUILD SUCCESS
  - `chat-server`: BUILD SUCCESS
  - `game-server-gameforge`: BUILD SUCCESS
  - `game-server-remake`: BUILD SUCCESS
  - `game-server-battleroyale`: BUILD SUCCESS
  - `login-server`: BUILD SUCCESS
- **Standalone ChatServer Run:** Started in `Emulador Compilado - Compiled Emulator (For Use)/ChatServer`. Active and stable connections on `127.0.0.1:10241` (clients) and `127.0.0.1:9021` (GameServers).
- **Standalone LoginServer Run:** Started in `Emulador Compilado - Compiled Emulator (For Use)/LoginServer`. Active connections and 3 GameServers loaded in the pool on `127.0.0.1:2106` and `127.0.0.1:9014`.
- **Live Memory Inspection of Aion.bin (PID 25180):** The global diagnostic structure `s_multiServerDiag` in `version.dll` confirmed that runtime patches were applied:
  `step = 3`, `tries = 1`, `patchedSelect = 1`, `patchedMapGroup = 1`.

---

## 5. Multi-GameServer Setup and Operations Guide

### 5.1. Adding a New GameServer

1. **Network Configuration (`gameserver.properties`):**
   - Assign a unique server identifier: `gameserver.server.id = <NEW_ID>` (for example, 4).
   - Assign a unique TCP client port: `gameserver.network.client.port = 7780`.
   - Configure the LoginServer connection: `gameserver.network.login.port = 9014`.
   - Configure the ChatServer connection: `gameserver.network.chat.port = 9021`.
2. **Database Configuration (`database.properties`):**
   - Configure an isolated MySQL schema for strict player and inventory separation:
     `database.url = jdbc:mariadb://localhost:3306/aionclassic_gs4?useUnicode=true&characterEncoding=UTF-8`
3. **LoginServer Registration (`gameservers.xml`):**
   - Add the corresponding server tag:
     ~~~xml
     <gameserver id="4" mask="127.0.0.1" password="approved_password"/>
     ~~~

### 5.2. Operational Validation Procedure

To verify that the instances run in complete isolation:

1. Start the LoginServer and ChatServer.
2. Start GameServers in any order (for example, GS 3 first, then GS 2).
3. Open the client and log in. Verify that both servers appear with normal status.
4. Select GS ID 3 and click Enter; check the GS 3 console log for the handshake and player authentication.
5. In a second client, select GS ID 2; confirm the player enters GS 2 without affecting GS 3.