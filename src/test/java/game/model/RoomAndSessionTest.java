package game.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomAndSessionTest {

    @Test
    void room_tileCountIsDerived() {
        Room room = new Room("R1", 3, 2);

        assertEquals(6, room.getTileCount());
    }

    @Test
    void room_destroy_removesTilesAndTraps_composition() {
        Room room = new Room("R1", 3, 2);
        room.addTrap(new Trap("Spike", 5));

        room.destroy();

        assertEquals(0, room.getTileCount());
        assertEquals(0, room.trapCount());
        assertNull(room.getTile(0, 0));
    }

    @Test
    void room_getTile_outOfBounds_throws() {
        Room room = new Room("R1", 3, 2);

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> room.getTile(0, 5));
    }

    @Test
    void session_cyclesPhases_andIncrementsTurn() {
        GameSession s = new GameSession("S");

        s.advancePhase(); s.advancePhase(); s.advancePhase();
        assertEquals(TurnPhase.END_TURN, s.getPhase());
        s.advancePhase();

        assertEquals(TurnPhase.PLAYER_INPUT, s.getPhase());
        assertEquals(2, s.getTurnNumber());
    }

    @Test
    void session_isOver_whenAllHeroesDead() {
        GameSession s = new GameSession("S");
        Hero h = new Hero("A", 10, 0);
        s.addHero(h);
        assertFalse(s.isOver());

        h.takeDamage(99, DamageType.PHYSICAL);

        assertTrue(s.isOver());
    }

    @Test
    void describe_coversEveryPhase() {
        for (TurnPhase p : TurnPhase.values()) {
            assertNotEquals("?", GameSession.describe(p));       // gagal jika ada fase yang terlupa
        }
    }
}
