public class Item {
    private String name;
    private String type; // type of item, health, weapon
    private int value;

    public Item(String name, String type, int value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    public void use(Player player) {
        switch (type) {
            case "health" -> {
                player.heal(value);
                System.out.println("Healed for " + value + " HP!");
            }
            case "weapon" -> {
                player.increaseAttack(value);
                System.out.println("Equipped " + name + "!!!" + "Damage increased by " + value);
            }
        }
    }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getValue() { return value; }
}


