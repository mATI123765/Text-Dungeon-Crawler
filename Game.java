import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private Player player;
    private Map map;
    private Scanner scanner;
    private boolean running;
    private ArrayList<Enemy> enemies;

    public Game() {
        scanner = new Scanner(System.in);
        map = new Map(20, 10);
        player = new Player("Manolete", 1, 1);
        running = true;

        enemies = new ArrayList<>();
        enemies.add(new Enemy("FolagorCalvo", 5, 5, 35, 10));
        enemies.add(new Enemy("LeHuevo", 10, 3, 25, 15));
        enemies.add(new Enemy("Rayquaza", 15, 7, 40, 22));

        map.placeItem(3, 2, new Item("Health Potion", "health", 30));
        map.placeItem(12, 4, new Item("Sharp Salchichon", "weapon", 11));
        map.placeItem(8, 4, new Item("Life Elixir", "health", 50));
        map.setTile(18, 8, 'X');
    }   
    private void checkCombat() {
        for (Enemy enemy : enemies) {
            if (enemy.isAt(player.getX(), player.getY()) && enemy.isAlive()) {
                combat(enemy);
            }
        }
    }

    private void combat(Enemy enemy) {
        System.out.println("\n COMBAT with " + enemy.getName() + "!");

        // Player attacks first
        System.out.println("You deal " + player.getAttack() + " damage!");
        enemy.takeDamage(player.getAttack());

        if (enemy.isAlive()) {
            // Enemy attacks back
            System.out.println(enemy.getName() + " deals " + enemy.getAttack() + " damage!");
            player.takeDamage(enemy.getAttack());
        } else {
            System.out.println("You defeated the " + enemy.getName() + "!");
        }

        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    } 
    
    public void run() {
        System.out.println("=== DUNGEON CRAWLER ===");
        System.out.println("Commands: W/A/S/D to move, U to use item, I for inventory, Q to quit");
        System.out.println("# are walls, ? are items you can pick up, letters (F,L,R) are enemies that will chase you");
        System.out.println();
        
        while (running && player.isAlive()) {
            // 1. Display the game state
            render();
            
            // 2. Get player input
            String input = getInput();
            
            // 3. Process the input
            processInput(input);
            
            // 4. Update game state (enemies move, etc.)
            update();
        }
        
        gameOver();
    }
    private int countAliveEnemies() {
        int count = 0;
        for (Enemy e : enemies) {
            if (e.isAlive()) count++;
        }
        return count;
    }
    private void render() {
        // Clear screen (prints empty lines)
        System.out.println("\n".repeat(2));
        
        // Show stats
        System.out.printf("HP: %d/%d | Items: %d%n", 
            player.getHealth(), 
            player.getMaxHealth(),
            player.getInventory().size());
            countAliveEnemies();

        System.out.println("-".repeat(map.getWidth()));
        // Prints grid and enemies
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                if (x == player.getX() && y == player.getY()) {
                    System.out.print('@');
                } else if (getEnemyAt(x, y) != null) {
                    System.out.print(getEnemyAt(x, y).getSymbol());
                } else {
                    System.out.print(map.getTile(x, y));
                }
            }
            System.out.println();
        } 

        System.out.println("-".repeat(map.getWidth()));
    }

    private Enemy getEnemyAt(int x, int y) {
        for (Enemy enemy : enemies) {
            if (enemy.isAt(x, y) && enemy.isAlive()) {
                return enemy;
            }
        }
        return null;
    }
    
    private String getInput() {
        System.out.print("> ");
        return scanner.nextLine().trim().toUpperCase();
    }
    
    private void processInput(String input) {
        switch (input) {
            case "W" -> player.move(0, -1, map);  // Up
            case "S" -> player.move(0, 1, map);   // Down
            case "A" -> player.move(-1, 0, map);  // Left
            case "D" -> player.move(1, 0, map);   // Right
            case "Q" -> running = false;
            case "I" -> showInventory();
            case "U" -> useItem();
            default -> System.out.println("Unknown command. Use W/A/S/D to move, I for inventory, U use item, Q quit");
        }
    }
    
    private void update() {
        // Check what's on the player's tile
        char currentTile = map.getTile(player.getX(), player.getY());
        
        // checks for items in the current tile coordinates of the player
        if (currentTile == '?') {
            Item item = map.pickupItem(player.getX(), player.getY());
            if (item != null) {
                player.addItem(item);
            }
        }

        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.moveTowards(player, map);
            }
        }

        checkCombat();

        if (currentTile == 'X') {
            System.out.println("You found the exit! YOU WIN!");
            running = false;
        }
    }
    
    private void showInventory() {
        System.out.println("=== INVENTORY ===");
        if (player.getInventory().isEmpty()) {
            System.out.println("Empty");
        } else {
            for (Item item : player.getInventory()) {
                System.out.println("- " + item.getName());
            }
        }
    }

    private void useItem() {
        if (player.getInventory().isEmpty()) {
            System.out.println("No items to use, you're broke bro!");
            return;
        }

        System.out.println("=== USE ITEM ===");
        ArrayList<Item> inv = player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            System.out.println((i + 1) + " . " + inv.get(i).getName());
        }
        System.out.print("Choose item number (0 to cancel): ");

        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice > 0 && choice <= inv.size()) {
                Item item = inv.remove(choice - 1);
                item.use(player);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid choice bro. Choose correctly");
        }
    }
    
    private void gameOver() {
        if (!player.isAlive()) {
            System.out.println("YOU DIED. Game Over.");
        }
        System.out.println("Thanks for playing!");
    }
}
