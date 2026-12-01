package com.narxoz.rpg.observer;

import java.util.Random;

public class LootDropper implements GameObserver {

    private final String[] phaseLoot = {
            "Runed Bone Fragment",
            "Obsidian Sigil",
            "Cracked Soul Vial"
    };

    private final String[] victoryLoot = {
            "Crown of the Cursed King",
            "Mythic Emberblade",
            "Ancient Vault Key"
    };

    private final Random random = new Random();

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.BOSS_PHASE_CHANGED) {
            String loot = phaseLoot[random.nextInt(phaseLoot.length)];
            System.out.println("[LootDropper] Phase " + event.getValue()
                    + " transition loot: " + loot);
            return;
        }

        if (event.getType() == GameEventType.BOSS_DEFEATED) {
            String loot = victoryLoot[random.nextInt(victoryLoot.length)];
            System.out.println("[LootDropper] Boss defeated loot: " + loot);
        }
    }
}
