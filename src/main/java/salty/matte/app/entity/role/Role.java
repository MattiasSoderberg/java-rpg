package salty.matte.app.entity.role;

import salty.matte.app.entity.Attributes;
import salty.matte.app.entity.resource.CombatResource;
import salty.matte.app.item.armor.ArmorType;
import salty.matte.app.item.gear.Gear;
import salty.matte.app.item.weapon.WeaponType;

import java.util.Set;

public interface Role {

    public String getName();
    public Attributes getBaseAttributes();
    public CombatResource getBaseCombatResource();
    public Gear getBaseGear();

    double calculateAttackPower(Attributes attributes);
    double calculateCriticalStrikeChance(Attributes attributes);

    Set<WeaponType> getAllowedWeapons();
    Set<ArmorType> getAllowedArmor();
}
