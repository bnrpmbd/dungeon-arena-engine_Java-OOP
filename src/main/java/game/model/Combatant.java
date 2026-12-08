package game.model;

import game.exception.InsufficientManaException;

/** Kontrak semua unit tempur. Semua subtipe WAJIB memenuhi kontrak ini (LSP). */
public interface Combatant {
    String getName();
    int getHp();
    int getMaxHp();
    int getMana();
    int getPower();
    boolean isAlive();

    /** Kontrak eksplisit: apakah unit ini dapat terkena status effect. */
    boolean canReceiveStatus();

    /** Selalu aman dipanggil; unit yang kebal status mengabaikannya (no-op), tidak melempar. */
    void addStatus(StatusEffect effect);

    /** HP berkurang sebesar dmg, tidak pernah di bawah 0. dmg negatif ditolak. */
    void takeDamage(int dmg, DamageType type);

    void heal(int amount);
    void spendMana(int cost) throws InsufficientManaException;

    /** Memproses semua status aktif dan membuang yang kadaluwarsa (aman dengan Iterator). */
    void tickStatuses();

    int activeStatusCount();
}
