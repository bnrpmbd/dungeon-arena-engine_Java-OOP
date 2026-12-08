package game.model;

public class PoisonEffect implements StatusEffect {
    private int turnsLeft;
    private final int damagePerTurn;

    public PoisonEffect(int turns, int damagePerTurn) {
        if (turns <= 0 || damagePerTurn < 0) {
            throw new IllegalArgumentException("turns harus > 0 dan damagePerTurn >= 0");
        }
        this.turnsLeft = turns;
        this.damagePerTurn = damagePerTurn;
    }

    @Override public String name() { return "Poison"; }

    @Override public void onTick(Combatant owner) {
        owner.takeDamage(damagePerTurn, DamageType.PHYSICAL);
        turnsLeft--;
    }

    @Override public boolean isExpired() { return turnsLeft <= 0; }
}
