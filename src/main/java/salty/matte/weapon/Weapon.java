package salty.matte.weapon;

public abstract class Weapon {

    private final double damage;
    private final double speed;

    public Weapon(double damage, double speed) {
        this.damage = damage;
        this.speed = speed;
    }

    public double getDamage() {
        return damage;
    }

    public double getSpeed() {
        return speed;
    }
}
