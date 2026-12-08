package game.loot;

/** Urutan bawaan (Comparable): rarity tertinggi lebih dulu. */
public class Item implements LootItem, Comparable<Item> {
    private final String name;
    private final int weight;
    private final int value;
    private final Rarity rarity;

    public Item(String name, int weight, int value, Rarity rarity) {
        if (name == null || rarity == null) throw new IllegalArgumentException("name/rarity null");
        this.name = name; this.weight = weight; this.value = value; this.rarity = rarity;
    }

    public Item(String name, int weight, Rarity rarity) {
        this(name, weight, 10 * (rarity.ordinal() + 1), rarity);
    }

    @Override public String name()   { return name; }
    @Override public int weight()    { return weight; }
    @Override public int value()     { return value; }
    @Override public Rarity rarity() { return rarity; }

    @Override public int compareTo(Item other) { return other.rarity.compareTo(this.rarity); }

    @Override public String toString() { return name + "[" + rarity + ", w=" + weight + "]"; }
}
