package salty.matte.app.item.armor;

import salty.matte.app.item.EquipableItem;
import salty.matte.app.item.gear.GearSlot;

import java.util.Set;

public abstract class Armor extends EquipableItem {

    private final ArmorType armorType;

    public Armor(String name, Set<GearSlot> allowedSlots, ArmorType armorType) {
        super(name, allowedSlots);
        this.armorType = armorType;
    }

    public ArmorType getArmorType() {
        return armorType;
    }
}
