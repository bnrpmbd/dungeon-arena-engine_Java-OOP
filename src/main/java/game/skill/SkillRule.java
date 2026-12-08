package game.skill;

import game.model.DamageType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Menggantikan magic number mana/cooldown. RUNTIME agar terbaca lewat Reflection. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface SkillRule {
    int manaCost() default 0;
    int cooldownTurns() default 0;
    DamageType damageType() default DamageType.PHYSICAL;
}
