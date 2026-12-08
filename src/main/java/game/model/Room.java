package game.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Composition: Tile dan Trap dibuat serta dimiliki Room dan ikut musnah bersamanya. */
public class Room {
    private final String id;
    private final Tile[][] tiles;                 // array objek: berisi referensi, bisa null
    private final List<Trap> traps = new ArrayList<>();

    public Room(String id, int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("ukuran room harus > 0");
        this.id = id;
        this.tiles = new Tile[height][width];
        for (int y = 0; y < height; y++)
            for (int x = 0; x < width; x++) tiles[y][x] = new Tile(x, y);
    }

    public String getId() { return id; }

    /** Atribut terderivasi (/tileCount): dihitung, bukan disimpan. */
    public int getTileCount() {
        int n = 0;
        for (Tile[] row : tiles) for (Tile t : row) if (t != null) n++;
        return n;
    }

    public Tile getTile(int x, int y) { return tiles[y][x]; }   // indeks salah -> ArrayIndexOutOfBounds

    public void addTrap(Trap t) { traps.add(t); }
    public int trapCount()      { return traps.size(); }

    public void destroy() {
        traps.clear();
        for (Tile[] row : tiles) Arrays.fill(row, null);
    }
}
