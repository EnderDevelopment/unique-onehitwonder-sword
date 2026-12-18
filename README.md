# Unique OneHitWonder Sword — Minecraft Plugin

Unique OneHitWonder Sword (UnselfishSword) is a lightweight Paper/Spigot plugin for Minecraft 1.21 that adds a special command for giving players a unique diamond sword: the sword kills any player it hits in a single blow, but it is destroyed immediately after that one use, making it a true one-hit-wonder weapon. The sword is marked with a persistent data tag so the plugin always knows which items are genuine Unselfish Swords, it shows custom display name and lore, and it is consumed automatically on its first successful hit against another player.

## Install

1. Build the plugin from source with Maven, or download the compiled `plugin.jar`.
   - To build: run `mvn package` in the project root. The finished jar is created as `target/plugin.jar` (Java 21 is required to compile).
2. Copy the jar into the `plugins` folder of your Minecraft server.
3. Restart the server (or run `/reload confirm` on Paper). The console will show `UnselfishSword enabled.` when the plugin loads correctly.

## Use

1. Make sure the command sender (usually you) is a server operator or has the `unselfishsword.give` permission.
2. Give a sword:
   - Stand in game and run `/unselfishsword` to give one to yourself.
   - Or run `/unselfishsword <player>` (from console or in game) to give one to another player, for example `/unselfishsword Steve`. Tab completion suggests online player names.
3. The receiver gets a light purple "Unselfish Sword" in their inventory along with a chat message explaining how it works.
4. The sword behaves like a normal diamond sword until it hits another player:
   - That hit deals massive damage and kills the target instantly.
   - On the next tick the sword breaks and is removed from the attacker's hand, and the attacker receives the message "Your Unselfish Sword crumbled to dust!".
5. The sword is marked unbreakable, so it never wears out through normal use — it only disappears after its single one-hit kill.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/4f9e6739-504c-436b-8935-c4619d58b7a8?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=4f9e6739-504c-436b-8935-c4619d58b7a8
