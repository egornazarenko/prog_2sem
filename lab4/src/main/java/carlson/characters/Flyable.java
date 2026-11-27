package carlson.characters;

import carlson.exception.NotEnginedException;

public interface Flyable {
    void takeOff() throws NotEnginedException;

    void land();

    boolean isFlying();
}