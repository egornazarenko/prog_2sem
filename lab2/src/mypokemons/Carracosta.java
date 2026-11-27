package lab2.src.mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import lab2.src.mymoves.AquaTail;
import lab2.src.mymoves.Swagger;
import lab2.src.mymoves.Waterfall;
import lab2.src.mymoves.FocusBlast;

public class Carracosta extends Tirtouga {
    public Carracosta(String name, int level) {
        super(name,level);
        this.setStats(74,108,133,83,65,32);
        this.setType(Type.WATER, Type.ROCK);
        this.setMove(new AquaTail(), new Swagger(), new Waterfall(), new FocusBlast());
    }
    
}
