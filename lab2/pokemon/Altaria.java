package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Type;

public final class Altaria extends Swablu {
    public Altaria(String name, int level) {
        super(name, level);
        setType(Type.DRAGON, Type.FLYING);
        setStats(75, 70, 90, 70, 105, 80);
        addMove(new Amnesia());
    }
}
