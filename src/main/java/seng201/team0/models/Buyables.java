package seng201.team0.models;

import seng201.team0.Player;

/**
 * interface for the buy-able objects in the shop such as the cars and the parts.
 */
public interface Buyables {
    void buy(Player player);
    void sell(Player player);
}
