package salty.matte.app.entity.resource;

public class Energy implements CombatResource{

    private static final double MAX_ENERGY = 100;

    private double maxEnergy = MAX_ENERGY;
    private double currentEnergy = MAX_ENERGY;

    @Override
    public String getName() {
        return "Energy";
    }

    @Override
    public double getCurrent() {
        return currentEnergy;
    }

    @Override
    public double getMax() {
        return maxEnergy;
    }

    @Override
    public void generate(double amount) {
        currentEnergy += amount;

        if (currentEnergy > maxEnergy) {
            currentEnergy = maxEnergy;
        }
    }

    @Override
    public void consume(double amount) {
        currentEnergy -= amount;

        if (currentEnergy < 0) {
            currentEnergy = 0;
        }
    }

    @Override
    public void tick() {

    }
}
