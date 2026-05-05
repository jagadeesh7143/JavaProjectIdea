import java.util.Scanner;

public class WelcomeNote {
    public static void main(String[] args) {
        // Print the game title and description
        System.out.println("Welcome to Adventure Quest!");
        System.out.println("Embark on an epic journey through mysterious lands, solve puzzles, and defeat enemies to become the ultimate hero.");

        // Ask for the player's name
        System.out.print("Please enter your name: ");

        Scanner scanner = new Scanner(System.in);
        String playerName = scanner.nextLine();

        // Print a personalized greeting
        System.out.println("Hello, " + playerName + "! Let the adventure begin!");

        // Character creation screen
        System.out.println("\n--- Character Creation ---");
        System.out.println("Choose your class:");
        System.out.println("1. Warrior (High health and defense)");
        System.out.println("2. Mage (High attack, low health)");
        System.out.println("3. Rogue (Balanced attack and health)");
        System.out.print("Enter the number of your choice: ");

        int classChoice = -1;
        while (classChoice < 1 || classChoice > 3) {
            if (scanner.hasNextInt()) {
                classChoice = scanner.nextInt();
                if (classChoice < 1 || classChoice > 3) {
                    System.out.print("Invalid choice. Please enter 1, 2, or 3: ");
                }
            } else {
                System.out.print("Invalid input. Please enter a number (1, 2, or 3): ");
                scanner.next(); // Consume invalid input
            }
        }

        // Initialize stats
        int health = 0;
        int attack = 0;
        int defense = 0;
        String className = "";

        // Set stats based on choice using if/else chain
        if (classChoice == 1) {
            className = "Warrior";
            health = 100;
            attack = 15;
            defense = 20;
        } else if (classChoice == 2) {
            className = "Mage";
            health = 70;
            attack = 25;
            defense = 10;
        } else if (classChoice == 3) {
            className = "Rogue";
            health = 80;
            attack = 20;
            defense = 15;
        }

        // Print character summary
        System.out.println("\nCharacter Summary:");
        System.out.println("Name: " + playerName);
        System.out.println("Class: " + className);
        System.out.println("Health: " + health);
        System.out.println("Attack: " + attack);
        System.out.println("Defense: " + defense);
        System.out.println("Good luck on your adventure!");

        // Close the scanner
        scanner.close();
    }
}