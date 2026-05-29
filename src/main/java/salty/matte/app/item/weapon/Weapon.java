package salty.matte.app.item.weapon;

public abstract class Weapon {

    private final WeaponDamage damage;
    private final double speed;

    public Weapon(int minDamage, int maxDamage, double speed) {
        this.damage = new WeaponDamage(minDamage, maxDamage);
        this.speed = speed;
    }

    public WeaponDamage getDamage() {
        return damage;
    }

    public double getSpeed() {
        return speed;
    }
}
