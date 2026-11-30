package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class MegaDrain extends SpecialMove {
    private double actualDamage;

    public MegaDrain() {
        super(Type.GRASS, 40, 1);
    }

    @Override
    protected void applyOppDamage(Pokemon defender, double damage) {
        // При добивании нельзя восстановить здоровье от урона сверх оставшихся HP.
        actualDamage = Math.min(Math.max(0, defender.getHP()), Math.round(damage));
        super.applyOppDamage(defender, damage);
    }

    @Override
    protected void applySelfDamage(Pokemon attacker, double damage) {
        int missingHP = (int) Math.max(0, attacker.getStat(Stat.HP) - attacker.getHP());
        int healing = actualDamage > 0 ? Math.max(1, (int) Math.round(actualDamage / 2.0)) : 0;
        attacker.setMod(Stat.HP, -Math.min(missingHP, healing));
    }

    @Override
    protected String describe() {
        return "использует Mega Drain";
    }
}
