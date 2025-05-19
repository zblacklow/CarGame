package seng201.team0.models;

/**
 * a subclass of {@code Race} that holds the attributes of the possible routes that the player
 * can choose from.
 */
public class Route {
    public String description;
    public int distance;
    public int fuelStops;
    public String difficulty;

    public Route(String description, int distance, int fuelStops, String difficulty) {
        this.description = description;
        this.distance = distance;
        this.fuelStops = fuelStops;
        this.difficulty = difficulty;
    }

    /**
     * @return the description of the route.
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return the distance of the route.
     */
    public int getDistance() {
        return distance;
    }

    /**
     * @return the amount of fuel stops along the route.
     */
    public int getFuelStops() {
        return fuelStops;
    }

    /**
     * @return the difficulty of the route.
     */
    public String getDifficulty() {
        return difficulty;
    }

}
