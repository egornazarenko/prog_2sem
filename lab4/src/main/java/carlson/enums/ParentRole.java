package carlson.enums;

public enum ParentRole {
    MOTHER("мама"),
    FATHER("папа");

    private final String text;

    ParentRole(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}