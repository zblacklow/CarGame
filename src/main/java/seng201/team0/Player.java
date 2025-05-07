package seng201.team0;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

public class Player {
    public String name;
    public int money;
    public int seasonLength;
    public int racesLeft;
    public int averagePlace;
    public ArrayList<Cars> myCars = new ArrayList<>();
    public Dictionary<Parts, Integer> myParts = new Hashtable<>();
    public String difficulty;
    private final ScreenNavigator navigator;
    private ArrayList<Cars> availibleCars = new ArrayList<>();

    public Player(ScreenNavigator navigator) {
        this.navigator = navigator;
        navigator.launchSetupScreen(this);
    }
     public ArrayList<Cars> getAvailableCars() {
        return availibleCars;
     }
}
