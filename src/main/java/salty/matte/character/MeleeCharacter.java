package salty.matte.character;

public class MeleeCharacter extends Character {

    private double attackSpeed;
    private double attackPower;
    private double criticalStrikeChance;
    private double hitChance;

    public MeleeCharacter(String name, Attributes attributes) {
        super(name, attributes);
        attackSpeed = (attributes.getAgility() / 10.0) + this.getGear().getMainHand().getSpeed();
        attackPower = (attributes.getStrength() / 10.0) + this.getGear().getMainHand().getDamage();
    }

    public double getAttackSpeed() {
        return attackSpeed;
    }

    public void setAttackSpeed(double attackSpeed) {
        this.attackSpeed = attackSpeed;
    }

    public double getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(double attackPower) {
        this.attackPower = attackPower;
    }
}
