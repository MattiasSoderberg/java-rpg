package salty.matte.app.item.weapon.dagger;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

public class Dagger extends Weapon {

    public Dagger() {
        super(
                "Dagger",
                GearSlot.MAIN_HAND,
                WeaponType.DAGGER,
                1,
                3,
                1.4
        );
    }
}
