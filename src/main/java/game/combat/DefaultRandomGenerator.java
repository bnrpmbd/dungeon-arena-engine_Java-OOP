package game.combat;

import java.util.Random;

public class DefaultRandomGenerator implements RandomGenerator {
    private final Random random;
    public DefaultRandomGenerator(long seed) { this.random = new Random(seed); }
    @Override public double nextDouble() { return random.nextDouble(); }
}
