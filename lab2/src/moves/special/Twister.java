package moves.special;
import ru.ifmo.se.pokemon.*;

public class Twister extends SpecialMove{
    public Twister() {
        super(Type.DRAGON, 40, 100);
    }
    @Override protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.3) {
            Effect.flinch(p);
        }
    }
    @Override protected String describe() {
        return "использует Twister";
    }
}