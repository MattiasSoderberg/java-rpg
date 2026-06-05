package salty.matte.app.item.weapon.sword.twoHandSword;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public abstract class BaseTwoHandedSword extends Weapon {

    public BaseTwoHandedSword(
            String name,
            int minDamage,
            int maxDamage,
            double speed,
            int itemLevel,
            int requiredLevel
    ) {
        super(
                name,
                Set.of(GearSlot.MAIN_HAND),
                WeaponType.SWORD_2H,
                minDamage,
                maxDamage,
                speed,
                itemLevel,
                requiredLevel
        );
    }
}
