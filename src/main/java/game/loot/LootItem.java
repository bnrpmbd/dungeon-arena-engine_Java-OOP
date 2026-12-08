package game.loot;

public interface LootItem {
    String name();
    int weight();
    int value();
    Rarity rarity();
}
