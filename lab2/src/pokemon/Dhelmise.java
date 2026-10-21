package pokemon;

import ru.ifmo.se.pokemon. *;
import moves.special.Hurricane;
import moves.special.Twister;
import moves.status.Confide;
import moves.physical.SteelWing;

public final class Dhelmise extends Pokemon{
    public Dhelmise(String name, int level) {
        super(name, level);
        setType(Type.GHOST, Type.GRASS);
        setStats(70, 131, 100, 86, 90, 40);
        this.addMove(new Hurricane());
        this.addMove(new Twister());
        this.addMove(new Confide());
        this.addMove(new SteelWing());
    }
}
