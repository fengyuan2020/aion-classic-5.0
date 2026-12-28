[🇧🇷 **Português**](../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Blender%20-%20Plugins/README.md)

# Blender — Aion Classic 5.0 Plugins

Official plugins for the **[Aion Classic 5.0 — Lost Academy Group](https://github.com/kamidaki/aion-classic-5.0/)** project for viewing, inspecting, and editing Aion maps and 3D models directly in **Blender 4.0 through 5.2+ LTS** (100% native Python, without external dependencies).

---

## Available Plugins

| Plugin | Installable package (`.zip`) | Documentation | Purpose |
| :--- | :--- | :--- | :--- |
| **Map Importer and Editor** (`importador-mapas-lostacademy`) | [`importador-mapas-lostacademy.zip`](./importador-mapas-lostacademy.zip) | [`README.md`](./importador-mapas-lostacademy/README.md) · [`CONTEXT.md`](./importador-mapas-lostacademy/CONTEXT.md) | Imports complete maps (`Level.pak`), terrain (`land_map.h32`), lights, water, collisions, and NPCs, and supports visual editing with direct saving to `Level.pak`. |
| **3D Model Importer** (`importador-modelos3d-lostacademy`) | [`importador-modelos3d-lostacademy.zip`](./importador-modelos3d-lostacademy.zip) | [`README.md`](./importador-modelos3d-lostacademy/README.md) · [`CONTEXT.md`](./importador-modelos3d-lostacademy/CONTEXT.md) | Visual asset library, 3D viewer, `.cal`/`.caf` animation player, CGF/skeleton/UV/material editor, and safe export with `.bak`/`.pak.bak` backups. |

---

## Quick Installation in Blender

1. In Blender (**4.0 through 5.2+ LTS**), open **Edit** > **Preferences** > **Extensions / Add-ons**.
2. In the options menu (upper right), select **Install from Disk...**.
3. Choose the desired `.zip`:
   - [`importador-mapas-lostacademy.zip`](./importador-mapas-lostacademy.zip)
   - [`importador-modelos3d-lostacademy.zip`](./importador-modelos3d-lostacademy.zip)
4. Enable the newly installed add-on and open the sidebar (`N`) in the 3D Viewport.

> [!NOTE]
> Generating **Geodata (`.geo` / `.mesh` / `.png`)** and **NavMesh (`.nav`)** files for the emulator **does not depend on Blender** — use the native Java/Recast4j tool documented in [`../Geo and Nav Builder - Official Client/README.md`](../Geo%20and%20Nav%20Builder%20-%20Official%20Client/README.md).
