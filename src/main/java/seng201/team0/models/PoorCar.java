package seng201.team0.models;

/**
 * A subclass of {@code Cars} representing the cheapest car available for purchase and has
 * low quality features already included.
 */
public class PoorCar extends Cars {
    /**
     * creates a poor car object.
     */
    public PoorCar() {
        super("Rusty", 30, 10, 15, 25, 2500);
    }
}
