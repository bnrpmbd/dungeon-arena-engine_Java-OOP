package game.skill;

import game.combat.CombatLogger;
import game.model.Combatant;
import game.model.DamageType;

@SkillRule(manaCost = 15, cooldownTurns = 2, damageType = DamageType.FIRE)
public class FireballSkill extends AbstractSkill {
    public FireballSkill() { super("Fireball"); }

    @Override public void execute(Combatant user, Combatant target, CombatLogger log) {
        target.takeDamage(user.getPower() * 2, damageType());
        log.log(user.getName() + " melempar Fireball ke " + target.getName());
    }
}
