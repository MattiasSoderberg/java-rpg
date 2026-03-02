package salty.matte;

import java.util.Scanner;

public class Main {
    static void main() {
        System.out.println("JAVA RPG");
        Scanner scanner = new Scanner(System.in);

        String classChoice;

        do {
            System.out.println("Choose a class");
            classChoice = scanner.next();
        } while (!classChoice.equals("warrior"));
    }
}
