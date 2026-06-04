package salty.matte.app.item.weapon.dagger;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public class Dagger extends Weapon {

    public Dagger() {
        super(
                "Dagger",
                Set.of(GearSlot.MAIN_HAND, GearSlot.OFF_HAND),
                WeaponType.DAGGER,
                1,
                3,
                1.4
        );
    }
}
