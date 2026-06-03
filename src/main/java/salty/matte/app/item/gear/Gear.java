package salty.matte.app.item.gear;

import salty.matte.app.item.weapon.Weapon;

public class Gear {

    private Weapon mainHand;

    public Gear(Weapon mainHand) {
        this.mainHand = mainHand;
    }

    public Weapon getMainHand() {
        return mainHand;
    }

    public void setMainHand(Weapon mainHand) {
        this.mainHand = mainHand;
    }
}
