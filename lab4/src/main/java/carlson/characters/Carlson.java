package carlson.characters;

import carlson.enums.Mood;
import carlson.enums.Position;
import carlson.enums.ThreatType;
import carlson.exception.FlightException;
import carlson.exception.NotEnginedException;
import carlson.items.Lamp;
import carlson.items.Stomach;
import java.util.Objects;
import java.util.Random;

public class Carlson extends Character implements Flyable {
    private static final Random RANDOM = new Random();

    private final Stomach stomach;
    private final Lamp lamp;
    private final boolean spy;
    private boolean flying;

    public Carlson(String name, boolean spy, Stomach stomach, Lamp lamp) {
        super(name, Mood.CALM, Position.FLOOR);
        this.spy = spy;
        this.stomach = stomach;
        this.lamp = lamp;
        this.flying = false;
    }

    public boolean isSpy() {
        return spy;
    }

    public void pressStart() throws FlightException {
        stomach.pressButton();
    }

    // Взлёт невозможен, если лампа не горит или возникла другая ошибка
    @Override
    public void takeOff() throws NotEnginedException {
        lamp.requireLit(stomach.isButtonPressed());
        if (flying) {
            throw new FlightException("он уже в воздухе");
        }
        if (!stomach.isButtonPressed()) {
            throw new FlightException("стартовая кнопка не нажата");
        }
        flying = true;
        setMood(Mood.JOYFUL);
        System.out.println(getName() + " взмыл к потолку");
        move(Position.CEILING);
    }

    @Override
    public void land() {
        flying = false;
        move(Position.FLOOR);
    }

    @Override
    public boolean isFlying() {
        return flying;
    }

    public void shout() {
        setMood(Mood.JOYFUL);
        System.out.println(getName() + " издаёт радостные вопли");
    }

    public void circleAround(Lamp target) {
        if (!flying) {
            throw new FlightException("нельзя кружить вокруг лампы, не взлетев");
        }
        int circles = 2 + RANDOM.nextInt(4);
        System.out.println(getName() + " сделал кругов вокруг лампы: " + circles);
    }

    @Override
    public void reactTo(Threat threat) {
        System.out.println(getName() + " узнаёт об угрозе: " + threat.type().getText());
        if (threat.type() == ThreatType.ARREST_AS_SPY && !spy) {
            setMood(Mood.JOYFUL);
            System.out.println(getName() + ": я не шпион, меня это не касается");
        } else if (threat.isCritical()) {
            setMood(Mood.SCARED);
        } else {
            setMood(Mood.WORRIED);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        return spy == ((Carlson) o).spy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), spy);
    }

    @Override
    public String toString() {
        return super.toString() + "{spy=" + spy + ", flying=" + flying + "}";
    }
}