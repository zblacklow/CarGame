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
import seng201.team0.models.Route;

import java.util.List;
import java.util.Optional;

import static java.lang.Math.*;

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
    private final Route currentRoute = getPlayer().getCurrentRoute();
    private int penalties = 0;
    private int place;
    private int prizeMoney;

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
    public void start() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1.1-((double) getPlayer().getSelectedCar().getSpeed() /100)), event -> updateRace()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
    public void updateRace() {
        if (fuel <= 0) {
            timeline.stop();
            showAlert("You're out of fuel");
        }else{
            progress += 0.01;
            raceProgressBar.setProgress(progress);
            fuel -= (2.5 - ((pow(getPlayer().getSelectedCar().getFuelEfficency(), 2)/5000)));
            getPlayer().getSelectedCar().setFuel((int) fuel);
            fuelProgressBar.setProgress(fuel / 100);
            if (progress >= 1) {
                timeline.stop();
                int carValue = getPlayer().getSelectedCar().getSpeed() + getPlayer().getSelectedCar().getHandling() - (penalties*5);
                for (int v = 0; v < getPlayer().getCurrentRace().getPlaces().size(); v++){
                    if (getPlayer().getCurrentRace().getPlaces().get(v) >= (carValue)){
                        place = v + 1;
                        getPlayer().setAveragePlace(place);
                        if (v <= 2){prizeMoney = getPlayer().getCurrentRace().getPrizeMoney() - (300*v);
                            getPlayer().setMoney(getPlayer().getMoney() + prizeMoney);
                            getPlayer().setPrizeMoneyWon(getPlayer().getPrizeMoneyWon() + prizeMoney);}
                        else{prizeMoney = 0;}
                    }
                }
                showAlert("The race is over, good job "+ getPlayer().getName() +"! you are no. "+place+" and have won $" + prizeMoney + "!" );
            }
        }

        if (progress >= i && progress <= 0.9) {
            i += round(((double) 1 / (getPlayer().getCurrentRoute().getFuelStops()+ 1))*100.0)/100.0;
            refuel();
        }
        if ( (int) (progress*100) == 30  ||(getPlayer().getDifficulty().equals("Hard")  && (int) (progress*100) == 60) ||  (int) (progress*100) == 85)  {
            timeline.stop();
            RandomEvent event = new RandomEvent(getPlayer().getSelectedCar());
            if (event.getEventID() == 3) {
                showAlert(event.getMessage());
            }
            else if (event.getEventID() >= 4) {
                Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle(event.getEventName());
                alert.setHeaderText(null);
                alert.setContentText(event.getMessage());
                alert.show();
                    timeline.play();
                if (event.getEventID() == 4) {
                    penalties++;
                    timePenaltyLabel.setText(penalties+"");
                    timeline.play();
                }

            });}
            else {
                if (getPlayer().getMoney() + event.getMoney() < 0) {
                    showAlert("Your car has broken you cannot continue racing...");
                }
                else {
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
            ;}
        }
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
                alert.setContentText("Do you want to refuel " + getPlayer().getSelectedCar().getName() + " for $50? and 1 time penality?");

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
    public void showAlert(String message) {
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
