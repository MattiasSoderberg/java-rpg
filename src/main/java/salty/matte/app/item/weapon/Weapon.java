package salty.matte.app.item.weapon;

import salty.matte.app.item.EquipableItem;
import salty.matte.app.item.gear.GearSlot;

import java.util.Set;

public abstract class Weapon extends EquipableItem {

    private final WeaponType weaponType;
    private final WeaponDamage damage;
    private final double speed;
    private final int itemLevel;
    private final int requiredLevel;

    public Weapon(
            String name,
            Set<GearSlot> slots,
            WeaponType weaponType,
            int minDamage,
            int maxDamage,
            double speed,
            int itemLevel,
            int requiredLevel
    ) {
        super(name, slots);
        this.weaponType = weaponType;
        this.damage = new WeaponDamage(minDamage, maxDamage);
        this.speed = speed;
        this.requiredLevel = requiredLevel;
        this.itemLevel = itemLevel;
    }

    public WeaponType getWeaponType() {
        return weaponType;
    }

    public WeaponDamage getDamage() {
        return damage;
    }

    public double getSpeed() {
        return speed;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    public int getItemLevel() {
        return itemLevel;
    }
}
