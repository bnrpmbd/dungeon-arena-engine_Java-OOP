package game.skill;

import game.combat.CombatLogger;
import game.model.Combatant;
import game.model.PoisonEffect;

/** Tipe serangan baru: tidak ada baris di BattleEngine atau skill lain yang diubah (OCP). */
@SkillRule(manaCost = 8, cooldownTurns = 1)
public class PoisonArrowSkill extends AbstractSkill {
    public PoisonArrowSkill() { super("Poison Arrow"); }

    @Override public void execute(Combatant user, Combatant target, CombatLogger log) {
        target.takeDamage(user.getPower() / 2, damageType());
        if (target.canReceiveStatus()) {
            target.addStatus(new PoisonEffect(3, 4));
            log.log(target.getName() + " keracunan");
        } else {
            log.log(target.getName() + " kebal status");
        }
    }
}
