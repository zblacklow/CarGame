package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Handling of the selected car when
 * this part is added.
 */

public class HandlingPart extends Parts {
    public HandlingPart() {
        super("Tire Upgrade", "Handling", 7, 850);
    }
    @Override
    public void addValue(Cars car) {
        car.handling += value;

    }
}
