package game.history;

import game.model.Combatant;

/** Mencatat HP sebelum damage sehingga undo akurat walau damage sempat terpotong di 0. */
public class DamageAction implements GameAction {
    private final Combatant target;
    private final int hpBefore;

    public DamageAction(Combatant target, int hpBefore) {
        this.target = target;
        this.hpBefore = hpBefore;
    }

    @Override public String describe() { return target.getName() + " (HP sebelumnya " + hpBefore + ")"; }

    @Override public void revert() {
        int missing = hpBefore - target.getHp();
        if (missing > 0) target.heal(missing);
    }
}
