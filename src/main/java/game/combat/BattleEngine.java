package game.combat;

import game.exception.InsufficientManaException;
import game.model.Combatant;
import game.skill.Skill;

import java.util.Objects;

/** Loop inti: hanya bergantung pada interface Skill, sehingga tertutup untuk modifikasi (OCP). */
public class BattleEngine {
    private final CombatLogger logger;

    public BattleEngine(CombatLogger logger) { this.logger = Objects.requireNonNull(logger); }

    public void playTurn(Combatant actor, Combatant target, Skill skill) throws InsufficientManaException {
        Objects.requireNonNull(actor); Objects.requireNonNull(target); Objects.requireNonNull(skill);
        if (!actor.isAlive()) throw new IllegalStateException(actor.getName() + " sudah tumbang");
        actor.spendMana(skill.manaCost());          // dapat melempar checked exception
        skill.execute(actor, target, logger);       // polimorfisme
        target.tickStatuses();
        if (!target.isAlive()) logger.log(target.getName() + " tumbang");
    }
}
