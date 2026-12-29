[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Blender%20-%20Plugins/importador-modelos3d-lostacademy/CONTEXT.md)

# Lost Academy — 3D Model Importer (Aion Model Library): Technical Specification (`CONTEXT.md`)

**Repository:** [https://github.com/kamidaki/aion-classic-5.0/](https://github.com/kamidaki/aion-classic-5.0/)
**Target Environment:** Blender 4.0–5.2+ LTS (native Blender Python, no external dependencies)
**Repository Location:** `Doc and Tools (Also some Scripts)/Blender - Plugins/importador-modelos3d-lostacademy`
**Installable Package (.ZIP):** `Doc and Tools (Also some Scripts)/Blender - Plugins/importador-modelos3d-lostacademy.zip`

---

## 1. Architectural Mission

The **3D Model Importer (Aion Model Library)** implements a bidirectional (*round-trip*) pipeline directly inside Blender for inspecting, rigging, animating, and transactionally editing Aion 3D assets:

$$\mathbf{CLIENT} \longrightarrow \mathbf{INDEXING} \longrightarrow \mathbf{VIEWING} \longrightarrow \mathbf{EDITING} \longrightarrow \mathbf{SAVING} \longrightarrow \mathbf{CLIENT}$$

---

## 2. Technical Principles and Project Constraints

1. **Zero External Dependencies:** 100% standard Python (`io`, `struct`, `shutil`, `tempfile`, `hashlib`, `xml.etree.ElementTree`) plus Blender's native API (`bpy`, `mathutils`).
2. **Complete Decoupling:** Isolated from `importador-mapas-lostacademy`, using relative imports within the package to avoid namespace or cache collisions.
3. **Lossless Preservation (`patch_cgf`):** Official `.cgf` models contain proprietary chunks (such as morph targets `0xCCCC000F`, controllers, and physical bounds). The patch preserves unchanged chunks byte for byte and updates only modified tables.
4. **Transactional Safety:**
   - Default state: `allow_client_write = False` (writes are routed to a safe export directory).
   - Direct writes to the client require explicit confirmation, validate payloads in a temporary directory, create `.bak`/`.pak.bak` backups, and use atomic replacement.
5. **Multi-Client Support:** Automatically detects and adapts file layouts for **GameForge Classic (EU) / Classic 5.0**, **Retail 4.8**, and **3.9 Legacy**.

---

## 3. CryEngine Binary Format Specification

### 3.1. CGF Chunk Hierarchy (CryTek Geometry File)
Aion `.cgf` models use the file signature `0xFFFF0000` (chunk versions `0x744` / `0x745` / `0x750`).

| Chunk Type | Hex ID | Header | Payload Structure |
| :--- | :--- | :--- | :--- |
| **Mesh** | `0xCCCC0000` | 16 bytes | Flags (weights, colors), counts (vertices, UVs, faces), positions + normals (`Point3`), face indices, UV coordinates, UV indices per face, skin weights (`CryBoneVertex`), and vertex colors (RGB). |
| **Material** | `0xCCCC000C` | 16 bytes | Material name, shader semantics, and paths to diffuse, normal/bump, specular, and emission textures. |
| **Node** | `0xCCCC000B` | 16 bytes | Node name, parent/child IDs, and local 4×4 transform matrix. |
| **BoneAnim** | `0xCCCC0003` | 16 bytes | Bone hierarchy (`bone_id`, `parent_id`, `num_children`, `ctrl_id` uint32) and reserved block. |
| **BoneNameList** | `0xCCCC0005` | Direct | Bone count followed by null-terminated ASCII names. |
| **BoneInitialPos** | `0xCCCC0012` | Direct | Bone count followed by 12-float affine matrices (3×3 rotation + translation in centimeters). |
| **MorphTargets** | `0xCCCC000F` | 16 bytes | Vertex-delta tables for expressions and customization. |

> [!IMPORTANT]
> **Order of Skin Weights and Vertex Colors in `MESH_CHUNK_DESC_0744`:**
> Skin weights (`CryBoneVertex`) are serialized **before** vertex colors (`vertex_colors`). Reading colors before weights shifts the stream by 3 bytes per vertex. The canonical order used by the parser is:
>
> $$\text{Vertices} \to \text{Faces} \to \text{UVs} \to \text{Face UVs} \to \mathbf{Skin\ Weights} \to \mathbf{Vertex\ Colors}$$

### 3.2. CAF Keyframe Structure (CryTek Animation File)
- **Signature:** `0xFFFF0002`
- **Timing chunk (`0xCCCC0008`):** `ticks_per_frame` (default 160 ticks = 1/30 s), `frame_start`, and `frame_end`.
- **Controller chunks (`0xCCCC000D`):** `ctrl_id` uint32 matching an entry in `BoneAnim` + array `[time_int, pos_x, pos_y, pos_z, quat_x, quat_y, quat_z, quat_w]`.
- **Coordinate conversion:**
  - Blender quaternions: `(w, x, y, z)`; CryEngine: `(x, y, z, w)`.
  - Position scale: 1 meter in Blender = 100 centimeters in CryEngine.

### 3.3. CAL Catalog (CryTek Animation List)
Text file mapping animation states to relative `.caf` files:
```text
nidle_001 = NPC/ShugoMale/ShugoMale_nidle_001_loop.caf
nwalk_001 = NPC/ShugoMale/ShugoMale_nwalk_001_loop.caf
nrun_001  = NPC/ShugoMale/ShugoMale_nrun_001_loop.caf
dead      = NPC/ShugoMale/ShugoMale_dead.caf
```

### 3.4. `.pak` Files and Atomic Updates
- Supports standard Zip 2.0 packages (`Stored` and `Deflate`) and obfuscated packages with **XOR-32** (a cyclic table over the first 1024 bytes).
- `update_pak_archive()` writes to a temporary file, recalculates CRC-32 and Central Directory offsets, validates integrity, and atomically replaces the original after creating a `.pak.bak` backup.

---

## 4. Add-on Subsystems

- **`indexer/`:** `scanner.py` scans PAKs/directories and reads templates in `client_npcs`; `asset_database.py` maintains an in-memory index and JSON cache; `thumbnail_generator.py` creates PNG icons in `.aion_model_thumbs/`.
- **`providers/`:** `model_provider.py`, `skeleton_provider.py`, `animation_provider.py`, `material_provider.py`, `texture_provider.py` (`V_blender = 1.0 - V_cry`), `npc_provider.py`, `mannequin_provider.py`, `sound_provider.py`, `effect_provider.py`, and `export_provider.py`.
- **`editors/`:** `mesh_editor.py`, `uv_editor.py`, `skeleton_editor.py`, `animation_editor.py`, `material_editor.py`, `model_creator.py`, and `model_cloner.py`.
- **`viewers/`:** `viewer_stage.py` (the `Aion_Model_Viewer` collection and three-point lighting), `stage_layout.py`, `viewport_controls.py`, `display_modes.py`, and `animation_player.py`.
- **`exporters/` and `core/transaction_manager.py`:** `direct_saver.py`, `loose_exporter.py`, `client_exporter.py`, `npc_metadata.py`, and `emulator_exporter.py` (resolves via `AION_EMULATOR_ROOT` or the repository-relative root for `Código Fonte - Source Code/game-server-gameforge/data/static_data/npcs/npc_templates.xml`).

```mermaid
flowchart TD
    A["User starts Save"] --> B{"allow_client_write?"}
    B -- "No" --> C["Export to Safe Folder"]
    C --> D["Write loose CGF/CAF/DDS"]
    B -- "Yes" --> E["Binary Pre-validation"]
    E --> F["Temporary Staging"]
    F --> G[".bak / .pak.bak Backup"]
    G --> H["Atomic Replacement / PAK Update"]
    H --> I["Record in ChangeTracker"]
    H -- "I/O Error" --> J["Abort and Automatic Rollback"]
```

---

## 5. Maintenance and Validation Guidelines

- Keep modules in `formats/` independent of `bpy` so they can be tested in isolation with standard Python.
- Never add local absolute paths to code or documentation. Use `AION_CLIENT_ROOT`, `AION_EMULATOR_ROOT`, or a path relative to `Path(__file__)`.
- Run the headless tests after changes:

```powershell
$env:AION_CLIENT_ROOT = "<path-to-aion-classic-client>"
blender -b --python "validation/run_model_tests.py"
```
