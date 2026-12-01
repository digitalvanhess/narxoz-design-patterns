package com.narxoz.rpg.observer;

import java.util.HashSet;
import java.util.Set;

public class AchievementTracker implements GameObserver {

    private final Set<String> unlocked = new HashSet<>();
    private int attacksLanded = 0;

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.ATTACK_LANDED) {
            attacksLanded++;
            unlock("First Blood", attacksLanded >= 1);
            unlock("Relentless Assault", attacksLanded >= 12);
            return;
        }

        if (event.getType() == GameEventType.HERO_DIED) {
            unlock("A Bitter Loss", true);
            return;
        }

        if (event.getType() == GameEventType.BOSS_DEFEATED) {
            unlock("Dungeon Liberator", true);
        }
    }

    private void unlock(String name, boolean condition) {
        if (condition && !unlocked.contains(name)) {
            unlocked.add(name);
            System.out.println("[AchievementTracker] Unlocked: " + name);
        }
    }
}
