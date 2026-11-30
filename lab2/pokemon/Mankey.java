package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class Mankey extends Pokemon {
    public Mankey(String name, int level) {
        super(name, level);
        setType(Type.FIGHTING);
        setStats(40, 80, 35, 35, 45, 70);
        setMove(new Rest(), new DoubleTeam(), new Swagger());
    }
}
