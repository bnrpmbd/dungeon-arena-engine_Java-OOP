package game.io;

public record LevelConfig(String name, int enemyCount) {
    /** Format baris: nama,jumlahMusuh. Melempar IllegalArgumentException (termasuk NumberFormatException) jika salah. */
    public static LevelConfig parse(String line) {
        String[] parts = line.split(",");
        if (parts.length != 2) throw new IllegalArgumentException("format harus nama,jumlah");
        int n = Integer.parseInt(parts[1].trim());
        if (n < 0) throw new IllegalArgumentException("jumlah musuh negatif");
        return new LevelConfig(parts[0].trim(), n);
    }
}
