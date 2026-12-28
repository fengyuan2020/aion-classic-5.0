[🇧🇷 **Português**](../Documenta%C3%A7%C3%A3o/pt-BR/RE/ANALYSIS_POLICIES.md)

# Evidence, Coverage, and Cache Policies

## Analysis States

- `COMPLETE`: the stored result covers the requested operation and the identity/configuration match. This state applies only to that operation/scope.
- `PARTIAL`: reusable data exists, but fields are missing or the source declares limitations. Check `covered` and request only `missing_operations`.
- `PENDING`: no compatible result exists yet.
- `STALE`: the current artifact's SHA-256 differs from a previous result at the same path. Preserve the old result as history; generate new evidence for the current hash.
- `FAILED`: the operation was recorded as failed; do not treat it as an empty result or negative evidence.

## Identity and Fingerprint

`cache-check` uses the file's SHA-256 plus the program/project identifier, Ghidra version, provider and version, profile/configuration, operation, target/address, and parameters. A filename does not establish equivalence. Without a hash, a result may be searched as historical information but does not authorize reuse as the same binary.

A hash change invalidates only entries associated with that binary's path; no unrelated system or component is invalidated. Old results are not deleted. A different operation creates another fingerprint. `cache-record` accumulates coverage under the same fingerprint and does not downgrade an already stored complete result.

## Confidence and Evidence

Classify each conclusion as `CONFIRMED`, `STRONGLY_SUPPORTED`, `HYPOTHESIS`, `UNKNOWN`, or `INVALIDATED`. Preserve the reference to the original Evidence. Do not turn an absence of results into proof of absence. Ghidra pseudocode is a decompiler reconstruction, not the original source code. A PAK inventory is not equivalent to extracting its members.

## Indexes

SQLite FTS5 provides text search and lexical ranking. Hashes, addresses, and IDs are queried through exact fields, without approximation. The knowledge base has no configured embeddings or vector model; queries using different terms should use aliases/descriptions and combine keywords with the exact index. The global JSON files remain the explicit source of the regenerable indexes.

## Ghidra Backup and Restoration

Backup writes a new ZIP under `Produto Compilado/runtime/backups/re_knowledge/ghidra/` without overwriting existing files. The manifest records SHA-256 hashes for the original tree and ZIP. Restoration requires an empty destination and rejects unsafe relative paths. Keep the original `.gpr` and `.rep` files; validate hashes before restoring.
