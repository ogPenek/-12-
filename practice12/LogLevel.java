public enum LogLevel {
    CRITICAL("[CRITICAL]"),
    ERROR("[ERROR]"),
    WARNING("[WARNING]"),
    INFO("[INFO]"),
    DEBUG("[DEBUG]");

    private final String marker;

    LogLevel(String marker) {
        this.marker = marker;
    }

    public String getMarker() {
        return marker;
    }
}