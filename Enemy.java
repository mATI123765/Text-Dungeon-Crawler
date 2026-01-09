public class Enemy {
    private String name;
    private int x;
    private int y;
    private int health;
    private int attack;
    
    public Enemy(String name, int x, int y, int health, int attack) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.health = health;
        this.attack = attack;
    }
    
    public void moveTowards(Player player, Map map) {
        // Simple AI: move towards player
        int dx = Integer.compare(player.getX(), x);
        int dy = Integer.compare(player.getY(), y);
        
        // Try to move (randomly choose horizontal or vertical)
        if (Math.random() > 0.5) {
            tryMove(dx, 0, map);
        } else {
            tryMove(0, dy, map);
        }
    }
    
    private void tryMove(int dx, int dy, Map map) {
        int newX = x + dx;
        int newY = y + dy;
        
        char tile = map.getTile(newX, newY);
        if (tile == '.' || tile == '@') {
            x = newX;
            y = newY;
        }
    }
    
    public void takeDamage(int damage) {
        health -= damage;
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    public boolean isAt(int checkX, int checkY) {
        return this.x == checkX && this.y == checkY;
    }

    public char getSymbol() {
        return name.charAt(0);
    }

    // Getters
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getHealth() { return health; }
    public int getAttack() { return attack; }
}
