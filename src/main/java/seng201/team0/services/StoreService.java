package seng201.team0.services;

import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

public class StoreService {
    private Player player;
    public StoreService(Player player) {
        this.player = player;
    }
    public Boolean hasNoCars() {
        if (player.getMyCars().isEmpty()) {
            return true;
        }else {
            return false;
        }
    }
    public Boolean canBuyCar(Cars car) {
        if (player.getMoney() >= car.getCost()) {
            return true;
        }
        return false;
    }
    public Boolean ownsCar(Cars car) {
        if (player.getMyCars().contains(car)) {
            return true;
        }
        return false;
    }
    public void buyCar(Cars car) {
            car.buy(player);
            player.setSelectedCar(car);
    }
    public void sellCar(Cars car) {
        car.sell(player);
    }
    public Boolean canBuyPart(Parts part) {
        if (player.getMoney() >= part.getCost()) {
            return true;
        }
        return false;
    }
    public Boolean canSellPart(Parts part) {
        if (player.getMyParts().get(part) > 0) {
            return true;
        }
        return false;
    }
    public void buyPart(Parts part) {
        part.buy(player);
    }
    public void sellPart(Parts part) {
        part.sell(player);
    }
}
