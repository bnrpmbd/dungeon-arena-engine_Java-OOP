package game.model;

/** Efek status berdurasi (poison, burn, dst.). */
public interface StatusEffect {
    String name();
    void onTick(Combatant owner);
    boolean isExpired();
}
