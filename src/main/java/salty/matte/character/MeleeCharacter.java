package salty.matte.character;

public class MeleeCharacter extends Character {

    private double attackSpeed;
    private double attackPower;
    private double criticalStrikeChance;
    private double hitChance;

    public MeleeCharacter(Attributes attributes) {
        super(attributes);
    }
}
