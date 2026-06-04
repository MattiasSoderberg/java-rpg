package salty.matte.app.item.weapon.sword.oneHandSword;

import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.Weapon;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public class ShortSword extends Weapon {

    public ShortSword() {
        super(
                "Shortsword",
                Set.of(GearSlot.MAIN_HAND, GearSlot.OFF_HAND),
                WeaponType.SWORD_1H,
                2,
                4,
                2.6
        );
    }
}
