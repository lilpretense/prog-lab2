package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

@SuppressWarnings("this-escape")
public class Grimer extends Pokemon {
    public Grimer(String name, int level) {
        super(name, level);
        setType(Type.POISON);
        setStats(80, 80, 50, 40, 50, 25);
        setMove(new Rest(), new DoubleTeam(), new Swagger());
    }
}
