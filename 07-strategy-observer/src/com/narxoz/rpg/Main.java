package com.narxoz.rpg;

import com.narxoz.rpg.combatant.DungeonBoss;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.engine.DungeonEngine;
import com.narxoz.rpg.engine.EncounterResult;
import com.narxoz.rpg.observer.AchievementTracker;
import com.narxoz.rpg.observer.BattleLogger;
import com.narxoz.rpg.observer.EventBus;
import com.narxoz.rpg.observer.HeroStatusMonitor;
import com.narxoz.rpg.observer.LootDropper;
import com.narxoz.rpg.observer.PartySupport;
import com.narxoz.rpg.strategy.BalancedStrategy;
import com.narxoz.rpg.strategy.BerserkerStrategy;
import com.narxoz.rpg.strategy.GuardianStrategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Entry point for Homework 7 — The Cursed Dungeon: Boss Encounter System.
 *
 * Build your heroes, boss, observers, and engine here, then run the encounter.
 */
public class Main {

    public static void main(String[] args) {
        EventBus eventBus = new EventBus();

        List<Hero> heroes = new ArrayList<>();
        heroes.add(new Hero("Ardan", 260, 74, 24, new BalancedStrategy()));
        heroes.add(new Hero("Lyra", 220, 56, 31, new GuardianStrategy()));
        heroes.add(new Hero("Tomas", 240, 62, 27, new BerserkerStrategy()));

        DungeonBoss boss = new DungeonBoss("The Cursed Warden", 840, 64, 20, eventBus);

        eventBus.registerObserver(new BattleLogger());
        eventBus.registerObserver(new AchievementTracker());
        eventBus.registerObserver(new PartySupport(heroes, 30));
        eventBus.registerObserver(new HeroStatusMonitor(heroes));
        eventBus.registerObserver(new LootDropper());

        // Boss must receive phase events and switch strategy through observer notifications.
        eventBus.registerObserver(boss);

        DungeonEngine engine = new DungeonEngine(eventBus, 30);
        EncounterResult result = engine.runEncounter(heroes, boss);

        System.out.println("\n=== Encounter Result ===");
        System.out.println("Heroes won: " + result.isHeroesWon());
        System.out.println("Rounds played: " + result.getRoundsPlayed());
        System.out.println("Surviving heroes: " + result.getSurvivingHeroes());
    }
}
