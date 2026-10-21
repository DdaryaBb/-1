package moves.physical;
import ru.ifmo.se.pokemon.*;

public class Facade extends PhysicalMove{
    public Facade() {
        super(Type.NORMAL, 70,100);
    }
    @Override protected double calcBaseDamage(Pokemon att, Pokemon def) {
        Status condition = att.getCondition();
        if (condition == Status.BURN || condition == Status.POISON || condition == Status.PARALYZE) {
            double startPower = this.power;
            this.power = 140;
            double atack = super.calcBaseDamage(att, def);
            this.power = startPower;
            return atack;
        }
        return super.calcBaseDamage(att, def);
    }
    @Override protected String describe() {
        return "использует Facade";
    }
}
