package lab2;

import lab2.pokemon.*;
import ru.ifmo.se.pokemon.Battle;

public final class Main {
    public static void main(String[] args) {
        Battle battle = new Battle();

        battle.addAlly(new Mightyena("Тень", 18));
        battle.addAlly(new Mankey("Задира", 1));
        battle.addAlly(new Swablu("Облачко", 1));
        battle.addFoe(new Muk("Слизень", 38));
        battle.addFoe(new Cacturne("Колючка", 32));
        battle.addFoe(new Altaria("Небо", 35));

        battle.go();
    }
}
