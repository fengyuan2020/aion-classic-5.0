[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/Auditoria_MainMenu_Classic_5_0/05_INSTANCE_QUEUE_INFO.md)

# Classic 5.0 Technical Audit — Function 05: Instance Queue Info

## 1. Function Identification

- **Main Menu function:** `Instance Queue Info`
- **UI category:** `Contents`
- **Official widget (`game_menu_dialog.xml`):** `menu_indun`
- **Final status:** **100% audited, fixed, validated, and synchronized (Classic 5.0)**

## 2. Official Client Evidence & Reverse Engineering (REA / Ghidra)

- **REA Evidence ID:** `ev_e62f8d763fdb70cdf1711e3f91454ec8f7d8ac5b0272d19e37ed8e0c6ec5cea9`
- **Analyzed binary:** `bin64/Game.dll` (`SHA-256: 26dc343465c976c0c0cb81e5fe274811f5cb1ba090fcf7e44f3c7768defbe8e2`)
- **Official Classic 5.0 client BXML files:**
  - `europe/World/client_instance_cooltime.xml`
  - `europe/World/client_instance_init.xml`
  - `europe/World/client_matchmaker.xml`
- **Virtual addresses (VAs) and contracts verified in `Game.dll`:**
  - **S_INSTANCE_DUNGEON_COOLTIMES (0x008C) @ 0x18077CAF0..0x18077CB1D:** 9-byte header + per-player: [D objId][H validCount] + validCount * 22 bytes ([D id][D 0][D remSec][H enterCount][H extra][H 0][D 0]) + [S name]
  - **C_MATCHMAKER_INFO (0x01AB / dec 0x00D9):** Registration, cancellation, and confirmation in instance queues

## 3. Network Protocol (CM / SM)

| Packet | Opcode | Wire size | Description |
| :--- | :--- | :--- | :--- |
| `SM_INSTANCE_INFO` | `S 0x008C (140)` | `9 + player blocks` | Instance cooldowns and entry counts for the player and group |
| `CM_INSTANCE_INFO` | `C 0x0183` | `8 bytes` | Instance cooldown query |
| `CM_AUTO_GROUP` | `C 0x01AB` | `12 bytes` | Matchmaker / instance queue actions |

## 4. Emulator Architecture (Code, XML/XSD, and SQL)

### Main files (GameForge reference)
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/serverpackets/SM_INSTANCE_INFO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_INSTANCE_INFO.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/network/aion/clientpackets/CM_AUTO_GROUP.java`
- `Código Fonte - Source Code/game-server-gameforge/src/com/aionemu/gameserver/services/AutoGroupService.java`

### Static data and persistence (MySQL + SQLite HA)
- `data/static_data/instance_cooltimes/instance_cooltimes.xml`
- `data/static_data/auto_group/auto_group.xml`

## 5. Audit Findings (including EGM)

- **Overflow and negative values in `SM_INSTANCE_INFO`:** `(int) (cooldown.getReuseTime() - now) / 1000` truncated to `int` **before** dividing by 1000, corrupting cooldowns over 24 days and allowing negative values after expiration.
- **`enterCount` mapped as `writeD` instead of `writeH` + `writeH`:** According to `Game.dll 0x18077CAF0`, the 22-byte record uses `[H enterCount][H extraEnterCount][H 0][D 0]`.
- **NPE in `CM_INSTANCE_INFO`, `CM_AUTO_GROUP`, and `AutoGroupService`:** Missing `player == null` guards in `getSearchEntry`, `isSearching`, and `cancelRegistration`, plus unsynchronized removal in `removeSearchEntry`.

## 6. Implemented Fixes

- Fixed `SM_INSTANCE_INFO` to calculate `(cooldown.getReuseTime() - now) / 1000L` as a `long`, clamp it to `[0, Integer.MAX_VALUE]`, and explicitly serialize `[D id][D 0][D remSec][H enterCount][H 0][H 0][D 0]`.
- Added `player == null` guards in `CM_INSTANCE_INFO`, `CM_AUTO_GROUP`, and `AutoGroupService` (`isSearching`, `getSearchEntry`, `cancelRegistration`, and `removeSearchEntry`).

## 7. Propagation Across the 3 Game Servers

- **Phase 1 — GameForge (reference):** 100% applied, tested (`MainMenuClassic50AuditTest.function05_instanceInfo22ByteEntryAndCooldownClamp`), and synchronized.
- **Phase 2 — Remake:** 100% propagated and validated in the Remake test suite.
- **Phase 3 — Battle Royale (private / Gitignored):** `CM_INSTANCE_INFO` propagated; `CM_AUTO_GROUP` and `SM_INSTANCE_INFO` preserve `BrAutoGroupService` and the Battle Royale empty-mode behavior.

## 8. Automated Validation

- `MainMenuClassic50AuditTest#function05_instanceInfo22ByteEntryAndCooldownClamp` (checks the 22-byte entry, clamping without extreme-cooldown overflow, and null safety in `AutoGroupService.cancelRegistration`).
