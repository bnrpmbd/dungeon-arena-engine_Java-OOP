package game.io;

import game.exception.LevelLoadException;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class IoTest {

    @Test
    void readChoice_retriesOnTextAndOutOfRange_thenReturnsValid() {
        Scanner in = new Scanner("abc\n9\n2\n");
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        int choice = InputReader.readChoice(in, 3, new PrintStream(buffer));

        assertEquals(2, choice);
        String out = buffer.toString();
        assertTrue(out.contains("Masukkan angka"));
        assertTrue(out.contains("Di luar rentang"));
    }

    @Test
    void loadLevel_readsValidFile() throws Exception {
        Path f = Files.createTempFile("level", ".txt");
        Files.writeString(f, "Crypt,3\n");

        LevelConfig cfg = LevelLoader.loadLevel(f.toString());

        assertEquals("Crypt", cfg.name());
        assertEquals(3, cfg.enemyCount());
        Files.delete(f);
    }

    @Test
    void loadLevel_missingFile_wrapsFileNotFound() {
        LevelLoadException ex = assertThrows(LevelLoadException.class,
            () -> LevelLoader.loadLevel("/tidak/ada/level.txt"));

        assertTrue(ex.getCause() instanceof FileNotFoundException);
    }

    @Test
    void loadLevel_corruptContent_throwsLevelLoadException() throws Exception {
        Path f = Files.createTempFile("level", ".txt");
        Files.writeString(f, "Crypt,banyak\n");

        assertThrows(LevelLoadException.class, () -> LevelLoader.loadLevel(f.toString()));
        Files.delete(f);
    }

    @Test
    void loadLevel_emptyFile_throwsLevelLoadException() throws Exception {
        Path f = Files.createTempFile("level", ".txt");

        assertThrows(LevelLoadException.class, () -> LevelLoader.loadLevel(f.toString()));
        Files.delete(f);
    }
}
