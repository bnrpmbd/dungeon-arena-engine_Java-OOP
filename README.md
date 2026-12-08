# Dungeon & Arena Tactical Engine

Proyek Java terpadu untuk Tugas Besar PBO: relasi kelas, OCP/LSP, koleksi dan generics,
enum + anotasi + refleksi, exception + assertion, serta unit test JUnit 5.

## Struktur

```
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
docs/class-diagram.mmd   diagram kelas Mermaid (render: https://mermaid.live)
```

## Menjalankan tanpa Maven (hanya JDK 17+)

```bash
mkdir -p out
javac -d out $(find src/main -name "*.java")
java -ea -cp out game.Main      # assertion AKTIF
java -da -cp out game.Main      # assertion NONAKTIF
```

Windows PowerShell:

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse src/main -Filter *.java).FullName
java -ea -cp out game.Main
```

## Menjalankan unit test

```bash
mvn test
```

Surefire mengaktifkan assertion (`-ea`) saat tes.

## Catatan desain

- `RandomGenerator` dan `CombatLogger` diinjeksi lewat konstruktor. Tes memakai test double
  buatan sendiri (`FixedRandom`, `RecordingLogger`) sehingga tanpa dependensi mock.
  Untuk memakai Mockito, aktifkan dependensinya di `pom.xml`, lalu misalnya:
  `RandomGenerator rng = mock(RandomGenerator.class); when(rng.nextDouble()).thenReturn(0.05);`
- `@SkillRule` dibaca SEKALI di konstruktor `AbstractSkill` (hasil di-cache di `SkillRuleReader`),
  sehingga loop pertarungan memakai pemanggilan langsung tanpa refleksi.
- `TrainingDummy` memperbaiki pelanggaran LSP lewat kontrak `canReceiveStatus()`.
