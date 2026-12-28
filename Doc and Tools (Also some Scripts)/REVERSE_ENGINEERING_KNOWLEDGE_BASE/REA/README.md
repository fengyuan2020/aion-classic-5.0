[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/RE/REA/README.md)

# REA integration

REA 6.8.0 was connected in the recorded environment. The `binary_session` audit found Ghidra 12.1.4 available on the Windows host, but no binary was open during migration. Therefore, no new search or decompilation operation was run to reconstruct the old results.

## Consult before using REA

Use [MASTER_INDEX](../MASTER_INDEX.md), the [catalog](../KNOWLEDGE_CATALOG.json), `query`, and `cache-check` before any REA operation. Each cache record contains a scope fingerprint; a name match alone is insufficient.

## Preserve a new REA investigation

1. After completing an analysis, export the full bundle with `mcp__rea__export_evidence_bundle`, using a new absolute path under `REA/EVIDENCE_BUNDLES/`.
2. Import the exported file and associate it with the local binary by SHA-256:

```powershell
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" ingest-rea `
  --bundle "D:\AION CLASSIC 5.0 - EMULADOR\Doc and Tools (Also some Scripts)\REVERSE_ENGINEERING_KNOWLEDGE_BASE\REA\EVIDENCE_BUNDLES\<bundle>.json" `
  --artifact "D:\AION CLASSIC 5.0 - EMULADOR\Doc and Tools (Also some Scripts)\Patch final - Client 5.0\bin64\<binario>" `
  --system CLIENT_ENGINE --provider Ghidra --tool-version 12.1.4 --ghidra-version 12.1.4 --program-id <id-do-programa>
```

The importer preserves the bundle byte for byte, writes each recognized Evidence record, and updates the catalog, history, system documentation, global indexes, and SQLite. Evidence is `COMPLETE` only when the record itself has complete coverage and no limitations; by default it is `PARTIAL`.

If the analysis was performed by `Aion Emulator Generator`, migrate or synchronize from its existing SQLite database and runtime without rerunning Ghidra. The `migrate-generator` command is idempotent and opens the database read-only.

## Reusable fingerprint for a recovered Ghidra export

The cache was seeded for pseudocode present in `GHIDRA/EXPORTS/`. The following parameters identify the saved format; they do not claim that missing decompilation settings were recovered. Example for CryScriptSystem:

```powershell
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" cache-check `
  --artifact "Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64/CryScriptSystem.dll" `
  --system CLIENT_ENGINE --provider Ghidra --tool-version 12.1.4-export-schema2 `
  --program-id 45cffb70e2733c01 --ghidra-version 12.1.4 `
  --operation procedure_pseudo_code --target 180001000 `
  --config '{"source":"persisted-ghidra-export","schema_version":2}' `
  --parameters '{"selector":"entry-address","representation":"c_pseudocode"}' `
  --require pseudocode
```

`list_procedures` and `list_strings` also have profiles documented in the migration code; consult `cache-check` output before repeating an operation. Known pseudocode does not prove that XREFs or assembly were also captured.

## Recover a function from a persistent Ghidra project

For a function whose pseudocode is not in the migrated exports, use `ghidra-function`. The command validates the SHA-256, cataloged project, and fingerprint. If earlier pseudocode exists, it returns the evidence without starting Ghidra; otherwise it backs up and opens the existing project with `-noanalysis`, exporting only the requested address:

```powershell
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" ghidra-function `
  --artifact "Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64/CryScriptSystem.dll" `
  --address 180001000 --require pseudocode,assembly,xrefs
```

If pseudocode already exists but assembly or XREFs are missing, `--require` requests only that complementary coverage. The command stores pseudocode, instructions, incoming and outgoing references, log, and Ghidra profile. It does not import the binary or run general analysis.
