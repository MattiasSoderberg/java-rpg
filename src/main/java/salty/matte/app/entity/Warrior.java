package salty.matte.app.entity;

import salty.matte.app.item.gear.Gear;
import salty.matte.app.item.weapon.sword.twoHandSword.TwoHandedSword;

public class Warrior extends MeleeCharacter{

    private static final int BASE_STRENGTH = 8;
    private static final int BASE_AGILITY = 4;
    private static final int BASE_INTELLECT = 1;
    private static final int BASE_STAMINA = 6;
    private static final int BASE_SPIRIT = 1;

    public Warrior(String name) {
        Gear gear = new Gear();
        gear.setMainHand(new TwoHandedSword());
        super(name, new Attributes(
                BASE_STRENGTH,
                BASE_AGILITY,
                BASE_INTELLECT,
                BASE_STAMINA,
                BASE_SPIRIT),
                gear);
    }
}
