package game.history;

import game.model.DamageType;
import game.model.Enemy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ActionHistoryTest {

    @Test
    void undoLast_restoresHpAndRemovesAction() {
        Enemy goblin = new Enemy("Goblin", 100);
        ActionHistory history = new ActionHistory();
        history.push(new DamageAction(goblin, goblin.getHp()));
        goblin.takeDamage(30, DamageType.PHYSICAL);

        boolean undone = history.undoLast();

        assertTrue(undone);
        assertEquals(100, goblin.getHp());
        assertEquals(0, history.size());
    }

    @Test
    void undoLast_onEmptyHistory_returnsFalse() {
        assertFalse(new ActionHistory().undoLast());
    }

    @Test
    void describeBackward_listsNewestFirst() {
        Enemy a = new Enemy("A", 10);
        Enemy b = new Enemy("B", 10);
        ActionHistory history = new ActionHistory();
        history.push(new DamageAction(a, 10));
        history.push(new DamageAction(b, 10));

        List<String> lines = history.describeBackward();

        assertTrue(lines.get(0).startsWith("#1 B"));
        assertTrue(lines.get(1).startsWith("#0 A"));
    }

    @Test
    void forwardIteration_followsInsertionOrder() {
        Enemy a = new Enemy("A", 10);
        Enemy b = new Enemy("B", 10);
        ActionHistory history = new ActionHistory();
        history.push(new DamageAction(a, 10));
        history.push(new DamageAction(b, 10));

        int n = 0;
        String first = null;
        for (GameAction act : history) { if (n++ == 0) first = act.describe(); }

        assertEquals(2, n);
        assertTrue(first.startsWith("A"));
    }
}
