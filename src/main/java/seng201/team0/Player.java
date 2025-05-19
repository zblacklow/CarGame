package seng201.team0;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.*;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;

/**
 * Main Class for the player of the game that holds information about the players, races, routes, name,
 * money, chosen difficulty, and their inventory.
 */
public class Player {
    private String name;
    private int money;
    private int seasonLength;
    private int racesLeft;
    public List<Integer> places = new ArrayList<>();
    private Cars selectedCar;
    public ArrayList<Cars> myCars = new ArrayList<>();
    public Dictionary<Parts, Integer> myParts = new Hashtable<>();
    private String difficulty;
    private ScreenNavigator navigator;
    private final List<Cars> availableCars = List.of(new GreatCar(), new GoodishCar(), new BadishCar(), new PoorCar());
    private final List<Parts> availableParts = List.of(new HandlingPart(), new ReliabilityPart(), new SpeedPart(), new FuelEfficiencyPart());
    private Race currentRace;
    private Route currentRoute;
    private int prizeMoneyWon;
    private int racesCompleted;
    private Race race1;
    private Race race2;
    private Race race3;
    private Race race4;
    private List<Race> allRaces = new ArrayList<>();

    /**
     * calls to the player class without a navigator input for testing implication.
     */
    public Player() {
        for (Parts part : availableParts) {
            myParts.put(part, 0);}
    }

    /**
     *Creates a player with the @param navigator for a new player to be created and hold the possible
     * races and routes.
     */
    public Player(ScreenNavigator navigator) {
        for (Parts part : availableParts) {
            myParts.put(part, 0);
        }
        race1 = new Race(5,4,1500);
        race1.setRoutes(List.of(new Route("Winding Road Route", 450, 2, "Hard"), new Route("Scenic Route", 400, 3, "Medium")));
        race1.setPlaces(List.of(200,150, 125, 90, 70, 55));
        race2 = new Race(7,3,2100);
        race2.setRoutes(List.of(new Route("Lonely Road", 700, 4, "Easy"), new Route("Dusty Route", 650, 3, "Medium")));
        race2.setPlaces(List.of(200, 100, 80, 50));
        race3 = new Race(3,6,900);
        race3.setRoutes(List.of(new Route("Coastal Route", 250, 1, "Hard"), new Route("Smooth sailing Route", 300, 3, "Easy")));
        race3.setPlaces(List.of(200, 130, 110, 95, 80,55, 45));
        race4 = new Race(7,5,1800);
        race4.setRoutes(List.of(new Route("Mountain Escape Road", 750, 4, "Easy"), new Route("Foggy Route", 600, 2, "Hard")));
        race4.setPlaces(List.of(200,115,90,60,30));
        allRaces = List.of(race1, race2, race3, race4);
        this.navigator = navigator;
        navigator.launchSetupScreen(this);
    }

    public String getName(){
        return name;
    }
    public int getMoney(){
        return money;
    }
    public void setMoney(int money){
        this.money = money;
    }
    public int getSeasonLength(){
        return seasonLength;
    }
    public int getRacesLeft(){
        return racesLeft;
    }
    public void setRacesLeft(int racesLeft){
        this.racesLeft = racesLeft;
    }

    /**
     * calculates and @returns the average place scored by the player.
     */
    public int getAveragePlace() {
        int sum = 0;
        if (racesCompleted > 0) {
            for (Integer place : places) {sum += place;}
            return (sum / racesCompleted );
        }else{ return 0; }
    }
    public void setAveragePlace(int place){places.add(place);}
    public String getDifficulty(){
        return difficulty;
    }
    public ScreenNavigator getNavigator(){
        return navigator;
    }
    public Cars getSelectedCar() {
        return selectedCar;
    }
    public void setSelectedCar(Cars selectedCar) {
        this.selectedCar = selectedCar;
    }
    public List<Cars> getAvailableCars() {
             return availableCars;
     }
    public List<Parts> getAvailableParts() {
        return availableParts;
    }
    public Dictionary<Parts, Integer> getMyParts() {
        return myParts;
    }
    public List<Cars> getMyCars() {
        return myCars;
    }

    /**
     *this method @returns a list of two possible sets of races for the player to choose from based on a random
     * number.
     */
    public List<Race> getAvailableRaces() {
        Random random = new Random();
        int randomNumber = random.nextInt(2);
        List<Race> availableRaces;
        if (randomNumber == 0) {
            availableRaces = List.of(race1, race2, race3);
        }else{
            availableRaces = List.of(race1, race2, race4);
        }
        return availableRaces;
    }
    public List<Race> getAllRaces() {
        return allRaces;
    }
    public int getRacesCompleted(){
        return racesCompleted;
    }
    public void addRaceCompleted(){
        this.racesCompleted ++;
    }
    public void setRacesCompleted(int racesCompleted){
        this.racesCompleted = racesCompleted;
    }

    public void setCurrentRace(Race currentRace) {
        this.currentRace = currentRace;
    }
    public Race getCurrentRace() {
        return currentRace;
    }
    public void setCurrentRoute(Route currentRoute) {
        this.currentRoute = currentRoute;
    }
    public Route getCurrentRoute() {
        return currentRoute;
    }
    public int getPrizeMoneyWon(){return prizeMoneyWon;}
    public void setPrizeMoneyWon(int money){prizeMoneyWon = money;}

    /**
     * takes the speed and handling of the car, along with the @param penalties and @returns the players
     * place they scored and the prize money they won.
     */
    public List<Integer> getPrize(int penalties){
        int place = 0;
        int prizeMoney = 0;
        int carValue = this.getSelectedCar().getSpeed() + this.getSelectedCar().getHandling() - (penalties*5);
        for (int v = 0; v < this.getCurrentRace().getPlaces().size(); v++){
            if (this.getCurrentRace().getPlaces().get(v) >= (carValue)){
                place = v + 1;
            }
        }
        if (place <= 3){prizeMoney = this.getCurrentRace().getPrizeMoney() - (300*(place-1));
            this.setMoney(this.getMoney() + prizeMoney);
            this.setPrizeMoneyWon(this.getPrizeMoneyWon() + prizeMoney);}
        this.setAveragePlace(place);
        return List.of(place, prizeMoney);
    }

    /**
     * when the setup page is completed the @param name, @param seasonLength, @param difficulty
     * and @param money are set to the player.
     */
     public void onSetupComplete(String name, int seasonLength, String difficulty, int money) {
        this.name = name;
        this.seasonLength = seasonLength;
        this.racesLeft = seasonLength;
        this.difficulty = difficulty;
        this.money = money;
        navigator.launchStoreScreen(this);
     }

}
