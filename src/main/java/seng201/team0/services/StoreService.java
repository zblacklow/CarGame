package seng201.team0.services;

import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

public class StoreService {
    private final Player player;
    public StoreService(Player player) {
        this.player = player;
    }
    public Boolean hasNoCars() {
        return player.getMyCars().isEmpty();
    }
    public Boolean canAffordCar(Cars car) {
        return player.getMoney() >= car.getCost();
    }
    public Boolean ownsCar(Cars car) {
        return player.getMyCars().contains(car);
    }
    public void buyCar(Cars car) {
        if (canAffordCar(car) && !ownsCar(car)) {
            car.buy(player);
            player.setSelectedCar(car);
        }
    }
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
    public Boolean canBuyPart(Parts part) {
        return player.getMoney() >= part.getCost();
    }
    public Boolean canSellPart(Parts part) {
        return player.getMyParts().get(part) > 0;
    }
    public void buyPart(Parts part) {
        if (canBuyPart(part)) {
            part.buy(player);
        }
    }
    public void sellPart(Parts part) {
        if (canSellPart(part)) {
            part.sell(player);
        }
    }
}
