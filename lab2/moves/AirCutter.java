package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class AirCutter extends SpecialMove {
    public AirCutter() {
        super(Type.FLYING, 60, 0.95);
    }

    @Override
    protected double calcCriticalHit(Pokemon attacker, Pokemon defender) {
        return Math.random() < 1.0 / 8 ? 1.5 : 1;
    }

    @Override
    protected String describe() {
        return "использует Air Cutter";
    }
}
