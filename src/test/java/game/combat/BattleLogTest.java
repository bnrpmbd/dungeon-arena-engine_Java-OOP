package game.combat;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BattleLogTest {

    @Test
    void record_keepsOrder_andDropsOldestBeyondLimit() {
        BattleLog log = new BattleLog(3);                        // hanya lewat API publik

        log.record("a"); log.record("b"); log.record("c"); log.record("d");

        assertEquals(List.of("b", "c", "d"), log.entries());
    }

    @Test
    void entries_isReadOnlySnapshot() {
        BattleLog log = new BattleLog(3);
        log.record("a");

        assertThrows(UnsupportedOperationException.class, () -> log.entries().add("hack"));
    }
}
