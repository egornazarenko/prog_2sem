package lab2.src.mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import lab2.src.mymoves.DoubleTeam;
import lab2.src.mymoves.SwordsDance;
import lab2.src.mymoves.Growth;

public class Nuzleaf extends Seedot {
    public Nuzleaf(String name, int level) {
        super(name,level);
        this.setStats(70,70,40,60,40,60);
        this.setType(Type.GRASS, Type.DARK);
        this.setMove(new DoubleTeam(), new SwordsDance(), new Growth());
    }
    
}
