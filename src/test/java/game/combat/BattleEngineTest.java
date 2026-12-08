package game.combat;

import game.exception.InsufficientManaException;
import game.model.Enemy;
import game.model.Hero;
import game.skill.FireballSkill;
import game.skill.PoisonArrowSkill;
import game.skill.SlashSkill;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BattleEngineTest {

    /** Test double pengganti mock CombatLogger: tidak menyentuh sistem berkas. */
    static class RecordingLogger implements CombatLogger {
        final List<String> messages = new ArrayList<>();
        @Override public void log(String message) { messages.add(message); }
    }

    @Test
    void playTurn_logsActionExactlyOnce() throws Exception {
        RecordingLogger logger = new RecordingLogger();
        BattleEngine engine = new BattleEngine(logger);
        Hero hero = new Hero("Aria", 100, 50);
        Enemy goblin = new Enemy("Goblin", 40);

        engine.playTurn(hero, goblin, new SlashSkill());

        assertEquals(1, logger.messages.size());
        assertTrue(logger.messages.get(0).contains("menebas"));
        assertEquals(20, goblin.getHp());
    }

    @Test
    void playTurn_insufficientMana_doesNotDamageNorLog() {
        RecordingLogger logger = new RecordingLogger();
        BattleEngine engine = new BattleEngine(logger);
        Hero hero = new Hero("Aria", 100, 5);                    // mana 5 < 15
        Enemy goblin = new Enemy("Goblin", 40);

        InsufficientManaException ex = assertThrows(InsufficientManaException.class,
            () -> engine.playTurn(hero, goblin, new FireballSkill()));

        assertEquals(15, ex.getRequired());
        assertEquals(40, goblin.getHp());
        assertTrue(logger.messages.isEmpty());
    }

    @Test
    void playTurn_logsDefeat_whenTargetDies() throws Exception {
        RecordingLogger logger = new RecordingLogger();
        BattleEngine engine = new BattleEngine(logger);
        Hero hero = new Hero("Aria", 100, 50);
        Enemy goblin = new Enemy("Goblin", 10);

        engine.playTurn(hero, goblin, new SlashSkill());

        assertFalse(goblin.isAlive());
        assertEquals("Goblin tumbang", logger.messages.get(logger.messages.size() - 1));
    }

    @Test
    void newSkillType_worksWithoutChangingEngine_OCP() throws Exception {
        RecordingLogger logger = new RecordingLogger();
        BattleEngine engine = new BattleEngine(logger);
        Hero hero = new Hero("Aria", 100, 50);                   // power 20
        Enemy goblin = new Enemy("Goblin", 100);

        engine.playTurn(hero, goblin, new PoisonArrowSkill());

        assertEquals(86, goblin.getHp());                        // 100 - 10 (panah) - 4 (racun tick)
        assertEquals(1, goblin.activeStatusCount());
        assertEquals(42, hero.getMana());                        // 50 - 8
    }

    @Test
    void playTurn_rejectsDeadActor() {
        BattleEngine engine = new BattleEngine(new RecordingLogger());
        Hero hero = new Hero("Aria", 10, 50);
        hero.takeDamage(999, game.model.DamageType.PHYSICAL);

        assertThrows(IllegalStateException.class,
            () -> engine.playTurn(hero, new Enemy("G", 10), new SlashSkill()));
    }
}
