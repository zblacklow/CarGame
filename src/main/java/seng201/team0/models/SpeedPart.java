package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Speed of the selected car when
 * this part is added.
 */

public class SpeedPart extends Parts {
    /**
     * creates speed part object
     */
    public SpeedPart() {
        super("Engine Tuning", "speed",5, 500 );
    }

    /**
     * add the speed upgrade to the current car and throws an error if the value of speed goes above 100.
     * @param car, the selected car.
     */
    @Override
    public void addValue(Cars car) {
        if (car.getSpeed() + getValue() <= 100){
            car.setSpeed(car.getSpeed() + getValue());
        }else{
            throw new IllegalArgumentException("Value cannot be greater than 100");
        }
    }
}
