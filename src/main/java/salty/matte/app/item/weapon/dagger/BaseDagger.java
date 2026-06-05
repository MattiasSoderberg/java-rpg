package salty.matte.app.item.weapon.dagger;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public abstract class BaseDagger extends Weapon {

    public BaseDagger(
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
                WeaponType.DAGGER,
                minDamage,
                maxDamage,
                speed,
                itemLevel,
                requiredLevel
        );
    }
}
