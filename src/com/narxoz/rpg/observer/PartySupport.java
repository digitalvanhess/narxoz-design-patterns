package com.narxoz.rpg.observer;

import com.narxoz.rpg.combatant.Hero;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PartySupport implements GameObserver {

    private final List<Hero> heroes;
    private final int healAmount;
    private final Random random;

    public PartySupport(List<Hero> heroes, int healAmount) {
        this.heroes = heroes;
        this.healAmount = healAmount;
        this.random = new Random();
    }

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() != GameEventType.HERO_LOW_HP) {
            return;
        }

        List<Hero> livingAllies = new ArrayList<>();
        for (Hero hero : heroes) {
            if (hero.isAlive() && !hero.getName().equals(event.getSourceName())) {
                livingAllies.add(hero);
            }
        }

        if (livingAllies.isEmpty()) {
            System.out.println("[PartySupport] No living ally to support.");
            return;
        }

        Hero target = livingAllies.get(random.nextInt(livingAllies.size()));
        int before = target.getHp();
        target.heal(healAmount);
        int healed = target.getHp() - before;

        System.out.println("[PartySupport] " + event.getSourceName()
                + " is critical. " + target.getName()
                + " receives " + healed + " HP support.");
    }
}
