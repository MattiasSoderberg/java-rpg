package salty.matte.app;

import salty.matte.app.combat.Combat;
import salty.matte.app.entity.Character;
import salty.matte.app.entity.role.RogueRole;
import salty.matte.app.entity.role.Role;
import salty.matte.app.entity.role.WarriorRole;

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

        Role selectedRole = switch (classChoice) {
            case "rogue" -> new RogueRole();
            default -> new WarriorRole();
        };

        Character player = new Character(name, selectedRole);

        // Create NPC make user able to choose opponent when there is more character classes
        Character npc = new Character("An Evil NPC", new  WarriorRole());

        Combat combat = new Combat(player, npc);
        combat.start();

        scanner.close();
    }
}
