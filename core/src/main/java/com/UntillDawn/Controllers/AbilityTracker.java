package com.UntillDawn.Controllers;

import java.util.ArrayList;
import java.util.List;

public class AbilityTracker {
    private static final List<String> unlockedAbilities = new ArrayList<>();

    public static void unlock(String ability) {
        if (!unlockedAbilities.contains(ability)) {
            unlockedAbilities.add(ability);
        }
    }

    public static List<String> getUnlockedAbilities() {
        return new ArrayList<>(unlockedAbilities);
    }

    public static void reset() {
        unlockedAbilities.clear();
    }
}
