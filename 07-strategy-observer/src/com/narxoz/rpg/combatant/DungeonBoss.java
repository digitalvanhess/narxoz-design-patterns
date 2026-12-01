package com.narxoz.rpg.combatant;

import com.narxoz.rpg.observer.EventBus;
import com.narxoz.rpg.observer.GameEvent;
import com.narxoz.rpg.observer.GameEventType;
import com.narxoz.rpg.observer.GameObserver;
import com.narxoz.rpg.strategy.BossPhaseOneStrategy;
import com.narxoz.rpg.strategy.BossPhaseThreeStrategy;
import com.narxoz.rpg.strategy.BossPhaseTwoStrategy;
import com.narxoz.rpg.strategy.CombatStrategy;

public class DungeonBoss implements GameObserver {

    private final String name;
    private final int maxHp;
    private int hp;
    private final int attackPower;
    private final int defense;
    private int currentPhase;
    private CombatStrategy strategy;
    private final EventBus eventBus;

    public DungeonBoss(String name, int hp, int attackPower, int defense, EventBus eventBus) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.eventBus = eventBus;
        this.currentPhase = resolvePhaseForHp(hp);
        this.strategy = strategyForPhase(currentPhase);
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentPhase() {
        return currentPhase;
    }

    public CombatStrategy getStrategy() {
        return strategy;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public int calculateAttackDamage() {
        return strategy.calculateDamage(attackPower);
    }

    public int calculateDefenseValue() {
        return strategy.calculateDefense(defense);
    }

    public void takeDamage(int rawIncomingDamage) {
        int effectiveDamage = Math.max(1, rawIncomingDamage - calculateDefenseValue());
        int previousHp = hp;
        hp = Math.max(0, hp - effectiveDamage);

        if (hp == 0) {
            eventBus.publish(new GameEvent(GameEventType.BOSS_DEFEATED, name, hp));
            return;
        }

        int previousPhase = resolvePhaseForHp(previousHp);
        int newPhase = resolvePhaseForHp(hp);
        if (newPhase != previousPhase) {
            eventBus.publish(new GameEvent(GameEventType.BOSS_PHASE_CHANGED, name, newPhase));
        }
    }

    @Override
    public void onEvent(GameEvent event) {
        if (event.getType() == GameEventType.BOSS_PHASE_CHANGED
                && name.equals(event.getSourceName())) {
            int phase = event.getValue();
            currentPhase = phase;
            strategy = strategyForPhase(phase);
        }
    }

    private int resolvePhaseForHp(int hpValue) {
        double ratio = (double) hpValue / maxHp;
        if (ratio > 0.60) {
            return 1;
        }
        if (ratio > 0.30) {
            return 2;
        }
        return 3;
    }

    private CombatStrategy strategyForPhase(int phase) {
        if (phase == 1) {
            return new BossPhaseOneStrategy();
        }
        if (phase == 2) {
            return new BossPhaseTwoStrategy();
        }
        return new BossPhaseThreeStrategy();
    }
}
