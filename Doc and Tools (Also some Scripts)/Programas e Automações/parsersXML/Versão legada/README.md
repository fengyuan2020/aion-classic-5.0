[🇧🇷 **Português**](../../../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/Vers%C3%A3o%20legada/README.md)

# Spawn Parser (Refactored & Optimized)

This package contains the **complete C# source code** and a **ready-to-use executable** for **Spawn Parser**, an application used to read and extract NPC, monster, and gather resource spawn points from game-server XML data files (such as Aion / Lineage 2 / CryEngine).

---

## 📁 Package Structure

```text
SpawnParser_Entrega/
├── Executavel/
│   ├── spawn_parser_upd.exe      # Compiled executable (.NET 8 Windows Desktop)
│   └── app.ico                   # Application icon
│
├── CodigoFonte/
│   ├── spawn_parser.csproj       # C# project file (modern .NET SDK)
│   ├── app.ico                   # Embedded project icon
│   ├── Program.cs                # Entry point (Main)
│   ├── FormMain.cs               # GUI (responsive logs and controls)
│   ├── Parser.cs                 # High-performance read and export engine
│   ├── helper.cs                 # Safe mathematical rotation/heading (h) conversion
│   ├── save.cs                   # Atomic UTF-8 persistence utility
│   ├── general.cs                # Global state and parameter structures
│   └── Properties/
│       └── AssemblyInfo.cs       # Assembly metadata
│
├── README.md                     # This technical documentation
└── COMO_USAR.txt                 # Quick-start guide
```

---

## 🔍 Diagnosis: Why Did the Original Version Freeze and Crash?

The original application had serious architectural and algorithmic problems that caused fatal crashes and machine freezes:

1. **Cubic algorithmic complexity $O(N \times M \times N)$**:
   - For every object in the mission file (`mission_mission0.xml`), the system scanned every record in `client_npcs.xml` (81 MB) and, for each match, scanned the entire mission file again.
   - With more than 20,000 NPCs and 10,000 objects, this required **hundreds of billions of iterations**, consuming 100% CPU indefinitely.
2. **Crashes from missing null handling (`NullReferenceException`)**:
   - `<Object>` elements without a `Type` or `npc` attribute made direct calls such as `.Equals("SP")` or `text.Contains(null)`, immediately terminating the process.
3. **Large Object Heap (LOH) memory leak**:
   - To avoid duplicates, the original code used one growing string of names (`text += text4;`), allocating gigabytes of memory and producing false positives in substring checks.
4. **Extreme disk I/O bottleneck**:
   - The application opened, wrote, and closed the disk file for **each individual XML line** (`using StreamWriter(..., append: true)`), performing tens of thousands of open operations per minute.
5. **Interface freezes and GDI limits**:
   - Each NPC found invoked a synchronous `Invoke` on the `ListBox`, saturating the Windows message queue and freezing the window ("Not Responding").
6. **Discarded floating-point coordinates**:
   - Rotations with decimals (e.g., `Angles="0,0,-45.5"`) failed in `Convert.ToInt32`, silently discarding many spawn points.

---

## ⚡ Implemented Solutions and Optimizations

- **In-memory $O(N)$ indexing**:
  - `client_npcs.xml` and `gather_src.xml` are loaded once into `Dictionary<string, NpcInfo>` structures with $O(1)$ lookups.
  - Spawn objects are read and grouped in one pass.
  - **Processing time reduced from hours/freezing to approximately 4 seconds for 81 MB files!**
- **Safe data validation**:
  - All XML attributes and nodes are checked for null and empty values.
  - Angle calculation in `helper.cs` uses `double.TryParse` with decimal-point and invariant-culture support.
- **Non-blocking interface**:
  - Updates use `BeginInvoke` with a circular log buffer, keeping the window responsive.
- **Continuous buffered writes**:
  - The file is written directly and sequentially in UTF-8 using a single buffer.
- **File autodetection**:
  - On startup, the program checks for the `Arquivos_teste` folder and fills the fields automatically for immediate testing.

---

## 🏷️ Output File Naming and Separation

As requested, output uses the following standardized suffixes:

- **`Npc` category**: saved as `spawn_{worldID}_NPC.xml` *(e.g., `spawn_800040000_NPC.xml`)*
- **`Monster` category**: saved as `spawn_{worldID}_Monster.xml` *(e.g., `spawn_800040000_Monster.xml`)*
- **`Gather` category**: saved as `spawn_{worldID}_Gather.xml` *(e.g., `spawn_800040000_Gather.xml`)*
- **`All` category**: processes everything in **one run** and automatically saves **three separate files**:
  - `spawn_{worldID}_NPC.xml`
  - `spawn_{worldID}_Monster.xml`
  - `spawn_{worldID}_Gather.xml`

---

## 🛠️ How to Run or Rebuild

### 1. Run the Executable
Open `spawn_parser_upd.exe` in the `Executavel/` folder.
- Requirements: Windows 10/11 or Windows 7 SP1+ (with .NET 8 Runtime installed).

### 2. Rebuild from a Terminal (.NET SDK)
Open a command prompt in `CodigoFonte/` and run:
```bash
dotnet build -c Release
```
To generate a single self-contained executable:
```bash
dotnet publish -c Release -r win-x64 --self-contained false -p:PublishSingleFile=true -o ../Executavel/
```

### 3. Open in an IDE
Open the `CodigoFonte/` folder or `spawn_parser.csproj` directly in **Visual Studio 2022**, **JetBrains Rider**, or **VS Code** (with the C# Dev Kit extension).
