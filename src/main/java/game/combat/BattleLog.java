package game.combat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Riwayat pertempuran berbatas; entri terlama dibuang bila melebihi limit. */
public class BattleLog implements CombatLogger {
    private final int limit;
    private final List<String> entries = new ArrayList<>();

    public BattleLog(int limit) {
        if (limit <= 0) throw new IllegalArgumentException("limit harus > 0");
        this.limit = limit;
    }

    public void record(String entry) {
        entries.add(entry);
        if (entries.size() > limit) entries.remove(0);
    }

    @Override public void log(String message) { record(message); }

    public List<String> entries() { return Collections.unmodifiableList(new ArrayList<>(entries)); }
    public int size() { return entries.size(); }
}
