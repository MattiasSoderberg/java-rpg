package salty.matte.app.entity;

import salty.matte.app.item.gear.Gear;
import salty.matte.app.item.weapon.dagger.Dagger;

public class Rogue extends MeleeCharacter {

    private static final int BASE_STRENGTH = 5;
    private static final int BASE_AGILITY = 8;
    private static final int BASE_INTELLECT = 1;
    private static final int BASE_STAMINA = 5;
    private static final int BASE_SPIRIT = 1;

    public Rogue(String name) {
        Gear gear = new Gear();
        gear.setMainHand(new Dagger());
        super(name, new Attributes(
                BASE_STRENGTH,
                BASE_AGILITY,
                BASE_INTELLECT,
                BASE_STAMINA,
                BASE_SPIRIT),
                gear);
    }
}
