package seng201.team0.models;

import java.util.Random;

/**
 * A class for the random events that could occur within the race.
 */
public class RandomEvent {
    private String eventName;
    private String message;
    private int eventID;
    private Cars currentCar;
    private Boolean endRace = false;
    private Boolean contineRace = true;
    private int money;

    /**
     * the initiator class for random events that takes the current car as its parameter, there is a
     * chance that the plat=yer current car breaks down depending on the reliability. Otherwise a storm
     * could end the race, a traveller is stranded on the road or it would be a safe event.
     * @param currentCar
     */
    public RandomEvent(Cars currentCar) {
        this.currentCar = currentCar;
        Random rand = new Random();
        eventID = rand.nextInt(4)+1;
        if (eventID == 1) {
            Random random = new Random();
            if (this.currentCar.getReliability() < random.nextInt(80)+20) {
                eventName = "Breakdown";
                message = "You have broken down, do you want pay $1000 to fix it? You will also gain a time penalty";
                currentCar.setIsBroken(true);
                money = -1000;
                contineRace = false;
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
            endRace = true;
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
        else if (eventID == 7) {
            eventName = "You're safe";
            message = "Look out the window at the beautiful view";
        }
    }

    /**
     * returns the name of the random event
     * @return
     */
    public String getEventName() {
        return eventName;
    }

    /**
     * returns the random events message that will be displayed to the player.
     * @return
     */
    public String getMessage() {
        return message;
    }

    /**
     * returns the ID of the event, this allows for randomisation of events being dispayed and communication
     * with the race controller.
     * @return
     */
    public int getEventID() {
        return eventID;
    }

    /**
     * returns the money that is either gained or spent on the event.
     * @return
     */
    public int getMoney() {
        return money;
    }

    /**
     * tell the race controller to end the race if the car breaks down and the player chooses not
     * to fix it.
     * @return
     */
    public Boolean getContineRace() {
        return contineRace;
    }

}
