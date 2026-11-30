package lab2.moves;

import ru.ifmo.se.pokemon.*;

public final class Rest extends SelfTargetMove {
    public Rest() {
        super(Type.PSYCHIC);
    }

    @Override
    protected void useOnSelf(Pokemon pokemon) {
        if (!pokemon.isAlive() || pokemon.getCondition() == Status.SLEEP
                || pokemon.getHP() >= pokemon.getStat(Stat.HP)) {
            return;
        }
        int missingHP = (int) Math.round(pokemon.getStat(Stat.HP) - pokemon.getHP());
        // Положительный модификатор HP в этой библиотеке означает УРОН.
        pokemon.setMod(Stat.HP, -missingHP);
        // Остаток текущего хода + два следующих хода без атак.
        // setCondition заменяет прежний статус, но сохраняет модификаторы статов.
        pokemon.setCondition(new Effect().condition(Status.SLEEP).attack(0).turns(3));
    }

    @Override
    protected String describe() {
        return "использует Rest";
    }
}
