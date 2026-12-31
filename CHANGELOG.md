# Changelog
This file is for listing all the changes to this project

## v0.4.3 Release | Dec 5, 2026
### 🐛 Fixes
- Player statues show the player's cape and the outer layer of their skin (hat, jacket, sleeves and trousers).

## v0.4.2 Release | Nov 29, 2026
### 🔧 Changes
- Mobs show at a more even size on pedestals and trophy items. Pigs, spiders, bees and similar mobs are no longer oversized, while some mobs, such as cows and chickens, show bigger than before. Bosses and other huge mobs are unchanged.

### 🐛 Fixes
- Spinning displays and other pedestal animations stay smooth on servers and worlds that have run for a long time.
- Trophy items and JEI no longer keep mobs from a world you've left in memory.
- Pedestal lighting no longer keeps piling up unfinished work as you move around.

## v0.4.1 Release | Nov 26, 2026
### ✨ New Features
- **Mob display sizes:** resource packs can set how big each mob shows on a pedestal and on its trophy item, with a size multiplier, a fixed size and a height offset per mob. KubeJS client scripts can set them too, with `TrophyPedestalsEvents.mobDisplaySizes`.
- **Mob trophies from scripts:** KubeJS scripts can make mob trophy items with `TrophyPedestals.mobTrophy(...)` and add them to the mob trophies creative tab and JEI with `TrophyPedestals.addMobTrophy(...)`. Mods get the same through `TrophyPedestals.createMob(type)` and `addToCreativeTab(trophy)`.
- **Mob trophies search:** the mob trophies creative tab has a search bar. Type a mob's name to narrow the list, modded mobs included.
- **Pedestal lighting (experimental):** lit pedestals can cast their lens's or rank's colour onto the blocks around them. It's off by default; joining a world offers to turn it on, and `pedestal_lighting` in the client config switches it.

### 🔧 Changes
- Large and modded mobs fit their trophy pedestals: mobs drawn much bigger than their hit box (GeckoLib bosses, Bosses' Rise) are sized by how they're drawn, wide mobs and big bosses get more room, and mobs that live half buried, like the sandworm, rise out of the pedestal.
- The layers drawn on a lens sit inside its gold bezel, which hides their edges.
- Needs CoolCatLib 9.0.1 or newer.

### 🐛 Fixes
- Lens effects no longer show broken textures when GeckoLib is installed.
- Lens effects no longer slide off their pedestals with a shader pack and view bobbing on.

## v0.4.0 "Through the Lens" Release | Nov 24, 2026
### ✨ New Features
- **Lenses:** nine lenses that give display and mannequin pedestals their own light and visual effects: Clear, Blood Moon, Prism, Coral Reef, Curator's, Inferno, Blizzard, Void Rift and Cipher. Use a lens on a pedestal's top to fit or swap it. To take it out, remove the displayed item, then use an empty hand on the top.
- **Curator's Stamp:** copies a pedestal's settings and lens to other pedestals.
  - Sneak-use a pedestal to copy, then use other pedestals to paste.
  - Use it in the air to choose what pastes: both, settings only or lens only. The choice locks while the stamp holds a copy.
  - Sneak-use it in the air to clear it.
  - It follows the adjust screen's ownership, lock and server rules. In survival, the lens comes from your inventory and the replaced one is returned.
- **Powered-off pose:** a pedestal turned off by its When Powered option keeps showing its display at rest. Flat items lie on the lens, blocks sit upright, and mobs and statues settle onto the pedestal, all facing the way the pedestal was placed.
- **Effects visibility:** a pedestal's effects can show always, only while looked at, or never. Mods can set it with `PedestalSettings.Settings.effectsMode`, or `effectsMode` from KubeJS.
- **New client options:** `lens_effects` turns lens effects off and keeps their colors. `hide_disabled_tabs`, on by default, hides the adjust screen tabs a server has turned off.

### 🔧 Changes
- Pedestals are now crafted with a lens, in the top middle of the recipe, with the gold ingot moved to the bottom. A broken pedestal keeps its lens, and its item shows it.
- Pedestals now face whoever places them.
- A display pedestal needs a lens to hold an item. Display pedestals placed before this update get a Clear Lens.
- Pedestals give a low light while their When Powered option has them on, even when empty.
- The adjust screen has a new Effects tab for the showcase light, effects visibility and a legendary trophy's crown.
- Ranked trophies' particles now show all the time by default, instead of only while looked at.
- A mannequin's pose options moved into its Model tab and now work on the player model too.
- JEI's Mob Trophies page shows each mob in an isometric view, with an easier to read Common rank.

### 🐛 Fixes
- JEI and REI now show the exact drop chance, including very small ones, and 0% when a mob can't drop a trophy.
- Leaving a world no longer keeps it in memory through the mobs drawn on trophy items.

## v0.3.2 Release | Nov 18, 2026
### 🐛 Fixes
- On Forge, the mod's textures, models, recipes and loot now load: its jar was missing the file Forge needs to read them, so blocks and items showed as missing textures and couldn't be crafted.
- A trophy in your hand or in an inventory slot is no longer cut off where its showcase light and rising rings cross it.

## v0.3.1 Release | Nov 17, 2026
### 🐛 Fixes
- Ranked trophies' light, beam, halos, crown and flares stay centred on their pedestal far from spawn, instead of drifting up to a block off as they got near the world border.
- A glass case over a pedestal no longer shows as a dark box hiding what's inside.

## v0.3.0 Release | Nov 16, 2026
### ✨ New Features
- **`/trophypedestals config`:** opens Trophy Pedestals' config screens, and `/trophypedestals config <name>` just one. `/trophypedestals config reload` reloads the config files after you edit them by hand, for operators.
### 🔧 Changes
- Every player can now see `/trophypedestals`, but `mob_trophy` and `trophy` still need operator permission.
- Needs CoolCatLib 9.0.0.

## v0.2.1 Release | Nov 16, 2026
### ✨ New Features
- **Looting raises the trophy chance:** each level of Looting on the weapon adds half the chance again (`mob_trophies.looting_bonus`, 0.5), so Looting III makes a trophy two and a half times as likely.
- **Trophy Hunter enchantment:** a one-level enchantment for swords and axes (modded ones too), found in enchanting tables, loot and trades. Packs can allow it on other tools, such as pickaxes, by adding them to the `trophypedestals:enchantable/trophy_hunter` item tag. With the new `mob_trophies.require_enchantment` on (off by default), mob trophies drop only from a weapon that has it.

### 🔧 Changes
- **Drop chances:** mob trophies drop a little more often, `mob_trophies.chance` now 0.015 by default (about one kill in 67) instead of 0.01, and bosses (the epic and legendary mob trophy tags) have their own, higher chance, the new `mob_trophies.boss_chance` (0.15, about one in seven). A config file already written keeps its own `chance`.
- **`mob_trophies.all_mobs`** (on by default, as before) chooses whether every mob, every mod's included, has a trophy. Turned off, a pack with many mods' mobs isn't flooded with them: only Minecraft's own mobs have trophies, and the ones a pack adds to the new `trophypedestals:mob_trophies` entity type tag or names (by id, `#tag` or `@mod id`) in `mob_trophies.chance_overrides` with a chance above 0. A change applies when the world or server next starts, and its description warns that in large packs it can give unexpected results. Only those mobs drop trophies and are listed in the Mobs creative tab, JEI, REI and the ledger; the ledger still lists any mob its reader has already collected, and the Mobs tab follows a change to `chance_overrides` at once.

### 🐛 Fixes
- In a pack with many mods' mobs, most of the "Trophy Pedestals: Mobs" creative tab no longer shows empty slots: one mod's mob failing to draw left the inventory's item drawing out of place for every item after it. A mob that fails to draw now shows its spawn egg instead, on a trophy item or a placed pedestal (where it could crash the game before).

## v0.2.0 Release | Nov 15, 2026
### ✨ New Features
- **Drop chance overrides** (`mob_trophies.chance_overrides`): set another chance for a mob, an entity type tag or a whole mod, as `"<mob id, #tag or @mod id> = chance"`. JEI and REI show each mob's own chance.
- **Four new trophy sets:** Undead, Arthropods, Farm Animals and Wildlife, for a cabinet of four of their mobs.
- **Leaderboard podium:** a leaderboard pedestal shows second and third place under the leader, in its text (and Jade and The One Probe), and as smaller statues beside the leader's.
- **"Most Mob Trophies" leaderboard:** a new statistic, `trophypedestals:mob_trophies_collected`, kept equal to each player's ledger, is a board like any other.
- **Collection milestones:** Collector (10 different mobs), Curator (25), Archivist (50), Grand Curator (100) and Gilded Gallery (5 gilded), with a `collection` trigger for data pack trophies.
- **Mod sets:** four different mobs of one mod make that mod's set ("Aether II Set") with no data pack needed.
- **Rare trophy announcements** (`mob_trophies.announce_rare`, on by default): the server is told in chat, with a gold trophy cup, when someone gets a legendary or gilded mob trophy.
- **Owned cabinets and shelves:** whoever places one owns it; its Cabinet Settings (sneak with an empty hand on it) set who else may use it (Private, Team, Everyone) and when its set name shows (Shown, On Look, Hidden).
- **Aim at each trophy:** each cabinet and shelf spot is aimed at by itself, through the open front only, so a trophy's text and settings no longer react through the rim, sides or back.
- **Cleaner outlines:** cabinets, shelves and pedestals outline as clean shapes that follow their silhouettes.
- **Ledger hints:** hovering a mob not collected yet shows where it spawns ("Found in: Plains, Forest and 3 more").
- **`/trophypedestals trophy`:** gives a titled trophy, with the icon, rank and pedestal named.
- **Trophy events:** `TrophyPedestalsEvents.mobTrophyDrop` (change or cancel a mob trophy about to drop) and `TrophyPedestalsEvents.collected` (a trophy recorded in a player's ledger) for KubeJS server scripts, and the same as `TrophyEvents` in the Java API for mods on either loader.
- **Client settings** (`config/trophypedestals-client`): each player can turn off trophies' flourishes, ambient sounds and moving mobs, and set how far away pedestals' displays are drawn, for a calmer or lighter trophy room.
- **FTB Quests "Mob Trophy" task:** done once the player has collected a trophy of a named mob, or of a number of different mobs; it can ask for gilded ones. Trophies collected before the quest was added count too.
- **Items in cabinets and shelves:** any item that isn't a block can go on a cabinet's or shelf's spot, standing there by itself beside the trophies (a block in hand still sets the trim).
- **Ledger search and mod filter:** the Mob Trophies Ledger has a search box (collected mobs by name, any mob by its mod's name, so it gives away nothing not yet collected), a button showing one mod's mobs at a time (its count then that mod's), and a Missing toggle showing only the mobs not collected yet.
- **Boss trophies once** (`mob_trophies.boss_trophies_once`, off by default): a boss drops its trophy only for a player who hasn't collected it yet.

### 🔧 Changes
- Blocks with a block entity (chests, furnaces, pedestals, other mods' machines) can no longer be used as a cabinet or shelf trim, and the new `trophypedestals:no_trim` block tag lets data packs rule out others.
- Display pedestals now always open the tabbed adjust screen. A tab the server turns off (a display pedestal's Display tab by default, or a trophy's tab turned off in `trophy_settings`) shows greyed out and can't be opened; hovering it says the server turned it off and that an operator can turn it on.
- Nothing can be placed in the space on top of a pedestal (by a player, a dispenser or another mod's machine): it's the room for what the pedestal shows. Glass or stained glass placed there closes a glass case over the pedestal instead, as using it on the pedestal does.
- The adjust screens' corner studs sit a pixel in from the frame, and the header's pedestal is drawn larger and sharp.
- The Leaderboard Crest's board picker has a scroll bar, like the adjust screen's and the ledger's; all three sit a pixel further in from the frame and a little shorter.
- The README explains how to contribute a translation.

### 🐛 Fixes
- An item under a glass case stays at its usual size instead of growing to fill the case, and ignores its display size until the glass comes off.
- Trophy cabinet items no longer show broken, gappy or speckled icons (and dropped or held cabinets no longer come apart) in large modpacks: the item model's wooden faces now carry their own texture coordinates instead of reading past the planks' texture into its neighbours in the atlas.

## v0.1.0 Release | Nov 10, 2026
### ✨ New Features
- First release, for Minecraft 26.1 to 26.1.2, 26.2 and 26.3 (NeoForge, Fabric), 1.21.1 (NeoForge, Fabric) and 1.20.1 (Forge, Fabric), built on CoolCatLib 8.2.0.
- **Pedestals** in 37 of vanilla's stones and woods, each crafted from six of its material around a gold ingot, and a custom pedestal of any other block through data (six recipes included). Any item put on one turns in a soft cone of light.
- **Five ranks**, common to legendary, each grander than the last: outlines, flares, halos, sparks, a beam, a crown, a text frame of its own and sounds. A lit pedestal lights the room by its rank.
- **Mob trophies:** mobs a player kills now and then drop a pedestal showing them as they looked (variant, colors, gear, name), other mods' mobs included; bosses give epic and legendary ones. With `mob_trophies.player_trophies` on, a defeated player drops their statue in their own skin.
- **Adjust screen** (sneak and use an empty hand): size, height, rotation (yaw, pitch and roll), text, pose and animation, spin, flourishes, sounds, light, crown, redstone and who else may adjust it.
- **Trophy cabinets and shelves** in every wood: cabinets hold four and stack, shelves hang on walls and join, and their trim can be any block. Each trophy on them keeps its own settings.
- **Earned trophies:** a trophy for the first kill of each boss on the server, for milestones (100 km walked, 1,000 mobs killed, 100 fish caught, 100 hours played) and, if the server turns them on, for advancements. Data packs add their own in `data/<namespace>/trophypedestals/feats/`.
- **Collecting:** mob trophies count their slayer's kills and grow a rank; rare gilded trophies on gold pedestals; the Mob Trophies Ledger, listing every mob trophy you've collected and buying back a lost one for experience levels; cabinet sets (Nether, End, Ocean, Bosses, Illagers); and leaderboard pedestals, showing whoever leads a statistic as their statue.
- **Showing them off:** engrave a trophy by renaming it in an anvil, close a glass case over any pedestal, and install an armor stand on a display pedestal to dress it as a mannequin with armour and held items, shown as the armor stand (posed part by part in its adjust screen) or as its owner. Mob trophies make their mob's sound when used, and comparators read a pedestal's rank.
- **Integrations:** REI mob trophy pages, Jade and The One Probe tooltips for pedestals, and an FTB Quests trophy reward (where each has a build for that version).
- **Creative tabs** "Trophy Pedestals" and "Trophy Pedestals: Mobs" (a trophy of every living mob), and the mob trophies in JEI.
- **For packs and mods:** the `trophypedestals:set_trophy` and `set_mob_trophy` loot functions, `/trophypedestals mob_trophy`, a server config (display pedestals can get Display and Text tabs, off by default), a Java API (`TrophyPedestals`, `TrophyKinds`, `PedestalSettings`, `PedestalRarities`) and a `TrophyPedestals` KubeJS binding (NeoForge and Forge).
