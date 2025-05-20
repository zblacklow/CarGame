package seng201.team0.models;

import seng201.team0.Player;

/**
 * A class that implements the {@code Buyables} interfaces base class for additional buy-able car
 * parts that increase the value of a specific car function.
 */

public class Parts implements Buyables{
    private final String name;
    private final String upgradeType;
    private final int value;
    private final int cost;

    /**
     * Constructs a new {@code Parts} object with the specified attributes.
     * @param name, the name of the part
     * @param upgradeType, the functionality that the part upgrades
     * @param value, the value the function will increase by.
     * @param cost, the cost of the part
     */
    public Parts(String name, String upgradeType, int value, int cost) {
        this.name = name;
        this.upgradeType = upgradeType;
        this.value = value;
        this.cost = cost;
    }

    /**
     * When the player buys a part, the cost is removed from the player's money,
     * and the part is added to the player's inventory.
     * @param player The player who is buying the part.
     */
    @Override
    public void buy(Player player) {
        if (player.getMoney() >= cost) {
            player.setMoney(player.getMoney()-cost);
            player.myParts.put(this, player.myParts.get(this) + 1);
        }
    }

    /**
     * when the player sells a part the cost is added to the players money, and the part is removed from
     * the players inventory.
     * @param player, Player
     */
    @Override
    public void sell(Player player) {
        player.setMoney(player.getMoney() + cost);
        player.myParts.put(this, player.myParts.get(this) - 1);
    }

    /**
     * returns the name of the part.
     * @return Car name
     */
    public String getName() {
        return name;
    }

    /**
     * returns what feature of the car the part can upgrade and add value to.
     * @return Car feature
     */
    public String getUpgradeType() {
        return upgradeType;
    }

    /**
     * returns the value that the cars feature will increase by when the part is added to the car.
     * @return part value
     */
    public int getValue() {
        return value;
    }

    /**
     * returns the cost of the part.
     * @return part Cost
     */
    public int getCost() {
        return cost;
    }
    /**
     * Adds an upgrade part onto the list of upgrades on a car if the upgrade doesn't increase the
     * function over 100%. Otherwise, cant add the part and suggests to sell it.
     * @param cars, the car that is being upgraded
     */
    public void addValue(seng201.team0.models.Cars cars) {}
}
