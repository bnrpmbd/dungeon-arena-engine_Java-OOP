package game.exception;

/** Checked exception: pemanggil WAJIB menangani (mana kurang adalah kondisi wajar dalam game). */
public class InsufficientManaException extends Exception {
    private static final long serialVersionUID = 1L;
    private final int required;
    private final int available;

    public InsufficientManaException(int required, int available) {
        super("Mana kurang: butuh " + required + ", punya " + available);
        this.required = required;
        this.available = available;
    }

    public int getRequired()  { return required; }
    public int getAvailable() { return available; }
}
