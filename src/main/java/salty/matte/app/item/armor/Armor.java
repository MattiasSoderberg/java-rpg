package salty.matte.app.item.armor;

import salty.matte.app.item.EquipableItem;
import salty.matte.app.item.gear.GearSlot;

public abstract class Armor extends EquipableItem {

    private final ArmorType armorType;

    public Armor(String name, GearSlot allowedSlot,  ArmorType armorType) {
        super(name, allowedSlot);
        this.armorType = armorType;
    }

    public ArmorType getArmorType() {
        return armorType;
    }
}
