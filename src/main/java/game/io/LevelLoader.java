package game.io;

import game.exception.LevelLoadException;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public final class LevelLoader {
    private LevelLoader() { }

    public static LevelConfig loadLevel(String path) throws LevelLoadException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(path));
            String line = reader.readLine();
            if (line == null) throw new LevelLoadException("Level kosong: " + path);
            return LevelConfig.parse(line);
        } catch (FileNotFoundException e) {
            throw new LevelLoadException("Berkas level tidak ada: " + path, e);   // wrap + rethrow
        } catch (IOException | IllegalArgumentException e) {                        // multi-catch
            throw new LevelLoadException("Level rusak: " + path, e);
        } finally {
            if (reader != null) {
                try { reader.close(); } catch (IOException ignored) { }             // selalu dijalankan
            }
        }
    }
}
