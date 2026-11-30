package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Type;

public final class Muk extends Grimer {
    public Muk(String name, int level) {
        super(name, level);
        setType(Type.POISON);
        setStats(105, 105, 75, 65, 100, 50);
        setMove(new Rest(), new DoubleTeam(), new Swagger(), new AirCutter());
    }
}
