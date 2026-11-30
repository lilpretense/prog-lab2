package lab2.pokemon;

import lab2.moves.*;
import ru.ifmo.se.pokemon.Type;

public final class Mightyena extends Poochyena {
    public Mightyena(String name, int level) {
        super(name, level);
        setType(Type.DARK);
        setStats(70, 90, 70, 60, 60, 70);
        setMove(new Rest(), new Psystrike(), new RazorLeaf(), new MegaDrain());
    }
}
