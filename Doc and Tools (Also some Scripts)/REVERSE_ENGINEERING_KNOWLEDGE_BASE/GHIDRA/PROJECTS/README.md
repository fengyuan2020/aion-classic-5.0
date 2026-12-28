[🇧🇷 **Português**](../../../Documenta%C3%A7%C3%A3o/pt-BR/RE/GHIDRA/PROJECTS/README.md)

# Existing Ghidra Projects

The original databases were not moved, recreated, or added to Git. They remain under `Doc and Tools (Also some Scripts)/Aion Emulator Generator - Lost Academy Group/Produto Compilado/runtime/ghidra_projects/<id>/`. During validation, the existing CryScriptSystem project was opened with `-noanalysis` to export two functions/addresses in a targeted operation. Each `<id>.manifest.json` records the path, binary SHA-256 identity, project-tree SHA-256, files, export, and ZIP backup; the command saves a new backup before and after an opening that changes the database.

Backups are in the ignored `Produto Compilado/runtime/backups/re_knowledge/ghidra/` directory. To register another existing project without analyzing it, use `tools/re_knowledge.py ghidra-register-project`; to verify or restore, consult [ANALYSIS_POLICIES.md](../../ANALYSIS_POLICIES.md) and use `backup-ghidra` / `restore-ghidra`.
