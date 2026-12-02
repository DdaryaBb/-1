public class JewelryBoxMax extends RuntimeException {
    private final int maxPlace;

    public JewelryBoxMax(int maxPlace) {
        this.maxPlace = maxPlace;
    }

    @Override
    public String getMessage() {
        return "ПЕРЕПОЛНЕНИЕ ШКАТУЛКИ: невозможно спрятать украшение! Максимальная вместимость: " + maxPlace;
    }
}