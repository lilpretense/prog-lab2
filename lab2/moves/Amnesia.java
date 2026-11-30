package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class Amnesia extends SelfTargetMove {
    public Amnesia() {
        super(Type.PSYCHIC);
    }

    @Override
    protected void useOnSelf(Pokemon pokemon) {
        pokemon.setMod(Stat.SPECIAL_DEFENSE, 2);
    }

    @Override
    protected String describe() {
        return "использует Amnesia";
    }
}
