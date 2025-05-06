package seng201.team0.models;

import java.util.ArrayList;
public class Cars {
    //Parent class of the cars
    public String name;
    public int speed;
    public int handling;
    public int reliability;
    public int fuelEconomy;
    public int cost;
    public ArrayList<Parts> upgrades = new ArrayList<>();

    public Cars(String name, int speed, int handling, int reliability, int fuelEconomy, int cost) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.cost = cost;
    }
    public void addUpgrade(Parts parts) {
        // takes the part, finds what it upgrades, adds upgrade amount to variable unless it'll go over 100%.
        // prints error - asks to sell, or if works adds to upgrade list.

        upgrades.add(parts);
        parts.addValue(this);
    }
    public static void main(String[] args) {
        Cars car = new GoodishCar();
        HandlingPart part = new HandlingPart();
        car.addUpgrade(part);
        System.out.println(car.handling);
    }


}
