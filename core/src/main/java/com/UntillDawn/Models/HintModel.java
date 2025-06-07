package com.UntillDawn.Models;

import java.util.HashMap;
import java.util.Map;

public class HintModel {
    public Map<String, String> getHeroHints() {
        Map<String, String> hints = new HashMap<>();
        hints.put("Diamond", "Diamond is durable and excels at defense. Use his ability to reflect damage.");
        hints.put("Scarlett", "Scarlett deals high critical damage. She's fragile, so keep your distance.");
        hints.put("Shana", "Shana is agile and good for hit-and-run attacks. Use her speed to your advantage.");
        return hints;
    }

    public Map<String, String> getControlKeys() {
        Map<String, String> currentSettings = new HashMap<>();
        currentSettings.put("W", "Up");
        currentSettings.put("S", "Down");
        currentSettings.put("D", "Right");
        currentSettings.put("A", "Left");
        return new HashMap<>(currentSettings); // Assuming currentSettings is passed from game settings
    }

    public Map<String, String> getCheatCodes() {
        Map<String, String> cheats = new HashMap<>();
        cheats.put("IDDQD", "God Mode: You cannot die.");
        cheats.put("IDKFA", "All Weapons + Keys.");
        cheats.put("GIVEMONEY", "Adds 1000 coins to your profile.");
        return cheats;
    }

    public Map<String, String> getAbilities() {
        Map<String, String> abilities = new HashMap<>();
        abilities.put("Dash", "Quickly move forward to avoid attacks.");
        abilities.put("Reflect", "Reflect incoming projectiles for a short duration.");
        abilities.put("Invisibility", "Become invisible for 3 seconds, avoiding enemy detection.");
        return abilities;
    }
}
