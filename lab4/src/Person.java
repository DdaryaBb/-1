import java.util.Objects;

public abstract class Person implements HearSmth {
    protected String name;
    protected Mood mood;
    protected String location;

    public Person(String name, Mood mood, String location) {
        this.name = name;
        this.mood = mood;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public Mood getMood() {
        return mood;
    }

    public void setMood(Mood mood) {
        this.mood = mood;
        System.out.println(" Состояние " + name + " изменилось: теперь " + mood.getState() + ".");
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void hearTruth(Person speaker, String truth, boolean levelBelieve) {
        System.out.println(name + " выслушал(а) " + speaker.getName() + ": «" + truth + "»");
        if (levelBelieve) {
            setMood(Mood.HAPPY);
        }
    }

    @Override
    public void hearGossip(Person speaker, String gossip, double foxTrotti) {
        System.out.println(name + " услышал(а) слух от " + speaker.getName() + ": «" + gossip + "»");
        if (foxTrotti > 0.5) {
            setMood(Mood.SUSPICIOUS);
        }
    }

    public abstract void reactToTime(Time time);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(name, person.name) && mood == person.mood && Objects.equals(location, person.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mood, location);
    }

    @Override
    public String toString() {
        return name + " находится в " + location + ", состояние: " + mood.getState();
    }
}