package com.narxoz.rpg;

import com.narxoz.rpg.battle.RaidEngine;
import com.narxoz.rpg.battle.RaidResult;
import com.narxoz.rpg.bridge.AreaSkill;
import com.narxoz.rpg.bridge.FireEffect;
import com.narxoz.rpg.bridge.IceEffect;
import com.narxoz.rpg.bridge.ShadowEffect;
import com.narxoz.rpg.bridge.SingleTargetSkill;
import com.narxoz.rpg.bridge.Skill;
import com.narxoz.rpg.composite.EnemyUnit;
import com.narxoz.rpg.composite.HeroUnit;
import com.narxoz.rpg.composite.PartyComposite;
import com.narxoz.rpg.composite.RaidGroup;

public class Main {
    public static void main(String[] args) {
        printTitle("Homework 4 Demo: Bridge + Composite");

        Skill slashFire = new SingleTargetSkill("Slash", 20, new FireEffect());
        Skill slashIce = new SingleTargetSkill("Slash", 20, new IceEffect());
        Skill stormFire = new AreaSkill("Storm", 15, new FireEffect());
        Skill cleaveFire = new AreaSkill("Cleave Wave", 12, new FireEffect());
        Skill shadowStrike = new SingleTargetSkill("Night Pierce", 18, new ShadowEffect());

        printSection("1. Bridge Preview");
        EnemyUnit fireDummy = new EnemyUnit("Training Dummy Fire", 70, 0);
        EnemyUnit iceDummy = new EnemyUnit("Training Dummy Ice", 70, 0);
        slashFire.cast(fireDummy);
        slashIce.cast(iceDummy);
        System.out.println("Same skill, different effects:");
        System.out.println("  Slash + Fire -> dummy HP: " + fireDummy.getHealth());
        System.out.println("  Slash + Ice  -> dummy HP: " + iceDummy.getHealth());

        PartyComposite previewPack = new PartyComposite("Preview Pack");
        previewPack.add(new EnemyUnit("Preview Goblin", 50, 10));
        previewPack.add(new EnemyUnit("Preview Imp", 45, 9));
        cleaveFire.cast(previewPack);
        System.out.println("Same effect, different skills:");
        System.out.println("  Storm uses Fire       -> damage: " + stormFire.getResolvedDamage());
        System.out.println("  Cleave Wave uses Fire -> damage: " + cleaveFire.getResolvedDamage());
        System.out.println("AOE preview after Cleave Wave:");
        previewPack.printTree("  ");

        printSection("2. Composite Structure");
        RaidGroup heroes = buildHeroRaid();
        RaidGroup enemies = buildEnemyRaid();
        System.out.println("Heroes:");
        heroes.printTree("");
        System.out.println("Enemies:");
        enemies.printTree("");

        RaidEngine engine = new RaidEngine().setRandomSeed(42L);
        RaidResult result = engine.runRaid(heroes, enemies, stormFire, shadowStrike);

        printSection("3. Raid Battle");
        printBattleSummary(result, stormFire, shadowStrike);
        printBattleTimeline(result);

        printSection("4. Final Team States");
        System.out.println("Heroes after battle:");
        heroes.printTree("");
        System.out.println("Enemies after battle:");
        enemies.printTree("");

        System.out.println();
        System.out.println("Demo complete.");
    }

    private static void printTitle(String title) {
        System.out.println("=".repeat(title.length() + 8));
        System.out.println("=== " + title + " ===");
        System.out.println("=".repeat(title.length() + 8));
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println(title);
        System.out.println("-".repeat(title.length()));
    }

    private static void printBattleSummary(RaidResult result, Skill heroesSkill, Skill enemiesSkill) {
        System.out.println("Battle summary:");
        System.out.println("  Heroes skill  : " + heroesSkill.getSkillName() + " (" + heroesSkill.getEffectName() + ")");
        System.out.println("  Enemies skill : " + enemiesSkill.getSkillName() + " (" + enemiesSkill.getEffectName() + ")");
        System.out.println("  Winner        : " + result.getWinner());
        System.out.println("  Total rounds  : " + result.getRounds());
    }

    private static void printBattleTimeline(RaidResult result) {
        System.out.println();
        System.out.println("Battle timeline:");
        for (String line : result.getLog()) {
            if (line.startsWith("Raid starts") || line.startsWith("Round ")) {
                System.out.println(line);
            } else if (line.startsWith("Status -> ")) {
                System.out.println("  " + line);
                System.out.println();
            } else {
                System.out.println("  " + line);
            }
        }
    }

    private static RaidGroup buildHeroRaid() {
        PartyComposite vanguard = new PartyComposite("Alliance Vanguard");
        vanguard.add(new HeroUnit("Arthas", 140, 30));
        vanguard.add(new HeroUnit("Muradin", 130, 24));

        PartyComposite spellcasters = new PartyComposite("Arcane Circle");
        spellcasters.add(new HeroUnit("Jaina", 95, 38));
        spellcasters.add(new HeroUnit("Khadgar", 100, 34));

        RaidGroup supportWing = new RaidGroup("Support Wing");
        supportWing.add(spellcasters);
        supportWing.add(new HeroUnit("Anduin", 105, 18));

        RaidGroup heroes = new RaidGroup("Alliance Raid");
        heroes.add(vanguard);
        heroes.add(supportWing);
        return heroes;
    }

    private static RaidGroup buildEnemyRaid() {
        PartyComposite frontline = new PartyComposite("Horde Frontline");
        frontline.add(new EnemyUnit("Orc Brute", 125, 27));
        frontline.add(new EnemyUnit("Troll Hunter", 90, 22));

        PartyComposite horrors = new PartyComposite("Shadow Coven");
        horrors.add(new EnemyUnit("Necromancer", 85, 29));
        horrors.add(new EnemyUnit("Voidcaller", 80, 31));

        RaidGroup eliteSquad = new RaidGroup("Elite Squad");
        eliteSquad.add(new EnemyUnit("Ogre Captain", 150, 26));
        eliteSquad.add(horrors);

        RaidGroup enemies = new RaidGroup("Legion Raid");
        enemies.add(frontline);
        enemies.add(eliteSquad);
        return enemies;
    }
}
