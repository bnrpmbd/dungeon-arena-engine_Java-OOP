package game.model;

import game.loot.LootItem;
import game.loot.Rarity;

/** Dibuat di luar Hero, sehingga tetap ada ketika Hero tumbang (Aggregation). */
public class Weapon implements LootItem {
    private final String name;
    private final int power;
    private final int weight;
    private final Rarity rarity;

    public Weapon(String name, int power, int weight, Rarity rarity) {
        this.name = name; this.power = power; this.weight = weight; this.rarity = rarity;
    }

    public int power() { return power; }
    @Override public String name()   { return name; }
    @Override public int weight()    { return weight; }
    @Override public int value()     { return power * 2; }
    @Override public Rarity rarity() { return rarity; }
    @Override public String toString() { return name + "(power " + power + ")"; }
}
