package lab2.src.mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import lab2.src.mymoves.DoubleTeam;
import lab2.src.mymoves.SwordsDance;

public class Seedot extends Pokemon {
    public Seedot(String name, int level) {
        super(name,level);
        this.setStats(40,40,50,30,30,30);
        this.setType(Type.GRASS);
        this.setMove(new DoubleTeam(), new SwordsDance());
    }
    
}
