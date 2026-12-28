[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/CONTRIBUTING.md)

# Contribution Guide and Guidelines — Aion Classic 5.0 (Lost Academy Group)

<p align="center">
  <a href="./CONTEXT.md"><img src="https://img.shields.io/badge/Architecture-CONTEXT.md-3b82f6?style=for-the-badge" alt="CONTEXT.md" /></a>
  <a href="./SECURITY.md"><img src="https://img.shields.io/badge/Security-SECURITY.md-ef4444?style=for-the-badge" alt="SECURITY.md" /></a>
</p>

Want to fix a word in `README.md`, update guides, improve the Blender plugins, or advance the emulator's Java core? This repository uses **requirements proportional to the change**: a documentation improvement does not require a Java 25 build or binary captures.

---

## 1. Fast Track vs. Full Validation

| Change type | Required | Not required | Bot and approval |
| :--- | :--- | :--- | :--- |
| **Documentation (`docs-only`)**<br>`.md`, `.txt`, and documentation images | Clean content without tokens or local paths, and valid syntax | Maven/JDK 25 build, Ghidra/Wireshark, and strict title format | Receives `documentation` + `docs-only`, a standardized title if needed, and **automatic approval** |
| **Tools / Blender / CI**<br>Python scripts, `.yml`, `Geo & Nav Builder` | Valid syntax (`.py`, `.json`, `.yml`, `.xml`) and no leaked personal data | Maven/JDK 25 build | Receives `area/*` + `size/*` and **automatic approval** if checks pass |
| **Java backend**<br>Changes in `Código Fonte - Source Code/` | Clear Conventional Commit title, passing Maven JDK 25 build, and GSID 1 scope | — | Eligible for **automatic approval** only after `Build e Pacote GameForge GSID 1 (Java 25 LTS)` succeeds |

> [!IMPORTANT]
> **Essential project guidelines:**
> 1. **Backend scope:** Java server contributions must focus on **GameServer 1 — GameForge (`GSID 1`)** (`game-server-gameforge`, `commons`, `login-server`, `chat-server`). Remake and Battle Royale implementations are maintained locally and their GitHub directories retain only READMEs.
> 2. **Documentation and publication:** Primary documentation must be in English, with a prominent link to its Brazilian Portuguese translation. Only GameForge is published; Remake, Battle Royale, and Aion Emulator Generator remain local. **Multilingual** additions with language selection are welcome.
> 3. **Mandatory sanitization:** Never include real credentials, tokens, private IPs, or absolute paths from your machine (`C:\Users\<your_user>\...`). For local configuration templates, always use neutral examples (`127.0.0.1`, port `3306`, user `LostAcademyGroup`, password `LostAcademyGroup`).

---

## 2. Repository Automation (Review Bot, Labels, and `/autofix`)

All pull requests use an automated suite of three integrated workflows:

1. **Automatic classification and labels:**
   - The bot automatically applies labels by **type** (`documentation`, `docs-only`, `kind/bug`, `kind/feature`, `kind/perf`, `kind/security`, `kind/refactor`, `kind/deps`), **area** (`area/gameforge`, `area/blender-plugins`, `area/geo-nav`, `area/version-dll`, `area/tools`, `area/ci`, etc.), and **size** (`size/XS` through `size/XL`), preserving manually added team labels.
2. **Automated review and approval:**
   - After the checks (`Revisão Automática e Qualidade do PR`, `Validar Titulo do PR / Commit`, and, where applicable, `Build e Pacote GameForge GSID 1`), the bot posts one consolidated diagnostic comment, adds `bot/approved`, and submits an official `APPROVE` when all checks pass; otherwise it requests changes with `REQUEST_CHANGES` and `bot/needs-attention`, identifying the exact file and line.
   - For documentation-only pull requests (`docs-only`) opened in the GitHub web UI with generic titles such as `Update README.md`, the bot standardizes the title automatically (for example, `docs: atualizar README.md`) instead of blocking the contribution.
3. **The `/autofix` pull request command:**
   - For minor mechanical issues flagged by the bot, such as `CRLF -> LF` conversion in workflows, a missing final newline, or trailing whitespace in code, comment `/autofix` on a pull request from a repository branch and the bot will fix the issues and push a commit automatically.

---

## 3. Recommended Title and Commit Format

For code changes, use Conventional Commits with concise messages in Portuguese; the parenthesized scope is optional:

```text
fix(gameforge): fix dialog and quest reward in pandaemonium
feat(l10n): add language selection to server messages
perf(blender): optimize linear map importer loading
docs: fix README.md link and usage instructions
```

---

## 4. Local Validation (When Changing Java Code)

If you changed files under `Código Fonte - Source Code/`, validate locally with JDK 25 before submission:

```bash
mvn clean package --file "Código Fonte - Source Code/pom.xml"
```

---

## 5. Pull Request Form

When opening a pull request, use [`.github/pull_request_template.md`](.github/pull_request_template.md) and check only the items applicable to your change (Java-specific items are not required for `docs-only`).
