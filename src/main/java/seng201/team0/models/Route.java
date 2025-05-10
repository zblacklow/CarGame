package seng201.team0.models;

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

    public String getDescription() {
        return description;
    }
    public int getDistance() {
        return distance;
    }
    public int getFuelStops() {
        return fuelStops;
    }
    public String getDifficulty() {
        return difficulty;
    }
}
