package game.model;

public class Trap {
    private final String name;
    private final int damage;
    public Trap(String name, int damage) { this.name = name; this.damage = damage; }
    public String name() { return name; }
    public int damage()  { return damage; }
}
