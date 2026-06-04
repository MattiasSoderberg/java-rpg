package salty.matte.app.item.weapon.sword.twoHandSword;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

public class TwoHandedSword extends Weapon {

    public TwoHandedSword() {
        super(
                "Two-handed Sword",
                GearSlot.MAIN_HAND,
                WeaponType.SWORD_2H,
                8,
                13,
                2.9
        );
    }
}
