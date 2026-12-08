package game.exception;

/** Checked exception untuk kegagalan memuat konfigurasi level. */
public class LevelLoadException extends Exception {
    private static final long serialVersionUID = 1L;
    public LevelLoadException(String message) { super(message); }
    public LevelLoadException(String message, Throwable cause) { super(message, cause); }
}
