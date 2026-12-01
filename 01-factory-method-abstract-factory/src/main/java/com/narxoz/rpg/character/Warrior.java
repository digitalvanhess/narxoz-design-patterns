package com.narxoz.rpg.character;

public class Warrior implements Character {

    private String name;
    private int health;
    private int mana;
    private int strength;
    private int intelligence;

    private String weapon;
    private String armor;


    public Warrior(String name) {
        this.name = name;
        this.health = 150;
        this.mana = 30;
        this.strength = 80;
        this.intelligence = 20;
    }
    public String getName(){
        return name;
    }
    public int getHealth(){
        return health;
    }
    public int getMana(){
        return mana;
    }
    public int getStrength(){
        return strength;
    }
    public int getIntelligence(){
        return intelligence;
    }
    
    public void displayStats() {
        System.out.println("=== " + name + " (Warrior) ===");
        System.out.println("Health: " + health);
        System.out.println("Mana: " + mana);
        System.out.println("Strength: " + strength);
        System.out.println("Intelligence: " + intelligence);
    }

    public void useSpecialAbility() {
        System.out.println(name + " uses BERSERKER RAGE! Strength temporarily increased!");
    }
    
    public void atack() {
        System.out.println(name + " attacks with " + weapon + " dealing " + strength + " damage!");
    }
    public String getWeapon() {
        return weapon;
    }
    public String getArmor() {
        return armor;
    }
    public void equipWeapon(String weapon) {
        this.weapon = weapon;
    }
    public void equipArmor(String armor) {
        this.armor = armor;
    }
}