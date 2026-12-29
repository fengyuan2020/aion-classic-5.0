[![Português (Brasil)](https://img.shields.io/badge/Leia_em-Portugu%C3%AAs_%28Brasil%29-009c3b?style=for-the-badge)](../Documenta%C3%A7%C3%A3o/pt-BR/Doc%20and%20Tools%20%28Also%20some%20Scripts%29/Opcodes%20Oficiais%20-%20Classic%205.0/LISTA_321_OPCODES_SERVER_5.0.md)

# Complete List of the 321 Server Opcodes (SM_*) — Aion Classic 5.0

Mapping extracted directly from `ServerPacketsOpcodes.java` and cross-referenced with the GameServer source code:

- **Total Registered Opcodes:** 321
- **Active (instantiated and actively sent):** 280
- **Mapped (registered in the protocol, not actively sent):** 41

| Dec | Hex | Java Class (Emulator) | Official Name / Description | Emulator Status |
|:---:|:---:|:---|:---|:---:|
| 0 | `0x0000` | `SM_VERSION_CHECK` | [S_VERSION_CHECK] | Active |
| 1 | `0x0001` | `SM_STATS_INFO` | [S_STATUS] | Active |
| 2 | `0x0002` | `SM_GM_SHOW_PLAYER_STATUS` | [S_STATUS_OTHER] | Mapped (Not instantiated) |
| 3 | `0x0003` | `SM_STATUPDATE_HP` | [S_HIT_POINT] | Active |
| 4 | `0x0004` | `SM_STATUPDATE_MP` | [S_MANA_POINT] | Active |
| 5 | `0x0005` | `SM_ATTACK_STATUS` | [S_HIT_POINT_OTHER] | Active |
| 6 | `0x0006` | `SM_STATUPDATE_DP` | [S_DP] | Active |
| 7 | `0x0007` | `SM_DP_INFO` | [S_DP_USER] | Active |
| 8 | `0x0008` | `SM_STATUPDATE_EXP` | [S_EXP] | Active |
| 10 | `0x000A` | `SM_NPC_ASSEMBLER` | [S_CUTSCENE_NPC_INFO] | Active |
| 11 | `0x000B` | `SM_LEGION_UPDATE_NICKNAME` | [S_CHANGE_GUILD_MEMBER_NICKNAME] | Active |
| 12 | `0x000C` | `SM_LEGION_HISTORY` | [S_GUILD_HISTORY] | Active |
| 13 | `0x000D` | `SM_TUTORIAL_HINT` | [S_TUTORIAL_HINT] 5.0 Classic | Active |
| 14 | `0x000E` | `SM_NPC_INFO` | [S_PUT_NPC] | Active |
| 15 | `0x000F` | `SM_PLAYER_SPAWN` | [S_WORLD] | Active |
| 17 | `0x0011` | `SM_GATHERABLE_INFO` | [S_PUT_OBJECT] | Active |
| 19 | `0x0013` | `SM_GM_SEARCH` | [S_BUILDER_RESULT] | Mapped (Not instantiated) |
| 20 | `0x0014` | `SM_TELEPORT_LOC` | [S_REQUEST_TELEPORT] | Active |
| 21 | `0x0015` | `SM_POSITION_SELF` | [S_BLINK] | Mapped (Not instantiated) |
| 22 | `0x0016` | `SM_DELETE` | [S_REMOVE_OBJECT] | Active |
| 23 | `0x0017` | `SM_LOGIN_QUEUE` | [S_WAIT_LIST] | Mapped (Not instantiated) |
| 24 | `0x0018` | `SM_MESSAGE` | [S_MESSAGE] | Active |
| 25 | `0x0019` | `SM_SYSTEM_MESSAGE` | [S_MESSAGE_CODE] | Active |
| 26 | `0x001A` | `SM_INVENTORY_INFO` | [S_LOAD_INVENTORY] | Active |
| 27 | `0x001B` | `SM_INVENTORY_ADD_ITEM` | [S_ADD_INVENTORY] | Active |
| 28 | `0x001C` | `SM_DELETE_ITEM` | [S_REMOVE_INVENTORY] | Active |
| 29 | `0x001D` | `SM_INVENTORY_UPDATE_ITEM` | [S_CHANGE_ITEM_DESC] | Active |
| 30 | `0x001E` | `SM_UI_SETTINGS` | [S_LOAD_CLIENT_SETTINGS] | Active |
| 31 | `0x001F` | `SM_PLAYER_STANCE` | [S_CHANGE_STANCE] | Active |
| 32 | `0x0020` | `SM_PLAYER_INFO` | [S_PUT_USER] | Active |
| 33 | `0x0021` | `SM_CASTSPELL` | [S_USE_SKILL] | Active |
| 34 | `0x0022` | `SM_GATHER_ANIMATION` | [S_GATHER_OTHER] | Active |
| 35 | `0x0023` | `SM_GATHER_UPDATE` | [S_GATHER] | Active |
| 36 | `0x0024` | `SM_UPDATE_PLAYER_APPEARANCE` | [S_WIELD] | Active |
| 37 | `0x0025` | `SM_EMOTION` | [S_ACTION] | Active |
| 38 | `0x0026` | `SM_GAME_TIME` | [S_TIME] | Active |
| 39 | `0x0027` | `SM_TIME_CHECK` | [S_SYNC_TIME] | Active |
| 40 | `0x0028` | `SM_LOOKATOBJECT` | [S_NPC_CHANGED_TARGET] | Active |
| 41 | `0x0029` | `SM_TARGET_SELECTED` | [S_TARGET_INFO] | Active |
| 42 | `0x002A` | `SM_SKILL_CANCEL` | [S_SKILL_CANCELED] | Active |
| 43 | `0x002B` | `SM_CASTSPELL_RESULT` | [S_SKILL_SUCCEDED] | Active |
| 44 | `0x002C` | `SM_SKILL_LIST` | [S_ADD_SKILL] | Active |
| 45 | `0x002D` | `SM_SKILL_REMOVE` | [S_DELETE_SKILL] | Active |
| 46 | `0x002E` | `SM_SKILL_ACTIVATION` | [S_TOGGLE_SKILL_ON_OFF] | Active |
| 49 | `0x0031` | `SM_ABNORMAL_STATE` | [S_ABNORMAL_STATUS] | Active |
| 50 | `0x0032` | `SM_ABNORMAL_EFFECT` | [S_ABNORMAL_STATUS_OTHER] | Active |
| 51 | `0x0033` | `SM_SKILL_COOLDOWN` | [S_LOAD_SKILL_COOLTIME] | Active |
| 52 | `0x0034` | `SM_QUESTION_WINDOW` | [S_ASK] | Active |
| 53 | `0x0035` | `SM_CLOSE_QUESTION_WINDOW` | [S_CANCEL_ASK] | Active |
| 54 | `0x0036` | `SM_ATTACK` | [S_ATTACK] | Active |
| 55 | `0x0037` | `SM_MOVE` | [S_MOVE_NEW] | Active |
| 57 | `0x0039` | `SM_HEADING_UPDATE` | [S_CHANGE_DIRECTION] | Active |
| 58 | `0x003A` | `SM_TRANSFORM` | [S_POLYMORPH] | Active |
| 59 | `0x003B` | `SM_GM_SHOW_PLAYER_SKILLS` | [S_SKILL_OTHER] | Mapped (Not instantiated) |
| 60 | `0x003C` | `SM_DIALOG_WINDOW` | [S_NPC_HTML_MESSAGE] | Active |
| 64 | `0x0040` | `SM_VIEW_PLAYER_DETAILS` | [S_ITEM_LIST] (0x40, was 65) | Active |
| 66 | `0x0042` | `SM_WEATHER` | [S_WEATHER] (0x42, was 67) | Active |
| 67 | `0x0043` | `SM_PLAYER_STATE` | [S_INVISIBLE_LEVEL] (0x43, was 68) | Active |
| 68 | `0x0044` | `SM_RECALLED_BY_OTHER` | [S_RECALLED_BY_OTHER] (0x44, was 69) | Active |
| 69 | `0x0045` | `SM_ACTION_ANIMATION` | [S_EFFECT] (0x45, was 70) | Active |
| 70 | `0x0046` | `SM_QUEST_LIST` | [S_LOAD_WORKINGQUEST] (0x46, was 71) | Active |
| 71 | `0x0047` | `SM_KEY` | [S_KEY] (0x47, was 72) | Active |
| 72 | `0x0048` | `SM_SUMMON_PANEL_REMOVE` | [S_RESET_SKILL_COOLING_TIME] (0x48, was 73) | Active |
| 73 | `0x0049` | `SM_EXCHANGE_REQUEST` | [S_XCHG_START] (0x49, was 74) | Active |
| 74 | `0x004A` | `SM_EXCHANGE_ADD_ITEM` | [S_ADD_XCHG] (0x4A, was 75) | Active |
| 76 | `0x004C` | `SM_EXCHANGE_ADD_KINAH` | [S_XCHG_GOLD] (0x4C, was 77) | Active |
| 77 | `0x004D` | `SM_EXCHANGE_CONFIRMATION` | [S_XCHG_RESULT] (0x4D, was 78) | Active |
| 78 | `0x004E` | `SM_EMOTION_LIST` | [S_ADDREMOVE_SOCIAL] (0x4E, was 79) | Active |
| 80 | `0x0050` | `SM_TARGET_UPDATE` | [S_USER_CHANGED_TARGET] (0x50, was 81) | Active |
| 82 | `0x0052` | `SM_PLASTIC_SURGERY` | [S_EDIT_CHARACTER] (0x52, was 83) | Active |
| 83 | `0x0053` | `SM_CONQUEROR_PROTECTOR` | [S_SERIAL_KILLER_LIST] (0x53, was 84) | Mapped (Not instantiated) |
| 84 | `0x0054` | `SM_INFLUENCE_RATIO` | [S_ABYSS_NEXT_PVP_CHANGE_TIME] (0x54, was 85) | Active |
| 85 | `0x0055` | `SM_FORTRESS_STATUS` | [S_ABYSS_CHANGE_NEXT_PVP_STATUS] (0x55, was 86) | Active |
| 86 | `0x0056` | `SM_CAPTCHA` | [S_CAPTCHA] (0x56, was 87) | Active |
| 87 | `0x0057` | `SM_RENAME` | [S_ADDED_SERVICE_CHANGE] (0x57, was 88) | Active |
| 88 | `0x0058` | `SM_SHOW_NPC_ON_MAP` | [S_FIND_NPC_POS_RESULT] (0x58, was 89) | Active |
| 89 | `0x0059` | `SM_GROUP_INFO` | [S_PARTY_INFO] (0x59, was 90) | Active |
| 90 | `0x005A` | `SM_GROUP_MEMBER_INFO` | [S_PARTY_MEMBER_INFO] (0x5A, was 91) | Active |
| 95 | `0x005F` | `SM_SPECIAL_CURRENCY_SLOTS` | [S_SPECIAL_CURRENCY_SLOTS] (0x005F) | Mapped (Not instantiated) |
| 97 | `0x0061` | `SM_QUIT_RESPONSE` | [S_ASK_QUIT_RESULT] (0x61, was 98) | Active |
| 98 | `0x0062` | `SM_CHAT_WINDOW` | [S_ASK_INFO_RESULT] (0x62, was 99) | Active |
| 100 | `0x0064` | `SM_PET` | [S_FUNCTIONAL_PET] (0x64, was 101) | Active |
| 102 | `0x0066` | `SM_ITEM_COOLDOWN` | [S_LOAD_ITEM_COOLTIME] (0x66, was 103) | Active |
| 103 | `0x0067` | `SM_UPDATE_NOTE` | [S_TODAY_WORDS] (0x67, was 104) | Active |
| 104 | `0x0068` | `SM_PLAY_MOVIE` | [S_PLAY_CUTSCENE] (0x68, was 105) | Active |
| 109 | `0x006D` | `SM_LEGION_INFO` | [S_GUILD_INFO] (0x6D, was 110) | Active |
| 110 | `0x006E` | `SM_LEGION_ADD_MEMBER` | [S_ADD_GUILD_MEMBER] (0x6E, was 111) | Active |
| 111 | `0x006F` | `SM_LEGION_LEAVE_MEMBER` | [S_DELETE_GUILD_MEMBER] (0x6F, was 112) | Active |
| 112 | `0x0070` | `SM_LEGION_UPDATE_MEMBER` | [S_CHANGE_GUILD_MEMBER_INFO] (0x70, was 113) | Active |
| 113 | `0x0071` | `SM_LEGION_UPDATE_TITLE` | [S_CHANGE_GUILD_OTHER] (0x71, was 114) | Active |
| 114 | `0x0072` | `SM_ATTACK_RESPONSE` | [S_ATTACK_RESULT] (0x72, was 115) | Active |
| 118 | `0x0076` | `SM_LEGION_UPDATE_SELF_INTRO` | [S_CHANGE_GUILD_MEMBER_INTRO] (0x76, was 119) | Active |
| 120 | `0x0078` | `SM_INSTANCE_SCORE` | [S_INSTANT_DUNGEON_INFO] (0x78, was 121) | Active |
| 121 | `0x0079` | `SM_AUTO_GROUP` | [S_MATCHMAKER_INFO] (0x79, was 122) | Active |
| 122 | `0x007A` | `SM_QUEST_COMPLETED_LIST` | [S_LOAD_FINISHEDQUEST] (0x7A, was 123) | Active |
| 123 | `0x007B` | `SM_QUEST_ACTION` | [S_QUEST] (0x7B, was 124) | Active |
| 126 | `0x007E` | `SM_NEARBY_QUESTS` | [S_UPDATE_ZONE_QUEST] (0x7E, was 127) | Active |
| 127 | `0x007F` | `SM_PING_RESPONSE` | [S_PING] (0x7F, was 128) | Mapped (Not instantiated) |
| 129 | `0x0081` | `SM_CUBE_UPDATE` | [S_EVENT] (0x81, was 130) | Active |
| 131 | `0x0083` | `SM_FRIEND_LIST` | [S_BUDDY_LIST] (0x83, was 132) | Active |
| 133 | `0x0085` | `SM_PRIVATE_STORE` | [S_SHOP_SELL_LIST] (0x85, was 134) | Active |
| 134 | `0x0086` | `SM_GROUP_LOOT` | [S_GROUP_ITEM_DIST] (0x86, was 135) | Active |
| 135 | `0x0087` | `SM_ABYSS_RANK_UPDATE` | [S_ETC_STATUS] (0x87, was 136) | Active |
| 136 | `0x0088` | `SM_MAY_LOGIN_INTO_GAME` | [S_SA_ACCOUNT_ITEM_NOTI] (0x88, was 137) | Active |
| 137 | `0x0089` | `SM_ABYSS_RANKING_PLAYERS` | [S_ABYSS_RANKER_INFOS] (0x89, was 138) | Active |
| 138 | `0x008A` | `SM_ABYSS_RANKING_LEGIONS` | [S_ABYSS_GUILD_INFOS] (0x8A, was 139) | Active |
| 139 | `0x008B` | `SM_WORLD_SCENE_STATUS` | [S_WORLD_SCENE_STATUS] (0x8B) | Active |
| 140 | `0x008C` | `SM_INSTANCE_INFO` | [S_INSTANCE_DUNGEON_COOLTIMES] (0x8C, was 141) | Active |
| 141 | `0x008D` | `SM_PONG` | [S_ALIVE] (0x8D, was 142) | Active |
| 143 | `0x008F` | `SM_KISK_UPDATE` | [S_PLACEABLE_BINDSTONE_INFO] (0x8F, was 144) | Active |
| 144 | `0x0090` | `SM_PRIVATE_STORE_NAME` | [S_PERSONAL_SHOP] (0x90, was 145) | Active |
| 145 | `0x0091` | `SM_BROKER_SERVICE` | [S_VENDOR] (0x91, was 146) | Active |
| 146 | `0x0092` | `SM_ENTER_WORLD_NOTIFY` | [S_ENTER_WORLD_NOTIFY] (0x0092) | Mapped (Not instantiated) |
| 147 | `0x0093` | `SM_MOTION` | [S_CUSTOM_ANIM] (0x93, was 148) | Active |
| 150 | `0x0096` | `SM_TRADE_IN_LIST` | [S_TRADE_IN] (0x96) | Active |
| 152 | `0x0098` | `SM_SUMMON_PANEL` | [S_ADD_PET] (0x98) | Active |
| 153 | `0x0099` | `SM_SUMMON_OWNER_REMOVE` | [S_REMOVE_PET] (0x99) | Active |
| 154 | `0x009A` | `SM_SUMMON_UPDATE` | [S_CHANGE_PET_STATUS] (0x9A) | Active |
| 155 | `0x009B` | `SM_TRANSFORM_IN_SUMMON` | [S_CHANGE_MASTER] (0x9B) | Mapped (Not instantiated) |
| 156 | `0x009C` | `SM_LEGION_MEMBERLIST` | [S_GUILD_MEMBER_INFO] (0x9C) | Active |
| 157 | `0x009D` | `SM_LEGION_EDIT` | [S_CHANGE_GUILD_INFO] (0x9D) | Active |
| 160 | `0x00A0` | `SM_MAIL_SERVICE` | [S_MAIL] (0xA0, was 161) | Active |
| 161 | `0x00A1` | `SM_SUMMON_USESKILL` | [S_ALLOW_PET_USE_SKILL] (0xA1, was 162) | Active |
| 162 | `0x00A2` | `SM_WINDSTREAM` | [S_WIND_PATH_RESULT] (0xA2, was 163) | Active |
| 163 | `0x00A3` | `SM_WINDSTREAM_ANNOUNCE` | [S_WIND_STATE_INFO] (0xA3, was 164) | Active |
| 164 | `0x00A4` | `SM_RECIPE_COOLDOWN` | [S_LOAD_GATHERCOMBINE_COOLTIME] (0xA4, was 165) | Mapped (Not instantiated) |
| 165 | `0x00A5` | `SM_FIND_GROUP` | [S_PARTY_MATCH] (0xA5, was 166) | Active |
| 166 | `0x00A6` | `SM_REPURCHASE` | [S_USER_SELL_HISTORY_LIST] (0xA6, was 167) | Active |
| 167 | `0x00A7` | `SM_WAREHOUSE_INFO` | [S_LOAD_WAREHOUSE] (0xA7, was 168) | Active |
| 168 | `0x00A8` | `SM_WAREHOUSE_ADD_ITEM` | [S_ADD_WAREHOUSE] (0xA8, was 169) | Active |
| 169 | `0x00A9` | `SM_DELETE_WAREHOUSE_ITEM` | [S_REMOVE_WAREHOUSE] (0xA9, was 170) | Active |
| 170 | `0x00AA` | `SM_WAREHOUSE_UPDATE_ITEM` | [S_CHANGE_WAREHOUSE_ITEM_DESC] (0xAA, was 171) | Active |
| 175 | `0x00AF` | `SM_TITLE_INFO` | [S_TITLE] (0xAF, was 176) | Active |
| 176 | `0x00B0` | `SM_CHARACTER_SELECT` | [S_2ND_PASSWORD] (0xB0, was 177) | Active |
| 179 | `0x00B3` | `SM_CRAFT_ANIMATION` | [S_COMBINE_OTHER] (0xB3, was 180) | Active |
| 180 | `0x00B4` | `SM_CRAFT_UPDATE` | [S_COMBINE] (0xB4, was 181) | Active |
| 181 | `0x00B5` | `SM_ASCENSION_MORPH` | [S_PLAY_MODE] (0xB5, was 182) | Mapped (Not instantiated) |
| 182 | `0x00B6` | `SM_ITEM_USAGE_ANIMATION` | [S_USE_ITEM] (0xB6, was 183) | Active |
| 183 | `0x00B7` | `SM_CUSTOM_SETTINGS` | [S_CHANGE_FLAG] (0xB7, was 184) | Active |
| 184 | `0x00B8` | `SM_DUEL` | [S_DUEL] (0xB8, was 185) | Active |
| 186 | `0x00BA` | `SM_PET_EMOTE` | [S_FUNCTIONAL_PET_MOVE] (0xBA, was 187) | Active |
| 188 | `0x00BC` | `SM_DEFAULT_EMOTION_LIST` | [S_DEFAULT_EMOTION_LIST] (0x00BC) | Mapped (Not instantiated) |
| 190 | `0x00BE` | `SM_QUESTIONNAIRE` | [S_POLL_CONTENTS] (0xBE, was 191) | Active |
| 192 | `0x00C0` | `SM_DIE` | [S_RESURRECT_INFO] (0xC0) | Active |
| 193 | `0x00C1` | `SM_RESURRECT` | [S_RESURRECT_BY_OTHER] (0xC1) | Active |
| 194 | `0x00C2` | `SM_FORCED_MOVE` | [S_MOVEBACK] (0xC2) | Active |
| 195 | `0x00C3` | `SM_TELEPORT_MAP` | [S_ROUTEMAP_INFO] (0xC3) | Active |
| 196 | `0x00C4` | `SM_USE_OBJECT` | [S_GAUGE] (0xC4): 13 b [D player][D object][D ms][C 1 begin|2 end] in every capture; 0xC3 is a different, variable-length packet | Active |
| 197 | `0x00C5` | `SM_CREATURE_STATE_UPDATE` | [S_CREATURE_STATE_UPDATE] (0x00C5) | Mapped (Not instantiated) |
| 198 | `0x00C6` | `SM_L2AUTH_LOGIN_CHECK` | [S_L2AUTH_LOGIN_CHECK] (0xC6, was 199) | Active |
| 199 | `0x00C7` | `SM_CHARACTER_LIST` | [S_CHARACTER_LIST] (0xC7, was 200) | Active |
| 200 | `0x00C8` | `SM_CREATE_CHARACTER` | [S_CREATE_CHARACTER] (0xC8, was 201) | Active |
| 201 | `0x00C9` | `SM_DELETE_CHARACTER` | [S_DELETE_CHARACTER] (0xC9, was 202) | Active |
| 202 | `0x00CA` | `SM_RESTORE_CHARACTER` | [S_RESTORE_CHARACTER] (0xCA, was 203) | Active |
| 203 | `0x00CB` | `SM_POSITION` | [S_FORCE_BLINK] (0xCB, was 204) | Active |
| 204 | `0x00CC` | `SM_LOOT_STATUS` | [S_LOOT] (0xCC, was 205) | Active |
| 205 | `0x00CD` | `SM_LOOT_ITEMLIST` | [S_LOOT_ITEMLIST] (0xCD, was 206) | Active |
| 206 | `0x00CE` | `SM_RECIPE_LIST` | [S_RECIPE_LIST] (0xCE, was 207) | Active |
| 207 | `0x00CF` | `SM_MANTRA_EFFECT` | [S_SKILL_ACTIVATED] (0xCF, was 208) | Active |
| 208 | `0x00D0` | `SM_SIEGE_LOCATION_INFO` | [S_ABYSS_INFO] (0xD0, was 209) | Active |
| 209 | `0x00D1` | `SM_SIEGE_LOCATION_STATE` | [S_CHANGE_ABYSS_PVP_STATUS] (0xD1, was 210) | Active |
| 210 | `0x00D2` | `SM_PLAYER_SEARCH` | [S_SEARCH_USER_RESULT] (0xD2, was 211) | Active |
| 212 | `0x00D4` | `SM_LEGION_SEND_EMBLEM` | [S_GUILD_EMBLEM_IMG_BEGIN] (0xD4, was 213) | Active |
| 213 | `0x00D5` | `SM_LEGION_SEND_EMBLEM_DATA` | [S_GUILD_EMBLEM_IMG_DATA] (0xD5, was 214) | Active |
| 214 | `0x00D6` | `SM_LEGION_UPDATE_EMBLEM` | [S_GUILD_EMBLEM_UPDATED] (0xD6, was 215) | Active |
| 215 | `0x00D7` | `SM_PLAYER_ZONES` | [S_SKILL_PENALTY_STATUS] (0xD7) — zone/skill penalty region for self | Mapped (Not instantiated) |
| 216 | `0x00D8` | `SM_PLAYER_REGION` | [S_SKILL_PENALTY_STATUS_OTHER] (0xD8, was 217) | Mapped (Not instantiated) |
| 217 | `0x00D9` | `SM_SHIELD_EFFECT` | [S_ABYSS_SHIELD_INFO] (0xD9, was 218) | Active |
| 220 | `0x00DC` | `SM_ABYSS_ARTIFACT_INFO3` | [S_ARTIFACT_INFO] (0xDC, was 220) | Active |
| 222 | `0x00DE` | `SM_FRIEND_RESPONSE` | [S_BUDDY_RESULT] (0xDE) | Active |
| 223 | `0x00DF` | `SM_BLOCK_RESPONSE` | [S_BLOCK_RESULT] (0xDF) | Active |
| 224 | `0x00E0` | `SM_BLOCK_LIST` | [S_BLOCK_LIST] (0xE0) | Active |
| 225 | `0x00E1` | `SM_FRIEND_NOTIFY` | [S_NOTIFY_BUDDY] (0xE1) | Active |
| 226 | `0x00E2` | `SM_TOWNS_LIST` | [S_TOWN_INFO_LIST] (0xE2) | Active |
| 227 | `0x00E3` | `SM_FRIEND_STATUS` | [S_CUR_STATUS] (0xE3) | Active |
| 229 | `0x00E5` | `SM_CHANNEL_INFO` | [S_CHANGE_CHANNEL] (0xE5) | Active |
| 230 | `0x00E6` | `SM_CHAT_INIT` | [S_SIGN_CLIENT] (0xE6) | Active |
| 231 | `0x00E7` | `SM_MACRO_LIST` | [S_LOAD_MACRO] (0xE7) | Active |
| 232 | `0x00E8` | `SM_MACRO_RESULT` | [S_MACRO_RESULT] (0xE8) | Active |
| 233 | `0x00E9` | `SM_NICKNAME_CHECK_RESPONSE` | [S_EXIST_RESULT] (0xE9) | Active |
| 235 | `0x00EB` | `SM_BIND_POINT_INFO` | [S_RESURRECT_LOC_INFO] (0xEB) | Active |
| 236 | `0x00EC` | `SM_RIFT_ANNOUNCE` | [S_WORLD_INFO] (0xEC) | Active |
| 237 | `0x00ED` | `SM_ABYSS_RANK` | [S_ABYSS_POINT] (0xED) | Active |
| 238 | `0x00EE` | `SM_ACCOUNT_PROPERTIES` | [S_BUILDER_LEVEL] (0xEE) | Active |
| 240 | `0x00F0` | `SM_FRIEND_UPDATE` | [S_BUDDY_DATA] (0xF0) | Active |
| 241 | `0x00F1` | `SM_LEARN_RECIPE` | [S_ADD_RECIPE] (0xF1) | Active |
| 242 | `0x00F2` | `SM_RECIPE_DELETE` | [S_REMOVE_RECIPE] (0xF2) | Active |
| 243 | `0x00F3` | `SM_FORTRESS_INFO` | [S_CHANGE_ABYSS_TELEPORTER_STATUS] (0xF3) | Active |
| 244 | `0x00F4` | `SM_FLY_TIME` | [S_FLIGHT_POINT] (0xF4) | Active |
| 245 | `0x00F5` | `SM_ALLIANCE_INFO` | [S_ALLIANCE_INFO] (0xF5) | Active |
| 246 | `0x00F6` | `SM_ALLIANCE_MEMBER_INFO` | [S_ALLIANCE_MEMBER_INFO] (0xF6) | Active |
| 247 | `0x00F7` | `SM_LEAVE_GROUP_MEMBER` | [S_GROUP_INFO] (0xF7) | Active |
| 249 | `0x00F9` | `SM_SHOW_BRAND` | [S_TACTICS_SIGN] (0xF9) | Active |
| 250 | `0x00FA` | `SM_ALLIANCE_READY_CHECK` | [S_GROUP_READY] (0xFA) | Active |
| 252 | `0x00FC` | `SM_PRICES` | [S_TAX_INFO] (0xFC) | Active |
| 253 | `0x00FD` | `SM_TRADELIST` | [S_STORE_SALE_INFO] (0xFD) | Active |
| 254 | `0x00FE` | `SM_INVINCIBLE_TIME` | [S_INVINCIBLE_TIME] (0xFE) | Active |
| 255 | `0x00FF` | `SM_RECONNECT_KEY` | [S_RECONNECT_KEY] (0xFF) | Active |
| 256 | `0x0100` | `SM_HOUSE_BIDS` | [S_AUCTION_LIST] (0x100) | Active |
| 257 | `0x0101` | `SM_PACKAGE_INFO_NOTIFY` | [S_BM_PACK_LIST] (0x101) | Mapped (Not instantiated) |
| 258 | `0x0102` | `SM_SECURITY_TOKEN` | [S_REP_WEB_SESSIONKEY] (0x102) | Active |
| 259 | `0x0103` | `SM_RECEIVE_BIDS` | [S_AUCTION_BET] (0x103) | Active |
| 260 | `0x0104` | `SM_FIRST_SHOW_DECOMPOSABLE` | [S_DISASSEMBLY_ITEMLIST] (0x0104) | Active |
| 261 | `0x0105` | `SM_SECONDARY_SHOW_DECOMPOSABLE` | [S_SELECT_DISASSEMBLY_ITEM_RESULT] (0x0105) | Active |
| 262 | `0x0106` | `SM_REPLY_NP_LOGIN_GAMESVR` | [S_REPLY_NP_LOGIN_GAMESVR] (0x106) | Active |
| 264 | `0x0108` | `SM_REPLY_NP_AUTH_TOKEN` | [S_REPLY_NP_AUTH_TOKEN] (0x108) | Active |
| 265 | `0x0109` | `SM_TUTORIAL_GUIDE_STATE` | [S_TUTORIAL_GUIDE_STATE] (0x0109) | Active |
| 266 | `0x010A` | `SM_NPSHOP_GOODS_COUNT` | [S_NPSHOP_GOODS_COUNT] (0x10A) | Active |
| 268 | `0x010C` | `SM_NPSHOP_GOODS_LIST` | [S_RESPONSE_NPSHOP_GOODS_LIST] (0x10C, capture from Black Cloud Mail) | Active |
| 269 | `0x010D` | `SM_NPSHOP_GOODS_RECV` | [S_RESPONSE_NPSHOP_GOODS_RECV] (0x10D, capture from Black Cloud Mail) | Active |
| 270 | `0x010E` | `S_SERVER_ENV` | [S_SERVER_ENV] (0x10E) | Active |
| 271 | `0x010F` | `S_PROGRESS_ACHIEVEMENT` | [S_PROGRESS_ACHIEVEMENT] (0x10F) | Active |
| 272 | `0x0110` | `SM_ACHIEVEMENT_SEASON_EVENT_INFO` | [S_ACHIEVEMENT_SEASON_EVENT_INFO] (0x0110) | Mapped (Not instantiated) |
| 274 | `0x0112` | `S_CREATE_ACHIEVEMENT_EVENT` | [S_CREATE_ACHIEVEMENT_EVENT] (0x112, wire 0x102, 68 b) | Active |
| 275 | `0x0113` | `SM_SPECIAL_SHOP_ITEM_LIST` | [S_SPECIAL_SHOP_ITEM_LIST] (0x0113) | Mapped (Not instantiated) |
| 276 | `0x0114` | `S_ACHIEVEMENT_REWARD_NOTI` | [S_ACHIEVEMENT_REWARD_NOTI] (0x114) | Mapped (Not instantiated) |
| 277 | `0x0115` | `S_CLEAR_ACHIEVEMENT_EVENT` | [S_CLEAR_ACHIEVEMENT_EVENT] (0x115) | Active |
| 279 | `0x0117` | `S_BATTLEPASS_LIST` | [S_BATTLEPASS_LIST] (0x117, wire 0x10F, 234 b) | Active |
| 280 | `0x0118` | `S_BATTLEPASS_UPDATED` | [S_BATTLEPASS_UPDATED] (0x118, wire 0x108, 232 b) | Active |
| 281 | `0x0119` | `S_GAMEPASS_INFO` | [S_GAMEPASS_INFO] (0x119) | Active |
| 282 | `0x011A` | `S_GAMEPASS_OTHER_UPDATED` | [S_GAMEPASS_OTHER_UPDATED] (0x11A) | Active |
| 283 | `0x011B` | `SM_QUNA` | [SM_QUNA] (0x11B) | Active |
| 285 | `0x011D` | `S_READY_ENTER_WORLD` | [S_READY_ENTER_WORLD] (0x11D) | Active |
| 288 | `0x0120` | `SM_TUNE_RESULT` | [S_REIDENTIFY_PREVIEW] | Active |
| 289 | `0x0121` | `SM_CHAT_ACCUSE` | [S_CHAT_ACCUSE] (0x121) | Active |
| 290 | `0x0122` | `SM_USER_CLASSIC_WARDROBE_LOAD` | [S_USER_CLASSIC_WARDROBE_LOAD] (0x122): 58 of 58 logins; 0x123 in the 2.4 list | Active |
| 291 | `0x0123` | `SM_USER_CLASSIC_WARDROBE_INFO_UPDATED` | [S_USER_CLASSIC_WARDROBE_INFO_UPDATED] (0x123): no capture; 0x124 in 2.4 | Active |
| 292 | `0x0124` | `SM_USER_CLASSIC_WARDROBE_DATA_UPDATED` | [S_USER_CLASSIC_WARDROBE_DATA_UPDATED] (0x124): 5 of 5; 0x125 in 2.4 | Active |
| 293 | `0x0125` | `SM_AFTER_SIEGE_LOCINFO_475` | [S_ABYSS_INFO_GAB1_SPEC] | Mapped (Not instantiated) |
| 294 | `0x0126` | `SM_SPAM_FILTER_FLAG` | [S_SPAM_FILTER_FLAG] (0x126) | Active |
| 295 | `0x0127` | `SM_CUBE_TAB_EXPANSION_INFO` | [S_CUBE_TAB_EXPANSION_INFO] (0x0127) | Mapped (Not instantiated) |
| 296 | `0x0128` | `SM_BIND_POINT_TELEPORT` | [S_HOTSPOT] | Active |
| 297 | `0x0129` | `SM_RECOMMENDED_PLAYERS_LIST` | [S_RECOMMENDED_PLAYERS_LIST] (0x0129) | Mapped (Not instantiated) |
| 298 | `0x012A` | `SM_UPGRADE_ARCADE` | [S_GOTCHA_NOTIFY] | Active |
| 300 | `0x012C` | `SM_CHANNEL_CHATTING_BLACKLIST_SETTING` | [S_CHANNEL_CHATTING_BLACKLIST_SETTING] (0x12C) | Active |
| 302 | `0x012E` | `SM_LEGION_DOMINION_RANK` | [S_LEGION_DOMINION_RANKING] | Active |
| 303 | `0x012F` | `SM_LOAD_EQUIPMENT_CHANGE` | [S_LOAD_EQUIPMENT_CHANGE] (0x12F) | Active |
| 304 | `0x0130` | `SM_RANK_LIST` | [S_RANK_LIST] (0x0130) | Active |
| 305 | `0x0131` | `SM_RANK_INFO` | [S_RANK_INFO] (0x0131) | Active |
| 307 | `0x0133` | `SM_ENTER_WORLD_CHECK` | [S_ENTER_WORLD_CHECK] (0x133) | Active |
| 309 | `0x0135` | `SM_AUTO_GROUP_STATUS` | [S_AUTO_GROUP_STATUS] (0x0135) | Mapped (Not instantiated) |
| 312 | `0x0138` | `SM_RANKING_BADGE` | [S_RANKING_BADGE] (0x0138) | Active |
| 314 | `0x013A` | `SM_LEGION_HOUSING_NOTICE` | [S_LEGION_HOUSING_NOTICE] (0x013A) | Mapped (Not instantiated) |
| 316 | `0x013C` | `SM_GLOBAL_TRADE_LIST` | [S_GLOBAL_TRADE_LIST] | Active |
| 317 | `0x013D` | `SM_GLOBAL_TRADE_MYLIST` | [S_GLOBAL_TRADE_MYLIST] | Active |
| 318 | `0x013E` | `SM_GLOBAL_TRADE_BUY` | [S_GLOBAL_TRADE_BUY] | Active |
| 319 | `0x013F` | `SM_GLOBAL_TRADE_COMMIT` | [S_GLOBAL_TRADE_COMMIT] | Active |
| 320 | `0x0140` | `SM_GLOBAL_TRADE_CANCEL` | [S_GLOBAL_TRADE_CANCEL] | Active |
| 321 | `0x0141` | `SM_GLOBAL_TRADE_SALESLOG` | [S_GLOBAL_TRADE_SALESLOG] | Active |
| 322 | `0x0142` | `SM_GLOBAL_TRADE_COLLECT` | [S_GLOBAL_TRADE_COLLECT] | Active |
| 323 | `0x0143` | `SM_GLOBAL_TRADE_AVG_PRICE` | [S_GLOBAL_TRADE_AVG_PRICE] | Active |
| 324 | `0x0144` | `SM_GLOBAL_TRADE_STATE` | [S_GLOBAL_TRADE_STATE] | Active |
| 325 | `0x0145` | `SM_GLOBAL_TRADE_HISTORY` | [S_GLOBAL_TRADE_HISTORY] | Active |
| 326 | `0x0146` | `SM_PLAYER_OBJECT_ID_ECHO` | [S_PLAYER_OBJECT_ID_ECHO] (0x0146) | Active |
| 327 | `0x0147` | `SM_SELL_ITEM` | [S_STORE_PURCHASE_INFO] (0x147) | Active |
| 328 | `0x0148` | `SM_COMBAT_TALENT_REWARDS` | [S_COMBAT_POWER_REWARD_INFO] (0x0148) | Active |
| 329 | `0x0149` | `SM_COMBAT_TALENT_REWARD_UPDATE` | [S_COMBAT_POWER_REWARD_UPDATE] (0x0149) | Active |
| 330 | `0x014A` | `SM_NETWORK_SYNC_ACK` | [S_NETWORK_SYNC_ACK] (0x014A) | Mapped (Not instantiated) |
| 331 | `0x014B` | `SM_SP_UPDATE` | SP of this Revenant (0x014B, 2 b) | Active |
| 332 | `0x014C` | `SM_STORYBOOK_FINISHED_LIST` | [S_USER_STORY_BOOK_FINISHED_LIST_LOAD] | Active |
| 333 | `0x014D` | `SM_STORYBOOK_REGISTERED_LIST` | [S_USER_STORY_BOOK_REGISTERED_ITEM_LIST_LOAD] | Active |
| 334 | `0x014E` | `SM_STORYBOOK_UPDATE` | [S_USER_STORY_BOOK_UPDATE_RESULT], response to C 0xE4 | Active |
| 336 | `0x0150` | `SM_LEGION_SEARCH_LIST` | Legion search results (0x0150) | Active |
| 337 | `0x0151` | `SM_LEGION_APPLICATION` | character application (0x0151) | Active |
| 338 | `0x0152` | `SM_LEGION_APPLICANT_LIST` | Legion applicants (0x0152) | Active |
| 339 | `0x0153` | `SM_LEGION_APPLICANT_ADD` | new applicant for the online member (0x0153) | Active |
| 340 | `0x0154` | `SM_LEGION_APPLICANT_RESULT` | applicant acceptance or rejection (0x0154) | Active |
| 342 | `0x0156` | `SM_LEGION_DONATION_MEMBERS` | production points per member (0x0156) | Active |
| 343 | `0x0157` | `SM_LEGION_DONATION_POINTS` | Legion production points for the day (0x0157) | Active |
| 344 | `0x0158` | `SM_LEGION_DONATION_STATUS` | production activity today and consecutive days (0x0158) | Active |
| 345 | `0x0159` | `SM_LEGION_DONATION_LIST` | daily production list (0x0159) | Active |
| 346 | `0x015A` | `SM_LEGION_CRAFT_LIST` | Legion production recipes (0x015A) | Active |
| 348 | `0x015C` | `SM_LEGION_MISSION_LIST` | Legion missions (0x015C) | Active |
| 349 | `0x015D` | `SM_LEGION_MISSION_UPDATE` | Legion mission progress (0x015D) | Active |
| 350 | `0x015E` | `SM_LEGION_TERRITORY_INFO` | [S_LEGION_TERRITORY_INFO] (0x015E) | Mapped (Not instantiated) |
| 355 | `0x0163` | `SM_LEGION_ESSENCE` | Legion essence and fragments (0x0163) | Active |
| 356 | `0x0164` | `SM_LEGION_GROWTH` | Legion growth level and XP (0x0164) | Active |
| 357 | `0x0165` | `SM_LEGION_COIN` | personal Legion coins (0x0165) | Active |
| 358 | `0x0166` | `SM_SP_UPDATE_OTHER` | SP of a player sent to the observer (0x0166, 6 b) | Active |
| 359 | `0x0167` | `SM_LEGION_CRAFT_BOOKMARK` | Legion production bookmark (0x0167) | Active |
| 361 | `0x0169` | `SM_MOROS_INFO` | Moreth, Chronicle of Time: [H level][D points][D 0][H records] (40 of 40 captures) | Active |
| 363 | `0x016B` | `SM_ALTER_INFO` | [S_ALTER_INFO] (0x016B) | Active |
| 368 | `0x0170` | `SM_ZONE_HAZARD_LIST` | [S_ZONE_HAZARD_LIST] (0x0170) | Mapped (Not instantiated) |
| 369 | `0x0171` | `SM_STORYBOOK_APPRAISE_RESULT` | fragment identification, response to C 0xDC | Active |
| 370 | `0x0172` | `SM_STORYBOOK_DISASSEMBLE_RESULT` | fragment disassembly, response to C 0xDD | Active |
| 371 | `0x0173` | `SM_EQUIP_SLOT_UPDATE` | [S_EQUIP_SLOT_UPDATE] (0x0173) | Mapped (Not instantiated) |
| 373 | `0x0175` | `SM_EP_UPDATE` | EP (Ki) of this Brawler (0x0175, 2 b) | Active |
| 374 | `0x0176` | `SM_EP_UPDATE_OTHER` | EP of a player sent to the observer (0x0176, 6 b) | Active |
| 375 | `0x0177` | `SM_EQUIPMENT_VIEW_STATE` | [S_EQUIPMENT_VIEW_STATE] (0x0177) | Active |
| 383 | `0x017F` | `SM_PROTOCOL_VERSION` | [S_PROTOCOL_VERSION] (0x017F) | Mapped (Not instantiated) |
| 384 | `0x0180` | `SM_WORLD_VARIABLE` | [S_WORLD_VARIABLE] (0x0180) — map world variables | Active |
| 385 | `0x0181` | `SM_COMBAT_BURST_EFFECT` | [S_COMBAT_BURST_EFFECT] (0x0181) | Mapped (Not instantiated) |
| 386 | `0x0182` | `SM_COMBAT_BURST_REMOVE` | [S_COMBAT_BURST_REMOVE] (0x0182) | Mapped (Not instantiated) |
| 387 | `0x0183` | `SM_CAMERA_VIEW_MODE` | [S_CAMERA_VIEW_MODE] (0x0183) | Mapped (Not instantiated) |
| 391 | `0x0187` | `SM_CAMP_PVP_ZONE` | [S_ZONE_PVP] (0x0187) — PvP zone around the Tiamaranta towers | Active |
| 396 | `0x018C` | `SM_TERRAIN_SECTOR_INFO` | [S_TERRAIN_SECTOR_INFO] (0x018C) | Mapped (Not instantiated) |
| 401 | `0x0191` | `SM_RENDER_GRAPHIC_INIT` | [S_RENDER_GRAPHIC_INIT] (0x0191) | Active |
| 407 | `0x0197` | `SM_AVATAR_PRESENCE_INIT` | [S_AVATAR_PRESENCE_INIT] (0x0197) | Active |
| 413 | `0x019D` | `SM_ZONE_STATE_LIST` | [S_ZONE_STATE_LIST] (0x019D) — map zone list on entry | Active |
| 415 | `0x019F` | `S_DAEVA_PASS_DATA` | [S_DAEVA_PASS_DATA] (0x19F) | Mapped (Not instantiated) |
| 418 | `0x01A2` | `SM_SIEL_HAMMER_RESULT` |  | Active |
| 419 | `0x01A3` | `SM_SIEL_ANVIL_START` |  | Active |
| 420 | `0x01A4` | `SM_SIEL_ANVIL_RESULT` |  | Active |
| 422 | `0x01A6` | `SM_ITEM_COMPOSE_EVENT` |  | Active |
| 423 | `0x01A7` | `SM_ITEM_COMPOSE_RESULT` |  | Active |
| 424 | `0x01A8` | `SM_AVATAR_PRESENCE_SYNC` | [S_AVATAR_PRESENCE_SYNC] (0x01A8) | Active |
| 426 | `0x01AA` | `SM_COSMETIC_TITLE_INIT` | [S_COSMETIC_TITLE_INIT] (0x01AA) | Mapped (Not instantiated) |
| 427 | `0x01AB` | `SM_SIEL_ANVIL_POINTS_INFO` | [S_SIEL_ANVIL_POINTS_INFO] (0x01AB) | Active |
| 428 | `0x01AC` | `SM_MAP_ZONE_BOUNDS` | [S_MAP_ZONE_BOUNDS] (0x01AC) | Mapped (Not instantiated) |
| 429 | `0x01AD` | `SM_ITEM_UPGRADE_EVENT` | [S_ITEM_UPGRADE_EVENT] | Active |
| 430 | `0x01AE` | `SM_ITEM_UPGRADE_RESULT` | [S_ITEM_UPGRADE_RESULT] | Active |
| 431 | `0x01AF` | `SM_RADAR_INITIAL_STATE` | [S_RADAR_INITIAL_STATE] (0x01AF) | Mapped (Not instantiated) |
| 435 | `0x01B3` | `SM_MAILBOX_INITIAL_STATUS` | [S_MAILBOX_INITIAL_STATUS] (0x01B3) | Mapped (Not instantiated) |
| 437 | `0x01B5` | `SM_RANKING_READY` | [S_UNK_01B5] (0x1B5) | Active |
| 442 | `0x01BA` | `SM_REGION_CHAT_CHANNEL_INFO` | [S_REGION_CHAT_CHANNEL_INFO] (0x01BA) | Active |
| 445 | `0x01BD` | `SM_HUNT_OBJECTIVE_PROGRESS` | [S_HUNT_OBJECTIVE_PROGRESS] (0x01BD) | Mapped (Not instantiated) |
| 448 | `0x01C0` | `SM_TUTORIAL_LOAD_COMPLETED` | [S_TUTORIAL_LOAD_COMPLETED] (0x01C0) | Active |
| 450 | `0x01C2` | `SM_CHALLENGE_GUIDE_TABS` | [S_CHALLENGE_GUIDE_TABS] (0x01C2) | Active |
| 451 | `0x01C3` | `SM_CLASSIC_ENCHANT_ANIMATION` |  | Active |
| 452 | `0x01C4` | `SM_SIEL_HAMMER_EVENT` |  | Active |
| 453 | `0x01C5` | `SM_ENTER_WORLD_HANDSHAKE_ACK` | [S_ENTER_WORLD_HANDSHAKE_ACK] (0x01C5) | Mapped (Not instantiated) |
