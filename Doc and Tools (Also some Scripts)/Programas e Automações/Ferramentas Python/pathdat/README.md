[🇧🇷 **Português**](../../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Programas%20e%20Automa%C3%A7%C3%B5es/Ferramentas%20Python/pathdat/README.md)

# Client 5.0 path.dat (official navigation grid)

Decoded on 27/10/2026 from official captures. The full format is described at the top of `pathdat_50.py`.

| File | Purpose |
|---|---|
| `pathdat_50.py` | Reader for any map (`PathDat(worldId)`): layers, heights, blocking, and the explicit graph (type 16) |
| `valida_capturas.py` | Compares against official ground points (S_MOVE/S_PUT_NPC) collected from captures |
| `astar_50.py` | A* on the grid (8 directions, file links, fall cost) + smoothing that follows the links |
| `voltas_captura.py` | Compares official return paths (after S 183) with A*: `voltas_captura.py <captura.pkl> <mapa>` |
| `furos.py` | Lists passages taken by the official server that are missing from the graph |
| `compara_lost.py` | Measures the `com.lostacademy.nativepath` reader against official points |
| `pathdat_leitor.py` + `pathdat_volta_df1.py` | First reader (type 16 only) and the A* that reproduces the official return path and fall of mob 210365 in DF1 |

## Results
- All 118 `data/native-path/*/*.dat` files parse through the end of the file (310050000, 330040000, and 800050000 are 512 m, not the 1024 in world_maps).
- 122,052 official ground points across 10 maps: 99.10% with |dz| < 0.15 m, 0.45% < 0.5 m (ramp).
- 0 of 792 official points at cell centers fall in a blocked cell.
- Grid search reproduces the official return path in DF1: the same corner, fall from 308.90 → 297.71, and endpoint.

## Pathfinding (stairs/ramp capture 27/10 03:01, map 220040000 + DF1)
- 43 of 44 official return paths reproduced (deviation <= 1.5 m; 41 <= 1.0 m), including the 79.4 m straight line that crosses the ramp.
- Rules followed by the official server: a type 16 node can only be entered from a side with a link (the ramp's side does not allow climbing);
  the sector boundary applies in both directions; the smoothing line follows links and ignores interpolated height
  (which is why the mob "passes through" ramps and stairs); a fall breaks the straight line and costs ~0.4 x its height.
- Cross-sector link (u32): bits 7–31 = absolute node offset in block 1 (23,759/23,759); with offset 0/1 the destination
  is a simple layer and bits 0–6 are not yet understood (82–95% match the floor by height) -> use the nearest floor.
- 1 case not reproduced: the fall was chosen in a 0.7 m tie with the ramp.

## Client-derived spawns (27/10)
- `extrai_spawns_cliente.py <saida>`: reads the 137 `levels/*/mission_mission0.xml` files from the 5.0 client (`SP` objects = NPC/mob, `HSP` = gather),
  maps name -> ID using `client_npcs.xml`/`gather_src.xml`, and map using `WorldId.xml`. Writes `<saida>/Npcs` and `<saida>/Gather` in the server format.
  - z: `Ignore_heightcheck=0` (112,661 of 112,662 points) = the game snaps to the ground -> nearest free grid floor to the editor z
    (the editor z averages 3.7 m above ground). Types that fly on the official server retain the editor z.
  - h: `floor((Angles z + 0,5) / 3) - 30` (mod 120). random_walk: `iidle_range` > 0. respawn: the current spawn's value (the client has none).
- `valida_spawns_cliente.py <capturas .pkl>`: against 5,938 S_PUT_NPC points from Tiamaranta Mesa and Gelkmaros: all types present;
  NPCs standing at the point: correct z 93.6% (editor z would have achieved 15.7%), exact heading 96.1% (the others rotated after moving).
- Output for all maps: 93,104 NPCs + 18,468 gather points, 151 files, all valid against `static_data.xsd`.
- Caution when applying: 119 types have no server template; 15,700 points for 4,389 types exist only on the server (quest, instance,
  event, siege, 4.x), and 11 maps have no client mission -> merge by type, do not replace the file.

## Spawns by map: capture + geo + grid (28/10)
- `corrige_spawns_mapa.py <mapa> <geo.txt> <capturas.pkl> <arquivos> [--exclui-npc ids.txt] [--aplica]`: official capture first
  (fixed point -> x/y/z/h; spot with route -> z), keep types that fly on the official server, ground from the server geo immediately below
  (fitted to the grid; maximum fall 60 m). `<geo.txt>` comes from `Ferramentas Java/pathdat/GeoZ.java`.
- Calibration against 3,414 official Tiamaranta Mesa points: on the ground, geo and grid agree for 2,953; geo gets another 41 right on
  decks/structures absent from the grid (the grid contains walkable ground only).
- Tiamaranta Mesa (800040000): 1,393 corrected spots, towers (838 IDs: LDF4b_ tower names, Bases and 802222) intact;
  correct z against the official server increased from 1,380 to 1,466 (the remaining 38 are Aethers/energies that rise and fall along their route).
  57 spots were unchanged because no ground existed within 60 m (Black Market Shugo, Treasure Box, Jabarunerk, Satra Drakan).

## Pending
- The extra 512 bytes in odd layers (4 bits per cell) still have no known meaning.
- Official respawn by type (measure in captures: death -> S_PUT_NPC with birth flag at the same point).
