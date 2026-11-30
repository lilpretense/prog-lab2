package lab2.moves;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;

// Обходим проверку иммунитета в StatusMove для атак на себя.
public abstract class SelfTargetMove extends StatusMove {
    protected SelfTargetMove(Type type) {
        super(type, 0, 1);
    }

    @Override
    protected final boolean checkAccuracy(Pokemon attacker, Pokemon defender) {
        useOnSelf(attacker);
        return true;
    }

    protected abstract void useOnSelf(Pokemon pokemon);

    // Эффект уже применён в checkAccuracy.
    @Override
    protected final void applySelfEffects(Pokemon pokemon) { }

    @Override
    protected final void applyOppEffects(Pokemon pokemon) { }
}
