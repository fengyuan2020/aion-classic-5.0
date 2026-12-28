[![Leia em Português](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Patch%20final%20-%20Client%205.0/README.md)

# Final Patch — Client 5.0 (Aion Classic 5.0 — Lost Academy Group)

This document collects the official download links, technical content, and permanent version history of the **Client 5.0 Final Patch** used with the **GameForge (GSID 1)** emulator.

> [!IMPORTANT]
> The project client patch and `version.dll` are required for full compatibility with the emulator. Follow the installation and DLL update instructions below.

> [!NOTE]
> Version descriptions and compatibility information below are historical records. The listed release date alone does not establish that a local binary is current.

---

## LATEST LISTED PATCH

- **Version / milestone:** `24/11/2026` — Client 5.0 Final Patch (initial open-source release)
- **Patch download:** [https://drive.google.com/file/d/1HG40mYkXW5872ObBTJ8sk5kyw1SqGJwr/view?usp=sharing](https://drive.google.com/file/d/1HG40mYkXW5872ObBTJ8sk5kyw1SqGJwr/view?usp=sharing)
- **Release date:** `24/11/2026`
- **Patch contents:** Client 5.0 final patch, including a 60% Bard port.

> [!IMPORTANT]
> ### Mandatory `version.dll` Update (`bin64`)
> After downloading and applying the Google Drive patch to the client, rebuilding the updated `version.dll` from `Doc and Tools (Also some Scripts)/Bin64 Binaries (Source Codes)/Version.dll` and copying it to the client's `bin64` directory is **required only if** the DLL currently in `Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64` is older than the latest change to its source code.
>
> - **How to check:** compare the latest date/commit for `Doc and Tools (Also some Scripts)/Bin64 Binaries (Source Codes)/Version.dll` with the binary in `Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64/version.dll`.
> - **If it is out of date:** rebuild `version.dll` in `Doc and Tools (Also some Scripts)/Bin64 Binaries (Source Codes)/Version.dll` (`build.bat` or `AionVersionDll.sln`) and copy the generated DLL to the client's `bin64`, also keeping `Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64/version.dll` synchronized.
> - **If it is already current:** there is no need to rebuild; use the `version.dll` from `Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64` directly in the client's `bin64` directory.

---

## Version History

| Release date | Identification | Patch contents | Official download link | Status |
| :---: | :--- | :--- | :--- | :---: |
| **24/11/2026** | Client 5.0 Final Patch | Client 5.0 final patch, including the Bard port | [Google Drive](https://drive.google.com/file/d/1HG40mYkXW5872ObBTJ8sk5kyw1SqGJwr/view?usp=sharing) | **Current listed release** |

---

## BACKUPS AND REFERENCES

- Official reference mirror for the `24/11/2026` patch: [https://drive.google.com/file/d/1HG40mYkXW5872ObBTJ8sk5kyw1SqGJwr/view?usp=sharing](https://drive.google.com/file/d/1HG40mYkXW5872ObBTJ8sk5kyw1SqGJwr/view?usp=sharing)
- C++ proxy hook (`version.dll`) source in [`Doc and Tools (Also some Scripts)/Bin64 Binaries (Source Codes)/Version.dll/`](../Bin64%20Binaries%20%28Source%20Codes%29/Version.dll/README.md).
- Startup scripts included locally in this directory:
  - `Start x64 - PORTUGUÊS BRASIL.bat` (default Portuguese language)
  - `Start x64 - INGLÊS.bat` (English option)

---

## Permanent Versioning Policy

Whenever a new Client 5.0 patch version is released:

1. **LATEST LISTED PATCH** must always point to the most recent link.
2. The previous version record **must be moved or retained chronologically** in the **Version History** table, with its release date and content summary, and its link preserved in **BACKUPS AND REFERENCES**.
3. **Never overwrite or delete older versions** from this document; preserve complete historical traceability for the community and test reproduction.
