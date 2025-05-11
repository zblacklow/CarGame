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

import java.util.List;
import java.util.Optional;

import static java.lang.Math.*;

public class RaceController extends ScreenController{
    @FXML private ProgressBar raceProgressBar;
    @FXML private ProgressBar fuelProgressBar;
    @FXML private Label race1Label;
    @FXML private Label race2Label;
    @FXML private Label race3Label;

    private Timeline timeline;
    private int fuel = getPlayer().getSelectedCar().getFuel();
    private double progress;
    private int timepassed;

    public void initialize() {
        List<Label> raceImages = List.of(race1Label, race2Label, race3Label);
        for (int i = 0; i < raceImages.size(); i++) {
            if (getPlayer().getAvailableRaces().indexOf(getPlayer().getCurrentRace()) != i) {
                raceImages.get(i).setVisible(false);
            }
        }
        fuelProgressBar.setProgress((double) getPlayer().getSelectedCar().getFuel()/100);
        start();
    }
    public void start() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1- getPlayer().getSelectedCar().getSpeed()/100), event -> updateRace()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
    public void updateRace() {
        timepassed++;
        if (fuel <= 0) {
            timeline.stop();
            showAlert("You're out of fuel");
        }
        progress += 0.01;
        raceProgressBar.setProgress(progress);
        fuel -= (1- getPlayer().getSelectedCar().getFuelEfficency() /100);
        getPlayer().getSelectedCar().setFuel(fuel);
        fuelProgressBar.setProgress((double) fuel/100);
        if (progress >= 1) {
            timeline.stop();
            showAlert("Race ended");
        }
        double i = round((1 / (getPlayer().getCurrentRoute().getFuelStops()+ 1))*100.0)/100.0;
        if (progress == i) {
            i += i;
            refuel();
        }
    }
    public void refuel() {
        timeline.pause();
            Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Refuel");
            alert.setHeaderText(null);
            alert.setContentText("Do you want to refuel " + getPlayer().getSelectedCar().getName());
            ButtonType yesButton = new ButtonType("Yes");
            ButtonType noButton = new ButtonType("No");
            alert.getButtonTypes().setAll(yesButton, noButton);
            Optional<ButtonType> result = alert.showAndWait();
            result.ifPresent(response -> {
                    if (response == yesButton) {
                        fuel = 100;
                        getPlayer().getSelectedCar().setFuel(fuel);
                        fuelProgressBar.setProgress((double) fuel / 100);
                    }

        });});
        timeline.play();
    }
    public void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
        getPlayer().setRacesLeft(getPlayer().getRacesLeft() - 1);
        getPlayer().getNavigator().launchHomeScreen(getPlayer());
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
