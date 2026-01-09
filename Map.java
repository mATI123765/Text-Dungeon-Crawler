import java.util.ArrayList;
import java.util.HashMap;

public class Map {
    private char grid[][];
    private int width;
    private int height;
    private ArrayList<Item> items;
    private HashMap<String, Item> itemPositions;    

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.items = new ArrayList<>();
        this.itemPositions = new HashMap<>();
        grid = new char[height][width];
        generateDungeon();
    }

    public void placeItem(int x, int y, Item item) {
        String key = x + "," + y;
        itemPositions.put(key, item);
        grid[y][x] = '?';
    }

    public Item pickupItem(int x, int y) {
        String key = x + "," + y;
        Item item = itemPositions.remove(key);
        if (item != null) {
            grid[y][x] = '.'; // clears the tile
        }
        return item;
    }

    private void generateDungeon() {
        // Simple dungeon generation logic (for demonstration purposes)
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (Math.random() < 0.2) {
                    grid[y][x] = '#'; // Wall
                } else {
                    grid[y][x] = '.'; // Floor
                }
            }
        }
        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {
                grid[y][x] = '.';
            }
        }
    }
    public char getTile(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return '#';
        }
        return grid[y][x];
    }
    public void setTile(int x, int y, char tile) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            grid[y][x] = tile;
        }
    }
    public void display(Player player) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x == player.getX() && y == player.getY()) {
                    System.out.print('@'); 
                } else {
                    System.out.print(grid[y][x]); 
                }
            }
        System.out.println();
        }
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}