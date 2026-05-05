import java.util.Scanner;

public class Game {
    private String playerName;
    private String className;
    private int maxHealth;
    private int currentHealth;
    private int attack;
    private int defense;
    private Scanner scanner;

    public Game(String playerName, String className, int maxHealth, int attack, int defense, Scanner scanner) {
        this.playerName = playerName;
        this.className = className;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.attack = attack;
        this.defense = defense;
        this.scanner = scanner;
    }

    public void start() {
        boolean isAlive = true;
        int turn = 0;

        while (isAlive) {
            turn++;

            System.out.println("\n--- Turn " + turn + " ---");
            printHealthBar(currentHealth, maxHealth);

            System.out.println("\nWhat do you do?");
            System.out.println("1. Explore");
            System.out.println("2. Rest");
            System.out.println("3. Check Stats");
            System.out.println("4. Quit");
            System.out.print("Enter your choice (1-4): ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                int enemyDamage = (int)(Math.random() * 15) + 5;
                currentHealth -= enemyDamage;
                System.out.println("You encountered a monster! You took " + enemyDamage + " damage.");

                if (currentHealth <= 0) {
                    currentHealth = 0;
                    isAlive = false;
                }
            } else if (choice.equals("2")) {
                int recoveredHealth = (int)(maxHealth * 0.3);
                currentHealth += recoveredHealth;
                if (currentHealth > maxHealth) {
                    currentHealth = maxHealth;
                }
                System.out.println("You rest and recover " + recoveredHealth + " health.");
            } else if (choice.equals("3")) {
                System.out.println("\n--- Character Stats ---");
                System.out.println("Name: " + playerName);
                System.out.println("Class: " + className);
                System.out.println("Health: " + currentHealth + "/" + maxHealth);
                System.out.println("Attack: " + attack);
                System.out.println("Defense: " + defense);
                System.out.println("Turn: " + turn);
            } else if (choice.equals("4")) {
                System.out.println("Thanks for playing, " + playerName + "!");
                isAlive = false;
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }

        if (currentHealth <= 0) {
            System.out.println("\n--- GAME OVER ---");
            System.out.println("You have been defeated! Better luck next time, " + playerName + "!");
        }
    }

    static void printHealthBar(int currentHealth, int maxHealth) {
        int barLength = 20;
        int filledBars = (int)((double)currentHealth / maxHealth * barLength);

        System.out.print("Health: [");
        for (int i = 0; i < barLength; i++) {
            if (i < filledBars) {
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.println("] " + currentHealth + "/" + maxHealth);
    }
}