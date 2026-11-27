package carlson.exception;

public class SecretExposedException extends Exception {
    private final int witnesses;

    public SecretExposedException(int witnesses) {
        this.witnesses = witnesses;
    }

    public int getWitnesses() {
        return witnesses;
    }

    @Override
    public String getMessage() {
        return "Секрет раскрыт, свидетелей: " + witnesses;
    }
}