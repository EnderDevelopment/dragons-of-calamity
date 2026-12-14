# Medieval RPG Classes - Minecraft Forge Mod

Medieval RPG Classes is a Minecraft Forge mod that adds a simple, balanced class system to medieval RPG modpacks. Players choose one of three classes - Warrior, Mage, or Ranger - and receive small, permanent perks such as extra max health, passive night vision, or passive speed. The mod is intentionally designed for hard boss-focused modpacks: it does not add skill trees with powerful abilities, cheats, or anything that makes boss fights easier, so encounters with dragons and other bosses remain genuinely challenging.

## Install

1. Install Minecraft 1.21.11 and the matching Forge loader version (61 or newer).
2. Download the mod JAR file.
3. Place the JAR into your `mods` folder:
   - Single player: `.minecraft/mods`
   - Server: place it in the server's `mods` folder so the commands work server-side.
4. Start the game (or restart the server). The mod requires Forge and Minecraft 1.21.11; no other mods are needed.

## Use

1. Join a world or server. On first login you get a welcome message explaining the class system.
2. Choose your class once per life with one of these commands:
   - `/class warrior` - grants +2 hearts (4.0 points) of maximum health.
   - `/class mage` - grants passive Night Vision.
   - `/class ranger` - grants passive Speed I.
3. Check your current class any time with `/class info`.
4. The choice is permanent: the mod remembers your class for the session and refuses changes with `/class`. Perks are applied as a single idempotent attribute modifier or passive effect, so they never stack and never break game balance.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/be414713-9085-4b26-af63-b23082200e75?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=be414713-9085-4b26-af63-b23082200e75
