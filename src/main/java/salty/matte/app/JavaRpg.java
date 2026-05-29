package salty.matte.app;

import salty.matte.app.combat.Combat;
import salty.matte.app.entity.Character;
import salty.matte.app.entity.Rogue;
import salty.matte.app.entity.Warrior;

import java.util.Scanner;

public class JavaRpg {
    static void main() {
        System.out.println("JAVA RPG");
        Scanner scanner = new Scanner(System.in);

        String classChoice;

        do {
            System.out.println("Choose a class (warrior or rogue)");
            classChoice = scanner.next();
        } while (!classChoice.equals("warrior") && !classChoice.equals("rogue"));

        System.out.println("Enter a name for your character");
        String name = scanner.next();

        Character player = switch (classChoice) {
            case "rogue" -> new Rogue(name);
            default -> new Warrior(name);
        };

        // Create NPC make user able to choose opponent when there is more character classes
        Character npc = new Warrior("An Evil NPC");

        Combat combat = new Combat(player, npc);
        combat.start();

        scanner.close();
    }
}
