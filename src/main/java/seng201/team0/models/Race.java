package seng201.team0.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class for the races avalible for the player and holds information about them. Each race has two
 * routes for the players to choose from and each race has the specfified features.
 */
public class Race {
    private int hours;
    private int entries;
    private int prizeMoney;
    public List<Route> routes;
    public List<Integer> places = new ArrayList<>();
    public Race(int hours, int entries, int prizeMoney) {
        this.hours = hours;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
    }

    /**
     * sets the list of routes for a given race in the form of a list.
     * @param routes
     */
    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    /**
     * returns the amount of prize money that first place would win from the given race.
     * @return
     */
    public int getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * returns the list of routes for a given race.
     * @return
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
