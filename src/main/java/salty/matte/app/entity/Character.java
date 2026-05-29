package salty.matte.app.entity;

import salty.matte.app.item.gear.Gear;

import java.util.Random;

public abstract class Character implements Fightable {

    private static final double BASE_HEALTH = 10;
    private static final double BASE_MANA = 15;
    private static final int BASE_CRITICAL_STRIKE_CHANCE = 5;
    private static final Random random = new Random();

    private String name;
    private double health;
    private double mana;
    private double totalHealth;
    private double totalMana;
    private double attackSpeed;
    private double attackPower;
    private double criticalStrikeChance;
    private double hitChance;
    private final Gear gear;
    private final Attributes attributes;

    public Character(String name, Attributes attributes, Gear gear) {
        this.name = name;
        totalHealth = BASE_HEALTH * attributes.getStamina();
        totalMana = BASE_MANA * attributes.getIntellect();
        health = totalHealth;
        mana = totalMana;
        this.attributes = attributes;
        this.gear = gear;
        attackSpeed = (attributes.getAgility() / 10.0) + this.getGear().getMainHand().getSpeed();
        setCriticalStrikeChance();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getMana() {
        return mana;
    }

    public void setMana(double mana) {
        this.mana = mana;
    }

    public double getTotalHealth() {
        return totalHealth;
    }

    public void setTotalHealth(double totalHealth) {
        this.totalHealth = totalHealth;
    }

    public double getTotalMana() {
        return totalMana;
    }

    public void setTotalMana(double totalMana) {
        this.totalMana = totalMana;
    }

    public double getAttackSpeed() {
        return attackSpeed;
    }

    public void setAttackSpeed(double attackSpeed) {
        this.attackSpeed = attackSpeed;
    }

    public double getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(double attackPower) {
        this.attackPower = attackPower;
    }

    public Attributes getAttributes() {
        return attributes;
    }

    public Gear getGear() {
        return gear;
    }

    public void attack(Character target) {
        int weaponDamage = random.nextInt(getGear().getMainHand().getDamage().minDamage(),
                getGear().getMainHand().getDamage().maxDamage());
        double damage = getAttackPower() + weaponDamage;

        target.setHealth(target.getHealth() - damage);

        System.out.println(getName() + " attacks " + target.getName() +
                " with " + getGear().getMainHand() + " for " + damage + " damage");

        if (target.getHealth() < 0) {
            target.setHealth(0);
        }
    }

    private void setCriticalStrikeChance() {
        criticalStrikeChance = attributes.getAgility() * 1.05 + BASE_CRITICAL_STRIKE_CHANCE;
    }
}
