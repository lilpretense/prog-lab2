package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

@SuppressWarnings("this-escape")
public class Cacnea extends Pokemon {
    public Cacnea(String name, int level) {
        super(name, level);
        setType(Type.GRASS);
        setStats(50, 85, 40, 85, 40, 35);
        setMove(new Swagger(), new Rest());
    }
}
