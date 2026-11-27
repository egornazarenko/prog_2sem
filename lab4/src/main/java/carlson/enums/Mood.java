package carlson.enums;

public enum Mood {
    CALM("спокоен"),
    JOYFUL("радостен"),
    WORRIED("встревожен"),
    SCARED("испуган");

    private final String text;

    Mood(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}