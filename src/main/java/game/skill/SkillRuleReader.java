package game.skill;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Refleksi dilakukan sekali lalu di-cache; eksekusi turn memakai pemanggilan langsung. */
public final class SkillRuleReader {
    private static final Map<Class<?>, SkillRule> CACHE = new ConcurrentHashMap<>();

    private SkillRuleReader() { }

    public static SkillRule rulesOf(Class<?> type) {
        return CACHE.computeIfAbsent(type, t -> {
            SkillRule r = t.getAnnotation(SkillRule.class);
            if (r == null) throw new IllegalArgumentException(t.getSimpleName() + " tanpa @SkillRule");
            return r;
        });
    }

    public static Skill createByName(String className) throws ReflectiveOperationException {
        Class<?> c = Class.forName(className);
        if (!Skill.class.isAssignableFrom(c)) {
            throw new IllegalArgumentException(className + " bukan Skill");
        }
        Constructor<?> ctor = c.getDeclaredConstructor();
        return (Skill) ctor.newInstance();
    }

    /** Hanya untuk debugging: membaca field private (merusak enkapsulasi, jangan dipakai di logika game). */
    public static Map<String, Object> snapshotFields(Object target) throws IllegalAccessException {
        Map<String, Object> result = new LinkedHashMap<>();
        for (Field f : target.getClass().getDeclaredFields()) {
            f.setAccessible(true);
            result.put(f.getName(), f.get(target));
        }
        return result;
    }
}
