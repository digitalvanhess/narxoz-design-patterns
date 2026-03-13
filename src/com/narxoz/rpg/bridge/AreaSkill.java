package com.narxoz.rpg.bridge;

import com.narxoz.rpg.composite.CombatNode;

import java.util.List;

public class AreaSkill extends Skill {
    public AreaSkill(String skillName, int basePower, EffectImplementor effect) {
        super(skillName, basePower, effect);
    }

    @Override
    public void cast(CombatNode target) {
        if (target == null || !target.isAlive()) {
            return;
        }

        applyToAliveLeaves(target, getResolvedDamage());
    }

    private void applyToAliveLeaves(CombatNode node, int damage) {
        if (!node.isAlive()) {
            return;
        }

        List<CombatNode> children = node.getChildren();
        if (children.isEmpty()) {
            node.takeDamage(damage);
            return;
        }

        for (CombatNode child : children) {
            applyToAliveLeaves(child, damage);
        }
    }
}
