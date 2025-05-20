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

    /**
     * creates a class object
     * @param hours, how many hours the race takes
     * @param entries, how many entries the race has
     * @param prizeMoney, the amount of prize money for first place.
     */
    public Race(int hours, int entries, int prizeMoney) {
        this.hours = hours;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
    }

    /**
     * sets the list of routes for a given race in the form of a list.
     *@param routes, available routes
     */
    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    /**
     * returns the amount of prize money that first place would win from the given race.
     * @return PrizeMoney
     */
    public int getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * returns the list of routes for a given race.
     * @return routes
     */
    public List<Route> getRoutes() {
        return routes;
    }

    /**
     * sets a list of scores needed to place
     * @param places, a list of scores
     */
    public void setPlaces(List<Integer> places) {
        this.places = places;
    }

    /**
     * returns a list of places
     * @return places
     */
    public List<Integer> getPlaces() {
        return places;
    }

    /**
     * returns the amount of hours a race takes
     * @return hours
     */
    public int getHours() {
        return hours;
    }

    /**
     * returns the amount of entries in the specific race
     * @return entries
     */
    public int getEntries() {
        return entries;
    }
}
