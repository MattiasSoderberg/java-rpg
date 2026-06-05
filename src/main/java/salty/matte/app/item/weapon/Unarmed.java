package salty.matte.app.item.weapon;

import salty.matte.app.item.gear.GearSlot;

import java.util.Set;

public class Unarmed extends Weapon {

    Unarmed() {
        super(
                "Unarmed",
                Set.of(GearSlot.MAIN_HAND),
                WeaponType.UNARMED,
                1,
                2,
                2.0,
                1,
                1
        );
    }
}
