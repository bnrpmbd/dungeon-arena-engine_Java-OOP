package game;

import game.combat.BattleEngine;
import game.combat.BattleLog;
import game.combat.DamageCalculator;
import game.combat.DefaultRandomGenerator;
import game.exception.InsufficientManaException;
import game.history.ActionHistory;
import game.history.DamageAction;
import game.io.InputReader;
import game.loot.Item;
import game.loot.ItemOrder;
import game.loot.LootBag;
import game.loot.Rarity;
import game.model.*;
import game.skill.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        boolean assertionsOn = false;
        assert assertionsOn = true;                      // trik umum: bernilai true hanya jika -ea
        System.out.println("Assertions aktif: " + assertionsOn);

        GameSession session = new GameSession("S-001");
        BattleLog log = session.getLog();
        BattleEngine engine = new BattleEngine(log);
        DamageCalculator calc = new DamageCalculator(new DefaultRandomGenerator(42), 0.2);

        Hero aria = new Hero("Aria", 100, 50);
        aria.equip(new Weapon("Iron Sword", 10, 5, Rarity.COMMON));
        session.addHero(aria);
        session.addRoom(new Room("R1", 4, 3));

        Enemy goblin = new Enemy("Goblin", 80);
        TrainingDummy dummy = new TrainingDummy("Dummy", 50);

        List<Skill> skills = List.of(new SlashSkill(), new FireballSkill(), new PoisonArrowSkill());
        for (int i = 0; i < skills.size(); i++) {
            Skill s = skills.get(i);
            SkillRule r = SkillRuleReader.rulesOf(s.getClass());      // refleksi (di-cache)
            System.out.printf("%d. %s (mana %d, cooldown %d, %s)%n",
                i + 1, s.name(), r.manaCost(), r.cooldownTurns(), r.damageType());
        }

        // Input pemain disimulasikan: "abc" (salah tipe), "9" (di luar rentang), "2" (valid)
        Scanner in = new Scanner("abc\n9\n2\n");
        int choice = InputReader.readChoice(in, skills.size(), System.out);
        Skill chosen = skills.get(choice - 1);
        System.out.println("Dipilih: " + chosen.name());

        ActionHistory history = new ActionHistory();
        try {
            history.push(new DamageAction(goblin, goblin.getHp()));
            engine.playTurn(aria, goblin, chosen);
            history.push(new DamageAction(goblin, goblin.getHp()));
            engine.playTurn(aria, goblin, new PoisonArrowSkill());
            engine.playTurn(aria, dummy, new PoisonArrowSkill());      // LSP: dummy tidak crash
            engine.playTurn(aria, goblin, new FireballSkill());
            engine.playTurn(aria, goblin, new FireballSkill());        // mana habis -> checked exception
        } catch (InsufficientManaException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
        System.out.println("HP Goblin: " + goblin.getHp() + ", status aktif: " + goblin.activeStatusCount());
        System.out.println("Mana Aria: " + aria.getMana());

        history.undoLast();
        System.out.println("Setelah undo, HP Goblin: " + goblin.getHp());
        System.out.println("Riwayat (mundur): " + history.describeBackward());

        // Skill baru dimuat lewat nama kelas (refleksi sekali, saat startup)
        Skill loaded = SkillRuleReader.createByName("game.skill.PoisonArrowSkill");
        System.out.println("Dimuat via refleksi: " + loaded.name());

        LootBag<Item> bag = new LootBag<>();
        bag.add(new Item("Iron Sword", 5, Rarity.COMMON));
        bag.add(new Item("Fire Staff", 3, Rarity.EPIC));
        bag.add(new Item("Elixir", 1, Rarity.EPIC));
        bag.add(new Item("Excalibur", 8, Rarity.LEGENDARY));
        System.out.println("Loot terurut: " + bag.sortedCopy(ItemOrder.DEFAULT));
        System.out.println("Total nilai: " + LootBag.totalValue(bag.toList()));

        for (int i = 0; i < 4; i++) {
            System.out.println("Fase: " + GameSession.describe(session.getPhase()));
            session.advancePhase();
        }
        System.out.println("--- Log pertempuran ---");
        log.entries().forEach(System.out::println);
    }
}
