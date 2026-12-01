package com.narxoz.rpg.battle;

import com.narxoz.rpg.bridge.Skill;
import com.narxoz.rpg.composite.CombatNode;

import java.util.Objects;
import java.util.Random;

public class RaidEngine {
    private static final int MAX_ROUNDS = 100;
    private Random random = new Random(1L);

    public RaidEngine setRandomSeed(long seed) {
        this.random = new Random(seed);
        return this;
    }

    public RaidResult runRaid(CombatNode teamA, CombatNode teamB, Skill teamASkill, Skill teamBSkill) {
        Objects.requireNonNull(teamA, "teamA must not be null");
        Objects.requireNonNull(teamB, "teamB must not be null");
        Objects.requireNonNull(teamASkill, "teamASkill must not be null");
        Objects.requireNonNull(teamBSkill, "teamBSkill must not be null");

        RaidResult result = new RaidResult();
        if (!teamA.isAlive() && !teamB.isAlive()) {
            result.setRounds(0);
            result.setWinner("Draw");
            result.addLine("Both teams are already defeated.");
            return result;
        }

        if (!teamA.isAlive()) {
            result.setRounds(0);
            result.setWinner(teamB.getName());
            result.addLine(teamA.getName() + " cannot fight because it has no alive members.");
            return result;
        }

        if (!teamB.isAlive()) {
            result.setRounds(0);
            result.setWinner(teamA.getName());
            result.addLine(teamB.getName() + " cannot fight because it has no alive members.");
            return result;
        }

        result.addLine("Raid starts: " + teamA.getName() + " vs " + teamB.getName());

        int rounds = 0;
        while (teamA.isAlive() && teamB.isAlive() && rounds < MAX_ROUNDS) {
            rounds++;
            result.addLine("Round " + rounds + ":");

            executeTurn(teamA, teamB, teamASkill, result);
            if (!teamB.isAlive()) {
                break;
            }

            executeTurn(teamB, teamA, teamBSkill, result);
            result.addLine("Status -> "
                    + teamA.getName() + " HP=" + teamA.getHealth() + ", "
                    + teamB.getName() + " HP=" + teamB.getHealth());
        }

        result.setRounds(rounds);
        if (teamA.isAlive() && !teamB.isAlive()) {
            result.setWinner(teamA.getName());
        } else if (teamB.isAlive() && !teamA.isAlive()) {
            result.setWinner(teamB.getName());
        } else {
            result.setWinner("Draw");
            result.addLine("Max rounds reached without a decisive winner.");
        }

        return result;
    }

    private void executeTurn(CombatNode attacker, CombatNode defender, Skill skill, RaidResult result) {
        if (!attacker.isAlive()) {
            result.addLine(attacker.getName() + " skips the turn because all members are defeated.");
            return;
        }

        int defenderHealthBefore = defender.getHealth();
        skill.cast(defender);
        int damage = Math.max(0, defenderHealthBefore - defender.getHealth());

        int bonusDamage = applyCriticalBonus(defender, skill);
        damage += bonusDamage;

        String logLine = attacker.getName()
                + " uses " + skill.getSkillName()
                + " (" + skill.getEffectName() + ") on " + defender.getName()
                + " for " + damage + " damage.";
        if (bonusDamage > 0) {
            logLine += " Critical bonus: " + bonusDamage + ".";
        }
        logLine += " " + defender.getName() + " HP=" + defender.getHealth();
        result.addLine(logLine);
    }

    private int applyCriticalBonus(CombatNode defender, Skill skill) {
        if (!defender.isAlive() || random.nextInt(100) >= 20) {
            return 0;
        }

        int bonusAttempt = Math.max(1, skill.getResolvedDamage() / 2);
        int defenderHealthBefore = defender.getHealth();
        defender.takeDamage(bonusAttempt);
        return Math.max(0, defenderHealthBefore - defender.getHealth());
    }
}
