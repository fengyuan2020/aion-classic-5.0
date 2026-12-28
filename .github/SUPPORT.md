[🇧🇷 **Português**](../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Documenta%C3%A7%C3%A3o/pt-BR/.github/SUPPORT.md)

# Support Guide and Scope — Aion Classic 5.0 (Lost Academy Group)

> [!CAUTION]
> **The project is provided "AS IS" and does NOT offer individual technical support**, help installing MySQL/JDK, protected client files, or assistance with custom configurations.

---

## 1. Basic Local Environment Diagnosis (GameForge GSID 1)

* **Build:** requires **JDK 25 LTS** and **Maven 3.9+**.
* **Database:** the `database.properties` files use generic reference credentials (`127.0.0.1`, port `3306`, user `LostAcademyGroup`, password `LostAcademyGroup`). For private local credentials, rename `Emulador Compilado - Compiled Emulator (For Use)/Config/config-example.json` to `config.json` (the fallback is protected by `.gitignore`).
* **Default active services:** `ChatServer` (`10241`), `LoginServer` (`2106`), and `GameServer-GameForge` (`7777` — GSID 1).
* **Local client and `version.dll`:** build as described in [`Version.dll/README.md`](../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/README.md) and see [`Patch final - Client 5.0/README.md`](../Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Patch%20final%20-%20Client%205.0/README.md).

---

## 2. Public Issue Scope

Public reports should address only reproducible technical issues or improvement proposals consistent with official **Aion Retail EU (Gameforge) PvE** fidelity on **GameServer 1 — GameForge GSID 1**. See [`CONTRIBUTING.md`](../CONTRIBUTING.md).
