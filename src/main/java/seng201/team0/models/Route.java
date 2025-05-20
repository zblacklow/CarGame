package seng201.team0.models;

/**
 * a subclass of {@code Race} that holds the attributes of the possible routes that the player
 * can choose from.
 */
public class Route {
    private final String description;
    private final int distance;
    private final int fuelStops;
    private final String difficulty;

    /**
     * creator method of a route
     * @param description, description of the route
     * @param distance, distance of the route in KM
     * @param fuelStops, number of fuel stops
     * @param difficulty, the routes' difficulty.
     */
    public Route(String description, int distance, int fuelStops, String difficulty) {
        this.description = description;
        this.distance = distance;
        this.fuelStops = fuelStops;
        this.difficulty = difficulty;
    }

    /**
     * returns the description of the route.
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * returns the distance of the route.
     * @return distance
     */
    public int getDistance() {
        return distance;
    }

    /**
     * returns the amount of fuel stops along the route.
     * @return fuel stops
     */
    public int getFuelStops() {
        return fuelStops;
    }

    /**
     * returns the difficulty of the route.
     * @return difficulty
     */
    public String getDifficulty() {
        return difficulty;
    }

}
