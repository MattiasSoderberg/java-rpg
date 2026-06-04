package salty.matte.app.entity;

import salty.matte.app.entity.resource.CombatResource;
import salty.matte.app.entity.role.Role;
import salty.matte.app.item.EquipableItem;
import salty.matte.app.item.armor.Armor;
import salty.matte.app.item.gear.Gear;
import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Random;

public class Character implements Attackable {

    private static final double BASE_HEALTH = 10;
    private static final double ATTACK_POWER_DPS_DIVISOR = 14.0; // 1 AP = 14 Attack Power
    private static final int MAX_PERCENTAGE = 100;
    private static final double OFFHAND_DAMAGE_PENALTY = 0.5;

    private static final Random random = new Random();

    private final String name;
    private double health;
    private double totalHealth;

    private final Role role;
    private final CombatResource resource;
    private final Gear gear;
    private final Attributes attributes;

    public Character(String name, Role role) {
        this.name = name;
        this.role = role;
        this.resource = role.getBaseCombatResource();
        this.attributes = role.getBaseAttributes();
        this.gear = role.getBaseGear();

        totalHealth = BASE_HEALTH * attributes.getStamina();
        health = totalHealth;
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getTotalHealth() {
        return 10.0 * attributes.getStamina();
    }

    public void setTotalHealth(double totalHealth) {
        this.totalHealth = totalHealth;
    }

    public CombatResource getResource() {
        return resource;
    }

    public Attributes getAttributes() {
        return attributes;
    }

    public Gear getGear() {
        return gear;
    }

    public double getAttackPower() {
        return role.calculateAttackPower(attributes);
    }

    public double getCriticalStrikeChance() {
        return role.calculateCriticalStrikeChance(attributes);
    }

    public double getAttackSpeed() {
        if (gear.getMainHand() != null) {
            return gear.getMainHand().getSpeed();
        }

        return 2.0;
    }

    public double getHitChange() {
        // Base hit chance vs equal level is 95%.
        // Changes when levels are implemented
        return 95.0;
    }

    @Override
    public void takeDamage(double amount, String attackerName) {
        health -= amount;

        if (health < 0) {
            health = 0;
        }

//        System.out.println(attackerName + " hits " + name + " for " + Math.round(amount) +
//                " damage. (" + this.name + " HP: " + Math.round(health) + "/" + Math.round(totalHealth) + ")");
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public String getName() {
        return name;
    }

    public void equipItem(EquipableItem item, GearSlot targetSlot) {
        boolean canEquip = false;

        if (item instanceof Weapon weapon) {
            canEquip = role.getAllowedWeapons().contains(weapon.getWeaponType());

            if (weapon.getWeaponType() == WeaponType.UNARMED) {
                canEquip = true;
            }
        } else if (item instanceof Armor armor) {
            canEquip = role.getAllowedArmor().contains(armor.getArmorType());
        }

        if (canEquip) {
            gear.equip(item,  targetSlot);
        }
    }

    public void mainHandAttack(Character target) {
        int minDmg = gear.getMainHand().getDamage().minDamage();
        int maxDmg = gear.getMainHand().getDamage().maxDamage();

        double baseWeaponDamage = minDmg + (random.nextDouble() * (maxDmg - minDmg));

        double attackPowerBonus = (getAttackPower() / ATTACK_POWER_DPS_DIVISOR) * gear.getMainHand().getSpeed();
        double totalDamage = baseWeaponDamage + attackPowerBonus;

        attack(target, totalDamage);
    }

    public void offHandAttack(Character target) {
        System.out.println("Attacking off hand");
        int minDmg = gear.getOffHand().getDamage().minDamage();
        int maxDmg = gear.getOffHand().getDamage().maxDamage();

        double baseWeaponDamage = minDmg + (random.nextDouble() * (maxDmg - minDmg));

        double attackPowerBonus = (getAttackPower() / ATTACK_POWER_DPS_DIVISOR) * gear.getOffHand().getSpeed();
        double totalDamage = baseWeaponDamage + attackPowerBonus;

        attack(target, totalDamage);
    }

    private void attack(Character target, double totalDamage) {
        double hitRoll = random.nextDouble() * MAX_PERCENTAGE;
        if (hitRoll > getHitChange()) {
            System.out.println(this.name + " attacks " + target.getName() + " but MISSES!");
            return;
        }

        double critRoll = random.nextDouble() * MAX_PERCENTAGE;
        if (critRoll <= getCriticalStrikeChance()) {
            totalDamage *= 2.0;
            System.out.println("*** CRITICAL STRIKE! *** ");
        }

        target.takeDamage(totalDamage, this.name);

        System.out.println(getName() + " attacks " + target.getName() +
                " with " + getGear().getMainHand().getName() + " for " + Math.round(totalDamage) + " damage");
    }
}
