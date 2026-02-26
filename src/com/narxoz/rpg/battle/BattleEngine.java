package com.narxoz.rpg.battle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class BattleEngine {
    private static BattleEngine instance;
    private Random random = new Random(1L);

    private BattleEngine() {
    }

    public static BattleEngine getInstance() {
        if (instance == null) {
            instance = new BattleEngine();
        }
        return instance;
    }

    public BattleEngine setRandomSeed(long seed) {
        this.random = new Random(seed);
        return this;
    }

    public void reset() {
        this.random = new Random(1L);
    }

    public EncounterResult runEncounter(List<Combatant> teamA, List<Combatant> teamB) {
        EncounterResult result = new EncounterResult();
        if (teamA == null || teamA.isEmpty()) {
            if (teamB == null || teamB.isEmpty()) {
                result.setWinner("No Contest");
                result.setRounds(0);
                result.addLog("Both teams are empty.");
                return result;
            }
            result.setWinner("Team B");
            result.setRounds(0);
            result.addLog("Team A is empty.");
            return result;
        }
        if (teamB == null || teamB.isEmpty()) {
            result.setWinner("Team A");
            result.setRounds(0);
            result.addLog("Team B is empty.");
            return result;
        }

        List<Combatant> aliveA = new ArrayList<>(teamA);
        List<Combatant> aliveB = new ArrayList<>(teamB);
        int rounds = 0;

        result.addLog("Battle start.");
        while (!aliveA.isEmpty() && !aliveB.isEmpty()) {
            rounds++;
            result.addLog("-- Round " + rounds + " --");

            for (Combatant attacker : aliveA) {
                if (aliveB.isEmpty()) {
                    break;
                }
                if (!attacker.isAlive()) {
                    continue;
                }
                Combatant target = aliveB.get(random.nextInt(aliveB.size()));
                int damage = attacker.getAttackPower();
                target.takeDamage(damage);
                result.addLog(attacker.getName() + " hits " + target.getName() + " for " + damage + " damage.");
                if (!target.isAlive()) {
                    result.addLog(target.getName() + " is defeated.");
                }
            }

            aliveB.removeIf(combatant -> !combatant.isAlive());
            if (aliveB.isEmpty()) {
                result.setWinner("Team A");
                break;
            }

            for (Combatant attacker : aliveB) {
                if (aliveA.isEmpty()) {
                    break;
                }
                if (!attacker.isAlive()) {
                    continue;
                }
                Combatant target = aliveA.get(random.nextInt(aliveA.size()));
                int damage = attacker.getAttackPower();
                target.takeDamage(damage);
                result.addLog(attacker.getName() + " hits " + target.getName() + " for " + damage + " damage.");
                if (!target.isAlive()) {
                    result.addLog(target.getName() + " is defeated.");
                }
            }

            aliveA.removeIf(combatant -> !combatant.isAlive());
            if (aliveA.isEmpty()) {
                result.setWinner("Team B");
                break;
            }
        }

        if (result.getWinner() == null) {
            result.setWinner(aliveA.isEmpty() && aliveB.isEmpty() ? "Draw" : (aliveA.isEmpty() ? "Team B" : "Team A"));
        }
        result.setRounds(rounds);
        result.addLog("Battle end.");
        return result;
    }
}