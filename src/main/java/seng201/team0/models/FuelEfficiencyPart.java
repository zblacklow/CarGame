package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Fuel Efficency of the selected car when
 * this part is added.
 */

public class FuelEfficiencyPart extends Parts {
    public FuelEfficiencyPart() {
        super("Fuel Tuner", "fuelEconomy", 10, 1050);
    }
    @Override
    public void addValue(Cars car) {
        if (car.fuelEconomy + value <=100) {
            car.fuelEconomy += value;
        }else{
            throw new IllegalArgumentException("Value cannot be greater than 100");
        }
    }

}