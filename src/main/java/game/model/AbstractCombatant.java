package game.model;

import game.exception.InsufficientManaException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public abstract class AbstractCombatant implements Combatant {
    private final String name;
    protected final int maxHp;
    protected int hp;                 // protected: dapat diakses subkelas
    private int mana;
    private final int power;
    private final List<StatusEffect> statuses = new ArrayList<>();

    protected AbstractCombatant(String name, int maxHp, int mana, int power) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name kosong");
        if (maxHp <= 0 || mana < 0 || power < 0) throw new IllegalArgumentException("atribut tidak valid");
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.mana = mana;
        this.power = power;
    }

    @Override public String getName() { return name; }
    @Override public int getHp()      { return hp; }
    @Override public int getMaxHp()   { return maxHp; }
    @Override public int getMana()    { return mana; }
    @Override public int getPower()   { return power; }
    @Override public boolean isAlive() { return hp > 0; }       // atribut terderivasi (/isAlive)
    @Override public boolean canReceiveStatus() { return true; }
    @Override public int activeStatusCount() { return statuses.size(); }

    @Override
    public void takeDamage(int dmg, DamageType type) {
        if (dmg < 0) throw new IllegalArgumentException("dmg negatif");   // validasi input: exception
        hp = Math.max(0, hp - dmg);
        assert hp >= 0 && hp <= maxHp : "HP tidak boleh negatif atau melebihi maksimum";  // invarian: assert
    }

    @Override
    public void heal(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount negatif");
        hp = Math.min(maxHp, hp + amount);
        assert hp >= 0 && hp <= maxHp : "HP di luar rentang setelah heal";
    }

    @Override
    public void spendMana(int cost) throws InsufficientManaException {
        if (cost < 0) throw new IllegalArgumentException("cost negatif");
        if (mana < cost) throw new InsufficientManaException(cost, mana);
        mana -= cost;
    }

    @Override
    public void addStatus(StatusEffect effect) {
        Objects.requireNonNull(effect, "effect");
        if (canReceiveStatus()) statuses.add(effect);
    }

    @Override
    public void tickStatuses() {
        Iterator<StatusEffect> it = statuses.iterator();
        while (it.hasNext()) {
            StatusEffect s = it.next();
            s.onTick(this);
            if (s.isExpired()) it.remove();      // aman: tidak ada indeks yang bergeser
        }
    }
}
