package game.skill;

import game.combat.CombatLogger;
import game.model.Combatant;

public interface Skill {
    String name();
    int manaCost();
    int cooldownTurns();
    void execute(Combatant user, Combatant target, CombatLogger log);
}
