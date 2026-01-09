import java.util.ArrayList;

public class Player {
    private int x;
    private int y;
    private int health;
    private int maxHealth;
    private int attack;
    private String name;
    private ArrayList<Item> inventory;
    
    public Player(String name, int startX, int startY) {
        this.name = name;
        this.x = startX;
        this.y = startY;
        this.health = 100;
        this.maxHealth = 100;
        this.attack = 10;
        this.inventory = new ArrayList<>();
    }
    
    public void move(int dx, int dy, Map map) {
        int newX = x + dx;
        int newY = y + dy;
        
        // Check if the new position is walkable
        char tile = map.getTile(newX, newY);
        if (tile != '#') {
            x = newX;
            y = newY;
        }
    }

    public void increaseAttack(int amount) {
        this.attack += amount;
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }
    
    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    public void addItem(Item item) {
        inventory.add(item);
        System.out.println("Picked up: " + item.getName());
    }
    
    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttack() { return attack; }
    public String getName() { return name; }
    public ArrayList<Item> getInventory() { return inventory; }
}