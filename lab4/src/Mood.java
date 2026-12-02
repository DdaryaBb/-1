public enum Mood {
    SAD("грустит из-за неволи"),
    HAPPY("вне себя от радости"),
    SUSPICIOUS("в сомнениях и тревоге"),
    LOVE("окрылен(а) любовью");

    private final String state;

    Mood(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}