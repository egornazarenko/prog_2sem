package carlson.characters;

import carlson.enums.Mood;
import carlson.enums.Position;
import java.util.Objects;

public abstract class Character {
    private final String name;
    private Mood mood;
    private Position position;

    protected Character(String name, Mood mood, Position position) {
        this.name = name;
        this.mood = mood;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public Mood getMood() {
        return mood;
    }

    public void setMood(Mood mood) {
        this.mood = mood;
    }

    public Position getPosition() {
        return position;
    }

    public void move(Position newPosition) {
        this.position = newPosition;
        System.out.println(name + " теперь " + newPosition.getText());
    }

    public abstract void reactTo(Threat threat);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character that = (Character) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[name=" + name
                + ", mood=" + mood + ", position=" + position + "]";
    }
}