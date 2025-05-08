package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the reliability of the selected car when
 * this part is added.
 */

public class ReliabilityPart extends Parts {
    public ReliabilityPart() {
        super("Durability Kit", "reliability", 5, 600);
    }
    @Override
    public void addValue(Cars car) {
        car.reliability += value;
    }
}
