package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

@SuppressWarnings("this-escape")
public class Swablu extends Pokemon {
    public Swablu(String name, int level) {
        super(name, level);
        setType(Type.NORMAL, Type.FLYING);
        setStats(45, 40, 60, 40, 75, 50);
        setMove(new Swagger(), new Rest(), new RockThrow());
    }
}
