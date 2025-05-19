package seng201.team0.models;

import java.util.Random;

/**
 * A class for the random events that could occur within the race.
 */
public class RandomEvent {
    private int eventID;
    private final String eventName;
    private final String message;
    private Boolean continueRace = true;
    private int money;

    /**
     * the initiator class for random events that takes the current car {@param currentCar}, there is a
     * chance that the plat=yer current car breaks down depending on the reliability. Otherwise, a storm
     * could end the race, a traveller is stranded on the road, or it would be a safe event.
     */
    public RandomEvent(Cars currentCar) {
        Random rand = new Random();
        eventID = rand.nextInt(7)+1;
        if (eventID == 1) {
            Random random = new Random();
            if (currentCar.getReliability() < random.nextInt(80)+20) {
                eventName = "Breakdown";
                message = "You have broken down, do you want pay $1000 to fix it? You will also gain a time penalty";
                currentCar.setIsBroken(true);
                money = -1000;
                continueRace = false;
            }else{
                eventID = 8;
                eventName = "You're safe";
                message = "You have passed a car Yay!!!";
            }
        }
        else if (eventID == 2) {
            eventName = "Stranded Traveler";
            message = "Stranded traveler bob wants a ride, will you pick him up for 1 time penalty?";
            money = 500;
        }
        else if (eventID == 3) {
            eventName = "Weather Warning";
            message = "A storm has started you must retire form the race";
        }
        else if (eventID == 4) {
            eventName = "Construction ahead";
            message = "There is construction ahead, take a detour and 1 time penalty";
        }
        else if (eventID == 5) {
            eventName = "You're safe";
            message = "You see your mum cheering you on";
        }
        else if (eventID == 6) {
            eventName = "You're safe";
            message = "There is a storm on the other route, you have avoided it for now...";
        }
        else {
            eventName = "You're safe";
            message = "Look out the window at the beautiful view";
        }
    }

    /**
     * @return the name of the random event
     */
    public String getEventName() {
        return eventName;
    }

    /**
     * @return the random events message that will be displayed to the player.
     */
    public String getMessage() {
        return message;
    }

    /**
     * @return the ID of the event, this allows for randomisation of events being displayed and communication
     * with the race controller.
     */
    public int getEventID() {
        return eventID;
    }

    /**
     * @return the money that is either gained or spent on the event.
     */
    public int getMoney() {
        return money;
    }

    /**
     * @return if the player gets to continue their race or not based on their actions.
     */
    public Boolean getContinueRace() {
        return continueRace;
    }

}
