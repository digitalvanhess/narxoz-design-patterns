package com.narxoz.rpg.engine;

import com.narxoz.rpg.combatant.DungeonBoss;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.observer.EventBus;
import com.narxoz.rpg.observer.GameEvent;
import com.narxoz.rpg.observer.GameEventType;
import com.narxoz.rpg.strategy.BerserkerStrategy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DungeonEngine {

    private final EventBus eventBus;
    private final int maxRounds;

    public DungeonEngine(EventBus eventBus, int maxRounds) {
        this.eventBus = eventBus;
        this.maxRounds = maxRounds;
    }

    public EncounterResult runEncounter(List<Hero> heroes, DungeonBoss boss) {
        int roundsPlayed = 0;
        Set<String> lowHpTriggered = new HashSet<>();
        Set<String> deathTriggered = new HashSet<>();
        boolean strategySwitched = false;

        while (roundsPlayed < maxRounds && boss.isAlive() && hasLivingHeroes(heroes)) {
            roundsPlayed++;
            System.out.println("\n=== Round " + roundsPlayed + " ===");

            if (!strategySwitched && roundsPlayed == 3) {
                for (Hero hero : heroes) {
                    if (hero.isAlive()) {
                        hero.setStrategy(new BerserkerStrategy());
                        strategySwitched = true;
                        System.out.println("[Tactics] " + hero.getName()
                                + " switches strategy to " + hero.getStrategy().getName());
                        break;
                    }
                }
            }

            for (Hero hero : heroes) {
                if (!hero.isAlive() || !boss.isAlive()) {
                    continue;
                }
                int damage = Math.max(1, hero.calculateAttackDamage());
                boss.takeDamage(damage);
                eventBus.publish(new GameEvent(GameEventType.ATTACK_LANDED, hero.getName(), damage));
                System.out.println(hero.getName() + " [" + hero.getStrategy().getName() + "] hits "
                        + boss.getName() + " for " + damage + ". Boss HP: " + boss.getHp());
            }

            if (!boss.isAlive()) {
                break;
            }

            int bossDamage = Math.max(1, boss.calculateAttackDamage());
            for (Hero hero : heroes) {
                if (!hero.isAlive()) {
                    continue;
                }
                int effectiveDamage = Math.max(1, bossDamage - hero.calculateDefenseValue());
                int before = hero.getHp();
                hero.takeDamage(effectiveDamage);
                eventBus.publish(new GameEvent(GameEventType.ATTACK_LANDED, boss.getName(), effectiveDamage));
                System.out.println(boss.getName() + " [" + boss.getStrategy().getName() + "] hits "
                        + hero.getName() + " for " + effectiveDamage + ". "
                        + hero.getName() + " HP: " + hero.getHp());

                boolean crossedLow = before >= lowHpThreshold(hero) && hero.getHp() < lowHpThreshold(hero);
                if (hero.isAlive() && crossedLow && !lowHpTriggered.contains(hero.getName())) {
                    lowHpTriggered.add(hero.getName());
                    eventBus.publish(new GameEvent(GameEventType.HERO_LOW_HP, hero.getName(), hero.getHp()));
                }

                if (!hero.isAlive() && !deathTriggered.contains(hero.getName())) {
                    deathTriggered.add(hero.getName());
                    eventBus.publish(new GameEvent(GameEventType.HERO_DIED, hero.getName(), 0));
                }
            }
        }

        boolean heroesWon = boss.getHp() == 0;
        int survivingHeroes = countSurvivors(heroes);
        return new EncounterResult(heroesWon, roundsPlayed, survivingHeroes);
    }

    private boolean hasLivingHeroes(List<Hero> heroes) {
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                return true;
            }
        }
        return false;
    }

    private int countSurvivors(List<Hero> heroes) {
        int alive = 0;
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                alive++;
            }
        }
        return alive;
    }

    private int lowHpThreshold(Hero hero) {
        return (int) Math.ceil(hero.getMaxHp() * 0.3);
    }
}
