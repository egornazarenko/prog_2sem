package carlson.enums;

public enum ThreatType {
    ARREST_AS_SPY("арест как шпиона"),
    ARREST_AS_CARLSON("арест за то, что он Карлсон"),
    EXPOSURE("разоблачение");

    private final String text;

    ThreatType(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}