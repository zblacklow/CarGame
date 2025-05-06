package seng201.team0.models;

public class FuelEfficiencyPart extends Parts {
    public FuelEfficiencyPart() {
        super("Fuel Efficiency Tuner", "fuelEconomy", 5, 150);
    }
    @Override
    public void addValue(Cars car) {
        car.fuelEconomy += value;
    }
}