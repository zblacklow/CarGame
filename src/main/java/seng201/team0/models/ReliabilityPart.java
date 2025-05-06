package seng201.team0.models;

public class ReliabilityPart extends Parts {
    public ReliabilityPart() {
        super("Durability Kit", "reliability", 5, 100);
    }
    @Override
    public void addValue(Cars car) {
        car.reliability += value;
    }
}
