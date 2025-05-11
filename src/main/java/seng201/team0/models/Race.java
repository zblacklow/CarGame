package seng201.team0.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race {
    private int hours;
    private int entries;
    private int prizeMoney;
    public List<Route> routes;
    public Race(int hours, int entries, int prizeMoney) {
        this.hours = hours;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
    }
    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }
    public int getHours() {
        return hours;
    }
    public int getEntries() {
        return entries;
    }
    public int getPrizeMoney() {
        return prizeMoney;
    }
    public List<Route> getRoutes() {
        return routes;
    }

}
