package carlson.items;

import carlson.enums.Position;
import carlson.exception.NotEnginedException;
import java.util.Objects;

public class Lamp extends Item {
    private boolean lit;
    private int brightness;

    public Lamp(boolean lit, int brightness) {
        super("лампа", Position.CEILING);
        this.lit = lit;
        this.brightness = brightness;
    }

    public void switchOn() {
        lit = true;
        if (brightness == 0) {
            brightness = 50;
        }
        System.out.println("Лампа загорелась");
    }

    public boolean isLit() {
        return lit;
    }

    public int getBrightness() {
        return brightness;
    }

    // Если лампа не горит, мотор не заведётся
    public void requireLit(boolean buttonPressed) throws NotEnginedException {
        if (!lit) {
            throw new NotEnginedException(buttonPressed);
        }
    }

    @Override
    public String describe() {
        return "Лампа " + (lit ? "горит" : "не горит") + ", яркость " + brightness;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Lamp lamp = (Lamp) o;
        return lit == lamp.lit && brightness == lamp.brightness;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), lit, brightness);
    }

    @Override
    public String toString() {
        return super.toString() + "{lit=" + lit + ", brightness=" + brightness + "}";
    }
}