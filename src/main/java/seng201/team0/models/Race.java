package seng201.team0.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Collection;

public class Race {
    private int hours;
    private int entries;
    private int prizeMoney;
    public List<Route> routes;
    public Race(int hours, int entries, int prizeMoney) {
        this.hours = hours;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
        List<Route> availableRoutes = List.of(new Route("Windy Course",10,1,"hard"), new Route("Icy Course",6,1,"Very hard"), new Route("Straight Course",20,4,"Easy"), new Route("Hilly Course",12,3,"Easyish"), new Route("Basic Course",14,2,"normal") );
        List<Route> copy = new ArrayList<>(availableRoutes);
        Collections.shuffle(copy);
        routes = availableRoutes.subList(0, 2);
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
