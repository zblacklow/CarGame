package seng201.team0.models;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.List;

public class Route {
    public String description;
    public int distance;
    public int fuelStops;
    public String difficulty;
    public List<Integer> placing;
    public Route(String description, int distance, int fuelStops, String difficulty, List<Integer> placing) {
        this.description = description;
        this.distance = distance;
        this.fuelStops = fuelStops;
        this.difficulty = difficulty;
        this.placing = placing;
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
    public List<Integer> getPlacing() {
        return placing;
    }
}
