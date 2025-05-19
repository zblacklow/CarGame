package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Class for the races available for the player and holds information about them. Each race has two
 * routes for the players to choose from and each race has the specified features.
 */
public class Race {
    private final int hours;
    private final int entries;
    private final int prizeMoney;
    public List<Route> routes;
    public List<Integer> places = new ArrayList<>();
    public Race(int hours, int entries, int prizeMoney) {
        this.hours = hours;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
    }

    /**
     * sets the list of {@param routes} for a given race in the form of a list.
     *
     */
    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    /**
     * @return the amount of prize money that first place would win from the given race.
     */
    public int getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * @return the list of routes for a given race.
     */
    public List<Route> getRoutes() {
        return routes;
    }
    public void setPlaces(List<Integer> places) {
        this.places = places;
    }
    public List<Integer> getPlaces() {
        return places;
    }
    public int getHours() {
        return hours;
    }
    public int getEntries() {
        return entries;
    }
}
