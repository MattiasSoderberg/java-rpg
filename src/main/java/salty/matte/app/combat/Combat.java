package salty.matte.app.combat;

import salty.matte.app.entity.Character;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Combat {

    private final Character character1;
    private final Character character2;

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

    private ScheduledFuture<?> task1;
    private ScheduledFuture<?> task2;

    public Combat(Character character1, Character character2) {
        this.character1 = character1;
        this.character2 = character2;
    }

    public void start() {
        System.out.println(character1.getName() + " engaged " + character2.getName());

        long period1 = (long) (1000.0 / character1.getAttackSpeed());
        long period2 = (long) (1000.0 / character2.getAttackSpeed());

        task1 = scheduler.scheduleAtFixedRate(() -> performAttack(character1, character2),
                0, period1, TimeUnit.MILLISECONDS);
        task2 = scheduler.scheduleAtFixedRate(() -> performAttack(character2, character1),
                0, period2, TimeUnit.MILLISECONDS);
    }

    private void performAttack(Character attacker, Character target) {
        if (!attacker.isAlive() || !target.isAlive()) {
            endCombat();
            return;
        }

        attacker.mainHandAttack(target);
        printHealth();
    }

    private synchronized void endCombat() {
        if (!scheduler.isShutdown()) {
            task1.cancel(true);
            task2.cancel(true);
            scheduler.shutdown();

            Character winner = character1.isAlive() ? character1 : character2;
            System.out.println("\n" + winner.getName() + " won the combat.");
        }
    }

    private void printHealth() {
        System.out.println(character1.getName() + ": " + Math.round(character1.getHealth()) +
                " HP | " + character2.getName() + ": " + Math.round(character2.getHealth()) + " HP");
    }
}
