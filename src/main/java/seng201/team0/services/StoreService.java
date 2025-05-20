package seng201.team0.services;

import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

/**
 * service class for the actions available to the player while in the store
 */
public class StoreService {
    private final Player player;

    /**
     * sets up a store service
     * @param player, the current player
     */
    public StoreService(Player player) {
        this.player = player;
    }

    /**
     * returns true if the player has no cars.
     * @return true or false
     */
    public Boolean hasNoCars() {
        return player.getMyCars().isEmpty();
    }

    /**
     * returns true if a player has enough money to afford the selected car
     * @param car, the selected car
     * @return true or false
     */
    public Boolean canAffordCar(Cars car) {
        return player.getMoney() >= car.getCost();
    }

    /**
     * returns true if the player owns the selected car
     * @param car, selected car
     * @return true or false
     */
    public Boolean ownsCar(Cars car) {
        return player.getMyCars().contains(car);
    }

    /**
     * buys the selected car
     * @param car selected car
     */
    public void buyCar(Cars car) {
        if (canAffordCar(car) && !ownsCar(car)) {
            car.buy(player);
            player.setSelectedCar(car);
        }
    }

    /**
     * sells the selected car
     * @param car selected car
     */
    public void sellCar(Cars car) {
        if (ownsCar(car)) {
            car.sell(player);
        }
        if (!hasNoCars()) {
            player.setSelectedCar(player.getMyCars().getFirst());
        }
        else{
            player.setSelectedCar(null);
        }
    }

    /**
     * returns true if the player can buy the selected part
     * @param part selected part
     * @return true or false
     */
    public Boolean canBuyPart(Parts part) {
        return player.getMoney() >= part.getCost();
    }

    /**
     * returns true if player can sell parts
     * @param part, selling part
     * @return true or false
     */
    public Boolean canSellPart(Parts part) {
        return player.getMyParts().get(part) > 0;
    }

    /**
     * determines if player can buy parts
     * @param part buying part
     */
    public void buyPart(Parts part) {
        if (canBuyPart(part)) {
            part.buy(player);
        }
    }

    /**
     * sell the selected part
     * @param part selected part
     */
    public void sellPart(Parts part) {
        if (canSellPart(part)) {
            part.sell(player);
        }
    }
}
