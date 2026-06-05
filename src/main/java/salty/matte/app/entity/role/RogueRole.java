package salty.matte.app.entity.role;

import salty.matte.app.entity.Attributes;
import salty.matte.app.entity.resource.CombatResource;
import salty.matte.app.entity.resource.Energy;
import salty.matte.app.item.armor.ArmorType;
import salty.matte.app.item.gear.Gear;
import salty.matte.app.item.gear.GearSlot;
import salty.matte.app.item.weapon.WeaponType;
import salty.matte.app.item.weapon.dagger.SmallKnife;
import salty.matte.app.item.weapon.dagger.WornDagger;

import java.util.Set;

public class RogueRole implements Role {

    private static final int BASE_STRENGTH = 5;
    private static final int BASE_AGILITY = 8;
    private static final int BASE_INTELLECT = 1;
    private static final int BASE_STAMINA = 5;
    private static final int BASE_SPIRIT = 1;
    private static final int BASE_CRITICAL_STRIKE_CHANCE = 5;

    private static final double AGILITY_CRIT_RATIO = 29.0;
    private static final int BASE_STAT_AP_OFFSET = 20;

    @Override
    public String getName() {
        return "Rogue";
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
        return new Energy();
    }

    @Override
    public Gear getBaseGear() {
        Gear gear = new Gear();
        gear.equip(new SmallKnife(), GearSlot.MAIN_HAND);
        gear.equip(new WornDagger(), GearSlot.OFF_HAND);

        return gear;
    }

    @Override
    public double calculateAttackPower(Attributes attributes) {
        return attributes.getStrength() + attributes.getAgility() - BASE_STAT_AP_OFFSET;
    }

    @Override
    public double calculateCriticalStrikeChance(Attributes attributes) {
        return BASE_CRITICAL_STRIKE_CHANCE + (attributes.getAgility() / AGILITY_CRIT_RATIO);
    }

    @Override
    public Set<WeaponType> getAllowedWeapons() {
        return Set.of(WeaponType.SWORD_1H, WeaponType.DAGGER);
    }

    @Override
    public Set<ArmorType> getAllowedArmor() {
        return Set.of(ArmorType.CLOTH, ArmorType.LEATHER);
    }
}
