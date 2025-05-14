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
    public void refuel() {
        double fuel = min(100, player.getSelectedCar().getFuel()+50);
        player.getSelectedCar().setFuel(fuel);
        player.setMoney(player.getMoney() - 50);
    }
    public Boolean carIsBroken(Cars car) {
        return car.getIsBroken();
    }
    public Boolean hasNoParts(Parts parts) {
        return player.getMyParts().get(parts) == 0;
    }
    public Boolean isSelectedCar(Cars car) {
        return player.getSelectedCar().equals(car);
    }
    public Boolean hasMaxFuel(Cars car) {
        return player.getSelectedCar().getFuel() >= 100;
    }
    public Boolean addUpgrade(Cars car, Parts part) {
        try {
            car.addUpgrade(part, player);
            player.getMyParts().get(part);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }

}
