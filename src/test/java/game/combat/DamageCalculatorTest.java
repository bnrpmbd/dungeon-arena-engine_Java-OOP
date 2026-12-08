package game.combat;

import game.model.DamageType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DamageCalculatorTest {

    /** Test double (stub + spy): nilai acak tetap dan menghitung pemanggilan. */
    static class FixedRandom implements RandomGenerator {
        private final double value;
        int calls = 0;
        FixedRandom(double value) { this.value = value; }
        @Override public double nextDouble() { calls++; return value; }
    }

    @Test
    void criticalHit_doublesDamage_whenRandomBelowCritChance() {
        // Arrange
        FixedRandom rng = new FixedRandom(0.05);                 // 0.05 < 0.2 -> crit
        DamageCalculator calc = new DamageCalculator(rng, 0.2);

        // Act
        int dmg = calc.compute(20, DamageType.FIRE);             // 20 * 1.5 * 2

        // Assert
        assertEquals(60, dmg);
        assertEquals(1, rng.calls);                              // refactoring tidak boleh memanggil dua kali
    }

    @Test
    void normalHit_noCrit_whenRandomAboveCritChance() {
        RandomGenerator rng = () -> 0.9;                         // lambda sebagai stub
        DamageCalculator calc = new DamageCalculator(rng, 0.2);

        int dmg = calc.compute(20, DamageType.PHYSICAL);

        assertEquals(20, dmg);
    }

    @Test
    void compute_rejectsNegativePower() {
        DamageCalculator calc = new DamageCalculator(() -> 0.9, 0.2);

        assertThrows(IllegalArgumentException.class, () -> calc.compute(-1, DamageType.FIRE));
    }

    @Test
    void constructor_rejectsCritChanceOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new DamageCalculator(() -> 0.5, 1.5));
    }
}
