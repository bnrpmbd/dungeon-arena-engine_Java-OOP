package game.loot;

import java.util.Comparator;

public final class ItemOrder {
    private ItemOrder() { }

    /** rarity (turun) lalu weight (naik) lalu name (A-Z). */
    public static final Comparator<Item> DEFAULT =
        Comparator.comparing(Item::rarity, Comparator.reverseOrder())
                  .thenComparingInt(Item::weight)
                  .thenComparing(Item::name);

    /** Varargs: gabungkan sejumlah Comparator secara berurutan. */
    @SafeVarargs
    public static <T> Comparator<T> chain(Comparator<? super T>... comparators) {
        return (a, b) -> {
            for (Comparator<? super T> c : comparators) {
                int r = c.compare(a, b);
                if (r != 0) return r;
            }
            return 0;
        };
    }
}
