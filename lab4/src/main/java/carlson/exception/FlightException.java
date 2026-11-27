package carlson.exception;

public class FlightException extends RuntimeException {
    private final String reason;

    public FlightException(String reason) {
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public String getMessage() {
        return "Карлсон не может взлететь: " + reason;
    }
}