[![Português (Brasil)](https://img.shields.io/badge/Documenta%C3%A7%C3%A3o-Portugu%C3%AAs%20(Brasil)-green)](../../../Documenta%C3%A7%C3%A3o/pt-BR/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/tests/README_Harp.md)

# Harp: a new weapon type in the client

The Classic 5.0 x64 client has no harp. The `Game.dll` weapon-type enum runs from 1 to 18
(1–14 are combat weapons, 15–18 are gathering tools), and the number used by the harp in Live
5.8, 8, belongs here to the chain blade (`2h_blade`). These hooks add the harp as **type 19**
without modifying the `Game.dll` on disk: `version.dll` detours six of its functions
(`src/AionVersionDll/harp_fix.h`).

The reference behavior is always type 8 in the Live 5.8 `Game.dll`, read from a memory dump of
that client.

Status: being tested in the test client, only in **bin64**. All four races have been tested in-game
(LF, DM, and DF with `--racas`).

## Weapon-type enum in 5.0

| # | XML name | # | XML name |
|---|---|---|---|
| 1 | `1h_sword` | 10 | `2h_book` |
| 2 | `1h_dagger` | 11 | `2h_dimensionsword` |
| 3 | `1h_mace` | 12 | `1h_gun` |
| 4 | `1h_gauntlet` | 13 | `bow` |
| 5 | `2h_sword` | 14 | `2h_runesword` |
| 6 | `2h_polearm` | 15 | `1h_toolhoe` |
| 7 | `2h_staff` | 16 | `2h_toolpick` |
| 8 | `2h_blade` | 17 | `2h_toolrod` |
| 9 | `2h_orb` | 18 | `2h_toolaxe` |

The type is stored in one byte of the item record in memory (`item + 0x1C7`).

## Hooks

The addresses are RVAs in this `Game.dll` build (MD5 `c6b7cfe04ccfdead16695d988e48058d`).
Installation does not use fixed addresses: it searches for each function signature and installs
the hook only if that signature appears exactly once.

| # | `Game.dll` function | RVA | What the hook does for type 19 |
|---|---|---|---|
| 1 | `<weapon_type>` field parser for `client_items.xml` | `0x7DCD90` | `2h_harp` maps to 19 |
| 2 | Animation-name suffix by type | `0x3B9330` | returns `_harp` |
| 3 | Bone where the weapon mesh is attached | `0x2833A0` | harp rule (below) |
| 4 | Attaches a one-handed mesh to the character | `0x38D5D0` | creates the second mesh, the wand |
| 5 | Builds the weapon-mesh path | `0x285320` | second mesh = `<mesh>_stick.cgf` |
| 6 | Prepares the basic ranged attack | `0x912A70` | hit effect `sys_hit.hit.harp` |
| 7 | Weapon-type name in the tooltip | `0x582FB0` | string `STR_TOOLTIP_HARP` (id 1990001) |
| 8 | Damage-animation name | `0x9456F0` | `csdamage_harp_001` |
| — | Enchant-bonus tables (data) | `0x1527A90`, `0x1527B30` | index 19 = the orb's entry |

For every other type, the hooks call the original function and return its result unchanged.

### 1. Type name (`0x7DCD90`)

`int f(const wchar_t* nome)`. The function walks a `{nome, valor}` table (at `0x10771D0`) and
returns 0 for an unknown name. The hook checks for `2h_harp` first and returns 19.

### 2. Animation suffix (`0x3B9330`)

`f(int duasArmas, int tipo, char* saida, size_t tamanho)`. It is a jump table from 0 to 18;
above that range the suffix is empty. The hook writes `_harp`. The client builds the logical
animation name with this suffix (`cidle` + `_harp` + `_001`) and looks it up in the model list.

### 3. Attachment bone (`0x2833A0`)

`f(int itemId, int estado, int mao, int flag, char* saida, int tamanho)`. `mao` 0 is the main
mesh and 1 is the second; `estado` 1 and 5 mean the weapon is drawn. For an unknown type, the
client returns `Rhand_bone` when the weapon is drawn and an empty bone when it is sheathed (the
weapon disappears).

| Situation | Harp (hand 0) | Wand (hand 1) |
|---|---|---|
| Drawn | `Lhand_bone` | `Rhand_bone` |
| Sheathed | `Lback_bone` | no bone (hidden) |

When the item itself names the bone, the side is mirrored in the opposite direction from other
weapons: hand 0 changes `R` to `L`, and hand 1 changes `L` to `R`.

### 4. Second mesh (`0x38D5D0`)

`f(personagem, int modo, int ?, int itemId, char direita)`. The character-weapon updater
(`0x38BD40`) calls this function twice: first for the main-hand item with `direita = 1`, then for
the off-hand item with `direita = 0`. For the chain blade it repeats the main-hand item in the
second call without checking the weapon state (`cmp esi, 8; cmove edi, r14d`). The hook does the
same for the harp: if the first call was for a harp and the second has no item, it passes the
harp item. When the weapon is sheathed, the wand has no bone (hook 3) and disappears. A second
call without an item releases that hand's attachment: the creation preview ends with one such
call (mode 2, state 0), and the old "only while the weapon is drawn" condition made the wand
disappear there.

### 5. Second-mesh path (`0x285320`)

`f(int itemId, char direita, int ?, int ?, const char* sufixo, char* saida)`. For types 4 and 8,
the function replaces `.cgf` with `_r.cgf` / `_l.cgf`. For a harp with `direita = 0`, the hook
replaces it with `_stick.cgf`; if that file does not exist, it uses
`Objects/Items/Ha_test_stick.cgf`, the default Live wand. The existence check is the client's
own (`0x426C10`).

### 6. Basic-attack hit effect (`0x912A70`)

`f(int mao, int ?, int ?, personagem, <sem uso>, tiro)`: the shot is the **sixth** argument (the only caller leaves the fifth unset). For every type, the projectile comes from the item (`ammo_fx`, `ammo_bone`, `ammo_speed`); the effect at the hit point is selected by weapon type only for orb, book, pistol, and bow. The hook fills `sys_hit.hit.harp` (at `tiro + 0x20`) when the weapon in that hand is a harp and the original function left the field empty.

### 7. Type name in the tooltip (`0x582FB0`)

`const wchar_t* f(int tipo)`: the jump table covers 1 to 18, and each case looks up a
`STR_TOOLTIP_*` in the string table; above that range it returns null and the tooltip has no
type name. The hook performs the same lookup (the three calls from the first case, at +0x31,
+0x3E, and +0x4B) with id 1990001. Version 5.8 calls this string `STR_TOOLTIP_HARP` with id
904448, which is already another string in 5.0; the range 1,900,000 to 2,199,999 is unused in
all languages. The text comes from the data (`teste_harpa_58.py --strings`): "Harp" (the Live
one), "Harpa", "Harfe", "Harpe".

### 8. Damage animation (`0x9456F0`)

`f(personagem, ?, char saida[0x100])`. With the weapon drawn, it builds `c` + `sdamage` + suffix
+ `_001` from its own suffix list, which has no harp; 19 fell through to
`csdamage_noweapon_001`. The hook writes `csdamage_harp_001` when the main hand is a harp and
the off hand is empty, using the same rule as the original: only if the model has the animation
(calls at +0x2D5 and +0x2E5).

### Enchant bonuses in the tooltip

Two static tables `{por nível até +10, por nível acima}` are provided per weapon type, with
20 positions: attack at `0x1527A90` and magic boost at `0x1527B30`. Position 19 is zeroed. The
server enchants `HARP` like `ORB` (`enchant_templates.xml`: 4 attack and 20 magic boost per
level), so the orb entry (4/6 and 20/30) is copied to 19. The copy happens on first use (the
`weapon_type` parser or the type name in the tooltip): when the hooks are installed, the
`Game.dll` initializers may not have run yet and the tables are still zeroed. The tables are
found through the tooltip code that loads them (`lea r12`/`lea r13`); their initializer is
repeated in hundreds of compilation units and cannot serve as a signature. Version 5.8 has no
such tables.

## Other readers of the weapon type

The byte `item + 0x1C7` is read at 133 points across 52 functions, and the type stored on the
character (`+0x384` main hand, `+0x388` off hand) at several more. Each was checked individually,
using the 5.8 dump (where the harp is type 8) where needed:

| Location | Purpose | With type 19 |
|---|---|---|
| `0x1E6B20`, `0x319EC0`, `0x5D93A0`, `0x6FA280`, `0x933690` | animation name by suffix | hook 2 |
| `0x1794E0`, `0x38AD50`, `0x38AE00` | store the type on the character | unchanged |
| `0x1A3570`, `0x3A6270`, `0x4D1D20`, `0x782EA0`, `0x592C40`, `0x388040`, `0x38DCC0` | compare the types of two items | unchanged |
| `0x585EF0`…`0x58CCF0` | enchant tooltip | tables above |
| `0x4083B0`, `0x5859E0` | type text (lookup, tooltip) | hook 7 |
| `0x912F80` | melee hit effect | none, same as book and 5.8 |
| `0xA805D0`, `0xA804A0` | character preview | uses hooks 3 and 5 |
| `0x38B963`, `0x9FEA2B`, `0x287390`, `0x9FE850`, `0xA81EC0`, `0xA82260` | chain blade (8), pistol (12), rune sword (14) cases | not applicable |
| `0x388350` | hides the shield with a two-handed weapon | 5.8 includes the harp; no effect, the server does not allow a shield with it |
| `0x8E2730` | bow (13) | not applicable |
| `0x166420` | only checks whether it is a weapon | unchanged |
| `0xB2FF50` | skill weapon requirement: 19-position vector in the template | 19 reads the next field (`required_shield`): the harp does not unlock another weapon's skill, but `required_harp` needs a hook (skills phase) |

## What the hooks do not handle by themselves

The `Game.dll` only refers to names; the files must exist in the client. Everything below is data,
added to the test client by `Ferramentas Python/teste_harpa_58.py` from a Live 5.8 client:

| Data | Location | Note |
|---|---|---|
| Item with `<weapon_type>2h_harp</weapon_type>` | `client_items.xml` (4 paks) | currently only the test item `100599901` |
| Mesh, textures, icon, and default wand | `objects\items`, `data\items` | `HA_C001`, `Ha_test_stick` |
| `*_harp_*` animations | `objects\pc\lm\animation` and `objects\pc\lf\animation` | 217 for LM and 220 for LF; DM uses LM's and DF uses LF's, as in 5.8 |
| Model animation list | `<raça>.cal` and `<raça>.cab` for all four races | the game uses `.cab`, which is encrypted (see `aion_cab.py`) |
| Animation markers | `data\AnimationMarkers\<raça>.xml` | draw/sheath timing, hit point, sounds |
| Projectile and hit effect | `Effects\Effects_Meshes.pak` | record has a different size in 5.8 (see `aion_fx.py`) |
| Sounds | `sounds\motion`, `sounds\effect\artist` | |
| Type name (`STR_TOOLTIP_HARP`, id 1990001) | `client_strings_ui.xml` for all 4 languages | `--strings` |
| Test item name (`STR_TEST_HARP_58`, id 1990002) | `client_strings_item.xml` for all 4 languages | `--strings`; the item's `desc` points to it |

## Bard class (ids 17 and 20)

The 5.0 client knows classes 0 through 26: several points in `Game.dll` reject ids above 26
(`cmp classe, 1Ah; ja`), and the unused 14, 17, 20, and 23 already have slots, empty or copied
from a neighboring class, in every per-class table. In Live 5.8, Bard is the specialization of
the base class `artist`; here `artist` = 17 (base, not playable) and `bard` = 20. This version
has no ascension: the character starts in the advanced class.

| Location | Purpose | For 17/20 |
|---|---|---|
| `0xA3A2F0` (hook) | class name (`STR_CLASS_NAME_*`) | strings 1990003 "Muse" / 1990004 "Songweaver" |
| `0x366340`, `0x366490` (hooks) | lowercase name, char and wchar_t (`[%class]` in sounds and scripts) | `artist` / `bard` (was `none`) |
| `0x649C70` (hook) | builds each position in the character list | applies the data changes first |
| `v4_class_*` Skins table (data) | small icon | `v4_class_artist` / `v4_class_bard` |
| `icon_emblem_<nome>` table (data, filled during initialization) | large emblem (target, selection) | `artist` / `bard` (was `battlemaster` / `lumines`) |
| animation-suffix switch `0x931F44` (data + 2 new cases) | `Nidle_<classe>_lobby_001` etc. | `_artist` / `_bard`, in a region allocated just after `Game.dll` |
| per-class index at `0x66E220` (data, `0x66E268`) | class resource: 2 MP, 5 EP (12/13), 6 SP (15/16), 0 none (14/17/20/23/24). The group/alliance frame (`0xAAEE70`) only draws a bar for MP/EP/SP; the player's own HUD falls back to MP for any other value | `bard` = Luminess index (MP); `artist` has none |

The block containing the new suffix cases (`_artist`/`_bard`) must be within 2 GB above the
`Game.dll` base (the jump table stores 32-bit offsets). `Game.dll` loads low (`0x4C...`), among
other modules and heaps, and the next 256 MB were sometimes fully occupied: without a code block,
Bard had no selection animation for the entire session. `HarpAllocateNear` walks free regions
with `VirtualQuery` across the full range.

**Writing to `Game.dll` during loading breaks the game:** the protector (WinLicense) makes
initialization fail (error 1114, "Cannot find NCCrashReporter.dll"). All data is written later:
after `LoadLibrary` for `Game.dll` returns, before the character list is built or on first use of
another hook, whichever comes first.

Data (`teste_harpa_58.py`):

| Step | What it writes |
|---|---|
| `--strings` / `--icone-classe` | strings (type, classes, item), 5.8 emblems, and Skins/`Preset v4_class_icon` 17/20 in the 5 copies of `version4.xml` |
| `--classe-animacoes` | 82 entries per race (selection, creation, idle in world) and missing `.caf` files, with the same finger correction |
| `--vozes` | `vlogin2_bard_*` / `vlogin2_artist_*` (32, in English) in the voice paks |
| `--efeito` | `FC_Sys_LoginStage.AR.*`, `sys_lobby.Bard.*` particles and `skill_ba_songofrest` (transitive closure of the cited ones), `.fxm` materials, the `string_FX` model, and textures -- together with the harp projectile |

The `.fxm` (effect material) has the same layout in both versions (1936-byte record); fields that
differ in common records are memory garbage in 5.0 and zero in 5.8. Only the 4th header byte
changes (0 in 5.0, `h` in 5.8).

On the server: `ARTIST(17)` and `BARD(20)` at the end of `PlayerClass` (item `restrict` is
indexed by `ordinal()`), temporary attributes matching `LUMINESS`; `//set class` without the
ascension validation.

### Character creation screen

The `class_1`..`class_13` buttons (`UI_Create.xml`) are in a fixed 13-entry window array
(`+578h`); the button position (0..12) maps to a class in a switch (`0x9CBD50`: 10 -> 19
Luminess). The Bard button (`class_14`, new data) is not in the array: clicking it enables
"Bard mode" and selects position 10, which maps to 20 while the mode is enabled.

| Location | Purpose | For Bard |
|---|---|---|
| `0x1EF120` (hook) | builds the window and finds `class_1..13` | finds `class_14` with the same lookup and cast |
| `0x1EF5D0` (hook) | window commands (`sel_class`) | click on `class_14` -> Bard mode + position 10 selection **through the selection hook** |
| `0x1EFA80` (hook) | selection: lights the position button, panel, and preview | lights the Bard button and turns off position 10 |
| `0x9CBD50` / `0x9CBC80` (hooks) | position <-> class | 10 -> 20 in Bard mode; 20 -> position 10 |
| `0x999F80` (hook) | preview index by class/race/sex | 20 uses position 10's index (61/62 light, 87/88 dark) |
| `0x99D1E0` / `0x99C9F0` (hooks) | load points and cameras from entities in the `login` map | retain Bard's entries (`CLASS_Position_L26/L27/D26/D27`, `Camera_<Light|Dark>_Bard_M/F`) |
| `0x998C80` (hook) | preview outfit, fixed per class (item ids by part) | class 20: temporary outfit (Luminess female / Sorcerer male) and the race's official harp in part 0 |
| `0x998500` / `0x999840` | releases a preview / creates any missing ones | called when entering and leaving Bard mode |
| `0xA64B00` (hook) | class name -> id while reading XMLs (**wchar_t** table, `_wcsicmp`; unknown = 1Bh) | `artist` = 17, `bard` = 20 |

The right panel reads `client_character_class_info.xml` (`data\PC\PC.pak` and
`data\PC\special\special.pak`) through table 87h, looking up the class id (`0x1D5710`, 5Ch
records: `+4` converted `class_name` id, `+8..+1C` attributes, `+20` tags, `+58` description).
The Bard entry (`--painel-criacao`) has `class_name` "Bard", attributes from `PlayerClass.BARD`,
the magical/heal/buff/middledistance tags, and string 1990005 `STR_UI_Bard_DETAIL` (ours: 5.8
does not have this screen). No `skill_info_list` (there are no videos).

**Table cache:** the client stores converted tables in `data\dump\tables.dmp` and, with
`ValidTableDump=1` in `data\dump\config.ini`, does not reread the XMLs or call `0xA64B00`. A
cache built with the wrong hook remains in use until invalidated; `teste_harpa_58.py` sets
`ValidTableDump=0` every time it writes a pak.

### 3D creation preview

Each button position has one preview character per race and sex (`0x15F6620`, 98 entries: light
41 + 2 x position + sex, dark 67 + ...). The constructor (`0x999840`) creates any missing ones
for the current race at the position's point in the `levels\login` map
(`CLASS_Position_L01..D25`, both sexes at the same point: the creation animation separates
them), using the position's class and the class's fixed outfit; selection frames it with the
camera at preview index - 10. Points and cameras are map entities, read by name (`0x99D1E0` and
`0x99C9F0`, which stop at the first row with marker 1).

The Bard shares position 10 with Luminess and has a dedicated platform in the map
(`teste_harpa_58.py --plataforma-criacao`): one step after Soul Reaper in the bottom row, with
the 5.8 Artist pair (one point per sex, D11/D12 and `Camera_DarkArtistM/F`), translated and with
the cameras moved back along the view line to the distance used by Soul Reaper in 5.0. Elyos
uses the Asmodian arrangement: the 5.8 LM/LF creation animations have a different pose from
DM/DF (right arm at 76/81 degrees), and Elyos uses DM/DF (`CRIACAO_DOS_ELYOS`). In Bard mode,
`harp_fix.h` puts the Bard points and cameras in place of those for position 10, releases those
previews, and creates them again; on exit, it restores Luminess. The preview harp is the one
from the 5.8 creation screen (`npc_harp_best_01` / `npc_harp_idvritra01a_01`, client-only): the
creation animation holds `Lhand_bone` 30-40 cm from the hand to match those models' origins;
the test `HA_C001` has a different origin and sits inside the female character's body.

The preview items are cloned from a Classic orb. When generating them, the script restores the
`equip_bone` and `combat_equip_bone` fields to `Lhand_bone`, as on the original Live 5.8 items,
and also sets `mat_bow_m`; it removes `blade_fx` and `trail_tex` inherited from the orb. These
fields are exclusive to the creation-screen items and do not change the test harp equipped in
game.

For the female Elyos, the preview item is `102099908` with mesh `HA_IDRun01a_ElyosF.cgf`.
Only the mesh's main node receives a rotation around its long Y axis. The angle comes from the
Y component of the angular difference between `Lhand_bone` and `Rhand_bone` in the official
LF and DF Bard creation animations. The rotation uses the harp's average vertex center as its
pivot, keeping the instrument upright and away from the wand hand. A 6 cm offset toward the
camera places the harp slightly forward; the pose, wand, and camera remain the same. The male
Elyos Bard and the Asmodians keep the previous items and meshes.
To update an already prepared test client, run `teste_harpa_58.py --corrige-harpa-previa`
and install the compiled `version.dll` in `bin64`; the script saves `.bak_elyos_harpa` backups
of the changed PAKs. If an earlier female mesh has already been installed, run
`teste_harpa_58.py --ajusta-harpa-previa` to replace only that mesh.

**Returning from selection to creation** (f276ae046). The creation window is only built the first
time (`0x1EF120` runs once), but the point and camera loaders (`0x99D1E0`/`0x99C9F0`) run on every
entry and overwrite position 10's data with Luminess's, over the Bard platform, while Bard mode
is still enabled (shown by the log: create init once, loaders run again with the mode enabled).
With the platform swapped, the loader hooks retain the reread value as Luminess data and restore
the Bard value (`HarpKeepPlatform`).

**Creation.** The creation packet already uses class 20: characters created through the screen
are stored as `BARD` in the database. The rest comes from the server (`player_initial_data` and
the XSD's `startingPlayerClass`) and the data (Novice Songweaver set); see `teste_harpa_58.py`.

Still missing for the class: the official preview outfit (`rb_*_login_*_02` from 5.8), the
ability to equip a harp (`required_harp`), and 4 textures plus `MON_Kaisinel_MRT.V3.ShockwaveTrap`,
which do not exist even in a clean 5.8 client.

### Bard items (`harp_fix.h`, `teste_harpa_58.py`)

For Bard, the client showed every unequipped item in red (prohibited), but still allowed it to
be equipped and used (the server allows it). There are two causes in `Game.dll`:

- **The check rejects base classes.** `0x7E2450 (item, classe)` directly returns "not allowed" for
  every class in mask `0x4924000` (14, 17, 20, 23, 26), and for other classes it checks the byte
  at `item + 0x74 + classe`. The same mask appears in 6 more places, loops that build class lists
  in the interface. Bard (20) is playable: `harp_fix.h` clears bit 20 in all 7 places
  (`0x4824000`), and only if it finds exactly 7. `artist` (17) remains a base class.
- **The item field table has no `artist`/`bard`.** `client_items` gives the minimum level per
  class in a named field (`<warrior>1</warrior>`). The ItemTable field table (getter `0x7DE7F0`,
  just before reader `0x7DE800`) has entries `[tipo, nome, (tamanho << 32) | offset,
  0]` and ends
  with an empty name. Class fields are type 7, 1 byte at `item + 0x74 + classe` (`*_max` at
  `+ 0x8F + classe`); offsets for classes 14, 17, 20, 23, and 26 are free. `harp_fix.h` copies the
  table with `artist` (0x85), `bard` (0x88), `artist_max` (0xA0), and `bard_max` (0xA3), and points
  the getter's `lea` to the copy.

Data (`campos_de_classe_do_bard`, in the item step of `teste_harpa_58.py`, across the 4 paks
with `client_items.xml`): every item gets `artist`/`bard` (and `*_max`, if it has class fields).
Rule measured in 5.8:
- item with the same level for every class: `bard` = that level (35,829 versus 231);
- items for other classes (weapons, skill books): `bard` = 0;
- `artist` = `bard` (99.4%).

The level always comes from the 5.0 data because 5.8 changed the level of many items. The 5.8
data is used only to determine whether Bard can use an item, when that item exists there
(`client_items_*.xml` from clean 5.8, 167 thousand items). The harp and Novice Songweaver set
are allowed. In Europe's `Items.pak`: 72,896 items decided by 5.8 (69,712 allowed, 3,184 not
allowed), 6,768 by the rule, and 10 for Bard. Tested in-game.

### Initial shortcut bar (`harp_fix.h`, `teste_harpa_58.py --barra-inicial`)

The shortcut bar for a new character comes from the client because the server does not send
shortcuts during creation. Its source is `pc\client_default_key.xml`: 36 keys per class (1-12 on
the bottom row, 13-24 on Alt, 25-36 on Ctrl), with rows `[class, key_value, skill_name, dark_race_skill]`. The table is indexed by the class position on the creation screen, from 0 to
12:
- the `DefaultKeyTable` field reader (vtable `+0xA0`, `0x2C6FF0`) converts `<class>` to a position
  (`0x9CBDF0`; an unknown name maps to 0, the Gladiator position);
- the bar builder (`0x652460`) looks up the rows using the character's class, through `0x9CBC80`.

The Bard had no position or rows, and `0x9CBC80` returns 10 (Luminess) for it because the
creation screen needs that mapping (`HarpClassToSlotHook`). So it received Luminess's keys. Bard
now has position 13 only in this table:
- **Reader:** a Detours hook writes 13 to rows with `<class>Bard</class>`. It must be installed
  during loading: the client reads this table while `Game.dll` loads, before the DLL can write
  to code. A call redirection installed later was never reached (shown by the log and the entry
  in `tables.dmp`).
- **Builder:** call `0x652492` is redirected after loading (it runs in-game), and class 20 returns
  13. Calls from the creation screen still use Luminess's position.

Version 5.8 has no such table. Bard's 36 rows follow the other classes: attack, beginner items,
Mending, Aromatherapy, pick up item, rest, and return home, plus only the skill the character
already has at birth (Pulse, `Ar_SongofAir_G1`, on key 2). Tested in-game with a new Bard.

### Charge skills (`charge_fix.h`)

In Live 5.8, a learned skill (stage 1, `activation_attribute` `Charge`) automatically charges
the stages from `client_skill_charge.xml`. A second press fires the reached stage with
`C_FIRE_CHARGE_SKILL`, opcode 234 with no data. Without that press, the skill cancels at the end.

The 5.0 `Game.dll` has none of this:
- no `ChargeSkillTable`;
- no `charge_set_name`/`min_charge_time` fields;
- the `activation_attribute` reader (`0xA0E8A1`) only knows toggle/active/maintain/passive/provoked;
- 234 is free in the C_ name -> opcode table, but **not on the wire**: the 5.0 generic
  serializer writes `((((op + 0xC4) ^ 0xE5) + 0xC) ^ 0xDF)`, and packet 0x11A (Wardrobe hair-list
  expansion) uses the same wire opcode 0x198. Since 22/10, firing uses 0x3E0 (wire 0x492), above
  every opcode in the 5.0 client.

So in the client, stage 1 is `Active`, and the server handles charging (`activation="CHARGE"`,
`<skillcharge>`, and `skill_charge.xml`). Three points implement the second press:

| Point | Purpose |
|---|---|
| `0x88FDE0` (connection, buffer, size) | sends every client packet before encryption; a `C_USE_SKILL` for a Charge skill marks the start of charging |
| Server packets (observer in the Quna hook) | `S_SKILL_CANCELED`/`S_SKILL_SUCCEDED` from the charging character clear the mark (a hit with `cancel_rate`, or time expiry) |
| `0x9A0E30` (character, action, id, ...) | action request; for action 2 (use skill) from the skill being charged, sends 234 and prevents the request from continuing |

**Why hook the action request instead of packet sending.** During a cast, 5.0 stores the new
request at `personagem + 0x1900/0x1908` and sends `C_USE_SKILL` only after the cast ends. Shown by
the log: no client packet is sent during charging; the request went out immediately after
`S_SKILL_CANCELED`.

Plain packet format: `[H tamanho][H op no fio][C 0x6F][H ~op][dados]`, with wire op =
`(op + 0xC4) ^ 0x36` (checked against all 6 C opcodes in the capture). 234 is sent as
`07 00 98 01 6F 67 FE`.

On the server:
- `CM_USE_CHARGE_SKILL` must be in `AionPacketHandlerFactory` (wire 0x492 since 22/10; it was
  0x198); the `AionClientPacketFactory` table is not used;
- the handler selects the stage from the charge time.

The hook's Charge skill table is `bin64\charge_skills.txt`, written by `bard_skills_58.py`:
one line `skill_id motion animacoes ms:skill_estagio1 ms:skill_estagio2 ...` per skill (all 28
Bard skills). `animacoes` has one digit per `ccast_harp_<motion>_00N` entry in 5.8's `lm.cal`,
with the same digit for the same `.caf` (see "Animation by stage").

Tested in-game with Fiery Descant G1:
- firing after 1.5 s triggers stage 1;
- firing after 9.8 s triggers stage 3;
- without the second press, charging cancels at the end;
- a hit that interrupts the charge leaves the next press available for a new charge.

**Cooldown.** Version 5.0 only applies the cooldown from `S_SKILL_SUCCEDED` to a learned skill.
Stages 2+ are not learned, so the stage 1 skill icon did not show a cooldown. After firing those
stages, the server (`CreatureController.useChargeSkill`) sends the following for learned skills
with the same `cooldownId`:
- `S_RESET_SKILL_COOLING_TIME` (0x48, `[H skill][C 1]`, `SM_SUMMON_PANEL_REMOVE` in the emulator):
  the client stores the template duration and updates the shortcut bar (`0x81BBA0`, also used by
  `S_SKILL_SUCCEDED`). The official client uses this packet for the summon skill cooldown when
  the servant dies;
- then `S_LOAD_SKILL_COOLTIME` (0x33), which sets the end time to match the server cooldown.

The 0x33 alone is not enough: it only stores the end time (`0x81BEC0`). An earlier
`S_SKILL_CANCELED` (hit, Dodge) leaves the duration at 0 and the icon shows no cooldown.

**Charge bar.** The 5.8 `skill_delay_dialog` has the `v5_gauge_charge` bar (color by state 1-4)
and the `v5_gauge_charge_step` dots (state 0 = off, 1-4 = colors). Three findings in 5.0:

- The 5.0 `ui_preload.xml` does not load `version5.xml`; it loads `ver5`, `ver4`, `version3`,
  `version4`, `hud_s1`... Both presets exist only in `version5.xml`, so the widgets had no image.
  `teste_harpa_58.py` adds the presets and 9 Skins to `version4.xml`. The 5.0 `v5_common.dds`
  texture already contains the images.
- The dialog has 5 copies: `data\ui\game\game.pak` and
  `l10n\{ENG,DEU,FRA}\Data\Data.pak` (BXML), plus `l10n\BRA\Data\Data.pak` (zip, text XML).
  The bar gets its own name, `charge_gauge`: 5.0 already uses `delay1` for items
  165000000-165009999.
- Widget functions:

| Purpose | Location |
|---|---|
| Find child by name | vtable `+0x368` (name, type: 0x2010 gauge, 0x2025 static); lookup only, returns 0 if not found |
| Visibility | flags at `+0x28`, bit 1 (`not_visible` cleared); vtable `+0xD8` sets bits, `+0xE0` clears them |
| State | vtable `+0x110` writes `+0x30`, as `UIActionSetState` does |
| Bar maximum / value | `0xAAD660` / `0xAAD6A0`, read from calls inside the frame function itself |
| `DlgSkillDelay` frame | `0x65F0E0`: duration at `+0x4F8`, end at `+0x4FC`, displayed cast at `+0x500` |

The frame hook shows the bar and dots while charging. As in 5.8, the bar fills again at each
stage (times from `charge_skills.txt`, scaled by the duration sent by the server) and changes
color: stage 1 uses color 1, stage 2 color 2, and the last stage color 4 (blue). During charging,
the selected native bar (`+0x508/+0x510`, index at `+0x520`) is hidden every frame: the client
shows it again at each cast start. Each new charge (start of `S_USE_SKILL`) resets the bar state:
cancellation closes the dialog, and charge completion never passes through the frame function.

`charge_gauge` attributes:
- `state_depended="True"` (`+0x354`, XML reader `0xAFCA50`): drawing (`0xAACFC0`) uses the image
  for state `+0x30`. Without it, the image is selected by the filled fraction and only
  `main_state` 0 appears;
- `stage="5"` (`+0x328`): number of rectangles the gauge calculates (`0xAADBF0`), one per state.
  Without it, only state 0 exists. Without `gradient`, each one fills the whole bar. Version 5.8
  uses the same pair on gauges with state-based colors (familiar energy);
- glow at the fill edge: the gauge draws `skilldelay` when `+0x898` is enabled. The dialog
  enables it on its bars during loading (`0x65F074`); the DLL enables it on `charge_gauge`.

**Animation by stage.** The cast starts (`0x923420`) with `SetAction` (`0x960880`: character, 1,
0x1C = cast, parameters), which stores the action at `+0xBA0/+0xBA4`, parameters at `+0xBB0..+0xBDB`,
and sets `+0xBA8`. On the next frame, `CharacterObject::StartAnimation` (`0x9373A0`) builds the
name (`ccast_harp_SongBattle01` + variant, `0x936270`) with the variant forced by `+0xB5D`. At
each new stage, the DLL calls `SetAction` again, with the stage at `+0xB5D` and the stage skill
in the parameters (`+0x08`, stored at `+0xBB8`): this plays `ccast_..._00N` (`_003` loops) and
the stage's `cast_fx` (`FC_Ba_SongofBattle.G1.cast_lv2/lv3`). On firing, the server sends the
stage in the variant field of `SM_CASTSPELL_RESULT` (the same one as the multicast step), and
the client plays `cfire_..._00N`. Note: `0x956230` loads the model and does not play an animation
(calling it made the character invisible).

- **Which animation.** The `.cal` determines this, not the files: stage N uses the
  `ccast_harp_<motion>_00N` entry. `SongBattle02` (Blazing Requiem) has no charge `.caf` and points
  to the three from `SongBattle01`. In `SongGravity01`, `SongEmergentHeal01`, and `SongPowerShock01`
  (Fiery Requiem), `_003` repeats `_002_loop`, and Fiery Requiem switches to
  `SongGravity01_002_loop` at stage 2. All four races follow the same pattern. Counting files
  yielded 0 for `SongBattle02`: without a forced variant, the client chose randomly and the stage
  remained still.
- **Same animation.** When a new stage uses the same `.caf` as the previous one, calling
  `SetAction` again restarts the animation from its first frame. `cast_fx` does not come from
  `SetAction`: an animation event calls `0x948790` (character, event), which reads the skill at
  `+0xBB8` and level at `+0xBBE`, gets `cast_fx` (`0xA13B40`, type 0 = skill `+0x330`), and plays it
  in slot `0x38` (`0x948C80`); the event is only checked against null. In this case, the DLL only
  writes the stage skill to `+0xBB8` and calls `0x948790`.
- **All characters.** In 5.8, stages also appear in cast bars for the target, the target's target,
  and the assisted group (`target_delay_dialog`, `target_assist_delay_dialog`,
  `spectator_group_delay_dialog` have `charge_step1-4`), and the protocol has no stage packet: each
  client tracks other characters' charge by time. The DLL does this during the character's frame
  update (`0x939020`, called by the scene for everyone). `StartAnimation` is not suitable: the
  update calls it only outside an action (`+0x2F4 == 0xA`), and a hook on it never saw a cast
  (shown by the log). The stage is derived from the start time (`+0xBC4`) and duration (`+0xBC0`)
  that the client stored for the cast; the current stage skill is at `+0xBB8`.
- **Clock.** `+0xBC4` is milliseconds since boot. The client reads this clock through a WinLicense
  stub (`0x1CEEAE5`) that throws an exception when called from the DLL (shown by the log; calling
  it in isolation crashed the game). The DLL uses `GetTickCount`: in the log, it and `timeGetTime`
  were within 16 ms of `+0xBC4`, and the stages last 1.5 s or more.

**Effect models.** The models referenced by the particles (the Blazing Requiem frog, Dragon Song
dolphin, Fiery Descant bell, Fiery Requiem unicorn, bees, butterflies, raven, clef, fairy) need
animations: `CryAnimation.dll` (5.0 and 5.8) reads `<modelo>.cal` from the folder and, without it,
looks there for `<modelo>_*.caf` (string `_*.caf`) and plays `nidle_001`. The `--efeito` option of
`teste_harpa_58.py` brings `.cal` and `.caf` files for models from `objects\`
(`animacoes_de_modelos`); without them, the model appears still.

**Name "Fiery Descant 1Stage".** In 5.8 it is the name + stage + `STR_CHARGE_STEP` (904606,
"Stage"). Version 5.0 has no such string; `teste_harpa_58.py` adds `STR_CHARGE_STEP` with id
1990006. The DLL:
- intercepts `UIStatic::SetText` (vtable `+0x288`, `0xB1E380`) on the name widget (`+0x518`): it
  stores the written name and, when a charge is pending, writes it with the stage (1 at the start,
  before the server responds);
- looks up the string as the dialog looks up its own text (`0x65F9D7`: manager + `0x10` -> table 0
  -> `0xA34F00`);
- knows the dialog from its constructor (`0x65EF10`): on the first charge after login, the name
  is written before the first frame. Caution: `0x65FAF0` belongs to another cast dialog, not this
  one.

**Dot flash.** In 5.8 (`0x442470`), `sys_UIfx.Charge.basic` plays on the dot for the reached
stage. In 5.0, the widget-effect call is `0xB62D90 (widget, nome, 1, 1, &deslocamento, slot, &callback
vazio)`, as used by the wardrobe (`0x6FD212`). The particles come from the 5.8 `sys_uifx.prt`
(`EFEITOS_DA_CARGA` in `teste_harpa_58.py`). `sys_UIfx.Charge.last` (glow around the bar at the
last stage) was left out.

Effects remain on the widget until removed. The widget-effect manager (`0xB618F0`) has
`+0x08 (widget, 0, 1)`, which clears before playback (the client does this at `0x1F90E5`), and
`+0x20 (widget)`, which removes all effects (dialogs call it on close). The DLL clears the dot
before the flash and removes effects when the bar disappears.

**Two `DlgSkillDelay` dialogs.** The target's cast bar (`target_delay_dialog`) is the same class
and goes through the same frame function and `SetText`. When an enemy cast a spell while you had
it targeted, the DLL treated each one as "the dialog" and reset the stage every frame. The flash
played again every frame and looked stacked in a loop, and the name could go to the target's
dialog. Only the dialog with `charge_gauge` is used; the others are kept in a list and ignored.
Before this, the particle was ruled out with evidence (the raw `aion_fx` copy matches 79% of
native data; the engine's 0x740 reader, `0x6D5F0` in `Cry3DEngine.dll`, is for old files and
matches 66%), as was the engine (the native wardrobe effect, played on the dot, ends on its own
after about 1 s).

**Widgets outside a charge.** The dialog shows our widgets when it opens for a cast. Therefore,
when no charge is active, the charge bar and dots are hidden every frame and at the start of each
cast (when the dialog writes the name), not only after a charge. A charge also expires after its
total duration plus a margin.

Tested in-game: colors, name, flash, edge glow, stage animations (on the character and viewed
from another client, across all 28 skills), cooldown after Dodge, and the bar after cancellation.

## Known pending work

- **Skill weapon requirement** (`required_harp`, `0xB2FF50`): the Bard skills (levels 1-65,
  `bard_skills_58.py`) are already in the client and server, without requiring a harp.
- **Bard Charge skills:** all 28 are included (`CARGA` in `bard_skills_58.py`). Remaining work:
  - the 5.8 per-stage tooltip ("Charging Time", "Hold Time", "Stage %0": strings 904758, 904759,
    and 905881 from 5.8, which 5.0 does not have; 5.0 also does not build these sections);
  - the end of stage 3: its 5.8 resources (`casting_delay` 5000, `ccast_harp_FX_003` at 5.00 s) end
    about 2 s before the stage's 7 s. Without an official reference, this remains as is;
  - total duration: 1.5 + 1.5 + 7 s = 10 s, as the server sums `skill_charge.xml` and as the 5.8
    tooltip describes ("Hold Time 7.0 sec" only at stage 3). Measured in video: 6.99 s at stage 3.
- **Fingers.** The 5.8 skeleton has five fingers with three segments each, and the 5.0 skeleton
  has three with two, with a different reference pose. Harp animations need conversion of the
  finger tracks; two variants are being evaluated, neither has been chosen.
- **Other races and sexes.** LF, DM, and DF installed with `--racas` (fingers using the
  position-only variant, the same one as LM), tested in-game.
- **Server.** The test item uses `item_group="HARP"` in the emulator (two-handed slot, enchantment
  like the orb, `harp` skill timings from `motion_times.xml`) and `desc` = 1990002, the same string
  as the client. The client chooses `cattack_harp_001` or `_002` from the hand field in `S_ATTACK`;
  `CreatureController` randomly chooses 1/2 for every weapon in group `HARP`.

## Tests

There is no native test yet, such as `quna_fix_checks` or `siel_hammer_fix_checks`. Verification
so far has been in-game, one hook at a time:

| Hook | In-game result |
|---|---|
| 1 and 2 | harp animations play through type 19 |
| 3 | harp on the left arm when drawn and on the back when sheathed |
| 4 and 5 | wand in the right hand, disappears when sheathed, correct equip and unequip behavior |
| 6 | musical note fires on the basic attack, with sound and hit effect, no crash |
| Bard class (first) | "Songweaver" name, icon and emblem (target, selection, first display), animation, effect, sound, and selection voice |
| 7, 8, and enchantment | tooltip shows "Harpa", damage uses the harp animation, enchant bonus matches the orb |
