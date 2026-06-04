package salty.matte.app.item;

import salty.matte.app.item.gear.GearSlot;

public abstract class EquipableItem {
    private final String name;
    private final GearSlot allowedSlot;

    public EquipableItem(String name, GearSlot allowedSlot) {
        this.name = name;
        this.allowedSlot = allowedSlot;
    }

    public String getName() {
        return name;
    }

    public GearSlot getAllowedSlot() {
        return allowedSlot;
    }
}
