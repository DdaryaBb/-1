import java.util.Objects;

public class Trotti extends Person implements GossipSpreader {
    private final double foxTrotti;

    public Trotti(String name, double foxTrotti) {
        super(name, Mood.SUSPICIOUS, "Главный зал дворца");
        this.foxTrotti = foxTrotti;
    }

    @Override
    public boolean spreadGossip(Person target, String gossip) {
        System.out.println(name + " распространяет сплетни.");
        target.hearGossip(this, gossip, foxTrotti);
        return foxTrotti > 0.5;
    }

    public void sayUltimatum(Person target) {
        System.out.println(name + " ставит ультиматум " + target.getName() + ": либо жениться на ней, либо остаться птицей!");
    }

    @Override
    public void reactToTime(Time time) {
        if (time == Time.DAY) {
            System.out.println(name + " следит за порядком во дворце днем.");
        } else {
            System.out.println(name + " спит и не подозревает о ночных встречах у окна.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Trotti trotti = (Trotti) o;
        return Double.compare(trotti.foxTrotti, foxTrotti) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), foxTrotti);
    }

    @Override
    public String toString() {
        return super.toString() + ", уровень хитрости: " + String.format("%.2f", foxTrotti);
    }
}