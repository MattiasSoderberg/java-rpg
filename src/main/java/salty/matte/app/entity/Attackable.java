package salty.matte.app.entity;

public interface Attackable {
    void takeDamage(double amount, String attackerName);
    boolean isAlive();
    String getName();
}
