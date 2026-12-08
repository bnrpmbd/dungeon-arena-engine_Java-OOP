package game.loot;

import game.model.Weapon;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LootTest {

    private List<Item> sample() {
        return new ArrayList<>(List.of(
            new Item("Iron Sword", 5, Rarity.COMMON),
            new Item("Fire Staff", 3, Rarity.EPIC),
            new Item("Elixir", 1, Rarity.EPIC),
            new Item("Excalibur", 8, Rarity.LEGENDARY)));
    }

    private List<String> names(List<Item> items) {
        List<String> out = new ArrayList<>();
        for (Item i : items) out.add(i.name());
        return out;
    }

    @Test
    void defaultOrder_sortsByRarityThenWeightThenName() {
        List<Item> items = sample();
        items.add(new Item("Amulet", 3, Rarity.EPIC));           // weight sama dengan Fire Staff -> nama

        items.sort(ItemOrder.DEFAULT);

        assertEquals(List.of("Excalibur", "Elixir", "Amulet", "Fire Staff", "Iron Sword"), names(items));
    }

    @Test
    void naturalOrder_comparable_highestRarityFirst() {
        List<Item> items = sample();

        Collections.sort(items);

        assertEquals("Excalibur", items.get(0).name());
        assertEquals("Iron Sword", items.get(3).name());
    }

    @Test
    void chain_varargs_appliesComparatorsInOrder() {
        List<Item> items = sample();

        items.sort(ItemOrder.<Item>chain(
            Comparator.comparingInt(Item::value).reversed(),
            Comparator.comparing(Item::name)));

        assertEquals(List.of("Excalibur", "Elixir", "Fire Staff", "Iron Sword").size(), items.size());
        assertEquals("Excalibur", items.get(0).name());          // value 40 tertinggi
        assertEquals("Iron Sword", items.get(3).name());         // value 10 terendah
    }

    @Test
    void totalValue_acceptsAnySubtypeList_extendsWildcard() {
        List<Weapon> weapons = List.of(new Weapon("A", 30, 5, Rarity.COMMON));   // value 60
        List<Item> items = List.of(new Item("B", 1, 15, Rarity.RARE));

        assertEquals(60, LootBag.totalValue(weapons));
        assertEquals(15, LootBag.totalValue(items));
    }

    @Test
    void transferTo_acceptsSupertypeCollection_superWildcard() {
        LootBag<Weapon> bag = new LootBag<>();
        bag.add(new Weapon("A", 30, 5, Rarity.COMMON));
        List<LootItem> chest = new ArrayList<>();

        bag.transferTo(chest);

        assertEquals(1, chest.size());
    }

    @Test
    void sortedCopy_acceptsComparatorOfSupertype_andLeavesBagUntouched() {
        LootBag<Weapon> bag = new LootBag<>();
        bag.add(new Weapon("Heavy", 10, 9, Rarity.COMMON));
        bag.add(new Weapon("Light", 10, 1, Rarity.COMMON));
        Comparator<LootItem> byWeight = Comparator.comparingInt(LootItem::weight);

        List<Weapon> sorted = bag.sortedCopy(byWeight);

        assertEquals("Light", sorted.get(0).name());
        assertEquals("Heavy", bag.toList().get(0).name());
    }

    @Test
    void iterator_removeWhileLooping_isSafe() {
        LootBag<Item> bag = new LootBag<>();
        for (Item i : sample()) bag.add(i);

        Iterator<Item> it = bag.iterator();
        while (it.hasNext()) if (it.next().rarity() == Rarity.EPIC) it.remove();

        assertEquals(2, bag.size());
    }

    @Test
    void add_rejectsNull() {
        LootBag<Item> bag = new LootBag<>();

        assertThrows(IllegalArgumentException.class, () -> bag.add(null));
    }
}
