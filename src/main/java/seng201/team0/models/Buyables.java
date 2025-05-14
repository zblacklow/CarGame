package seng201.team0.models;

import seng201.team0.Player;

/**
 * interface for the buyable objects in the shop such as the cars and the parts.
 */
public interface Buyables {
    public void buy(Player player);
    public void sell(Player player);
}
