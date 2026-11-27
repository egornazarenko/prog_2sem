package carlson.enums;

public enum Position {
    FLOOR("на полу"),
    AIR("в воздухе"),
    CEILING("у потолка");

    private final String text;

    Position(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}