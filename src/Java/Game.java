import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Game {
    private String playerName;
    private String className;
    private int maxHealth;
    private int currentHealth;
    private int attack;
    private int defense;
    private Scanner scanner;

    private static final Logger LOGGER = Logger.getLogger(Game.class.getName());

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

            LOGGER.info("\n--- Turn " + turn + " ---");
            printHealthBar(currentHealth, maxHealth);

            LOGGER.info("\nWhat do you do?");
            LOGGER.info("1. Explore");
            LOGGER.info("2. Rest");
            LOGGER.info("3. Check Stats");
            LOGGER.info("4. Quit");
            LOGGER.info("Enter your choice (1-4): ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                int enemyDamage = (int)(Math.random() * 15) + 5;
                currentHealth -= enemyDamage;
                LOGGER.info("You encountered a monster! You took " + enemyDamage + " damage.");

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
                LOGGER.info("You rest and recover " + recoveredHealth + " health.");
            } else if (choice.equals("3")) {
                LOGGER.info("\n--- Character Stats ---");
                LOGGER.info("Name: " + playerName);
                LOGGER.info("Class: " + className);
                LOGGER.info("Health: " + currentHealth + "/" + maxHealth);
                LOGGER.info("Attack: " + attack);
                LOGGER.info("Defense: " + defense);
                LOGGER.info("Turn: " + turn);
            } else if (choice.equals("4")) {
                LOGGER.info("Thanks for playing, " + playerName + "!");
                isAlive = false;
            } else {
                LOGGER.info("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }

        if (currentHealth <= 0) {
            LOGGER.info("\n--- GAME OVER ---");
            LOGGER.info("You have been defeated! Better luck next time, " + playerName + "!");
        }
    }

    static void printHealthBar(int currentHealth, int maxHealth) {
        int barLength = 20;
        int filledBars = (int)((double)currentHealth / maxHealth * barLength);
        StringBuilder sb = new StringBuilder();
        sb.append("Health: [");
        for (int i = 0; i < barLength; i++) {
            if (i < filledBars) {
                sb.append("█");
            } else {
                sb.append("░");
            }
        }
        sb.append("] ").append(currentHealth).append("/").append(maxHealth);
        LOGGER.info(sb.toString());
    }
}