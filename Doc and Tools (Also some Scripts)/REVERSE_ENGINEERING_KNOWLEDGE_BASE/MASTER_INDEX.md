[🇧🇷 **Português**](../Documenta%C3%A7%C3%A3o/pt-BR/RE/MASTER_INDEX.md)

# Master Index

The current catalog is [KNOWLEDGE_CATALOG.json](KNOWLEDGE_CATALOG.json). For text and exact searches, use `tools/re_knowledge.py query`; the knowledge base also stores results in the SQLite FTS5 index `SEARCH_INDEX.sqlite3`.

## Systems

| System | Initial state | Contents |
|---|---|---|
| CLIENT_ENGINE | PARTIAL | Nine client DLLs, five Ghidra projects, exports, selected pseudocode, strings, symbols, call edges, and recovered RTTI. |
| PACK_FILES | PARTIAL | Older inventory of client files and PAK members. Many members lack SHA-256 hashes or bytes. |
| WEATHER_SYSTEM | PENDING | Local server XMLs located and hashed, and the `Sounds/weather/weather.pak` package inventoried; extraction of XMLs for Oriel, Poeta, and Inggison was not recovered. |
| CHAT_SERVER, MISSIONS, VERSION_DLL, CLIENT_GRAPHICS, WORLD_SYSTEM, QUEST_SYSTEM, NETWORK, LOGIN_SERVER, GAME_SERVER, GEO_NAV, OTHER_SYSTEMS | PENDING | Reserved folders; no migrated REA evidence could be safely attributed to them in the initial audit. |

## Main Records

- [Binary inventory](BINARY_DATABASE/BINARY_INVENTORY.md) and [hashes](BINARY_DATABASE/FILE_HASHES.json)
- [Ghidra projects](GHIDRA/PROJECT_REGISTRY.json) and [exports](GHIDRA/EXPORTS/)
- [Global function index](CROSS_REFERENCES/GLOBAL_FUNCTION_INDEX.json), [strings](CROSS_REFERENCES/GLOBAL_STRING_INDEX.json), [symbols](CROSS_REFERENCES/GLOBAL_SYMBOL_INDEX.json), [calls](CROSS_REFERENCES/GLOBAL_CALL_EDGE_INDEX.json), [REA evidence](CROSS_REFERENCES/GLOBAL_EVIDENCE_INDEX.json)
- [Global binary and resource index](CROSS_REFERENCES/GLOBAL_BINARY_INDEX.json)
- [Session history](SESSIONS/ANALYSIS_HISTORY.md)
- [Analysis and invalidation policy](ANALYSIS_POLICIES.md)

## Shared Tool

[AGENTS.md](../../AGENTS.md) and [GEMINI.md](../../GEMINI.md) require consulting the knowledge base before REA/Ghidra. The `tools/re_knowledge.py` CLI maintains fingerprints, coverage states, and the text index when new results are registered.
