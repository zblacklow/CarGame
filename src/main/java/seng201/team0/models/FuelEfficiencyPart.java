package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Fuel Efficiency of the selected car when
 * this part is added.
 */

public class FuelEfficiencyPart extends Parts {
    /**
     * creates a Fuel Efficiency part object
    */
    public FuelEfficiencyPart() {
        super("Fuel Tuner", "fuelEconomy", 10, 1050);
    }
    /**
     * add the fuel economy upgrade to the current car and throws an error if the value of fuel
     * economy goes above 100.
     * @param car, takes the currently selected car
     */
    @Override
    public void addValue(Cars car) {
        if (car.getFuelEconomy() + getValue() <=100) {
            car.setFuelEconomy(car.getFuelEconomy() + getValue());
        }else{
            throw new IllegalArgumentException("Value cannot be greater than 100");
        }
    }

}