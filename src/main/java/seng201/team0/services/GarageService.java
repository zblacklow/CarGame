package seng201.team0.services;

import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

import static java.lang.Math.min;

public class GarageService {
    private final Player player;
    public GarageService(Player player) {
        this.player = player;
    }
    public void refuel(Cars car) {
        if (!hasMaxFuel(car) && player.getMoney() >= 50) {
            double fuel = min(100, car.getFuel() + 50);
            car.setFuel(fuel);
            player.setMoney(player.getMoney() - 50);
        }
    }
    public Boolean carIsBroken(Cars car) {
        return car.getIsBroken();
    }
    public Boolean fixCar(Cars car) {
        if (player.getMoney() >= 1000){
            car.setIsBroken(false);
            player.setMoney(player.getMoney() - 1000);
            return true;
        }else{
            return false;
        }
    }
    public Boolean hasNoParts(Parts parts) {
        return player.getMyParts().get(parts) == 0;
    }
    public Boolean isSelectedCar(Cars car) {
        return player.getSelectedCar().equals(car);
    }
    public Boolean hasMaxFuel(Cars car) {
        return car.getFuel() >= 100;
    }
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
