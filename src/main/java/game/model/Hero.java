package game.model;

import game.combat.DamageCalculator;

public class Hero extends AbstractCombatant {
    private Weapon equipped;                                 // Aggregation 0..1

    public Hero(String name, int maxHp, int mana) { this(name, maxHp, mana, 20); }

    public Hero(String name, int maxHp, int mana, int power) { super(name, maxHp, mana, power); }

    public void equip(Weapon w)  { this.equipped = w; }
    public Weapon unequip()      { Weapon old = equipped; equipped = null; return old; }
    public Weapon getEquipped()  { return equipped; }

    /** Dependency: DamageCalculator hanya menjadi parameter metode, tidak disimpan. */
    public int attack(Combatant target, DamageCalculator calc) {
        int base = getPower() + (equipped == null ? 0 : equipped.power());
        int dmg = calc.compute(base, DamageType.PHYSICAL);
        target.takeDamage(dmg, DamageType.PHYSICAL);
        return dmg;
    }
}
