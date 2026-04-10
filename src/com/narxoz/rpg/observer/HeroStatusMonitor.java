package com.narxoz.rpg.observer;

import com.narxoz.rpg.combatant.Hero;

import java.util.List;

public class HeroStatusMonitor implements GameObserver {

    private final List<Hero> heroes;

    public HeroStatusMonitor(List<Hero> heroes) {
        this.heroes = heroes;
    }

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() != GameEventType.HERO_LOW_HP
                && event.getType() != GameEventType.HERO_DIED) {
            return;
        }

        System.out.println("[HeroStatusMonitor] Party status update:");
        for (Hero hero : heroes) {
            String state = hero.isAlive() ? "ALIVE" : "DEAD";
            System.out.println("  - " + hero.getName() + ": "
                    + hero.getHp() + "/" + hero.getMaxHp()
                    + " (" + state + ", strategy=" + hero.getStrategy().getName() + ")");
        }
    }
}
