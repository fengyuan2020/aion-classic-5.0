[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Geo%20and%20Nav%20Builder%20-%20Official%20Client/README.md)

# Geo & Nav Builder — Official Client (Grouped `.geo` + BANV v2 `.nav`)

The official **Lost Academy Group** ecosystem tool for extracting and compiling geographic data (**Geodata**, grouped format) and 3D navigation graphs (**BANV v2**) directly from official Aion clients (Aion 4.8 Retail / Lost Academy and Aion Classic 5.0 EU) with **Java 25 LTS** — **100% native Java, with no Blender dependency**.

---

## Contents

1. [Architecture and Evolution (2026 Sync + BANV v2)](#architecture-and-evolution-2026-sync--banv-v2)
2. [What the Tool Does and Does Not Do](#what-the-tool-does-and-does-not-do)
3. [Prerequisites](#prerequisites)
4. [Build and Generate Files](#build-and-generate-files)
5. [Command-Line Arguments](#command-line-arguments)
6. [Install and Configure in the Emulator](#install-and-configure-in-the-emulator)
7. [Format Specification (Grouped `.geo` and BANV v2 `.nav`)](#format-specification-grouped-geo-and-banv-v2-nav)
8. [Credits and Technical References](#credits-and-technical-references)

---

## Architecture and Evolution (2026 Sync + BANV v2)

This version fully incorporates the 2026 upstream fixes from `beyond-aion/aion-geobuilder`, combined with a native generator for binary **BANV v2** `.nav` files (fully compatible with the emulator's `NavigationLoader` / `NavigationCodec` / `NavigationCache`):

1. **Geodata and Mesh Fixes (2026 Commits):**
   - Removes brushes with non-uniform scale matrices and no degenerate transforms (`non-uniformly scaled brushes`, reducing ghost entities).
   - Omits physically unreachable doors and automatically discards meshes without valid entities.
   - Stores terrain materials in optimized PNGs with consolidated names (`<worldId[,...]>_materials.png` and `<worldId[,...]>.png`) and skips `oxipng` for already optimized PNGs or when disabled (`-do`).
   - **Model-grouped `.geo` format (`210c7e6b8e` / `d218cc86c9`):** Groups every instance with the same `meshName` under one `(meshName, entryCount)` header and omits the 12 scale bytes `(1, 1, 1)` when bit `0x80` of the `type` byte is set. This reduces `.geo` size by ~54% and speeds up `GeoWorldLoader`.
   - Safely handles clients without `Levels/idabpro` and explicitly protects against truncated/corrupt `brush.lst` files (`BrushLstLoader`).
2. **Native BANV v2 Generator (`BanvNavBuilder` + `BanvCodec`):**
   - Fully replaces the old Recast triangle format (`data/nav/`) with canonical **BANV v2** at `out/navigation/<worldId>.nav`. It uses a navigable grid divided into sectors of `32 × 32` cells (`0.5 m` per cell, `16 m × 16 m` per tile), supports multiple vertical *layers* per tile, `TERRAIN` / `OFFSET` / `EXACT` heights, 8-direction connectivity packed into 4 bits per direction plus inter-tile links, and a `BlockedNodes` map for dynamic objects (`(type, id)` -> blocked node indices for doors, houses, shields, and placeable objects).
   - Supports selective CLI modes (`-ng` to generate only `.nav`, `-nn` to generate only `.geo`, and `-f` to overwrite existing outputs).
3. **No Blender Dependency and Parallel Execution:**
   - The full pipeline runs directly on the JVM, reading client `.pak` files in read-only mode, compressing meshes in parallel, and writing directly to `out/geo/` and `out/navigation/`.

---

## What the Tool Does and Does Not Do

### What It Does

- **Reads client archives directly (read-only):**
  - Supports standard ZIP `.pak` files and obfuscated Aion PAKs, automatically prioritizing patches (`z_Level.pak` / `z_*.pak` over `Level.pak`).
  - Reads the map list from `Data/World/World.pak` (`worldid.xml`) or an external XML file with `-w` (such as the emulator's `world_maps.xml`).
  - Reads materials from `Data/Material/Material.pak` (`materials.xml`) and house addresses from `Data/Housing/Housing.pak` (`client_housing_address.xml`, optional).
  - Reads each map's data from `Levels/<map>/`: `leveldata.xml`, `terrain/land_map.h32`, `mission_mission0.xml`, `brush.lst` / `brush.lstd`, and `objects.lst`.
  - Reads `.cgf` and `.cga` meshes from `Levels/common/`, `Levels/idabpro/` (when present), and `Objects/`.
- **Generates Geodata (`out/geo/`):**
  - `models.mesh`: Compressed and deduplicated mesh geometry with `materialId` and collision flags (`CollisionIntention`). For doors (`Door`), also extracts the open pose at frame `999999` with the `_state2` suffix.
  - `<worldId>.geo`: Model-grouped instances in the optimized format with the unit-scale `0x80` bit and omitted scale values.
  - `<worldId[,...]>.png`: 16-bit grayscale terrain heightmaps (deduplicated across maps with identical terrain and optimized with `oxipng`).
  - `<worldId[,...]>_materials.png`: 8-bit terrain material maps.
- **Generates BANV v2 Navigation (`out/navigation/`):**
  - `<worldId>.nav`: A binary `BANV` v2 container with 0.5 m grid navigation sectors, intra-tile and inter-tile connections, and `BlockedNodes` indices for dynamic objects (`Door`, `PlaceableObject`, `AbyssShield`, `TownObject`, `HousingBuilding`, etc.).

### What It Does Not Do

- **Does not mix client versions:** `.geo` and `.nav` files must be generated exclusively from the client that matches the target emulator version (4.8 for Lost Academy 4.8; Classic 5.0 for Aion Classic 5.0).
- **Does not edit client files or generate emulator XML:** Operates strictly in read-only mode on the client folder.
- **Does not depend on Blender or generate legacy `data/nav/` or `path.dat` files.**

---

## Prerequisites

- **Java Development Kit (JDK) 21 or later** (**JDK 25 LTS** recommended).
- **Apache Maven 3.9+** (to build, test, and assemble `target/geobuilder.jar`, `target/lib/`, and `target/oxipng/`).
- The official Aion client for the target version on a local drive (containing `Data/`, `Levels/`, and `Objects/`).

---

## Build and Generate Files

### 1. Build and Run Unit Tests

From this tool's root directory:

```powershell
mvn clean test package
```

The build creates the following under `target/`:
- `target/geobuilder.jar`
- `target/lib/` (runtime dependencies: `recast-1.5.7`, `jdom2`, `jcommander`)
- `target/oxipng/` (`oxipng.exe` / `oxipng` binaries for lossless PNG compression)

### 2. Generate Geodata (`.geo`) and BANV v2 Navigation (`.nav`)

```powershell
java -Xmx8G -jar target/geobuilder.jar "<path-to-aion-client>" -w "<path-to-world_maps.xml>" -o "./out"
```

### 3. Generate Only `.geo` or Only `.nav`

**Only `.geo` (`out/geo/`):**
```powershell
java -Xmx8G -jar target/geobuilder.jar "<path-to-aion-client>" -w "<path-to-world_maps.xml>" -o "./out" -nn -f
```

**Only BANV v2 `.nav` (`out/navigation/`), pruned with BFS from real server spawns:**
```powershell
java -Xmx12G -jar target/geobuilder.jar "<path-to-aion-client>" -w "<path-to-world_maps.xml>" -s "<path-to-data/static_data>" -o "./out" -ng -f
```

**Selected maps (`-lvl`):**
```powershell
java -Xmx4G -jar target/geobuilder.jar "<path-to-aion-client>" -lvl 110010000 -lvl 120010000 -o "./out-partial" -ng -f
```

> [!WARNING]
> **Take care when using `-lvl` to generate `.geo`:**
> `out/geo/models.mesh` will contain only meshes referenced by the maps listed with `-lvl`. Always use a separate folder (`-o "./out-partial"`) so you do not overwrite a complete `models.mesh`.

---

## Command-Line Arguments

| Argument | Required | Default | Description |
| :--- | :---: | :--- | :--- |
| `<client path>` | Yes | — | Root directory of the official Aion client. |
| `-lvl` | No | All maps | Limits generation to the specified map IDs (can be repeated). |
| `-w` | No | Client `worldid.xml` | Path to the emulator's `world_maps.xml` or a custom `WorldId.xml`. |
| `-o` | No | `./out` | Output folder (creates `geo/` and/or `navigation/`). |
| `-ng`, `--no-geo` | No | `false` | Skips `.geo`, `.png`, and `models.mesh` generation (generates only BANV v2 `.nav`). |
| `-nn`, `--no-nav` | No | `false` | Skips BANV v2 `.nav` generation (generates only `.geo`, `.png`, and `models.mesh`). |
| `-f`, `--force` | No | `false` | Overwrites existing `.geo`, `.png`, and `.nav` files in the output folder. |
| `-s`, `--spawns` | No | — | Emulator `data/static_data` directory (reads `spawns/`, `portals/portal_loc.xml`, and `teleport_location.xml`) for BFS pruning that keeps every walkable component reachable from real spawns (with safe fallback if a map has no seeds). |
| `-am` | No | `false` | Generates all terrain materials in `*_materials.png`. |
| `-do` | No | `false` | Disables `oxipng` optimization when saving terrain `.png` files. |
| `-dc` | No | `false` | Disables mesh compression in `models.mesh`. |
| `-ds` | No | `false` | Disables mesh vertex/face sorting. |
| `-v` | No | `false` | Enables verbose logs. |

---

## Install and Configure in the Emulator

| Generated Content | GameServer Destination |
| :--- | :--- |
| `out/geo/*` (`models.mesh`, `*.geo`, `*.png`) | `data/geo/` |
| `out/navigation/*.nav` (BANV v2) | `data/navigation/` |

Corresponding settings in `config/main/geodata.properties` (`GeoDataConfig.java`):

```properties
# Geodata (data/geo/)
gameserver.geodata.enable = true
gameserver.geodata.cansee.enable = true
gameserver.geodata.fear.enable = true
gameserver.geodata.npc.move = true
gameserver.geodata.materials.enable = true
gameserver.geodata.shields.enable = true

# On-demand BANV v2 navigation with LRU Cache + FFM (data/navigation/)
gameserver.navigation.enable = true
gameserver.navigation.directory = data/navigation
gameserver.navigation.lazy.enable = true
gameserver.navigation.cache.max_maps = 30
gameserver.navigation.cache.idle_unload_seconds = 300
```

---

## Format Specification (Grouped `.geo` and BANV v2 `.nav`)

### 1. Grouped `.geo` Format (`GeoWorldLoader`)

Each `<worldId>.geo` stores sequential groups by model (big-endian):
- `meshName`: `uint16 length` + ASCII bytes
- `entryCount`: `uint16`
- For each of the `entryCount` instances:
  - `pos`: `3 × float32` (`x, y, z`)
  - `rotation`: `9 × float32` (3×3 matrix)
  - `typeAndFlags`: `uint8` — bits `0..6` = `EntryType`; bit 7 (`0x80`) = `1` when scale is unit `(1, 1, 1)` and omitted from the stream, or `0` followed by `scale` (`3 × float32`)
  - `id`: `uint16` (door, house, town, event, or placeable-object identifier)
  - `level`: `uint8`

### 2. BANV v2 Binary Format (`<worldId>.nav` — `BanvCodec` / `NavigationCodec`)

Big-endian container compatible with zero-copy decoding via **JDK 25 Foreign Function & Memory (`NavigationLoader`)**:

| Field | Type | Description |
| :--- | :--- | :--- |
| `magic` | `byte[4]` | ASCII signature `"BANV"`. |
| `version` | `int32` | Format version (`2`). |
| `tileCount` | `int32` | Number of tiles in the map (`16 m × 16 m` each). |
| `fingerprint` | `int64` | Integrity signature for the source geodata. |
| `payloadLength` | `int32` | Encoded sector payload size in bytes. |
| `payload` | `byte[payloadLength]` | Varints/zigzag with `sectorCount`, `nodeCount`, sectors (`UNIFORM` / `PARTIAL`, `RULE_OPEN`, `RULE_WHOLE_CENTIMETRES`, `TERRAIN`/`OFFSET`/`EXACT` heights, 4-bit intra-sector links, and inter-tile links in 16-byte borders). |
| `blockedCount` | `int32` | Number of dynamic objects that block mesh nodes. |
| `blockedEntries[i]` | `uint8 type`, `uint16 id`, `varint count`, `varint[count] nodeIds` | Node indices blocked while object `(type, id)` is active in the instance. |

---

## Credits and Technical References

- **Upstream GeoBuilder:** [beyond-aion/aion-geobuilder](https://github.com/beyond-aion/aion-geobuilder)
- **Lost Academy / Aion Classic 5.0 Emulator:** Lost Academy Group
- **Libraries and utilities:** [Recast4j](https://github.com/recast4j/recast4j) (voxelizes `Heightfield` / `CompactHeightfield` for BANV v2), [oxipng](https://github.com/shssoichiro/oxipng), JDOM2, and JCommander.
- **Format references:** [PyFFI](https://github.com/niftools/pyffi) and [Cryengine-Converter](https://github.com/Markemp/Cryengine-Converter).
