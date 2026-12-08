package game.history;

public interface GameAction {
    String describe();
    void revert();
}
