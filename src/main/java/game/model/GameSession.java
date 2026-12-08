package game.model;

import game.combat.BattleLog;

import java.util.ArrayList;
import java.util.List;

public class GameSession {
    private final String sessionId;
    private final List<Hero> party = new ArrayList<>();       // Aggregation: Hero hidup mandiri
    private final List<Room> rooms = new ArrayList<>();       // Composition
    private final BattleLog log = new BattleLog(1000);        // Composition
    private TurnPhase phase = TurnPhase.PLAYER_INPUT;
    private int turnNumber = 1;

    public GameSession(String sessionId) { this.sessionId = sessionId; }

    public void addHero(Hero h) { party.add(h); }
    public void addRoom(Room r) { rooms.add(r); }
    public String getSessionId() { return sessionId; }
    public List<Hero> getParty() { return party; }
    public BattleLog getLog() { return log; }
    public TurnPhase getPhase() { return phase; }
    public int getTurnNumber() { return turnNumber; }

    /** Atribut terderivasi (/isOver). */
    public boolean isOver() {
        for (Hero h : party) if (h.isAlive()) return false;
        return true;
    }

    public void advancePhase() {
        switch (phase) {
            case PLAYER_INPUT:   phase = TurnPhase.RESOLVE_ACTION; break;
            case RESOLVE_ACTION: phase = TurnPhase.ENEMY_TURN;     break;
            case ENEMY_TURN:     phase = TurnPhase.END_TURN;       break;
            case END_TURN:       phase = TurnPhase.PLAYER_INPUT; turnNumber++; break;
            default: assert false : "Tipe fase tidak dikenal: " + phase;
        }
    }

    public static String describe(TurnPhase p) {
        switch (p) {
            case PLAYER_INPUT:   return "Giliran pemain";
            case RESOLVE_ACTION: return "Menyelesaikan aksi";
            case ENEMY_TURN:     return "Giliran musuh";
            case END_TURN:       return "Akhir turn";
            default: assert false : "Tipe fase tidak dikenal: " + p; return "?";
        }
    }
}
