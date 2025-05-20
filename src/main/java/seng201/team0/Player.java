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

    /**
     * returns the name of the player
     * @return Player name
     */
    public String getName(){
        return name;
    }

    /**
     * returns that amount of money the player has.
     * @return player money
     */
    public int getMoney(){
        return money;
    }

    /**
     * sets the amount of money the player has
     * @param money current money
     */
    public void setMoney(int money){
        this.money = money;
    }

    /**
     * returns the season length the player selected during the set-up of the game.
     * @return season length
     */
    public int getSeasonLength(){
        return seasonLength;
    }
    /**
     * returns the amount of races the player has left to race
     * @return races left
     */
    public int getRacesLeft(){
        return racesLeft;
    }

    /**
     * sets the amount of races the player has left to race
     * @param racesLeft amount of races left
     */
    public void setRacesLeft(int racesLeft){
        this.racesLeft = racesLeft;
    }

    /**
     * calculates and returns the average place scored by the player.
     * @return average place
     */
    public int getAveragePlace() {
        int sum = 0;
        if (racesCompleted > 0) {
            for (Integer place : places) {sum += place;}
            return (sum / racesCompleted );
        }else{ return 0; }
    }

    /**
     * add a place to the list of places held by the Player
     * @param place new place
     */
    public void setAveragePlace(int place){places.add(place);}

    /**
     * returns the difficulty of the game chosen by the player during setup
     * @return difficulty
     */
    public String getDifficulty(){
        return difficulty;
    }

    /**
     * gets the screen navigator
     * @return screen navigator
     */
    public ScreenNavigator getNavigator(){
        return navigator;
    }

    /**
     * returns the players selected car
     * @return selected car
     */
    public Cars getSelectedCar() {
        return selectedCar;
    }

    /**
     * sets the players selected car
     * @param selectedCar players chosen car
     */
    public void setSelectedCar(Cars selectedCar) {
        this.selectedCar = selectedCar;
    }

    /***
     * returns a list of cars that are available to the Player
     * @return list of available cars
     */
    public List<Cars> getAvailableCars() {
             return availableCars;
    }

    /**
     * returns a list of parts that are available for the player
      * @return list of available parts
     */
    public List<Parts> getAvailableParts() {
        return availableParts;
    }

    /**
     * returns the players parts and amount of parts owned in the form of a dictionary
     * @return dictionary of part
     */
    public Dictionary<Parts, Integer> getMyParts() {
        return myParts;
    }

    /**
     * returns a list of the players cars
     * @return list of players car
     */
    public List<Cars> getMyCars() {
        return myCars;
    }
    /**
     *this method returns a list of two possible sets of races for the player to choose from based on a random
     * number.
     * return list of races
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

    /**
     * returns a list of all the races
     * @return list of races
     */
    public List<Race> getAllRaces() {
        return allRaces;
    }

    /**
     * returns the amount of races the player has completed
     * @return amount of completed races
     */
    public int getRacesCompleted(){
        return racesCompleted;
    }

    /**
     * adds one to the amount of races completed
     */
    public void addRaceCompleted(){
        this.racesCompleted ++;
    }

    /**
     * sets the amount of races the player has completed
     * @param racesCompleted amount of races completed
     */
    public void setRacesCompleted(int racesCompleted){
        this.racesCompleted = racesCompleted;
    }

    /**
     * sets the current race to the one selected by the player
     * @param currentRace selected race
     */
    public void setCurrentRace(Race currentRace) {
        this.currentRace = currentRace;
    }

    /**
     * returns the current race
     * @return race
     */
    public Race getCurrentRace() {
        return currentRace;
    }

    /**
     * sets the current route to the selected route
     * @param currentRoute selected route
     */
    public void setCurrentRoute(Route currentRoute) {
        this.currentRoute = currentRoute;
    }

    /**
     * returns the current route
     * @return route
     */
    public Route getCurrentRoute() {
        return currentRoute;
    }

    /**
     * returns the total amount of prize money won by the player
     * @return prize money
     */
    public int getPrizeMoneyWon(){return prizeMoneyWon;}

    /**
     * sets the amount of prize money won by the player
     * @param money prize money
     */
    public void setPrizeMoneyWon(int money){prizeMoneyWon = money;}

    /**
     * takes the speed and handling of the car, along with the penalties and returns the players
     * place they scored and the prize money they won.
     * @param penalties time penalties earned
     * @return list of place and prize money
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
     * when the setup page is completed the name, season length, difficulty and money are set to the player.
     * @param name, player name
     * @param seasonLength, season length
     * @param difficulty, game difficulty
     * @param money, players money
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
