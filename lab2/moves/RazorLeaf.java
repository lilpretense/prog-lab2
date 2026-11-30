package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class RazorLeaf extends PhysicalMove {
    public RazorLeaf() {
        super(Type.GRASS, 55, 0.95);
    }

    @Override
    protected double calcCriticalHit(Pokemon attacker, Pokemon defender) {
        // Повышенная вероятность критического удара: 1/8 (поколение VII).
        return Math.random() < 1.0 / 8 ? 1.5 : 1;
    }

    @Override
    protected String describe() {
        return "использует Razor Leaf";
    }
}
