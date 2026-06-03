package salty.matte.app.entity.role;

import salty.matte.app.entity.Attributes;
import salty.matte.app.entity.resource.CombatResource;
import salty.matte.app.item.gear.Gear;

public interface Role {

    public String getName();
    public Attributes getBaseAttributes();
    public CombatResource getBaseCombatResource();
    public Gear getBaseGear();

    double calculateAttackPower(Attributes attributes);
    double calculateCriticalStrikeChance(Attributes attributes);
}
