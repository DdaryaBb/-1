import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class April extends Person implements GiftReceiver {
    private boolean feelSlave;
    private final double levelTrust;
    private final JewelryBox jewelryBox;
    private List<Jewelry> worn;

    public April(String name, double levelTrust, int boxPlace) {
        super(name, Mood.SAD, "Покои башни (в неволе)");
        this.feelSlave = true;
        this.levelTrust = levelTrust;
        this.jewelryBox = new JewelryBox(boxPlace);
        this.worn = new ArrayList<>();
    }

    @Override 
    public void hearGossip(Person speaker, String gossip, double trottiFox) {
        System.out.println(name + " услышала слова Тротти: «" + gossip + "»");
        if (trottiFox > levelTrust) {
            setMood(Mood.SUSPICIOUS);
            System.out.println(name + " встревожена: а вдруг Криспин действительно предал ее?");
        } else {
            System.out.println(name + " чувствует фальшь в словах Тротти и ждет объяснений от Криспина.");
        }
    }

    @Override
    public void hearTruth(Person speaker, String truth, boolean levelBelieve) {
        System.out.println(name + " выслушала " + speaker.getName());
        if (levelBelieve) {
            this.feelSlave = false;
            setMood(Mood.HAPPY);
            System.out.println(name + " поверила словам и сразу забыла про свою неволю.");
        } else {
            setMood(Mood.SUSPICIOUS);
            System.out.println(name + " пока не до конца верит услышанному.");
        }
    }

    public void receiveGift(Jewelry gift) {
        try {
            jewelryBox.add(gift);
        } catch (JewelryBoxMax e) {
            System.out.println(e.getMessage());
            System.out.println(name + " решила оставить " + gift.name() + " на себе, так как шкатулка полна!");
            worn.add(gift);
        }
    }

    public void wear(Time time) throws Security {
        if (time == Time.DAY) {
            throw new Security(name + " попыталась надеть драгоценности днем! Стражи могут их отобрать.");
        }
        this.worn = jewelryBox.openAndTake();
        if (worn.isEmpty()) {
            System.out.println(name + " пока не имеет украшений для примерки.");
        } else {
            System.out.println(name + " надела все свои сокровища (" + worn.size() + " шт.), чтобы понравиться Криспину!");
        }
    }

    public void hide() {
        if (!worn.isEmpty()) {
            System.out.println("Наступило утро. " + name + " снимает драгоценности и прячет их в шкатулку.");
            worn.clear();
            jewelryBox.hide();
        }
    }

    public void valueCollect() {
        List<Jewelry> nowItems = jewelryBox.openAndTake();
        jewelryBox.hide();

        class ValueHelper {
            public int calcBeauty(List<Jewelry> list) {
                int sum = 0;
                for (Jewelry i : list) {
                    sum += i.beauty();
                }
                return sum;
            }

            public Jewelry mostBeauty(List<Jewelry> list) {
                if (list.isEmpty()) return null;
                Jewelry best = list.get(0);
                for (Jewelry i : list) {
                    if (i.beauty() > best.beauty()) {
                        best = i;
                    }
                }
                return best;
            }
        }

        ValueHelper helper = new ValueHelper();
        int totalScore = helper.calcBeauty(nowItems);
        Jewelry best = helper.mostBeauty(nowItems);

        System.out.println("\nОценка коллекции драгоценностей принцессы " + name);
        System.out.println("Всего украшений в шкатулке: " + nowItems.size() + ", суммарный блеск: " + totalScore);
        if (best != null) {
            System.out.println("Самая необыкновенная драгоценность: " + best);
        }
    }

    @Override
    public void reactToTime(Time time) {
        if (time == Time.DAY) {
            hide();
        } else {
            try {
                wear(time);
            } catch (Security e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        April april = (April) o;
        return feelSlave == april.feelSlave && Double.compare(april.levelTrust, levelTrust) == 0 && Objects.equals(jewelryBox, april.jewelryBox);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), feelSlave, levelTrust, jewelryBox);
    }

    @Override
    public String toString() {
        return super.toString() + ", ощущает неволю: " + feelSlave + ", " + jewelryBox;
    }
}