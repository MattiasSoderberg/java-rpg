package salty.matte.character;

public abstract class Character {

    private static final double BASE_HEALTH = 10;
    private static final double BASE_MANA = 15;

    private double health;
    private double mana;
    private final Gear gear;
    private final Attributes attributes;

    public Character(Attributes attributes) {
        this.health = BASE_HEALTH * attributes.getStamina();
        this.mana = BASE_MANA * attributes.getIntellect();
        this.attributes = attributes;
        gear = new Gear();
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public double getMana() {
        return mana;
    }

    public void setMana(double mana) {
        this.mana = mana;
    }

    public Attributes getAttributes() {
        return attributes;
    }

    public Gear getGear() {
        return gear;
    }
}
