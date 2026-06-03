package salty.matte.app.entity.resource;

public interface CombatResource {
    String getName();
    double getCurrent();
    double getMax();
    void generate(double amount);
    void consume(double amount);
    void tick();
}
