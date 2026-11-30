package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class Psystrike extends SpecialMove {
    public Psystrike() {
        super(Type.PSYCHIC, 100, 1);
    }

    @Override
    protected double calcBaseDamage(Pokemon attacker, Pokemon defender) {
        // SpecialMove.calcAttDefFactor final: он делит SpA на SpD.
        // Компенсируем знаменатель в доступном методе: SpD / Defense.
        return super.calcBaseDamage(attacker, defender)
                * defender.getStat(Stat.SPECIAL_DEFENSE) / defender.getStat(Stat.DEFENSE);
    }

    @Override
    protected String describe() {
        return "использует Psystrike";
    }
}
