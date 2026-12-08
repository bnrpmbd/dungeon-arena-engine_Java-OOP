package game.io;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Scanner;

public final class InputReader {
    private InputReader() { }

    /** Membaca pilihan 1..max; mengulang sampai valid. */
    public static int readChoice(Scanner in, int max, PrintStream out) {
        while (true) {
            try {
                out.print("Pilih skill (1-" + max + "): ");
                int c = in.nextInt();
                if (c < 1 || c > max) throw new IllegalArgumentException("Di luar rentang 1-" + max);
                return c;
            } catch (InputMismatchException e) {
                out.println("Masukkan angka, bukan teks.");
                in.nextLine();                       // buang input salah agar tidak loop tak hingga
            } catch (IllegalArgumentException e) {
                out.println(e.getMessage());
            }
        }
    }
}
