package carlson.items;

import carlson.enums.Position;
import carlson.exception.FlightException;
import java.util.Objects;

public class StartButton extends Item {
    private boolean pressed;

    public StartButton() {
        super("стартовая кнопка", Position.FLOOR);
        this.pressed = false;
    }

    public void press() throws FlightException {
        if (pressed) {
            throw new FlightException("стартовая кнопка уже нажата");
        }
        pressed = true;
        System.out.println("Нажата стартовая кнопка на животе");
    }

    public boolean isPressed() {
        return pressed;
    }

    @Override
    public String describe() {
        return "Кнопка " + (pressed ? "нажата" : "не нажата");
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        return pressed == ((StartButton) o).pressed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pressed);
    }

    @Override
    public String toString() {
        return super.toString() + "{pressed=" + pressed + "}";
    }
}