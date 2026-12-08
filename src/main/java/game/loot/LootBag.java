package game.loot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class LootBag<T extends LootItem> implements Iterable<T> {   // bounded type
    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        if (item == null) throw new IllegalArgumentException("item null");
        items.add(item);
    }

    public int size() { return items.size(); }
    public List<T> toList() { return new ArrayList<>(items); }

    /** PECS (producer extends): sumber hanya dibaca. */
    public static int totalValue(Collection<? extends LootItem> source) {
        int sum = 0;
        for (LootItem i : source) sum += i.value();
        return sum;
    }

    /** PECS (consumer super): tujuan hanya ditulisi. */
    public void transferTo(Collection<? super T> destination) { destination.addAll(items); }

    /** Comparator<? super T> boleh Comparator<LootItem> untuk Bag<Weapon>. */
    public List<T> sortedCopy(Comparator<? super T> order) {
        List<T> copy = new ArrayList<>(items);
        copy.sort(order);
        return copy;
    }

    @Override public Iterator<T> iterator() { return items.iterator(); }
}
