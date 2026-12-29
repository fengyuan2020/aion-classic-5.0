[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Auditorias%20e%20Relat%C3%B3rios/relatorio_auditoria_itens_50.md)

# Complete Item Audit — Aion Classic 5.0 EU

## Baseline

- Official items: **79,664**.
- Emulator templates: **79,664**.
- Official strings resolved: **78,262**.
- Source and final product synchronized: **yes** (`f2cffd21ee937958043fe3798d3b2b6367e1c1adf56e586723a541e16c379789`).

## Individual Classification

- `COMPATIVEL_NOS_CAMPOS_AUDITADOS`: **79,112**
- `PENDENTE_RELACAO`: **552**

The CSV matrix contains one row for each ID and records differences, pending items, systems, and source files.

## Categories

- accessories: **3,831**
- `arcament`: **12**
- armor: **26,615**
- weapons: **11,296**
- consumables: **1,921**
- materials: **281**
- upgrades: **1,250**
- quests: **4,240**
- other: **17,685**
- `power_shards`: **19**
- recipes: **7,798**
- skill books: **2,585**
- stigmas: **1,691**
- usable items: **440**

## Inventoried Architecture

- data: **51 files**
- Java: **433 files**
- PCAP: **70 files**

## Evidence Limits

This run does not claim in-game functionality. Direct field differences are supported by the XML files; actions and relationships without an unambiguous mapping remain pending confirmation from an official table, PCAP, or binary analysis. The 15 manual test groups remain incomplete until executed evidence is recorded.

## End-to-End Checklist

**0 of 15 completed (0%).**

- [ ] Acquire, equip, and unequip items
- [ ] Switch weapons and equipment sets
- [ ] Fuse and unfuse weapons
- [ ] Apply and remove manastones and upgrades
- [ ] Use consumables, books, and special items
- [ ] Split, combine, move, and discard stacks
- [ ] Store and withdraw items from the Warehouse
- [ ] Buy, sell, and trade items
- [ ] Open packs and select rewards
- [ ] Craft and combine items
- [ ] Enchant and extract items
- [ ] Collect loot from monsters and rewards
- [ ] Disconnect and reconnect during operations
- [ ] Switch characters and restart the server
- [ ] Check stats, appearance, and persistence
