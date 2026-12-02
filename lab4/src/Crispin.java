import java.util.Objects;

public class Crispin extends Person implements Flying, GiftGiver, TruthTeller {
    private CrispinForm form;
    private final double honesty;

    public Crispin(String name, CrispinForm form, double honesty) {
        super(name, Mood.LOVE, "Сад дворца");
        this.form = form;
        this.honesty = honesty;
    }

    public void transform(CrispinForm newForm) {
        if (this.form != newForm) {
            this.form = newForm;
            System.out.println(name + " сменил облик и теперь он — " + form.getDescription() + ".");
        }
    }

    @Override
    public void flyTo(String destination) {
        if (form != CrispinForm.BIRD) {
            transform(CrispinForm.BIRD);
        }
        this.location = destination;
        System.out.println(name + " в облике птицы стремительно прилетел в : " + destination + ".");
    }

    @Override
    public void giveGift(Person receiver, Jewelry gift) {
        System.out.println(name + " принес в подарок " + gift + ".");
        if (receiver instanceof GiftReceiver giftReceiver) {
        giftReceiver.receiveGift(gift);
        }
    }

    @Override 
    public boolean tellTruth(Person recipient, String truth) {
        System.out.println(name + " «" + truth + "»");
        boolean levelBelieve = honesty >= 0.5;
        recipient.hearTruth(this, truth, levelBelieve);
        return levelBelieve;
    }

    @Override
    public void reactToTime(Time time) {
        if (time == Time.NIGHT) {
            System.out.println(name + " готов к ночному полету к окну возлюбленной.");
        } else {
            System.out.println(name + " вынужден расстаться с Эйприл на рассвете и скрываться днем.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Crispin crispin = (Crispin) o;
        return Double.compare(crispin.honesty, honesty) == 0 && form == crispin.form;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), form, honesty);
    }

    @Override
    public String toString() {
        return super.toString() + ", облик: " + form.getDescription();
    }
}