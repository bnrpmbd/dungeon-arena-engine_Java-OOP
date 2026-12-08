package game.history;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ActionHistory implements Iterable<GameAction> {
    private final List<GameAction> actions = new ArrayList<>();

    public void push(GameAction a) { actions.add(a); }
    public int size() { return actions.size(); }

    /** Undo aksi terakhir: ListIterator dari akhir daftar. */
    public boolean undoLast() {
        ListIterator<GameAction> it = actions.listIterator(actions.size());
        if (!it.hasPrevious()) return false;
        GameAction last = it.previous();
        last.revert();
        it.remove();
        return true;
    }

    /** Penelusuran mundur untuk tampilan riwayat. */
    public List<String> describeBackward() {
        List<String> out = new ArrayList<>();
        ListIterator<GameAction> it = actions.listIterator(actions.size());
        while (it.hasPrevious()) {
            int idx = it.previousIndex();
            out.add("#" + idx + " " + it.previous().describe());
        }
        return out;
    }

    @Override public Iterator<GameAction> iterator() { return actions.iterator(); }
}
