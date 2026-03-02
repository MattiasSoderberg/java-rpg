package salty.matte.character;

public abstract class Character {

    private double health;
    private double mana;
    private final Attributes attributes;

    public Character(double health, double mana, Attributes attributes) {
        this.health = health;
        this.mana = mana;
        this.attributes = attributes;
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
}
