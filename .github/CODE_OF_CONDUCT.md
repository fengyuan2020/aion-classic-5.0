[🇧🇷 **Português**](../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/.github/CODE_OF_CONDUCT.md)

# Contributor Covenant Code of Conduct — AION CLASSIC 5.0 EMULATOR

## 1. Our Pledge

We, as members, contributors, and maintainers, pledge to make participation in the **Aion Classic 5.0 — Official Emulator** community a harassment-free experience for everyone, regardless of age, body size, visible or invisible disability, ethnicity, sex characteristics, gender identity and expression, level of experience, education, socioeconomic status, nationality, personal appearance, race, color, religion, or sexual orientation.

We pledge to act and interact in ways that contribute to an open, welcoming, diverse, inclusive technical community with rigorous scientific standards, dedicated to the **historical preservation of distributed systems and clean reverse engineering** of official Aion Classic 5.0 Gameforge protocols and binaries.

---

## 2. Our Standards

Examples of behavior that contributes to a positive and high-quality community environment include:

* Showing empathy and technical courtesy to others.
* Respecting opinions, viewpoints, and empirical engineering discussions.
* Giving and accepting constructive technical feedback based on concrete evidence.
* Maintaining rigorous reverse-engineering standards:
  - **1:1 visual, mechanical, and protocol fidelity** to the official Aion Classic Gameforge client and server.
  - **Required validation using professional tools**: decompilation and static analysis using **Ghidra**, and packet traffic capture and analysis using **Wireshark**.
  - **Exclusive focus on GameForge GSID 1**: contributions are intended exclusively for faithful reproduction of the official Aion Classic EU server (Gameforge GSID 1), its required shared infrastructure, or the multilingual system.
  - **Zero mock data**: NEVER create static fallbacks or bypasses in Java code to simulate missing templates; the canonical correction is always in the official XML data.
  - **Pure portability**: no hardcoded disk paths (`C:\`, `D:\`) and full standardization on Java 25 LTS.
* Focusing on what is best for the historical preservation project, technical stability, and the community.

Examples of unacceptable behavior include:

* Using derogatory language or imagery, harassment, unwelcome advances, or predatory behavior.
* Insulting comments, personal attacks, political arguments, and destructive trolling.
* Publishing others' private information (doxxing), such as physical or email addresses, without explicit consent.
* Requesting or offering downloads of complete commercial clients or copyrighted proprietary installers (zero tolerance for piracy).
* Attempts to monetize, trade data packages, commercially exploit, or sell access to the emulator.
* Submitting pull requests without practical tests, official evidence, or supporting images, or mixing multiple systems or GameServers in one submission.
* Intentionally introducing malicious code, backdoors, cheats, or protocol deviations into the codebase.

---

## 3. Enforcement Responsibilities

Project maintainers are responsible for clarifying and enforcing standards of acceptable behavior and will take appropriate, fair, and prompt corrective action in response to behavior they consider inappropriate, threatening, offensive, or technically harmful to the repository.

Maintainers have the right and responsibility to remove, edit, or reject comments, commits, code, wiki edits, issues, and pull requests that are inconsistent with this Code of Conduct or the engineering rules in [`CONTRIBUTING.md`](../CONTRIBUTING.md), communicating the reasons for technical decisions where appropriate.

---

## 4. Scope

This Code of Conduct applies to all project spaces, including GitHub issues, pull requests, discussions, code reviews, and documentation, as well as the official Discord server and events where an individual officially represents the project in public spaces.

---

## 5. Enforcement and Reporting

Instances of abusive, harassing, or otherwise unacceptable behavior may be reported directly to the lead maintainer (`@kamidaki`) through the repository's official GitHub contact channels. All complaints will be reviewed and investigated promptly, impartially, and confidentially.

---

## 6. Attribution

This Code of Conduct is adapted from the [Contributor Covenant](https://www.contributor-covenant.org/pt-br/version/2/1/code_of_conduct/), version 2.1, supplemented with the Aion Classic 5.0 project's specific reverse-engineering and architectural isolation requirements.
