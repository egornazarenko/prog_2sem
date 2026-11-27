package lab2.src.mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import lab2.src.mymoves.AquaTail;
import lab2.src.mymoves.Swagger;
import lab2.src.mymoves.Waterfall;


public class Tirtouga extends Pokemon {
    public Tirtouga(String name, int level) {
        super(name,level);
        this.setStats(54,78,103,53,45,22);
        this.setType(Type.WATER, Type.ROCK);
        this.setMove(new AquaTail(), new Swagger(), new Waterfall());

    }
    
}
