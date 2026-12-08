# Dungeon & Arena Tactical Engine

Proyek Java terpadu untuk Tugas Besar Pemrograman Berorientasi Objek (PBO): relasi kelas (Association, Aggregation, Composition, Dependency), abstraksi & prinsip SOLID (OCP/LSP), koleksi & generics (`Array` vs `ArrayList`, wildcard PECS, `Iterator`/`ListIterator`, `Comparable` & `Comparator`), `Enum` + Custom Annotation + Reflection API, penanganan Exception & Assertions (`-ea`/`-da`), serta unit testing JUnit 5 berpola Arrange-Act-Assert (3A).

## Struktur

```
dungeon-arena-engine/
  pom.xml                      (Konfigurasi Maven, JUnit 5, & Surefire dengan assertion aktif)
  README.md                    (Panduan kompilasi, eksekusi, dan pengujian proyek)
  docs/
    class-diagram.mmd          (Diagram kelas Mermaid, render via https://mermaid.live)
    class-diagram.png          (Gambar diagram kelas UML)
  src/main/java/game
    model/      Combatant, AbstractCombatant, Hero, Enemy, TrainingDummy, Weapon, Room, Tile, Trap,
                GameSession, DamageType, TurnPhase, StatusEffect, PoisonEffect
    combat/     BattleEngine, DamageCalculator, RandomGenerator, CombatLogger, BattleLog
    skill/      Skill, AbstractSkill, SlashSkill, FireballSkill, PoisonArrowSkill, @SkillRule, SkillRuleReader
    loot/       LootItem, Item, Rarity, LootBag<T extends LootItem>, ItemOrder
    history/    GameAction, DamageAction, ActionHistory (Iterator / ListIterator)
    exception/  InsufficientManaException, LevelLoadException
    io/         LevelLoader, LevelConfig, InputReader
    Main.java   demo skenario
  src/test/java/game   52 unit test (pola Arrange-Act-Assert)
```

## 1. Menjalankan Demo Program Utama (`game.Main`) Tanpa Maven (Cukup JDK 17+)

### A. Windows Command Prompt (`cmd.exe`)

Gunakan jalur relatif dengan garis miring (`/`) per paket agar `javac` tidak terkendala spasi pada nama direktori maupun karakter escape backslash (`\`) pada `@argfile`:

```cmd
if not exist out mkdir out
javac -d out src/main/java/game/*.java src/main/java/game/combat/*.java src/main/java/game/exception/*.java src/main/java/game/history/*.java src/main/java/game/io/*.java src/main/java/game/loot/*.java src/main/java/game/model/*.java src/main/java/game/skill/*.java
java -ea -cp out game.Main      # assertion AKTIF (pengembangan & pengujian)
java -da -cp out game.Main      # assertion NONAKTIF (produksi)
```

### B. Windows PowerShell

```powershell
mkdir -Force out
javac -d out (Get-ChildItem -Recurse src\main -Filter *.java).FullName
java -ea -cp out game.Main
```

### C. Linux / macOS (Bash)

```bash
mkdir -p out
javac -d out $(find src/main -name "*.java")
java -ea -cp out game.Main
```

---

## 2. Instalasi Apache Maven & Menjalankan Seluruh Unit Test (`mvn test`)

Apache Maven tidak tersedia di katalog `winget` dan didistribusikan sebagai arsip biner portabel. Ikuti langkah berikut dari **Windows Command Prompt (`cmd.exe`)** untuk memasang Maven dari awal dan menjalankan 52 unit test JUnit 5:

### Langkah 1: Unduh dan Ekstrak Apache Maven ke `C:\maven`

```cmd
mkdir C:\maven 2>nul
curl -fL -o "%TEMP%\maven.zip" https://dlcdn.apache.org/maven/maven-3/3.9.16/binaries/apache-maven-3.9.16-bin.zip
powershell -NoProfile -Command "Expand-Archive -Force '%TEMP%\maven.zip' 'C:\maven'"
```

*(Catatan: Jika versi `3.9.16` tidak lagi tersedia di mirror Apache, unduh arsip **Binary zip archive** terbaru dari https://maven.apache.org/download.cgi dan ekstrak ke `C:\maven`).*

### Langkah 2: Daftarkan Maven ke `PATH` dan Verifikasi Instalasi

```cmd
set "PATH=C:\maven\apache-maven-3.9.16\bin;%PATH%"
powershell -NoProfile -Command "$p=[Environment]::GetEnvironmentVariable('Path','User'); if($p -notlike '*C:\mavenpache-maven-3.9.16in*'){[Environment]::SetEnvironmentVariable('Path', $p + ';C:\mavenpache-maven-3.9.16in', 'User')}"
mvn -v
```

Pastikan output menampilkan versi `Apache Maven 3.9.16` dan versi Java (`JDK 17+`) yang aktif.

### Langkah 3: Jalankan Seluruh 52 Unit Test JUnit 5

Dari direktori utama proyek (`dungeon-arena-engine`), jalankan:

```cmd
mvn test
```

Plugin `maven-surefire-plugin` pada `pom.xml` sudah dikonfigurasi dengan `<enableAssertions>true</enableAssertions>` (setara flag `-ea`), sehingga seluruh invariant `assert` ikut diverifikasi selama pengujian. Eksekusi yang berhasil akan menampilkan:

```text
Tests run: 52, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## Catatan desain

- **Dependency Injection & Test Doubles:** `RandomGenerator` dan `CombatLogger` diinjeksi lewat konstruktor. Suite pengujian menggunakan *test double* buatan sendiri (`FixedRandom`, `RecordingLogger`) agar deterministik tanpa bergantung pada sistem berkas atau pustaka tambahan. Untuk memakai Mockito, aktifkan dependensinya pada `pom.xml` (misalnya: `RandomGenerator rng = mock(RandomGenerator.class); when(rng.nextDouble()).thenReturn(0.05);`).
- **Caching Metadata Reflection:** `@SkillRule` dibaca satu kali di konstruktor `AbstractSkill` dan disimpan dalam cache `SkillRuleReader`, sehingga loop pertarungan berjalan melalui pemanggilan metode langsung tanpa overhead refleksi berulang.
- **Kepatuhan LSP:** `TrainingDummy` mematuhi kontrak `Combatant` melalui metode `canReceiveStatus()` tanpa melempar `UnsupportedOperationException`.
