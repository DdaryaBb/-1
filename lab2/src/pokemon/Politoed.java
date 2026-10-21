package pokemon;

import moves.special.FocusBlast;
import ru.ifmo.se.pokemon.*;

public final class Politoed extends Poliwhirl{
    public Politoed(String name, int level) {
        super(name, level);
        setStats(90, 75, 75, 90, 100, 70);
        this.addMove(new FocusBlast());
    }
}