package game.combat;

/** Abstraksi sumber acak agar bisa diinjeksi dan di-mock saat pengujian. */
@FunctionalInterface
public interface RandomGenerator {
    /** @return nilai 0.0 (inklusif) sampai 1.0 (eksklusif) */
    double nextDouble();
}
