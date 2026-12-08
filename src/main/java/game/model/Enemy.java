package game.model;

public class Enemy extends AbstractCombatant {
    public Enemy(String name, int maxHp)            { super(name, maxHp, 0, 8); }
    public Enemy(String name, int maxHp, int power) { super(name, maxHp, 0, power); }
}
