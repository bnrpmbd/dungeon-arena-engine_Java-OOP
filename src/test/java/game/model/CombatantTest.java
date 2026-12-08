package game.model;

import game.combat.DamageCalculator;
import game.exception.InsufficientManaException;
import game.loot.Rarity;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CombatantTest {

    @Test
    void takeDamage_neverGoesBelowZero() {
        Hero hero = new Hero("Aria", 10, 0);

        hero.takeDamage(50, DamageType.PHYSICAL);

        assertEquals(0, hero.getHp());
        assertFalse(hero.isAlive());
    }

    @Test
    void takeDamage_rejectsNegativeInput_withExceptionNotAssert() {
        Hero hero = new Hero("Aria", 10, 0);

        assertThrows(IllegalArgumentException.class, () -> hero.takeDamage(-5, DamageType.FIRE));
    }

    @Test
    void spendMana_throwsCheckedException_whenInsufficient() {
        Hero hero = new Hero("Aria", 100, 5);

        InsufficientManaException ex = assertThrows(InsufficientManaException.class, () -> hero.spendMana(15));

        assertEquals(15, ex.getRequired());
        assertEquals(5, ex.getAvailable());
        assertEquals(5, hero.getMana());
    }

    @Test
    void spendMana_reducesMana() throws Exception {
        Hero hero = new Hero("Aria", 100, 20);

        hero.spendMana(15);

        assertEquals(5, hero.getMana());
    }

    @Test
    void attack_usesWeaponPower_viaInjectedCalculator() {
        Hero hero = new Hero("Aria", 100, 0);                    // power 20
        hero.equip(new Weapon("Iron Sword", 10, 5, Rarity.COMMON));
        Enemy goblin = new Enemy("Goblin", 100);
        DamageCalculator calc = new DamageCalculator(() -> 0.99, 0.0);

        int dmg = hero.attack(goblin, calc);

        assertEquals(30, dmg);
        assertEquals(70, goblin.getHp());
    }

    @Test
    void weapon_survivesHeroDeath_andCanBeReequipped_aggregation() {
        Weapon sword = new Weapon("Iron Sword", 10, 5, Rarity.COMMON);
        Hero a = new Hero("A", 10, 0);
        a.equip(sword);

        a.takeDamage(999, DamageType.PHYSICAL);
        Weapon recovered = a.unequip();
        Hero b = new Hero("B", 10, 0);
        b.equip(recovered);

        assertSame(sword, b.getEquipped());
        assertNull(a.getEquipped());
    }

    @Test
    void tickStatuses_removesSeveralExpiredEffectsInOneTick_iteratorSafe() {
        Enemy goblin = new Enemy("Goblin", 100);
        goblin.addStatus(new PoisonEffect(1, 1));
        goblin.addStatus(new PoisonEffect(1, 1));                // kadaluwarsa berurutan
        goblin.addStatus(new PoisonEffect(2, 1));

        goblin.tickStatuses();

        assertEquals(97, goblin.getHp());
        assertEquals(1, goblin.activeStatusCount());             // index loop biasa akan salah di sini
    }

    @Test
    void poison_expiresAfterConfiguredTurns() {
        Enemy goblin = new Enemy("Goblin", 100);
        goblin.addStatus(new PoisonEffect(3, 4));

        goblin.tickStatuses(); goblin.tickStatuses(); goblin.tickStatuses();

        assertEquals(88, goblin.getHp());
        assertEquals(0, goblin.activeStatusCount());
    }

    @Test
    void trainingDummy_honorsCombatantContract_LSP() {
        List<Combatant> targets = List.of(new Enemy("Goblin", 30), new TrainingDummy("Dummy", 30));

        for (Combatant c : targets) {
            c.addStatus(new PoisonEffect(3, 4));                 // tidak boleh melempar untuk subtipe mana pun
            c.takeDamage(10, DamageType.PHYSICAL);
        }

        assertEquals(1, targets.get(0).activeStatusCount());
        assertEquals(0, targets.get(1).activeStatusCount());
        assertFalse(targets.get(1).canReceiveStatus());
        assertEquals(20, targets.get(1).getHp());                // damage tetap berlaku normal
    }

    @Test
    void trainingDummy_diesAtZeroHp_likeAnyCombatant() {
        TrainingDummy dummy = new TrainingDummy("Dummy", 10);

        dummy.takeDamage(10, DamageType.PHYSICAL);

        assertFalse(dummy.isAlive());
    }
}
