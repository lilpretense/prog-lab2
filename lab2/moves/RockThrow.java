package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class RockThrow extends PhysicalMove {
    public RockThrow() {
        super(Type.ROCK, 50, 0.90);
    }

    @Override
    protected String describe() {
        return "использует Rock Throw";
    }
}
