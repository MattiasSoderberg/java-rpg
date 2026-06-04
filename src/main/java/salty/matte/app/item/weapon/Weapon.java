package salty.matte.app.item.weapon;

import salty.matte.app.item.EquipableItem;
import salty.matte.app.item.gear.GearSlot;

import java.util.Set;

public abstract class Weapon extends EquipableItem {

    private final WeaponType weaponType;
    private final WeaponDamage damage;
    private final double speed;

    public Weapon(
            String name,
            Set<GearSlot> slots,
            WeaponType weaponType,
            int minDamage,
            int maxDamage,
            double speed
    ) {
        super(name, slots);
        this.weaponType = weaponType;
        this.damage = new WeaponDamage(minDamage, maxDamage);
        this.speed = speed;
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
}
