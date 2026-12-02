public enum CrispinForm {
    HUMAN("Человек"),
    BIRD("Птица");

    private final String description;

    CrispinForm(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}