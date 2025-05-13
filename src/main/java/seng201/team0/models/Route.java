package seng201.team0.models;


import java.util.List;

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
     * returns the description of the route.
     *
     * @return
     */
    public String getDescription() {
        return description;
    }

    /**
     * returns the distance of the route.
     *
     * @return
     */
    public int getDistance() {
        return distance;
    }

    /**
     * returns the amount of fuel stops along the route.
     *
     * @return
     */
    public int getFuelStops() {
        return fuelStops;
    }

    /**
     * returns the difficulty of the route.
     *
     * @return
     */
    public String getDifficulty() {
        return difficulty;
    }

}
