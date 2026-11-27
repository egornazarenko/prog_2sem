package lab2.src.mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import lab2.src.mymoves.Tickle;
import lab2.src.mymoves.Confide;
import lab2.src.mymoves.VenomDrench;
import lab2.src.mymoves.Swagger;

public class Pyukumuku extends Pokemon {
    public Pyukumuku(String name, int level) {
        super(name,level);
        this.setStats(55,60,130,30,130,5);
        this.setType(Type.WATER);
        this.setMove(new Tickle(), new Confide(), new VenomDrench(), new Swagger());

    }
    // public void eat() {} in super-class Pokemon
    // Pokemon pokemon = new Pyukumuku();
    // pokemon.eat();
}
