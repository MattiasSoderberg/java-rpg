package salty.matte.app.item.weapon;

import salty.matte.app.item.gear.GearSlot;

public class Unarmed extends Weapon {

    Unarmed() {
        super(
                "Unarmed",
                GearSlot.MAIN_HAND,
                WeaponType.UNARMED,
                1,
                2,
                2.0
        );
    }
}
