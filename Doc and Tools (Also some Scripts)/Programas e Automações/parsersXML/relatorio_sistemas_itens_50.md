[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../../Documenta%C3%A7%C3%A3o/pt-BR/Programas%20e%20Automa%C3%A7%C3%B5es/parsersXML/relatorio_sistemas_itens_50.md)

# Classic 5.0 Item Systems — 2026-09-18

## Changes

- Enchanting with essence 166300500: cost rules, stone count, probability by level difference, and transitions imported from the client. Ownership, materials, and level are revalidated after the animation; use cancellation and the Classic animation response are handled.
- Discard: the DELETABLE bit uses `breakable`, not `item_drop_permitted`. Protection for Kinah, equipped items, and non-destroyable items is preserved. The decoded Classic 5.0 request `0x003C` is shared with stigma removal and is distinguished by item state.
- Expansion: the Classic 5.0 UI request does not carry an NPC. The server uses the current paid stage and the official table already in `cube_expander.xml`; the initial header keeps capacity even when the inventory is empty and includes item-based expansions.
- Arcamant: the 12 `seed` items use the ARCAMANT group, a dedicated slot, and `seed_enchant` rules.
- Power Talent: legacy estimates were replaced with official contributions from items, quality, item level, enchanting, manastones, fusion, and Skills. This is not yet a complete system implementation: titles, experience rewards, `additional_option`, and moros are not connected, and transport to the character sheet still needs confirmation.

## Evidence

Data: `Doc and Tools (Also some Scripts)/Client e Coletas/Client 5.0 - Dados Extraidos/data/items/client_items.xml`, `client_enchant_count_prob.xml`, `client_enchant_gap_level_prob.xml`, and `data/gamedata/client_combat_power_rule.xml`.

The capture `06_Sistemas_Novos_5.0/*Enchantando*` contains a 38-byte C `0x005A` request and a 20-byte S `0x01C3` response, with duration 5000 at the start and duration 0 at the end.

The captures `Outros/deletando_item_2026-09-18_23-46-55_00001_20260918234655.pcapng` and `Outros/aumentariventario_2026-09-19_00-15-58_00001_20260919001558.pcapng` confirm both flows. For discard, C `0x003C` sends only the object ID and receives S `0x001C` with the same ID and reason `0x15`, followed by S `0x0081` with 67 items instead of 68. For expansion, C `0x00CA` sends type `00`, without an NPC ID; Kinah drops from 4,970 to 3,970 and S `0x0081` changes `npcExpands` from 0 to 1. The expansion registration is raw `0x01B8`, and the shared item request is raw `0x0136`.

Assigning Power Talent to S_STATUS offsets 252/388 has not been confirmed: paired values in the captures do not correspond to a total score. The existing transport was preserved in this change; character-sheet display is not considered resolved.

## Verification

- Maven package on Java 25: BUILD SUCCESS.
- ClassicItemSystemsTest: 11 tests, 0 failures, 0 errors. It loads the real XMLs with JAXB and also checks the price table and packet records for expansion and discard.
- `item_templates.xml` and `classic_item_systems.xml`: valid XSD schemas; main schema compiled.
- Repeated generator run: 0 templates changed, 3,637 official rules. It now validates schemas before writing.
- XMLs, schemas, and JAR synchronized in the final product. Activation requires a GameServer restart; no visual test was performed in the client.

Regenerate: `python "Doc and Tools (Also some Scripts)/Ferramentas Python e PowerShell/parsersXML/parse_classic_item_systems.py" --aplicar` (Python with lxml).

Test: `mvn -f "Código Fonte - Source Code/pom.xml" -pl game-server -am package -Dmaven.test.skip=false -Dtest=ClassicItemSystemsTest -Dsurefire.failIfNoSpecifiedTests=false -Dassembly.skipAssembly=true`.

## Fixes After Client Testing — Enchanting and Arcamant

- `client_mask` is generated from the official XML and kept separate from the internal ItemMask. GENERAL_INFO now sends this mask: essence 166300500 = 0x6128; Arcamant 130000011 = 0x402C; epic torso 110601334 = 0x8028. The internal breakable bit had previously been interpreted by the client as a soul-bind requirement.
- Verification across 213 items in Inventory, Enchant, and Stigma captures: 210 masks match exactly. The three divergences are quest-assembly items whose sell bit is removed by the official server; this state difference was not inferred as a global template change.
- The internal NO_ENCHANT bit was corrected in 3,483 templates with `enchant_group` according to the client, allowing officially enchantable equipment beyond Novice items.
- Both IDs 166300000 and 166300500 have `enchant_essence=true` and use the same service for costs, stone counts, and official probabilities.
- The success message uses STR_ENCHANT_ITEM_SUCCEED (1300455). The previous code 1401681 does not exist under that name in the 5.0 message XML and displayed the cross-server group request.
- S_SERVER_ENV was truncated to 37 bytes and contained values that differed from the official ones. It now sends the complete 60-byte body measured in the Enchant capture, preserves the re-entry setting, and uses the current timestamp. This fix provides configuration fields missing from the new interfaces; the percentage appearing in the window still needs visual verification. No unsupported names were assigned to unknown fields.
- Searching inventories in the available captures found no Arcamant blob to confirm whether its slot layout requires an entry distinct from SLOTS_WING. The dedicated slot and mask were fixed; the existing layout was preserved while this evidence is unavailable.
- Maven package: BUILD SUCCESS; ClassicItemSystemsTest: 7 tests, 0 failures, 0 errors. Tests check both IDs, Arcamants, epic-armor enchanting permission, serialized mask, Classic message, and complete configuration body.
- XMLs and schema validated and synchronized; JAR updated in the final product. A repeated generator run made no changes. Restart the GameServer and log in to the character again to reload configuration and blobs.

## Validation Feedback — Arcamant, Failure, and Interfaces

- Arcamant: a dedicated slot existed, but ItemGroup still returned EquipType.NONE and ItemInfoBlob serialized SLOTS_WING. Classification is now ARMOR/ACCESSORY and the blob supplies a dedicated slot in SLOTS_ACCESSORY. The test validates equipment type, absence of a wing entry, and the 16 slot bytes. This fixes a model inconsistency; the specific layout still needs client confirmation because available captures do not contain Arcamant.
- Failure: as requested by the user, the generated emulator table now uses `max(0, before - 1)`. The original client table retains its level and was preserved. The adaptation is in the generator, without a level-loss constant in the Java service.
- Version.dll: the `-probability` parameter is now added even when the launcher already supplies `-classic`. Previously, the presence of `-classic` skipped the entire block that added the parameter. MSBuild x64 and x86 builds completed; DLLs were synchronized to `Doc and Tools (Also some Scripts)/Patch final - Client 5.0/bin64` and `bin32`. They are not installed in the game client yet; its path is still needed.
- Percentage display and Combat Talent are not considered resolved. The official 60-byte configuration was not sufficient in the user's test. The Game.dll from the client in use and a response with an active score/probability must be checked. No new UI opcodes were invented, and the score was not moved to another offset without evidence.
- An additional S_STATUS scan also found ASCII text and residual values in unknown fields (34..39 and others), reinforcing that a nonzero field alone does not identify Combat Talent.
- Verification: Maven BUILD SUCCESS; 8 tests, 0 failures, 0 errors. The JAR and `classic_item_systems.xml` are synchronized in the final product, with matching source/product hashes. Visual testing after restart is still needed.

## Confirmation from the Client Binary — 2026-09-18

- Combat Talent: the S_STATUS handler in Game.dll, RVA 0x8A8880, copies 256 bytes starting at payload byte 8 into the current attribute block. The character sheet obtains this block at 0x7A4140 and reads the score at attributes + 0xCC in 0x606790. Therefore, the correct field is the DWORD at byte 212. SM_STATS_INFO was fixed; injections at bytes 252 and 388 were removed. The official Enchant capture confirms scores 644 and 5337 in this field, as well as zero. The packet remains 412 bytes.
- Arcamant: the equipment table at 0xD59E18 confirms `equip_seed` after `equip_rhand2`/`equip_lhand2`. The blob decoder at 0x80ABB0 reads two uint64 values for entries 0x04 and 0x0D (as it does for 0x01 and 0x05). The corrected 16-byte accessory entry is compatible with this reader. The wing entry was also changed from 8 to 16 bytes to preserve framing for the next entry. The official STR/VIT/AGI/DEX/KNO/WIL bonuses, previously ignored by the parser, were mapped and all 12 seeds regenerated.
- Percentage display: Game.dll, RVA 0x4EE810, checks bit 82 before calculating and formatting the rate locally. Aion.bin registers `-probability` with a function that sets exactly this bit (0x2C510); `-probability2` sets bit 102 and does not replace this option. The startup flow receives the command line saved by the CRT (0xB84A0 -> 0x91CC -> 0x9EAC -> 0xA9E8), rather than necessarily querying the intercepted GetCommandLine at this point. Therefore, the parameter is now present in the actual command line of both patch BATs and the supplied client's Start_Classic.bat. The hook log alone does not prove the parser received the option. Game.dll was not changed, and no rate packet was invented.
- Both IDs 166300000 and 166300500 are in the range recognized by the classifier at 0x260FB0 and remain supported by the service. The one-level reduction on failure remains as requested by the user.
- Visual validation is still required after closing/reopening the client through the updated BAT and restarting the GameServer. Static analysis confirms the protocol; no character-interaction test was performed in this phase.
- Final verification: Maven BUILD SUCCESS; 10 tests, zero failures/errors. The JAR and `item_templates.xml` are synchronized in the final product. The previous client BAT was preserved at `scratch/Start_Classic.before_enchant_probability.bat`; network and language options were retained.
