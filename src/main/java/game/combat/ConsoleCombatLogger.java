package game.combat;

public class ConsoleCombatLogger implements CombatLogger {
    @Override public void log(String message) { System.out.println("[LOG] " + message); }
}
