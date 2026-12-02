import java.util.Objects;

public class Window {
    private boolean opened;
    private final String room;

    public Window(String room) {
        this.room = room;
        this.opened = false;
    }

    public void open() {
        this.opened = true;
        System.out.println("Окно в " + room + " тихо распахнулось.");
    }

    public void close() {
        this.opened = false;
        System.out.println("Окно в " + room + " плотно закрыто до следующей ночи.");
    }

    public void secretMeeting(Person visitor, Person owner, Time time) throws Security {
        if (time == Time.DAY) {
            throw new Security("Попытка встречи у окна в " + room + " днем! Стража может увидеть " + visitor.getName() + " и " + owner.getName() + ".");
        }
        if (!opened) {
            open();
        }
        System.out.println("У окна в " + room + " под покровом ночи встретились " + visitor.getName() + " и " + owner.getName() + ".");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Window window = (Window) o;
        return opened == window.opened && Objects.equals(room, window.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(opened, room);
    }

    @Override
    public String toString() {
        return "Окно в " + room + ", открыто=" + opened;
    }
}