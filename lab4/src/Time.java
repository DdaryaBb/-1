public enum Time {
    DAY("День"),
    NIGHT("Ночь");

    private final String title;

    Time(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
