package carlson.items;

import carlson.exception.FlightException;

public record Stomach(int waist, StartButton startButton) {

    public Stomach {
        if (waist <= 0) {
            throw new IllegalArgumentException("Обхват талии должен быть положительным: " + waist);
        }
    }

    public void pressButton() throws FlightException {
        startButton.press();
    }

    public boolean isButtonPressed() {
        return startButton.isPressed();
    }
}