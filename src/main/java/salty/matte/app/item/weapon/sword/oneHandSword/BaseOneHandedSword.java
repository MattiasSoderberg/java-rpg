package salty.matte.app.item.weapon.sword.oneHandSword;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public abstract class BaseOneHandedSword extends Weapon {

    public BaseOneHandedSword(
            String name,
            int minDamage,
            int maxDamage,
            double speed,
            int itemLevel,
            int requiredLevel
    ) {
        super(
                name,
                Set.of(GearSlot.MAIN_HAND, GearSlot.OFF_HAND),
                WeaponType.SWORD_1H,
                minDamage,
                maxDamage,
                speed,
                itemLevel,
                requiredLevel
        );
    }
}
