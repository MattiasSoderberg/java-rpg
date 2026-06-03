package salty.matte.app.entity.resource;

public class Mana implements CombatResource {

    private double maxMana;
    private double currentMana;

    public Mana(double maxMana) {
        this.maxMana = maxMana;
    }

    @Override
    public String getName() {
        return "Mana";
    }

    @Override
    public double getCurrent() {
        return currentMana;
    }

    @Override
    public double getMax() {
        return maxMana;
    }

    @Override
    public void generate(double amount) {
        currentMana = amount;

        if (currentMana > maxMana) {
            currentMana = maxMana;
        }
    }

    @Override
    public void consume(double amount) {
        currentMana -= amount;

        if (currentMana < 0) {
            currentMana = 0;
        }
    }

    @Override
    public void tick() {

    }
}
