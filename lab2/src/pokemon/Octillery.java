package pokemon;

import moves.special.FlashCannon;

public final class Octillery extends Remoraid{
    public Octillery(String name, int level) {
        super(name, level);
        setStats(75, 105, 75, 105, 75, 45);
        this.addMove(new FlashCannon());
    }
}
