package salty.matte;

import salty.matte.character.Character;
import salty.matte.character.Warrior;

import java.util.Scanner;

public class JavaRpg {
    static void main() {
        System.out.println("JAVA RPG");
        Scanner scanner = new Scanner(System.in);

        String classChoice;

        do {
            System.out.println("Choose a class");
            classChoice = scanner.next();
        } while (!classChoice.equals("warrior"));

        System.out.println("Enter a name for your character");
        String name = scanner.next().isEmpty() ? scanner.next() : "Player";

        Character player = new Warrior(name);

        // Create NPC make user able to choose opponent when there is more character classes
        Character npc = new Warrior("An Evil NPC");
    }
}
