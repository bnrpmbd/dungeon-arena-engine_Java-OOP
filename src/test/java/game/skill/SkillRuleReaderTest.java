package game.skill;

import game.loot.Item;
import game.loot.Rarity;
import game.model.DamageType;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SkillRuleReaderTest {

    @SkillRule(manaCost = 7, cooldownTurns = 3, damageType = DamageType.ICE)
    static class AnnotatedDummy { }

    static class Unannotated { }

    @Test
    void rulesOf_readsAnnotationValues() {
        SkillRule r = SkillRuleReader.rulesOf(AnnotatedDummy.class);

        assertEquals(7, r.manaCost());
        assertEquals(3, r.cooldownTurns());
        assertEquals(DamageType.ICE, r.damageType());
    }

    @Test
    void rulesOf_rejectsClassWithoutAnnotation() {
        assertThrows(IllegalArgumentException.class, () -> SkillRuleReader.rulesOf(Unannotated.class));
    }

    @Test
    void rulesOf_isCached() {
        assertSame(SkillRuleReader.rulesOf(AnnotatedDummy.class), SkillRuleReader.rulesOf(AnnotatedDummy.class));
    }

    @Test
    void skills_takeManaAndCooldownFromAnnotation_noMagicNumbers() {
        Skill fireball = new FireballSkill();

        assertEquals(15, fireball.manaCost());
        assertEquals(2, fireball.cooldownTurns());
    }

    @Test
    void createByName_instantiatesSkill() throws Exception {
        Skill s = SkillRuleReader.createByName("game.skill.PoisonArrowSkill");

        assertTrue(s instanceof PoisonArrowSkill);
    }

    @Test
    void createByName_rejectsNonSkillClass() {
        assertThrows(IllegalArgumentException.class, () -> SkillRuleReader.createByName("java.lang.String"));
    }

    @Test
    void createByName_unknownClass_throwsClassNotFound() {
        assertThrows(ClassNotFoundException.class, () -> SkillRuleReader.createByName("game.skill.Nope"));
    }

    @Test
    void snapshotFields_readsPrivateFields() throws Exception {
        Item item = new Item("Iron Sword", 5, 12, Rarity.COMMON);

        Map<String, Object> fields = SkillRuleReader.snapshotFields(item);

        assertEquals("Iron Sword", fields.get("name"));
        assertEquals(5, fields.get("weight"));
    }
}
