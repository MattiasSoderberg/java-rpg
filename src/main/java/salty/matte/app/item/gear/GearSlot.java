package salty.matte.app.item.gear;

public enum GearSlot {
    BACK,
    CHEST,
    FEET,
    HANDS,
    HEAD,
    LEGS,
    MAIN_HAND,
    OFF_HAND,
    RANGED,
    SHOULDER,
    WAIST;

    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
