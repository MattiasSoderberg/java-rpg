package salty.matte.app.entity;

import salty.matte.app.item.gear.Gear;

public abstract class MeleeCharacter extends Character {

    public MeleeCharacter(String name, Attributes attributes, Gear gear) {
        super(name, attributes, gear);
    }
}
