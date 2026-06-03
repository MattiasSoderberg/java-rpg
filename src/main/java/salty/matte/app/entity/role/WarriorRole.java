package salty.matte.app.entity.role;

import salty.matte.app.entity.Attributes;
import salty.matte.app.entity.resource.CombatResource;
import salty.matte.app.entity.resource.Rage;
import salty.matte.app.item.gear.Gear;
import salty.matte.app.item.weapon.sword.twoHandSword.TwoHandedSword;

public class WarriorRole implements Role {

    private static final int BASE_STRENGTH = 8;
    private static final int BASE_AGILITY = 4;
    private static final int BASE_INTELLECT = 1;
    private static final int BASE_STAMINA = 6;
    private static final int BASE_SPIRIT = 1;
    private static final int BASE_CRITICAL_STRIKE_CHANCE = 5;

    private static final double AGILITY_CRIT_RATIO = 20.0;
    private static final int BASE_STAT_AP_OFFSET = 20;

    @Override
    public String getName() {
        return "Warrior";
    }

    @Override
    public Attributes getBaseAttributes() {
        return new Attributes(
                BASE_STRENGTH,
                BASE_AGILITY,
                BASE_INTELLECT,
                BASE_STAMINA,
                BASE_SPIRIT);
    }

    @Override
    public CombatResource getBaseCombatResource() {
        return new Rage();
    }

    @Override
    public Gear getBaseGear() {
        return new Gear(new TwoHandedSword());
    }

    @Override
    public double calculateAttackPower(Attributes attributes) {
        return (attributes.getStrength() * 2.0) - BASE_STAT_AP_OFFSET;
    }

    @Override
    public double calculateCriticalStrikeChance(Attributes attributes) {
        return BASE_CRITICAL_STRIKE_CHANCE + (attributes.getAgility() / AGILITY_CRIT_RATIO);
    }
}
