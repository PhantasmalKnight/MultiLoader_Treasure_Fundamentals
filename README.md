# Treasure Fundamentals

**Treasure Fundamentals** is a lightweight, server-side-compatible MultiLoader mod (**Fabric** & **NeoForge**, **Minecraft 26.4 / 26.4.1**) that standardizes structure loot tables into a smooth, difficulty-based progression curve without overwriting vanilla JSON files.

---

## Core Features
* **Difficulty-Based Tiering:** Overhauls common structure loot across **6 progression tiers** (`Tier 1`, `Tier 1.5`, `Tier 2`, `Tier 3`, `Tier 3.5`, and `Tier 4`) so early-game chests don't drop end-game jackpots while high-risk raids stay rewarding.
* **Preserves Structure Identity:** Vanilla structure-exclusive uniques (Maps, Armor Trims, Hearts of the Sea, Music Discs, Heavy Cores, etc.) and third-party mod injections remain intact.
* **Profession & Structure Overlays:** Adds thematic bonus pools for Village professions (*Smith*, *Butcher*, *Fletcher*) and high-tier structure exclusives (*Bastion Gold*, *Netherite Upgrade Templates*, *Wither Skeleton Skulls*).
* **Non-Destructive & Data-Driven:** Built with zero vanilla JSON overrides using standard Minecraft Item Tags and modular loot tables for easy datapack or KubeJS customization.

---

## Documentation & Downloads
* **Detailed Loot Tables & Integration Manual:** [GitHub Wiki](https://github.com/PhantasmalKnight/MultiLoader_Treasure_Fundamentals/wiki)
* **Issue Tracker:** [GitHub Issues](https://github.com/PhantasmalKnight/MultiLoader_Treasure_Fundamentals/issues)
* **Official Releases:** Available on **Modrinth** and **[CurseForge](https://www.curseforge.com/minecraft/mc-mods/treasure-fundamentals)** *(requires Fabric API on Fabric; standalone on NeoForge)*.

---

## Building from Source
1. Clone the repository:
   ```bash
   git clone https://github.com/PhantasmalKnight/MultiLoader_Treasure_Fundamentals
   ```
2. Run Gradle build:
   ```bash
   ./gradlew build
   ```
3. Output `.jar` files are generated in `fabric/build/libs/` and `neoforge/build/libs/`.

---

*Built using [Jared's MultiLoader-Template](https://github.com/jaredlll08/MultiLoader-Template).*

