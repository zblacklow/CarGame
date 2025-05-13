package seng201.team0.models;

import java.util.Random;

public class RandomEvent {
    private String eventName;
    private String message;
    private int eventID;
    private Cars currentCar;
    private Boolean endRace = false;
    private Boolean contineRace = true;
    private int money;
    public RandomEvent(Cars currentCar) {
        this.currentCar = currentCar;
        Random rand = new Random();
        eventID = rand.nextInt(4)+1;
        if (eventID == 1) {
            Random random = new Random();
            if (this.currentCar.getReliability() < random.nextInt(80)+20) {
                eventName = "Breakdown";
                message = "You have broken down, do you want pay $1000 to fix it?";
                currentCar.setIsBroken(true);
                money = -1000;
                contineRace = false;
            }else{
                eventID = 4;
                eventName = "You're safe";
                message = "You have passed a car Yay!!!";
            }
        }
        else if (eventID == 2) {
            eventName = "Stranded Traveler";
            message = "Stranded traveler bob wants a ride, will you pick him up?";
            money = 500;
        }
        else if (eventID == 3) {
            eventName = "Weather Warning";
            message = "A storm has started you must retire form the race";
            endRace = true;
        }
        else {
            eventName = "You're safe";
            message = "You see your mum cheering you on";
        }
    }
    public String getEventName() {
        return eventName;
    }
    public String getMessage() {
        return message;
    }
    public int getEventID() {
        return eventID;
    }
    public int getMoney() {
        return money;
    }
    public Boolean getEndRace() {
        return endRace;
    }
    public Boolean getContineRace() {
        return contineRace;
    }

}
