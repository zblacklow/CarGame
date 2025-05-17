package seng201.team0.gui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Alert;
import javafx.util.Duration;
import seng201.team0.Player;
import seng201.team0.models.RandomEvent;

import java.util.List;
import java.util.Optional;

import static java.lang.Math.*;

/**
 * This is the screen controller which displays the race, this includes progress bars, fuel stops,
 * and random pop-up events.
 */
public class RaceController extends ScreenController{
    @FXML private ProgressBar raceProgressBar;
    @FXML private ProgressBar fuelProgressBar;
    @FXML private Label race1Label;
    @FXML private Label race2Label;
    @FXML private Label race3Label;
    @FXML private Label race4Label;
    @FXML private Label moneyLabel;
    @FXML private Label timePenaltyLabel;

    private Timeline timeline;
    private double fuel = getPlayer().getSelectedCar().getFuel();
    private float progress = 0;
    private double i = round(((double) 1 / (getPlayer().getCurrentRoute().getFuelStops()+ 1))*100.0)/100.0;
    private int penalties = 0;
    private int place;
    private int prizeMoney;

    /**
     * initializes the streen to the begining of the race, sets the backgrond and the fuel and progess
     * bars.
     */
    public void initialize() {
        List<Label> raceImages = List.of(race1Label, race2Label, race3Label, race4Label);
        for (int i = 0; i < raceImages.size(); i++) {
            if (getPlayer().getAllRaces().indexOf(getPlayer().getCurrentRace()) != i) {
                raceImages.get(i).setVisible(false);
            }
        }
        fuelProgressBar.setProgress(getPlayer().getSelectedCar().getFuel()/100);
        moneyLabel.setText(getPlayer().getMoney()+"");
        start();
    }

    /**
     * the race begins when the screen is opened.
     */
    public void start() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1.1-((double) getPlayer().getSelectedCar().getSpeed() /100)), event -> updateRace()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    /**
     * updates the progress of the race along with decreasing the fuel. When the race progresses, random
     * events may occur and so will fuel stops. if the player runs out of fuel or progress is complete the
     * race is ended and place and prizes are awarded to the player as necessary.
     */
    public void updateRace() {
        if (fuel <= 0) {
            timeline.stop();
            showAlert("You're out of fuel");
        }else{
            progress += 0.01F;
            raceProgressBar.setProgress(progress);
            fuel -= (2.5 - ((pow(getPlayer().getSelectedCar().getFuelEfficency(), 2)/5000)));
            getPlayer().getSelectedCar().setFuel((int) fuel);
            fuelProgressBar.setProgress(fuel / 100);
            if (progress >= 1) {
                getPlayer().addRaceCompleted();
                List<Integer> prize = getPrize();
                showAlert("The race is over, good job "+ getPlayer().getName() +"! you are no. "+prize.getFirst()+" and have won $" + prize.getLast() + "!" );
            }
        }

        if (progress >= i && progress <= 0.9) {
            i += round(((double) 1 / (getPlayer().getCurrentRoute().getFuelStops()+ 1))*100.0)/100.0;
            refuel();
        }
        if ( (int) (progress*100) == 30  ||(getPlayer().getDifficulty().equals("Hard")  && (int) (progress*100) == 65) ||  (int) (progress*100) == 85)  {
            timeline.stop();
            RandomEvent event = new RandomEvent(getPlayer().getSelectedCar());
            if (event.getEventID() < 3) {
                if (getPlayer().getMoney() + event.getMoney() < 0) {
                    showAlert("Your car has broken you cannot continue racing...");
                } else {
                    confirmationEvent(event);
                }
            }
            else if (event.getEventID() == 3) {
                showAlert(event.getMessage());
            } else {
                informationEvent(event);
            }
        }
    }
    /**
     * a method to call when a random @param event is needing a confirmation such as yes/no, before moving on,
     * or ending the game.
     */
    public void confirmationEvent(RandomEvent event) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle(event.getEventName());
            alert.setHeaderText(null);
            alert.setContentText(event.getMessage());
            ButtonType yesButton = new ButtonType("Yes");
            ButtonType noButton = new ButtonType("No");
            alert.getButtonTypes().setAll(yesButton, noButton);
            Optional<ButtonType> result = alert.showAndWait();
            result.ifPresent(response -> {
                if (response == yesButton) {
                    getPlayer().setMoney(getPlayer().getMoney() + event.getMoney());
                    moneyLabel.setText(getPlayer().getMoney() + "");
                    penalties++;
                    timePenaltyLabel.setText(penalties+"");
                    timeline.play();
                    getPlayer().getSelectedCar().setIsBroken(false);
                } else if (!event.getContineRace()) {
                    showAlert("Your car has broken you cannot continue racing...");
                } else {
                    timeline.play();
                }
            });
        });
    }

    /**
     *a method for a random @param event that only takes yes as a response and will continue the race.
     */
    public void informationEvent(RandomEvent event) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(event.getEventName());
            alert.setHeaderText(null);
            alert.setContentText(event.getMessage());
            alert.showAndWait();
            if (event.getEventID() == 4) {
                penalties++;
                timePenaltyLabel.setText(penalties+"");
            }
            timeline.play();

        });
    }

    public List<Integer> getPrize(){
        timeline.stop();
        int carValue = getPlayer().getSelectedCar().getSpeed() + getPlayer().getSelectedCar().getHandling() - (penalties*5);
        for (int v = 0; v < getPlayer().getCurrentRace().getPlaces().size(); v++){
            if (getPlayer().getCurrentRace().getPlaces().get(v) >= (carValue)){
                place = v + 1;
                getPlayer().setAveragePlace(place);
            }
        }
        if (place <= 3){prizeMoney = getPlayer().getCurrentRace().getPrizeMoney() - (300*(place-1));
            getPlayer().setMoney(getPlayer().getMoney() + prizeMoney);
            getPlayer().setPrizeMoneyWon(getPlayer().getPrizeMoneyWon() + prizeMoney);}
        else{prizeMoney = 0;}
        return List.of(place, prizeMoney);
    }



    public void refuel() {
        timeline.stop();
        if (getPlayer().getMoney() < 50){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Refuel");
            alert.setHeaderText(null);
            alert.setContentText("You don't have enough money to refuel, keep racing");
            alert.show();
            timeline.play();
        } else {
            Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Refuel");
                alert.setHeaderText(null);
                alert.setContentText("Do you want to refuel " + getPlayer().getSelectedCar().getName() + " for $50? and 1 time penalty?");

                ButtonType yesButton = new ButtonType("Yes");
                ButtonType noButton = new ButtonType("No");
                alert.getButtonTypes().setAll(yesButton, noButton);
                Optional<ButtonType> result = alert.showAndWait();


            result.ifPresent(response -> {
                    if (response == yesButton) {
                        fuel = min(100, getPlayer().getSelectedCar().getFuel()+50);
                        getPlayer().getSelectedCar().setFuel(fuel);
                        fuelProgressBar.setProgress(fuel / 100);
                        getPlayer().setMoney(getPlayer().getMoney() - 50);
                        moneyLabel.setText(getPlayer().getMoney()+"");
                        penalties++;
                        timePenaltyLabel.setText(penalties+"");
                    }
                timeline.play();
        });}); }

    }
    /**
     * shows an alert and displays @param message, takes player to home or end screen depending on
     */
    public void showAlert(String message) {
        timeline.stop();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
        getPlayer().setRacesLeft(getPlayer().getRacesLeft() - 1);
        if ((getPlayer().getRacesLeft() == 0)) {
            getPlayer().getNavigator().launchEndScreen(getPlayer());
        }else {
            getPlayer().getNavigator().launchHomeScreen(getPlayer());
        }
    }
    public RaceController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/race.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race";
    }
}
