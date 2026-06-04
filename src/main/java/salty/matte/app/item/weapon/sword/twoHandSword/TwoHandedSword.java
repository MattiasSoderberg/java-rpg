package salty.matte.app.item.weapon.sword.twoHandSword;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public class TwoHandedSword extends Weapon {

    public TwoHandedSword() {
        super(
                "Two-handed Sword",
                Set.of(GearSlot.MAIN_HAND),
                WeaponType.SWORD_2H,
                8,
                13,
                2.9
        );
    }
}
