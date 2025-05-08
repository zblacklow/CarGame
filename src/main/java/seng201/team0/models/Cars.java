package seng201.team0.models;

/**
 * A base class for buyable cars that serves as the set up for subclasses and holds
 * the information about a car.
 */

import seng201.team0.Player;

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

    /**
     * constructs a new {@code Cars} object with the specified attributes.
     * @param name
     * @param speed
     * @param handling
     * @param reliability
     * @param fuelEconomy
     * @param cost
     */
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
    public void buy(Player player) {
        if (player.money >= cost) {
            player.money -= cost;
            player.myCars.add(this);
        }
    }
    public void sell(Player player) {
        player.money += cost;
        player.myCars.remove(this);
    }

    public String getName() {
        return name;
    }
    public String getSpeed() {
        return speed+"";
    }
    public String getHandling() {
        return handling+"";
    }
    public String getReliability() {
        return reliability+ "";
    }
    public String getFuelEfficency() {
        return fuelEconomy+"";
    }
    public String getCost() {
        return cost+"";
    }

    public static void main(String[] args) {
        Cars car = new GoodishCar();
        HandlingPart part = new HandlingPart();
        car.addUpgrade(part);
        System.out.println(car.getHandling());
    }




}
