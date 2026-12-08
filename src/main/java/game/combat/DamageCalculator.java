package game.combat;

import game.model.DamageType;

public class DamageCalculator {
    private final RandomGenerator random;      // dependency injection lewat konstruktor
    private final double critChance;

    public DamageCalculator(RandomGenerator random, double critChance) {
        if (random == null) throw new IllegalArgumentException("random null");
        if (critChance < 0.0 || critChance > 1.0) throw new IllegalArgumentException("critChance di luar 0..1");
        this.random = random;
        this.critChance = critChance;
    }

    public int compute(int basePower, DamageType type) {
        if (basePower < 0) throw new IllegalArgumentException("basePower negatif");
        double dmg = elementalDamage(basePower, type);
        return (int) applyCritical(dmg);
    }

    private double elementalDamage(int power, DamageType type) { return power * type.multiplier(); }

    private double applyCritical(double dmg) { return random.nextDouble() < critChance ? dmg * 2 : dmg; }
}
