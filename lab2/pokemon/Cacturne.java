package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Type;

public final class Cacturne extends Cacnea {
    public Cacturne(String name, int level) {
        super(name, level);
        setType(Type.GRASS, Type.DARK);
        setStats(70, 115, 60, 115, 60, 55);
        setMove(new Swagger(), new Rest());
    }
}
