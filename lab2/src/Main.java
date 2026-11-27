package lab2.src;

import lab2.src.mypokemons.Carracosta;
import lab2.src.mypokemons.Nuzleaf;
import lab2.src.mypokemons.Pyukumuku;
import lab2.src.mypokemons.Seedot;
import lab2.src.mypokemons.Shiftry;
import lab2.src.mypokemons.Tirtouga;
import ru.ifmo.se.pokemon.Battle;

public class Main {
    public static void main(String[] args) {
        Battle b  = new Battle();
        Pyukumuku p1 =  new Pyukumuku("Ehz", 1);
        Tirtouga p2 = new Tirtouga("Turtle", 16);
        Carracosta p3 = new Carracosta("Cool Turtle", 16);
        Seedot p4 = new Seedot("Seed", 1);
        Nuzleaf p5 = new Nuzleaf("Nuzl", 1);
        Shiftry p6 = new Shiftry("Shift", 1);
        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);
        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);
        b.go();
    }

}
