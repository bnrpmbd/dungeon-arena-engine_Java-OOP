package game.model;

/**
 * Perbaikan LSP: dummy kebal status lewat kontrak eksplisit (canReceiveStatus = false),
 * bukan dengan melempar UnsupportedOperationException. takeDamage diwarisi apa adanya.
 */
public class TrainingDummy extends AbstractCombatant {
    public TrainingDummy(String name, int maxHp) { super(name, maxHp, 0, 0); }

    @Override public boolean canReceiveStatus() { return false; }
}
