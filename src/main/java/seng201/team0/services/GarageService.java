package seng201.team0.services;

import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

import static java.lang.Math.min;

/**
 * A service class for the actions available to the player within the garage.
 */
public class GarageService {
    private final Player player;

    /**
     * sets up a garage service
     * @param player, the current player
     */
    public GarageService(Player player) {
        this.player = player;
    }

    /**
     * refuels the car upto a value of 100.
     * @param car, the car being refueled
     */
    public void refuel(Cars car) {
        if (!hasMaxFuel(car) && player.getMoney() >= 50) {
            double fuel = min(100, car.getFuel() + 50);
            car.setFuel(fuel);
            player.setMoney(player.getMoney() - 50);
        }
    }

    /**
     *returns whether the selected car is broken.
     * @param car, the selected car
     * @return true or false
     */
    public Boolean carIsBroken(Cars car) {
        return car.getIsBroken();
    }

    /**
     * fixers the car if it is broken and the player can afford it.
     * @param car, broken car
     * @return true or false
     */
    public Boolean fixCar(Cars car) {
        if (player.getMoney() >= 1000){
            car.setIsBroken(false);
            player.setMoney(player.getMoney() - 1000);
            return true;
        }else{
            return false;
        }
    }

    /**
     * determines if the player has no parts
     * @param parts, specific part
     * @return true or false
     */
    public Boolean hasNoParts(Parts parts) {
        return player.getMyParts().get(parts) == 0;
    }

    /**
     * determines of the current car is equal to the selected car.
     * @param car current car
     * @return true or false
     */
    public Boolean isSelectedCar(Cars car) {
        return player.getSelectedCar().equals(car);
    }
    /**
     * returns true if the car is full of fuel.
     * @return true or false
     * @param car selected car
     */
    public Boolean hasMaxFuel(Cars car) {
        return car.getFuel() >= 100;
    }

    /**
     * adds a part to a car, returns false if unable to be added.
     * @param car the selected car
     * @param part the choosen part
     * @return true or false
     */
    public Boolean addUpgrade(Cars car, Parts part) {
        if (!hasNoParts(part)) {
            try {
                car.addUpgrade(part, player);
                player.getMyParts().get(part);
                return true;
            } catch (IllegalArgumentException e) {
                return false;
            }
        }
        return false;
    }

}
