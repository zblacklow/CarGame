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


}
