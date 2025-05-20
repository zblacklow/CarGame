package seng201.team0.models;

/**
 * A subclass of {@code Parts} that increases the reliability of the selected car when
 * this part is added.
 */

public class ReliabilityPart extends Parts {
    /**
     * creator of the reliability upgrade
     */
    public ReliabilityPart() {
        super("Durability Kit", "reliability", 5, 600);
    }
    /**
     * add the reliability upgrade to the current car and throws an error if the value of reliability
     * goes above 100.
     * @param car, the selected car.
     */
    @Override
    public void addValue(Cars car) {
        if (car.getReliability() + getValue() <= 100){
            car.setReliability(car.getReliability() + getValue());
        }else{
            throw new IllegalArgumentException("Value cannot be greater than 100");
        }


    }
}
