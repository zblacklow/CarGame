package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the Speed of the selected car when
 * this part is added.
 */

public class SpeedPart extends Parts {
    public SpeedPart() {
        super("Engine Tuning", "speed",5, 500 );
    }
    @Override
    public void addValue(Cars car) {
        if (car.speed + value <= 100){
            car.speed += value;
        }else{
            throw new IllegalArgumentException("Value cannot be greater than 100");
        }
    }
}
