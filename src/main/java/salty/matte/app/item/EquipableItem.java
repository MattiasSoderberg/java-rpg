package salty.matte.app.item;

import salty.matte.app.item.gear.GearSlot;

import java.util.Set;

public abstract class EquipableItem {
    private final String name;
    private final Set<GearSlot> allowedSlots;

    public EquipableItem(String name, Set<GearSlot> allowedSlots) {
        this.name = name;
        this.allowedSlots = allowedSlots;
    }

    public String getName() {
        return name;
    }

    public Set<GearSlot> getAllowedSlot() {
        return allowedSlots;
    }
}
