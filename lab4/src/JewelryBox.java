import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class JewelryBox {
    private final int place;
    private final ArrayList<Jewelry> items;
    private final SecretPlace secretPlace;

    public class SecretPlace {
        private boolean locked;

        public SecretPlace() {
            this.locked = true;
        }

        public void secureItems() {
            this.locked = true;
            System.out.println("  Потайное отделение шкатулки: спрятано драгоценностей: " + items.size() + " шт. Замок защелкнут.");
        }

        public void unlock() {
            this.locked = false;
            System.out.println("  Потайное отделение шкатулки: тайник открыт.");
        }

        public boolean isLocked() {
            return locked;
        }
    }

    public JewelryBox(int place) {
        this.place = place;
        this.items = new ArrayList<>();
        this.secretPlace = new SecretPlace();
    }

    public void add(Jewelry item) {
        if (items.size() >= place) {
            throw new JewelryBoxMax(place);
        }
        items.add(item);
        secretPlace.secureItems();
    }

    public List<Jewelry> openAndTake() {
        secretPlace.unlock();
        return new ArrayList<>(items);
    }

    public void hide() {
        secretPlace.secureItems();
    }

    public int getCount() {
        return items.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JewelryBox that = (JewelryBox) o;
        return place == that.place && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(place, items);
    }

    @Override
    public String toString() {
        return "Шкатулка (вместимость: " + place + ", внутри: " + items.size() + " украшений).";
    }
}