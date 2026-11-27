package lab2.src.mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import lab2.src.mymoves.DoubleTeam;
import lab2.src.mymoves.SwordsDance;
import lab2.src.mymoves.Growth;
import lab2.src.mymoves.NastyPlot;

public class Shiftry  extends Nuzleaf{
    public Shiftry(String name, int level) {
        super(name,level);
        this.setStats(90,100,60,90,60,80);
        this.setType(Type.GRASS, Type.DARK);
        this.setMove(new DoubleTeam(), new SwordsDance(), new Growth(), new NastyPlot());
    }
    
}
