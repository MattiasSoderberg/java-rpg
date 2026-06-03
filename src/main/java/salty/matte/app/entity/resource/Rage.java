package salty.matte.app.entity.resource;

public class Rage implements CombatResource {

    private static final double MAX_RAGE = 100;

    private double maxRage = MAX_RAGE;
    private double currentRage = 0;

    @Override
    public String getName() {
        return "Rage";
    }

    @Override
    public double getCurrent() {
        return currentRage;
    }

    @Override
    public double getMax() {
        return maxRage;
    }

    @Override
    public void generate(double amount) {
        currentRage += amount;

        if (currentRage > maxRage) {
            currentRage = maxRage;
        }
    }

    @Override
    public void consume(double amount) {
        currentRage -= amount;

        if (currentRage < 0) {
            currentRage = 0;
        }
    }

    @Override
    public void tick() {

    }
}
