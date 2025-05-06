package seng201.team0.models;

public class SpeedPart extends Parts {
    public SpeedPart() {
        super("Engine Tuning", "speed",5, 500 );
    }
    @Override
    public void addValue(Cars car) {
        car.speed += value;
    }
}
