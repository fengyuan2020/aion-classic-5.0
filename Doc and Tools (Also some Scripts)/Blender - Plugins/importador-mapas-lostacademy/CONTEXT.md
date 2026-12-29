[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Blender%20-%20Plugins/importador-mapas-lostacademy/CONTEXT.md)

# Aion Blender Toolkit: Architecture and Development Reference (`CONTEXT.md`)

**Document Version:** 2.2.0 (Toolkit Version: 2.2.0 — Full Map at 60+ FPS / PT-BR Routes / Live Toggle)
**Target Environment:** Blender 4.0–5.2+ LTS, Python 3.11+ (native Blender Python)
**Repository:** [`kamidaki/aion-classic-5.0`](https://github.com/kamidaki/aion-classic-5.0/)
**Repository Location:** `Doc and Tools (Also some Scripts)/Blender - Plugins/importador-mapas-lostacademy`
**Installable Package (.ZIP):** `Doc and Tools (Also some Scripts)/Blender - Plugins/importador-mapas-lostacademy.zip`
**Supported Installation Methods:** Install from a `.zip` archive or select the source folder directly in Blender.

---

## 1. Project Purpose and Scope

The **Aion Blender Toolkit (Map Editor & Importer)** is a professional, modular Python add-on for Blender, providing end-to-end tools for CryEngine 1 / Aion Classic 3D assets and world maps:
1. **Asset Importer:** Imports static `.cgf` meshes and animated `.cga` entities with full material and texture fidelity.
2. **Level Importer:** Loads maps spanning multiple square kilometers directly from official `Level.pak` files or extracted folder structures.
3. **Shader and PBR Material Interpreter:** Converts CryEngine fixed-function and programmable shader techniques into modern Blender 4.0–5.2 `Principled BSDF` node trees, including normal maps, specular gloss, glow emission, and two-sided alpha clipping.
4. **Terrain Shadows (Baked Lightmaps):** Automatically integrates `cover_low_shadow.dds` (or data from `terrainlm.pak`) using `ShaderNodeMix` nodes in `MULTIPLY` mode within multi-layer terrain blending.
5. **Authoritative NPC and Monster Spawning:** Extracts and places creatures and NPCs from `world.pak` (`client_world_*.xml`) and `npcs.pak` (`client_npcs.xml`) with lightweight GPU Indirect Draw instancing.
6. **Granular Import Controls:** Independent toggles for Terrain, Buildings, Props, Vegetation, Water, Effects, Lights, Shadows, Collision, and NPCs, plus LOD 0–3 filtering.
7. **Real-Time Environmental Animation:** Animates wind-swaying vegetation, waves on bodies of water, and UV coordinate flow during viewport timeline playback.
8. **Interactive Map Authoring:** Supports editing world structures, scattering vegetation with natural rotation/scale, and sculpting terrain directly in Blender Sculpt Mode.
9. **Direct-Save Exporter (Game-Ready):** Serializes modified scene objects back to official binary formats (`brush.lst`, `objects.lst`, `land_map.h32`, `mission_mission0.xml`) and repacks the client `Level.pak`, automatically creating `.pak.bak` backups.

---

## 2. Directory and Module Architecture

```text
importador-mapas-lostacademy/
├── __init__.py                 # Add-on entry point; registers properties, operators, UI, and menus
├── README.md                   # Usage tutorial, workflow guide, and troubleshooting manual
├── CONTEXT.md                  # Technical specification for developers and AI agents (this document)
│
├── config/                     # Settings, constants, and 60+ FPS performance profiles
│   ├── __init__.py
│   ├── performance_profiles.py # LOW/BALANCED/HIGH profiles and Eevee/Viewport 60 FPS tuning
│   └── settings.py             # Default paths, wind constants, and scales
│
├── core/                       # Core PAK engine and low-level asset resolution
│   ├── __init__.py
│   ├── pak_engine.py           # AionPakArchive, XOR-32 deobfuscation, AionCatalogIndex, unpacker, and repacker
│   └── resource_resolver.py    # Multi-level CGF resolver (loose files -> map cache -> common -> PAKs)
│
├── formats/                    # Pure binary and XML parsers/serializers (no Blender dependencies)
│   ├── __init__.py
│   ├── cgf/                    # CryEngine CGF/CGA binary format
│   │   ├── __init__.py
│   │   ├── parser.py           # Chunk-table reader (Nodes, Geometries, Materials, Controllers, Hitboxes)
│   │   ├── diagnostics.py      # Format chunk-coverage diagnostics
│   │   ├── shader_semantics.py # Parses .csl techniques and .csi includes directly from shaders.pak
│   │   └── texture_sequences.py# Decodes diffuse texture frame sequences
│   └── level/                  # Aion / CryEngine map-format parsers and serializers
│       ├── __init__.py
│       ├── brush.py            # Binary brush.lst reader/writer (structures, buildings, bridges, props)
│       ├── objects.py          # Binary objects.lst reader/writer (vegetation and foliage placement)
│       ├── terrain.py          # Binary land_map.h32 reader/writer (16-bit terrain heightfield)
│       ├── leveldata.py        # leveldata.xml parser (dimensions, water level, material list)
│       ├── npc_spawns.py       # Self-aligned BXML parser for client_world_*.xml and client_npcs.xml
│       ├── mission_placeables.py # Parser and serializer for mission_mission0.xml updates
│       └── ...
│
├── materials/                  # Material management and shader-graph construction
│   ├── __init__.py
│   ├── texture_loader.py       # DDS loader with header inspection (128 bytes) and O(1) deduplication
│   ├── shader_interpreter.py   # CryEngine -> Principled BSDF node generator (diffuse, normal, specular, alpha)
│   ├── material_manager.py     # Deduplication, material cache, and CGF slot assignment
│   ├── terrain_materials.py    # Multi-layer terrain blend shaders
│   └── water_materials.py      # Liquid surface shaders (water and lava)
│
├── animations/                 # Real-time environmental animation systems
│   ├── __init__.py
│   ├── wind_system.py          # Dual-sine harmonic deformation of vegetation with fixed trunks
│   ├── water_animation.py      # Procedural WAVE displacement modifiers for bodies of water
│   ├── uv_scroll.py            # Scripted drivers for TexShift-based UV coordinate scrolling
│   ├── cga_animator.py         # Keyframe extrapolation for CGA rotation controllers
│   └── environment_animation.py# Master scene-animation coordinator
│
├── editing/                    # Authoring tools, metadata tracking, and scene serialization
│   ├── __init__.py
│   ├── roundtrip_tracker.py    # Tracks object provenance, indices, and matrices (collect_scene_changes)
│   ├── terrain_editor.py       # Syncs Blender-sculpted Z elevations back to land_map.h32
│   ├── object_editor.py        # Terrain raycast vertical alignment and random scattering with jitter
│   └── level_serializer.py     # Serializes Blender scene changes back to map files
│
├── exporters/                  # Client packaging and export pipeline
│   ├── __init__.py
│   └── level_exporter.py       # One-click Direct Save: serialize scene -> pack Level.pak -> backup
│
├── importers/                  # High-level Blender scene builders
│   ├── __init__.py
│   ├── cgf_importer.py         # CGF mesh builder, UV mapper, and material assigner
│   ├── level_importer.py       # Map orchestrator (terrain, brushes, objects, water, lighting, NPCs)
│   ├── level_instances.py      # GPU Indirect Draw mesh instancing
│   ├── level_jobs.py           # Categorizes and deduplicates jobs (Buildings, FX, Props, etc.)
│   ├── level_templates.py      # Groups and manages CGF templates in the hidden .Level_Templates collection
│   ├── npc_importer.py         # NPC instancing with CGF loading and terrain raycast snapping
│   ├── terrain_blend_nodes.py  # Terrain blend node tree with shadow lightmap (Multiply RGB)
│   └── level_summary.py        # Run report and import statistics
│
├── properties/                 # Custom Blender properties and scene settings
│   ├── __init__.py
│   └── scene_properties.py     # bpy.types.Scene.aion_settings (granular toggles, LODs, paths)
│
├── operators/                  # Blender operators (UI actions and import/export)
│   ├── __init__.py
│   ├── import_cgf.py           # AION_OT_import_cgf
│   ├── import_level.py         # AION_OT_import_level_folder
│   ├── export_level.py         # AION_OT_direct_save, AION_OT_export_level, AION_OT_repack_level
│   └── editing_operators.py    # AION_OT_snap_to_terrain, AION_OT_randomize_transforms, AION_OT_sync_terrain
│
├── ui/                         # 3D Viewport sidebar UI (N-panel)
│   ├── __init__.py
│   └── panels.py               # AION_PT_main_panel, level_io, granular_options, direct_save, live_environment
│
└── validation/                 # Automated test suite and benchmark scripts
    ├── __init__.py
    ├── run_tests.py            # Automated runner with 10 headless validations
    └── benchmark_import.py     # Benchmark script for load time and datablock counts
```

---

## 3. Supported Aion Data Formats

| Format | In-Game Role | Reader Module (Parser) | Serializer / Exporter Module |
| :--- | :--- | :--- | :--- |
| **`Level.pak`** | Compressed map archive | `core.pak_engine.AionPakArchive` | `core.pak_engine.pack_level_directory` |
| **`brush.lst`** | Fixed structures, bridges, buildings | `formats.level.brush.parse_brush_lst` | `formats.level.brush.write_brush_lst` |
| **`objects.lst`** | Foliage/vegetation instances | `formats.level.objects.parse_objects_lst` | `formats.level.objects.write_objects_lst` |
| **`land_map.h32`** | 16-bit terrain heightfield | `formats.level.terrain.parse_land_map_h32` | `formats.level.terrain.write_land_map_h32` |
| **`leveldata.xml`** | Map bounds, water, materials | `formats.level.leveldata.parse_leveldata` | Direct preservation without modification |
| **`mission_mission0.xml`** | Placed mission entities | `formats.level.mission_placeables` | `update_mission_placeables_xml` |
| **`staticdeferredlights.lst`** | Point lights and markers | `formats.level.static_lights` | Direct preservation without modification |
| **`client_world_*.xml`** | 3D NPC spawns | `formats.level.npc_spawns.parse_world_spawns_bxml` | Read-only query |
| **`client_npcs.xml`** | NPC metadata and models | `formats.level.npc_spawns.parse_npc_templates_bxml` | Read-only query |
| **`cover_low_shadow.dds`** | Terrain shadow lightmap | `importers.terrain_blend_nodes` | Multiply RGB node |
| **`.cgf`** | CryEngine geometry and materials | `formats.cgf.parser.get_cgf` | Build scene meshes |
| **`.cga`** | Animated entity and controllers | `formats.cgf.parser.get_cgf` | `animations.cga_animator` |
| **`.csl` / `.csi`** | Client shader definitions | `formats.cgf.shader_semantics` | `materials.shader_interpreter` |
| **`.dds`** | DirectDraw Surface textures | `materials.texture_loader` | `bpy.data.images.load` |

---

## 4. Subsystem Behavior

### 4.1. PAK Engine and XOR Deobfuscation
Aion `.pak` files use a ZIP-format variant with:
- Custom 4-byte signatures: Local Header (`0xafb4fcfb`), Central Directory (`0xafb4fefd`), and End of Central Directory / EOCD (`0xafb4faf9`).
- Stream obfuscation: Data is compressed using raw Deflate (Method 8, `wbits=-15`) or stored without compression (Method 0), then XORed against a cyclic 32-byte window generated from a static 1056-byte master table (`AION_XOR_TABLE`).
- The `deobfuscate_stream(data)` method in `core.pak_engine` uses fast loops that unpack 64-bit integers (`struct.unpack_from("<Q")`), processing more than 100 MB/s per core in pure Python.

### 4.2. Global Catalog Index (`AionCatalogIndex`)
Aion client assets are distributed across hundreds of separate PAK files:
- `levels/common/Mesh_Textures_000.pak` through `106.pak`
- `Textures/*.pak`
- `objects/*.pak`
- `Data/World/world.pak` and `Data/NPCs/npcs.pak`
- `Shaders/shaders.pak`

`AionCatalogIndex` reads only Central Directory headers (64 bytes per entry), without decompressing entry contents, and builds in-memory hash tables:
1. `_path_to_pak_entry`: Complete lowercase relative path -> `(pak_path, entry)`.
2. `_basename_to_pak_entry`: File basename (`cliff_01.dds`) -> `(pak_path, entry)`.

More than 1,800 PAK files are indexed in under 2 seconds, enabling immediate constant-time $O(1)$ lookups.

### 4.3. Authoritative NPC Spawning and Lightweight Hardware Instancing
- **BXML Boundary Detection:** CryEngine BXML files have variable-length headers (6 or 7 bytes). `parse_npc_templates_bxml` and `parse_world_spawns_bxml` search for token patterns (`"npc_client".encode("utf-16le")` and `"npc_infos".encode("utf-16le")`) and align the cursor to an even 2-byte boundary, ensuring 100% stable extraction of UTF-16LE tags.
- **Hardware Instancing:** Instead of instancing entire collections with `bpy.data.objects.new(name, None)` (which burdens the dependency graph and slows Material Preview), each instance is created with `bpy.data.objects.new(name, template_mesh.data)`. Blender's GPU groups the instances into a single indirect draw call.
- **Terrain Vertical Alignment:** NPCs with elevated Z positions are projected vertically onto the terrain mesh using a downward raycast, ensuring visual contact with the ground.

### 4.4. Material Preview and Terrain Shadow Optimizations
- **Texture Deduplication:** `TextureLoader` keeps `_image_cache`, mapping canonical paths to `bpy.data.images` and avoiding redundant DDS loads into video memory.
- **DDS Header Inspection (128 Bytes):** Reads only the binary `DDS_HEADER` structure to obtain dimensions and FourCC without unnecessarily decoding the full mipmap stream from disk.
- **Shadow Lightmap (`cover_low_shadow.dds`):** A `ShaderNodeMix` in `MULTIPLY` mode multiplies terrain detail textures by the static shadow map, reproducing CryEngine terrain shadows without real-time dynamic-light calculations.
- **Optimized Transparency:** Foliage and transparent elements use `HASHED` / `DITHERED`, avoiding freezes caused by depth-sort calculations in Eevee Next.

---

## 5. Coding Standards and Maintenance Guidelines

When maintaining or extending this project:
1. **Strict Separation of Responsibilities:**
   - Binary parsers and serializers in `formats/` must NEVER import Blender modules (`bpy`). They must remain pure Python libraries that can be tested independently.
   - Scene-object construction belongs in `importers/`.
   - Scene tracking and serialization belong in `editing/` and `exporters/`.
   - Visual menus and panels belong in `ui/`.
2. **Zero External Dependencies:** Do not add pip packages or external compiled libraries. The add-on must work immediately in any standard Blender LTS installation.
3. **Lossless Preservation:** Never discard unknown bytes in CryEngine files. All parsers must retain unknown header fields and trailing bytes (`trailing_bytes`).
4. **Minimal, Non-Destructive Changes:** The exporter should rewrite only records the user actively changed in Blender, preserving the binary identity of unchanged elements.
5. **Continuous Validation:** After changing any parser, serializer, or shader interpreter, always run the automated test suite:
   ```powershell
   $env:AION_CLIENT_ROOT = "<path-to-aion-classic-client>"
   blender -b --python "validation/run_tests.py"
   ```
   Ensure that all tests pass before delivering changes.

## 11. Version 2.2.0 Updates (Full Map, PT-BR Routes, and No Post-Load Freeze)

- **False Cancellation and Post-Import Freeze Fixed (`importers/level_importer.py`, `importers/terrain_importer.py`, `config/performance_profiles.py`):**
  - Fixed a bug in `level_importer.py` where `finally:` unconditionally called `cancel_ev.set()` when the generator completed, producing a false “Import canceled by user.” message.
  - Removed 28 unused materials from terrain preview slots after creating the unified graph (`1 single shader`), eliminating an approximately 2-minute Eevee shader-compilation freeze.
  - `apply_viewport_60fps_optimization()` and `frame_viewport_on_map()` now iterate over all `window_managers` with `clip_end = 50000.0`, including when called from `bpy.app.timers`.
- **Full Map at 60+ FPS (`core/pak_engine.py`, `importers/level_instances.py`, `importers/liquid_surface_importer.py`, `importers/water_importer.py`, `importers/particle_effects_importer.py`):**
  - Vegetation (`objects.lst`) is automatically instanced with Geometry Nodes (`AION_PointInstancer`) and separated into subcollections (`Trees & Forest`, `Bushes & Flowers`, `Grass & Cover`).
  - Fixed translucent water (`BLEND`/`BLENDED`, real alpha and tint) and added support for multiple `<WaterVolume>` elements via `create_water_volumes()`.
  - Extended indexing to `Effects/*.pak` and `Data/skybox/*.pak`, with sliced creation using shared sprite meshes and worker pre-staging (`prepare_particle_effects_stage_data`).
- **Spawns, Walking Routes, and PT-BR Nameplates (`formats/level/npc_spawns.py`, `core/client_provider.py`, `importers/npc_importer.py`, `importers/armature_importer.py`):**
  - Loads `l10n/<language>/data/z_Patch001.pak` and `data.pak` (default `BRA`) before falling back to Korean.
  - Reads spawns and routes (`walker_id` -> `npc_walker.xml`) from emulator `static_data` (or client XML), applying continuous `Linear + CYCLES` cycles and CAF `walk`/`idle` NLA cycles with vertical PT-BR text plates by category.
- **Instant Live Toggle (`properties/scene_properties.py`, `ui/panels.py`):**
  - All visual categories are enabled by default (`import_collision=False`), with `update=` callbacks that hide/show collections and adjust the `AION_TerrainShadowMultiply` factor in real time without reloading the map.

## 10. Architecture Updates (Versions 2.0.0–2.1.0 — Linear Pipeline, Thread Safety, and No Freezes)

- **Non-Blocking Execution via `bpy.app.timers` (`operators/import_level.py`, `properties/scene_properties.py`, `ui/panels.py`):**
  - Removed `RUNNING_MODAL` and `wm.progress_begin` (which could capture input/cursor during imports through `ImportHelper`). `_LevelImportRunner` executes slices <= 6 ms in `bpy.app.timers`, with a **Cancel Import** button (`aion.cancel_level_import`), live progress in the `Aion Map` panel, and guaranteed cleanup on errors, cancellation, and scene changes (`load_pre`).
- **Thread Safety, Atomic Writes, and No Leaks (`core/pak_engine.py`, `core/client_provider.py`, `formats/cgf/shader_semantics.py`, `materials/texture_loader.py`):**
  - Protects `AionPakArchive`, `AionCatalogIndex` (LRU capped at 16 open PAKs), `AionClientPakResolver`, `get_pak_resolver()`, `_DIAGNOSTICS_TLS` in `formats/cgf/parser.py`, and `_SHADER_BLOCK_INDEX` with `RLock`/TLS. Files in `.aion_cache` are written atomically (`.tmp` + `os.replace`); signature reads for `OADTENC1` are limited to 8 bytes; handles close at the end of each stage and on exit.
- **Main-Thread Freezes Removed and False `NoDraw` Errors Fixed:**
  - `importers/cgf_importer.py` and `importers/level_instances.py`: `_LAST_IMPORT_REPORT` is always updated (`no_geometry_for_mode` / `empty_mesh`); sliced `iter_load_cgf` reading (including sliced warm-up by sub-material in multi-material nodes) avoids transient links in `context.scene.collection`; assigns data in batches with `foreach_set` and merges static templates (`iter_merge_static_template_meshes`) with `bpy.data.batch_remove`.
  - `importers/terrain_importer.py`, `terrain_blend_nodes.py`, `environment_importer.py`, `cga_entities_importer.py`, `npc_importer.py`, `level_importer.py`: builds terrain with `foreach_set` and reads `mission_mission0.xml` in the background; places NPCs using $O(1)$ bilinear interpolation over the terrain height grid (without blocking `BVHTree`/`ray_cast`); keeps flat instances under `.TEMPLATES` instead of creating 300+ extra subcollections; and writes a concise report to the status bar instead of a large popup.
