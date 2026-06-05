package salty.matte.app.combat;

import salty.matte.app.entity.Character;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Combat {

    private final Character character1;
    private final Character character2;

    private final ScheduledExecutorService scheduler;

    private ScheduledFuture<?> character1MainHandTask;
    private ScheduledFuture<?> character2MainHandTask;

    private ScheduledFuture<?> character1OffHandTask;
    private ScheduledFuture<?> character2OffHandTask;

    public Combat(Character character1, Character character2) {
        this.character1 = character1;
        this.character2 = character2;

        int threadCount = 2;

        if (character1.getGear().getOffHand() != null) {
            threadCount += 1;
        }

        if (character2.getGear().getOffHand() != null) {
            threadCount += 1;
        }

        scheduler = Executors.newScheduledThreadPool(threadCount);
    }

    public void start() {
        System.out.println(character1.getName() + " engaged " + character2.getName());

        long period1 = (long) (1000.0 / character1.getGear().getMainHand().getSpeed());
        long period2 = (long) (1000.0 / character2.getGear().getMainHand().getSpeed());

        character1MainHandTask = scheduler.scheduleAtFixedRate(() -> performAttack(character1, character2),
                0, period1, TimeUnit.MILLISECONDS);
        character2MainHandTask = scheduler.scheduleAtFixedRate(() -> performAttack(character2, character1),
                0, period2, TimeUnit.MILLISECONDS);

        if (character1.getGear().getOffHand() != null) {
            long period = (long) (1000.0 / character1.getGear().getOffHand().getSpeed());

            character1OffHandTask = scheduler.scheduleAtFixedRate(() -> performOffHandAttack(character1, character2),
                    0, period, TimeUnit.MILLISECONDS);
        }

        if (character2.getGear().getOffHand() != null) {
            long period = (long) (1000.0 / character2.getGear().getOffHand().getSpeed());

            character2OffHandTask = scheduler.scheduleAtFixedRate(() -> performOffHandAttack(character2, character1),
                    0, period, TimeUnit.MILLISECONDS);
        }
    }

    private void performAttack(Character attacker, Character target) {
        if (!attacker.isAlive() || !target.isAlive()) {
            endCombat();
            return;
        }

        attacker.mainHandAttack(target);
        printHealth();
    }

    private void performOffHandAttack(Character attacker, Character target) {
        if (!attacker.isAlive() || !target.isAlive()) {
            endCombat();
            return;
        }

        attacker.offHandAttack(target);
        printHealth();
    }

    private synchronized void endCombat() {
        if (!scheduler.isShutdown()) {
            character1MainHandTask.cancel(true);
            character2MainHandTask.cancel(true);

            if (character1OffHandTask != null) {
                character1OffHandTask.cancel(true);
            }

            if (character2OffHandTask != null) {
                character2OffHandTask.cancel(true);
            }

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
