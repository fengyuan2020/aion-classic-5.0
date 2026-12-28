[🇧🇷 **Português**](../Documenta%C3%A7%C3%A3o/pt-BR/RE/README.md)

# Reverse Engineering Knowledge Base

This folder preserves verifiable, searchable evidence from REA, Ghidra, and existing binary analysis in the Aion Emulator Generator. Conversation history is not a source of persistence.

## Before Investigating

1. Consult [MASTER_INDEX.md](MASTER_INDEX.md) and [KNOWLEDGE_CATALOG.json](KNOWLEDGE_CATALOG.json).
2. Search by hash, system, function name/address, string, and keyword using `tools/re_knowledge.py query`.
3. Run `cache-check` with the identity and intended operation profile. Reuse sufficient evidence; when coverage is partial, request only the missing field.
4. Read the coverage policy and the limitations of the cited evidence.
5. Only then use REA/Ghidra. Export the REA bundle and import it into the knowledge base as soon as the analysis ends.

## Commands

Run from the repository root with Python 3.10 or newer:

```powershell
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" status
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" query "clima Oriel Poeta Inggison"
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" query --function FUN_180001000
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" ghidra-function --artifact "Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64/CryScriptSystem.dll" --address 180001000
python "Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/tools/re_knowledge.py" ghidra-register-project --artifact "<binário>" --system GAME_SERVER --project-dir "<diretório .rep/.gpr>" --program-name "<nome do programa>"
```

SQLite FTS5 provides local text search; exact SHA-256, address, and name queries complement text search. PAK members and high-cardinality inventories remain available for exact lookup without duplication in the FTS index. No embeddings are configured, so vector semantic search is not advertised.

## Contents

- `SYSTEMS/`: documentation separated by system and component.
- `BINARY_DATABASE/`: inventory, hashes, and recovered original evidence.
- `GHIDRA/`: registry, searchable exports, and references to original projects.
- `REA/`: records, evidence, imported bundles, procedures, and history.
- `CROSS_REFERENCES/`: global indexes searchable by entity.
- `SEARCH_INDEX.sqlite3`: text/exact index regenerable by the tool.
- `tools/re_knowledge.py`: migration, search, fingerprint/cache, REA import, and backup/restoration.

The Ghidra projects remain in the existing generator runtime, outside Git; the catalog records ID, content hash, path, and backup. The recovered JSON exports and dossiers are versioned in this knowledge base.
