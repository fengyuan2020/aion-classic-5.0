[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](./Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/CODE_OF_CONDUCT.md)

# Contributor Covenant Code of Conduct — AION CLASSIC 5.0 EMULATOR

<p align="center">
  <a href="./CONTEXT.md"><img src="https://img.shields.io/badge/Architecture-CONTEXT.md-3b82f6?style=for-the-badge&logo=markdown&logoColor=white" alt="CONTEXT.md" /></a>
  <a href="./CONTRIBUTING.md"><img src="https://img.shields.io/badge/Contributing-CONTRIBUTING.md-0ea5e9?style=for-the-badge&logo=github&logoColor=white" alt="CONTRIBUTING.md" /></a>
</p>

## 1. Our Pledge

As members, contributors, and maintainers, we pledge to make participation in the **Aion Classic 5.0 — Official Emulator** community a harassment-free experience for everyone, regardless of age, body size, visible or invisible disability, ethnicity, sex characteristics, gender identity and expression, level of experience, education, socioeconomic status, nationality, personal appearance, race, color, religion, or sexual orientation.

We pledge to act and interact in ways that contribute to an open, welcoming, diverse, inclusive technical community with unparalleled scientific rigor, dedicated to the **historical preservation of distributed systems and clean reverse engineering** of official Aion Classic 5.0 Gameforge protocols and binaries.

---

## 2. Our Standards

Examples of behavior that contributes to a positive, high-quality community environment include:

* Showing empathy and technical courtesy toward others.
* Respecting opinions, viewpoints, and empirical engineering discussions.
* Giving and accepting constructive technical feedback based on concrete evidence.
* Maintaining rigorous reverse-engineering standards:
  - **1:1 visual, mechanical, and protocol fidelity** with the official Aion Classic Gameforge client and server.
  - **Mandatory validation with professional tools:** decompilation and static analysis using **Ghidra**, and packet traffic capture and analysis using **Wireshark**.
  - **Exclusive focus on GameForge GSID 1:** contributions target faithful reproduction of the official Aion Classic EU server (Gameforge GSID 1), the necessary shared infrastructure, or the multilingual system.
  - **Zero mock data:** NEVER create static fallbacks or bypasses in Java code to simulate missing templates; the canonical correction is always in the official XML data.
  - **Pure portability:** no hard-coded disk paths (`C:\`, `D:\`) and complete standardization on Java 25 LTS.
* Focusing on the best interests of the historical preservation project, technical stability, and community.

Examples of unacceptable behavior include:

* Derogatory language or imagery, harassment, unwelcome advances, or predatory behavior.
* Insulting comments, personal attacks, political discussions, and destructive trolling.
* Publishing other people's private information, such as physical or electronic addresses, without explicit consent (doxxing).
* Requesting or offering downloads of complete commercial clients or proprietary installers protected by copyright (zero tolerance for piracy).
* Attempting monetization, trading data packages, commercial exploitation, or selling access to the emulator.
* Submitting pull requests without practical tests, official evidence, or supporting images, or mixing multiple systems or multiple game servers in one submission.
* Intentionally introducing malicious code, backdoors, cheat hooks, or protocol deviations into the codebase.

---

## 3. Enforcement Responsibilities

Project maintainers are responsible for clarifying and enforcing our standards of acceptable behavior and will take appropriate, fair, and immediate corrective action in response to behavior they consider inappropriate, threatening, offensive, or technically harmful to the repository.

Maintainers have the right and responsibility to remove, edit, or reject comments, commits, code, wiki edits, issues, and pull requests that do not align with this Code of Conduct or the engineering rules in [`CONTRIBUTING.md`](./CONTRIBUTING.md), communicating the reasons for technical decisions when appropriate.

---

## 4. Scope

This Code of Conduct applies to all project spaces, including GitHub Issues, Pull Requests, Discussions, code reviews, and documentation, as well as the official Discord server and events where an individual officially represents the project in public spaces.

---

## 5. Enforcement and Reporting

Abusive behavior, harassment, or other unacceptable conduct may be reported directly to the project's lead maintainer (`@kamidaki`) through the repository's official GitHub contact channels. All complaints will be promptly and fairly reviewed and investigated confidentially.

---

## 6. Attribution

This Code of Conduct is adapted from the [Contributor Covenant](https://www.contributor-covenant.org/pt-br/version/2/1/code_of_conduct/), version 2.1, supplemented by the Aion Classic 5.0 project's specific reverse-engineering and architectural isolation requirements.
