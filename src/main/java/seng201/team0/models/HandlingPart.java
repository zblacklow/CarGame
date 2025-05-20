package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Handling of the selected car when
 * this part is added.
 */

public class HandlingPart extends Parts {
    /**
     * creates handling part object
     */
    public HandlingPart() {
        super("Tire Upgrade", "Handling", 7, 850);
    }
    /**
     * add the handling upgrade to the current car and throws an error if the value of
     * handling goes above 100.
     * @param car, the selected car.
     */
    @Override
    public void addValue(Cars car) {
        if (car.getHandling() + getValue() <= 100){

            car.setHandling(car.getHandling() + getValue());
        }else{
            throw new IllegalArgumentException("Value cannot be greater than 100");
        }

    }
}
