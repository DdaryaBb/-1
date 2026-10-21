package pokemon;

import moves.special.SignalBeam;
import moves.special.ChargeBeam;
import moves.status.Swagger;
import ru.ifmo.se.pokemon.*;

public class Remoraid extends Pokemon{
    public Remoraid(String name, int level) {
        super(name, level);
        setType(Type.WATER);
        setStats(35, 65, 35, 65, 35, 65);
        this.addMove(new SignalBeam());
        this.addMove(new ChargeBeam());
        this.addMove(new Swagger());
    }
}
