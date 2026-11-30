package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class DoubleTeam extends SelfTargetMove {
    public DoubleTeam() {
        super(Type.NORMAL);
    }

    @Override
    protected void useOnSelf(Pokemon pokemon) {
        pokemon.setMod(Stat.EVASION, 1);
    }

    @Override
    protected String describe() {
        return "использует Double Team";
    }
}
