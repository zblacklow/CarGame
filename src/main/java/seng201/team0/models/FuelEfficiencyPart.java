package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Fuel Efficency of the selected car when
 * this part is added.
 */

public class FuelEfficiencyPart extends Parts {
    public FuelEfficiencyPart() {
        super("Fuel Efficiency Tuner", "fuelEconomy", 5, 150);
    }
    @Override
    public void addValue(Cars car) {
        car.fuelEconomy += value;
    }
}