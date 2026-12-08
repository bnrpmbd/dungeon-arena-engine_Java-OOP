package game.model;

/** Enum pengganti magic string tipe damage. */
public enum DamageType {
    PHYSICAL(1.0), FIRE(1.5), ICE(1.2), LIGHTNING(1.8);

    private final double baseMultiplier;

    DamageType(double baseMultiplier) { this.baseMultiplier = baseMultiplier; }

    public double multiplier() { return baseMultiplier; }
}
