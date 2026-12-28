[🇧🇷 **Português**](../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/.github/pull_request_template.md)

## Summary of Changes

<!-- Describe clearly what this pull request fixes, adds, or documents. -->

Fixes #(issue)

---

> [!TIP]
> **Documentation-only contribution (`.md` / images / `README` / guides)?**
> You are on the **`docs-only` fast track**! You do **NOT** need to build with Maven/JDK 25, capture Wireshark/Ghidra evidence, or complete Java-specific items; the bot labels, reviews, and approves automatically once the lightweight checks pass.

---

## Affected Component

- [ ] **Documentation (`.md` / guides / diagrams — `docs-only` fast track)**
- [ ] `GameServer GameForge` (`game-server-gameforge` — GSID 1 | Official EU reference)
- [ ] `LoginServer` (`login-server`) / `ChatServer` (`chat-server`) / `Commons` (`commons`)
- [ ] `Client Hook` (`version.dll` — connectivity and client fixes)
- [ ] `Blender Plugins` (`Doc and Tools (Also some Scripts)/Blender - Plugins/`)
- [ ] `Geo & Nav Builder / Tools` (`Doc and Tools (Also some Scripts)/`)
- [ ] `Multilingual system (l10n)` (preserving Portuguese PT-BR as the client default)
- [ ] `Build / CI` (`.github/`, Maven)

---

## Checklist Proportional to the Change

### Required for every PR
- [ ] No real credential, private token, internal IP address, or local PC path (`C:\Users\<your_user>\...`, `D:\AionClient\...`) has been included.
- [ ] Public documentation is in English with a link to its Portuguese version; the client's PT-BR default remains unchanged unless the feature implements multilingual selection.

### Applicable only to changes to Java / C++ / tools *(documentation contributors may skip)*
- [ ] **GameForge GSID 1 scope:** code changes respect the official EU server (`game-server-gameforge`) without modifying disabled auxiliary servers (`game-server-remake` / `game-server-battleroyale`).
- [ ] **Build / validation:** built successfully using `mvn clean package --file "Código Fonte - Source Code/pom.xml"` (for Java changes), or validated in Blender / the relevant tool.
- [ ] **Implementation quality:** no Java workarounds mask failures in canonical XML; PvE behavior follows the official reference when applicable.

---

## Evidence and Test Logs *(optional for documentation PRs)*

<!-- For code: build/test logs or screenshots. For docs: a short summary is enough! -->
