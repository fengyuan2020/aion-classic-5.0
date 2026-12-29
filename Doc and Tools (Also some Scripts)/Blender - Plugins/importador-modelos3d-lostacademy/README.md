[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Blender%20-%20Plugins/importador-modelos3d-lostacademy/README.md)

# Lost Academy — 3D Model Importer (Aion Model Library)

Native asset library, 3D viewer, skeletal-animation player, and transactional editor for CryEngine `.cgf` / `.cga` / `.cal` / `.caf` models, built for **Blender 4.0–5.2+ LTS** and integrated with **[Aion Classic 5.0 — Lost Academy Group](https://github.com/kamidaki/aion-classic-5.0/)**.

---
Screenshots captured during testing (the plugin is far from complete; estimated at about 60%. The remaining 40% covers animations, states, visual and sound effects, and other work.)
<img width="1907" height="1042" alt="image" src="https://github.com/user-attachments/assets/893abccd-854d-479e-bbc7-4583d3743cbd" />
<img width="3839" height="1041" alt="image" src="https://github.com/user-attachments/assets/2f18896d-2440-49fc-897c-4663063c8c7a" />
<img width="1916" height="1016" alt="image" src="https://github.com/user-attachments/assets/e8918550-e040-448a-9732-6ef76ce8df28" />
<img width="1897" height="963" alt="image" src="https://github.com/user-attachments/assets/84663423-b5b3-443a-b3b7-f2743b3ac377" />

## Overview: Complete Bidirectional Pipeline

The **3D Model Importer (Aion Model Library)** turns Blender into a workstation for visual inspection, rigging, animation, and transactional editing of Aion models across the complete cycle:

$$\mathbf{CLIENT} \longrightarrow \mathbf{INDEXING} \longrightarrow \mathbf{VIEWING} \longrightarrow \mathbf{EDITING} \longrightarrow \mathbf{SAVING} \longrightarrow \mathbf{CLIENT}$$

Whether you are inspecting and adjusting official characters, monsters, weapons, armor, and wings, or creating and exporting new NPCs and models from scratch, the add-on provides studio-lit viewing, real-time animation playback, and safe writes with automatic `.bak` / `.pak.bak` backups.

---

## Key Features

### 1. Asset Indexer and Fast Search
- **Recursive Scanning (`indexer/scanner.py`):** Finds models (`.cgf`, `.cga`), skeletons, animation lists (`.cal`), and keyframe sequences (`.caf`) in loose folders and `.pak` files (standard ZIP and XOR-32), without loading entire meshes into memory.
- **Category Classification:** Organizes assets into categories such as `NPC`, `MONSTER`, `CHARACTER`, `WEAPON`, `ARMOR`, `WINGS`, `PET_MOUNT`, `BUILDING`, `PROP`, `VEGETATION`, `OBJECT`, and `EFFECT`.
- **Instant Search and Disk Cache:** Supports filters by name, ID, path, and category, saving metadata to `.aion_model_index.json` and PNG thumbnails to `.aion_model_thumbs/`.

### 2. Multi-Client Support
Automatically detects and adapts to different generations of Aion clients:
- **GameForge Classic (EU) / Classic 5.0:** BXML templates and `.pak` archives with XOR-32 obfuscation.
- **Retail 4.8 / Hybrid Layouts:** UTF-8/UTF-16 XML and standard ZIP `.pak` archives.
- **3.9 Legacy Clients:** UTF-16LE XML with BOM and legacy CryEngine layouts.

### 3. 3D Viewer, Audio, VFX, and Animation Player
- **Isolated Stage (`Aion_Model_Viewer`):** Manages loaded objects with three-point studio lighting (Key, Fill, and Rim) and support for aligning multiple models (`stage_layout.py`).
- **Camera and Viewport Presets:** Shortcuts for Front, Side, Top, Perspective/Orthographic views, and automatic framing.
- **`.cal` Sequencer and Transport:** Lists animations associated with a model (`idle`, `walk`, `run`, `attack`, etc.) with play, pause, stop, and frame-step controls.
- **Audio and Visual Effects:** Experimental support for discovering audio (`sound_provider.py`) and applying elemental visual effects in the scene (`effect_provider.py`).

### 4. Integrated Editors
- **Mesh and Geometry (`mesh_editor.py`):** Quick access to *Edit Mode*, *Sculpt Mode*, and recalculation of outward-facing normals.
- **UV Coordinates (`uv_editor.py`):** Angle-based UV unwrapping and island packing.
- **Skeleton and Armature (`skeleton_editor.py`):** Add, rename, and reparent bones while synchronizing vertex groups.
- **Materials and Textures (`material_editor.py`):** Adjust *Principled BSDF* settings (*roughness*, emission, *backface culling*) and reassign texture slots.
- **Model Creator and Cloner (`model_creator.py`, `model_cloner.py`):** Converts Blender meshes to `.cgf` with UVs, materials, and skinning weights, or clones existing assets.

### 5. Safe Save Pipeline and Emulator Integration
- **Safe by Default (`allow_client_write = False`):** Changes are written to a safe export directory, protecting client files from accidental writes.
- **Atomic Staging and Backups:** Validates headers before writing, creates `.bak` / `.pak.bak` backups automatically, and supports restoration (*rollback*) from a backup.
- **NPC Metadata Exporter (`emulator_exporter.py` / `client_exporter.py`):** Helps generate `npc_templates.xml` entries for the emulator (`AION_EMULATOR_ROOT` or the repository-local tree at `Código Fonte - Source Code/game-server-gameforge/data/static_data/npcs/npc_templates.xml`).

---

## Installation and Setup

The add-on supports **two installation methods in Blender 4.0–5.2+ LTS**:

### Method A: Install from a `.zip` File (Recommended)
1. Find the distributable package in the repository:
   ```text
   Doc and Tools (Also some Scripts)/Blender - Plugins/importador-modelos3d-lostacademy.zip
   ```
2. In Blender, open **Edit** > **Preferences** > **Extensions / Add-ons**.
3. Open the options menu in the upper-right and choose **Install from Disk...**.
4. Select `importador-modelos3d-lostacademy.zip`.
5. Search for the add-on and enable:
   `Import-Export: Lost Academy - 3D Model Importer (Aion Model Library)`

### Method B: Install from an Extracted Folder or Direct Copy
1. Copy the `importador-modelos3d-lostacademy` folder from `Doc and Tools (Also some Scripts)/Blender - Plugins/` into your Blender add-ons directory:
   ```text
   %APPDATA%\Blender Foundation\Blender\<version>\scripts\addons\importador-modelos3d-lostacademy
   ```
2. Or create a symbolic link to the repository folder, restart Blender, and enable the add-on in **Preferences > Add-ons**.

---

## Step-by-Step Usage Guide

1. **Detect and Scan the Client:**
   - Open the **Aion Models** tab in the 3D Viewport's right sidebar (`N`).
   - Under **Client Setup**, select your Aion installation root (or click Detect), then run **Scan Client Assets**.
2. **Search and Load:**
   - Select a category (`NPC`, `MONSTER`, `WEAPON`, etc.) and filter by name or ID.
   - Click **Load in Viewer** to load the model on the `Aion_Model_Viewer` stage.
3. **Animations:**
   - Expand the animation subpanel, choose a `.cal` sequence, and use **Play / Pause** and **Stop**.
4. **Edit and Save:**
   - Edit the mesh, bones, UVs, or materials in Blender as usual.
   - Leave `Allow Client Write` unchecked to export to the safe folder, or explicitly enable it when you want to write with automatic `.bak` / `.pak.bak` backups.

---

## Automated Test Suite

Run the headless validation scripts with `AION_CLIENT_ROOT` set to the Aion client directory:

```powershell
$env:AION_CLIENT_ROOT = "<path-to-aion-classic-client>"
blender -b --python "validation/run_model_tests.py"
```

### Main Tests Covered in `validation/`
- `run_model_tests.py`: Main suite covering add-on registration, client discovery, scanner, cache/database, thumbnails, model/rig/animation loading, camera controls, mesh/skeleton/material editors, safe saves, and rollback.
- `test_roundtrip.py`: Binary write/read validation (`.cal`, `.caf`, `.cgf`).
- `test_npc_export.py`: NPC metadata, export, and multi-model layout validation.
- `test_shugo_walk.py`, `test_sound_and_vfx.py`, `test_indexer.py`, `test_fixes.py`, `audit_client_coverage.py`.

---

## Directory Architecture

```text
importador-modelos3d-lostacademy/
├── __init__.py                    # Add-on registration and bl_info
├── README.md                      # Installation and usage guide
├── CONTEXT.md                     # Technical specification and binary formats
├── config/
│   ├── __init__.py
│   └── settings.py                # Categories, caches, and AION_CLIENT_ROOT configuration
├── core/
│   ├── __init__.py
│   ├── change_tracker.py          # Change tracking and SHA-256 hashes
│   ├── client_detector.py         # Client generation/flavor detection
│   ├── client_provider.py         # Unified access layer for assets and PAKs
│   ├── pak_engine.py              # ZIP and XOR-32 reading/atomic updates
│   └── transaction_manager.py     # Temporary staging, .bak/.pak.bak backups, and rollback
├── formats/
│   ├── cgf/                       # Parsers and writers for CGF, CGA, CAL, CAF, and skeletons
│   └── dds/                       # DDS header inspector (128 bytes)
├── indexer/                       # Scanner, dependency graph, cache, and thumbnails
├── providers/                     # Model, rig, animation, shader, sound, and VFX builders
├── viewers/                       # Studio stage, lineup, camera, display, and player
├── editors/                       # Mesh, UV, rig, animation, material, creator, and cloner editors
├── exporters/                     # Direct save, loose export, NPC metadata, and emulator export
├── properties/                    # Scene properties and UI lists
├── operators/                     # Blender operators (N-Panel)
├── ui/                            # Interface panels and menus
└── validation/                    # Blender headless validation scripts
```

---

## Credits and License

- Developed by the **Lost Academy Group** team in the [https://github.com/kamidaki/aion-classic-5.0/](https://github.com/kamidaki/aion-classic-5.0/) repository.
- External Python dependencies: **none** (100% Python standard library + Blender's native `bpy` / `mathutils`).
