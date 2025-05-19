package seng201.team0.models;

import seng201.team0.Player;


import java.io.Serializable;
import java.util.*;

/**
 * A class that impliments the {@code Buyables} interfaces base class for additional buyable car parts that increase the value of a specific
 * car function.
 */

public class Parts implements Buyables{
    public String name;
    public String upgradeType;
    public int value;
    public int cost;

    /**
     * Constructs a new {@code Parts} object with the specified attributes.
     * @param name
     * @param upgradeType
     * @param value
     * @param cost
     */
    public Parts(String name, String upgradeType, int value, int cost) {
        this.name = name;
        this.upgradeType = upgradeType;
        this.value = value;
        this.cost = cost;
    }

    /**
     * when the player buys a part, the cost is removed from the players money and the part is added to
     * the players inventory.
     * @param player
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
     * @param player
     */
    @Override
    public void sell(Player player) {
        player.setMoney(player.getMoney() + cost);
        player.myParts.put(this, player.myParts.get(this) - 1);
    }

    /**
     * returns the name of the part.
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * returns what feature of the car the part can upgrade and add value to.
     * @return
     */
    public String getUpgradeType() {
        return upgradeType;
    }

    /**
     * returns the value that the cars feature will increase by when the part is added to the car.
     * @return
     */
    public int getValue() {
        return value;
    }

    /**
     * returns the cost of the part.
     * @return
     */
    public int getCost() {
        return cost;
    }
    /**
     * Adds an upgrade part onto the list of upgrades if the upgrade doesn't increase the
     * function over 100%. Otherwise, cant add the part and suggests to sell it.
     * @param cars
     */
    public void addValue(seng201.team0.models.Cars cars) {}
}
