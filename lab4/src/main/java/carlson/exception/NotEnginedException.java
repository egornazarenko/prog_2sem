package carlson.exception;

public class NotEnginedException extends Exception {
    private final boolean pressed;

    public NotEnginedException(boolean pressed) {
        this.pressed = pressed;
    }

    public boolean isPressed() {
        return pressed;
    }

    @Override
    public String getMessage() {
        return "Лампа не горит, мотор не заводится (кнопка "
                + (pressed ? "нажата" : "не нажата") + ")";
    }
}