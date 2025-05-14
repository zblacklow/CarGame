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
}
