package seng201.team0.models;

import seng201.team0.Player;

/**
 * A class that implements the {@code Buyables} interfaces base class for additional buy-able car
 * parts that increase the value of a specific car function.
 */

public class Parts implements Buyables{
    public String name;
    public String upgradeType;
    public int value;
    public int cost;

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
     * when the player buys a part, the cost is removed from the players {@param player} money and the part is added to
     * the players inventory.
     */
    @Override
    public void buy(Player player) {
        if (player.getMoney() >= cost) {
            player.setMoney(player.getMoney()-cost);
            player.myParts.put(this, player.myParts.get(this) + 1);
        }
    }

    /**
     * when the player sells a part the cost is added to the players {@param player} money, and the part is removed from
     * the players inventory.
     */
    @Override
    public void sell(Player player) {
        player.setMoney(player.getMoney() + cost);
        player.myParts.put(this, player.myParts.get(this) - 1);
    }

    /**
     * @return the name of the part.
     */
    public String getName() {
        return name;
    }

    /**
     * @return what feature of the car the part can upgrade and add value to.
     */
    public String getUpgradeType() {
        return upgradeType;
    }

    /**
     * @return the value that the cars feature will increase by when the part is added to the car.
     */
    public int getValue() {
        return value;
    }

    /**
     * @return the cost of the part.
     */
    public int getCost() {
        return cost;
    }
    /**
     * Adds an upgrade part onto the list of upgrades on a {@param cars} if the upgrade doesn't increase the
     * function over 100%. Otherwise, cant add the part and suggests to sell it.
     */
    public void addValue(seng201.team0.models.Cars cars) {}
}
