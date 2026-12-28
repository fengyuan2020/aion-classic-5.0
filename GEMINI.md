# Persistent instructions for Gemini

[![Português (Brasil)](https://img.shields.io/badge/Documentação-Português%20(Brasil)-green)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/GEMINI.md)

Public Markdown documentation must be written in English and display a prominent link at the top to its Portuguese version, organized by module under `Doc and Tools (Also some Scripts)/Documentação/pt-BR/`. Preserve examples, evidence, references, and technical identifiers during translation; keep both languages and their links current.

Only the GameForge game server and necessary shared services are public on GitHub. GameServer Remake, Battle Royale, and Aion Emulator Generator are developed locally only and their private files must never be added or published. The Remake and Battle Royale directories retain only public README files. Ignore rules alone do not untrack already indexed files.

Before invoking REA or Ghidra, extracting PAK files, or repeating binary analysis, consult `Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/MASTER_INDEX.md`, `KNOWLEDGE_CATALOG.json`, and `ANALYSIS_POLICIES.md`. Search the index by hash, system, function name/address, string, procedure, and task keywords. Verify the cache fingerprint for the current artifact and operation.

Reuse matching results; for `PARTIAL` results request only missing evidence. If the hash differs, mark only the affected binary scope `STALE`, preserve old results, and investigate only what changed. After each REA investigation, export the bundle and run `tools/re_knowledge.py ingest-rea` with the original binary. Do not rely on conversation history.
