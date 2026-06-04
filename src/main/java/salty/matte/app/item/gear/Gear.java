package salty.matte.app.item.gear;

import salty.matte.app.item.EquipableItem;
import salty.matte.app.item.weapon.Weapon;

import java.util.EnumMap;
import java.util.Map;

public class Gear {

    private final Map<GearSlot, EquipableItem> equipableItems = new EnumMap<>(GearSlot.class);

    public void equip(EquipableItem item, GearSlot slot) {
        if (item != null) {
            equipableItems.put(slot, item);
        }
    }

    public Weapon getMainHand() {
        EquipableItem item = equipableItems.get(GearSlot.MAIN_HAND);

        if (item instanceof Weapon) {
            return (Weapon) item;
        }

        return null;
    }

    public Weapon getOffHand() {
        EquipableItem item = equipableItems.get(GearSlot.OFF_HAND);

        if (item instanceof Weapon) {
            return (Weapon) item;
        }

        return null;
    }
}
