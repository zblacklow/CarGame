package seng201.team0.models;

import seng201.team0.Player;

import java.util.ArrayList;
/**
 * A class that implements the {@code Buyables} that serves as a base class for buy-able cars
 * that allows the setup for subclasses and holds the information about a car.
 */
public class Cars implements Buyables{
    //Parent class of the cars
    private final String name;
    private int speed;
    private int handling;
    private int reliability;
    private int fuelEconomy;
    private int cost;
    private double fuel;
    public ArrayList<Parts> upgrades = new ArrayList<>();
    private Boolean isBroken = false;

    /**
     * constructs a new {@code Cars} object with the specified attributes.
     * @param name, the name of the car
     * @param speed, the speed of the car, takes a value between 0 and 100.
     * @param handling, the handling of the car, takes a value between 0 and 100
     * @param reliability, the reliability of the car, takes a value between 0 and 100.
     * @param fuelEconomy, the fuelEconomy of the car, takes a value between 0 and 100.
     * @param cost, the cost of the car.
     */
    public Cars(String name, int speed, int handling, int reliability, int fuelEconomy, int cost) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.cost = cost;
        this.fuel = 100;
    }

    /**
     * takes the selected part {@param parts} and the current car {@param player} and adds the upgrade
     * to the car.
     */
    public void addUpgrade(Parts parts, Player player) {
        // takes the part, finds what it upgrades, adds upgrade amount to variable unless it'll go over 100%.
        // prints error - asks to sell, or if works adds to upgrade list.
        upgrades.add(parts);
        parts.addValue(this);
        player.getMyParts().put(parts, player.getMyParts().get(parts) - 1);
        this.cost += parts.cost;
    }

    /**
     * When a car is bought from the shop the players {@param player} money and inventory are updated.
     */
    @Override
    public void buy(Player player) {
        if (player.getMoney() >= cost) {
            player.setMoney(player.getMoney()-cost);
            player.myCars.add(this);
        }
    }

    /**
     * when the player {@param player} sells a car the players money and inventory are updated
     */
    @Override
    public void sell(Player player) {
        player.setMoney(player.getMoney()+ cost);
        player.myCars.remove(this);
    }

    public String getName() {
        return name;
    }
    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public int getHandling() {
        return handling;
    }
    public void setHandling(int handling) {
        this.handling = handling;
    }
    public int getReliability() {
        return reliability;
    }
    public void setReliability(int reliability) {
        this.reliability = reliability;
    }
    public int getFuelEconomy() {
        return fuelEconomy;
    }
    public void setFuelEconomy(int fuelEconomy) {
        this.fuelEconomy = fuelEconomy;
    }
    public int getCost() {
        return cost;
    }
    public double getFuel() {
        return fuel;
    }
    public void setFuel(double fuel) {
        this.fuel = fuel;
    }
    public void setIsBroken(Boolean isBroken) {
        this.isBroken = isBroken;
    }
    public Boolean getIsBroken() {
        return isBroken;
    }

}
