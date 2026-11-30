package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

@SuppressWarnings("this-escape")
public class Poochyena extends Pokemon {
    public Poochyena(String name, int level) {
        super(name, level);
        setType(Type.DARK);
        setStats(35, 55, 35, 30, 30, 35);
        setMove(new Rest());
    }
}
