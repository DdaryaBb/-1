public class Security extends Exception {
    private final String reason;

    public Security(String reason) {
        this.reason = reason;
    }

    @Override
    public String getMessage() {
        return "ОПАСНОСТЬ ОБНАРУЖЕНИЯ: " + reason;
    }
}