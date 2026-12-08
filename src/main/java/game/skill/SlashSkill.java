package game.skill;

import game.combat.CombatLogger;
import game.model.Combatant;

@SkillRule(manaCost = 0, cooldownTurns = 0)
public class SlashSkill extends AbstractSkill {
    public SlashSkill() { super("Slash"); }

    @Override public void execute(Combatant user, Combatant target, CombatLogger log) {
        target.takeDamage(user.getPower(), damageType());
        log.log(user.getName() + " menebas " + target.getName());
    }
}
