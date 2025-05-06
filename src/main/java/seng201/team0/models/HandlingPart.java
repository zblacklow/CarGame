package seng201.team0.models;

public class HandlingPart extends Parts {
    public HandlingPart() {
        super("Tire Upgrade", "Handling", 7, 850);
    }
    @Override
    public void addValue(Cars car) {
        car.handling += value;
    }
}
