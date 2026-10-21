package pokemon;

import moves.physical.Facade;
import moves.status.DoubleTeam;
import ru.ifmo.se.pokemon.*;

public class Poliwag extends Pokemon{
    public Poliwag(String name, int level) {
        super(name, level);
        setType(Type.WATER);
        setStats(40, 50, 40, 40, 40, 90);
        this.addMove(new DoubleTeam());
        this.addMove(new Facade());
    }
}