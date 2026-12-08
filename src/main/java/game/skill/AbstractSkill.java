package game.skill;

import game.model.DamageType;

/** Membaca @SkillRule SEKALI di konstruktor; setelahnya manaCost() adalah akses field biasa. */
public abstract class AbstractSkill implements Skill {
    private final String name;
    private final int manaCost;
    private final int cooldownTurns;
    private final DamageType damageType;

    protected AbstractSkill(String name) {
        SkillRule rule = SkillRuleReader.rulesOf(getClass());
        this.name = name;
        this.manaCost = rule.manaCost();
        this.cooldownTurns = rule.cooldownTurns();
        this.damageType = rule.damageType();
    }

    @Override public String name()        { return name; }
    @Override public int manaCost()       { return manaCost; }
    @Override public int cooldownTurns()  { return cooldownTurns; }
    public DamageType damageType()        { return damageType; }
}
