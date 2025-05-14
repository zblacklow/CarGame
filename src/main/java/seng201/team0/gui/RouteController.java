package seng201.team0.gui;

import javafx.fxml.FXML;
import seng201.team0.Player;

import javafx.scene.control.*;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.List;

public class RouteController extends ScreenController{
    @FXML
    private Label seasonLengthLabel;
    @FXML
    private Label racesRemainingLabel;
    @FXML
    private Label routeDiscriptionLabel;
    @FXML
    private Label routeDistanceLabel;
    @FXML
    private Label routeFuelStopsLabel;
    @FXML
    private Label routeDifficultyLabel;
    @FXML
    private Button race1Button;
    @FXML
    private Button race2Button;
    @FXML
    private Button race3Button;
    @FXML private Button race4Button;
    @FXML private Label entriesLabel;
    @FXML private Label prizeMoneyLabel;
    @FXML private Label hoursLabel;
    @FXML
    private Button route1Button;
    @FXML
    private Button route2Button;
    @FXML
    private Button homeButton;
    @FXML
    private Button startButton;

    private Race selectedRace;
    private Route selectedRoute;

    public void initialize() {
        route1Button.setDisable(true);
        route2Button.setDisable(true);
        startButton.setDisable(true);
        seasonLengthLabel.setText(getPlayer().getSeasonLength()+"");
        racesRemainingLabel.setText(getPlayer().getRacesLeft()+"");
        List<Button> raceButtons;
        if (getPlayer().getAvailableRaces().get(2).equals("race3")) {
            raceButtons = List.of(race1Button, race2Button, race3Button);
            race4Button.setVisible(false);
            race3Button.setVisible(true);
            entriesLabel.setText(getPlayer().race3.getEntries()+"");
            prizeMoneyLabel.setText(getPlayer().race3.getPrizeMoney()+"");
            hoursLabel.setText(getPlayer().race3.getHours()+"");
        }else{
            raceButtons = List.of(race1Button, race2Button, race4Button);
            race3Button.setVisible(false);
            race4Button.setVisible(true);
            entriesLabel.setText(getPlayer().race4.getEntries()+"");
            prizeMoneyLabel.setText(getPlayer().race4.getPrizeMoney()+"");
            hoursLabel.setText(getPlayer().race4.getHours()+"");
        }
        List<Button> routeButtons = List.of(route1Button, route2Button);
        for (int i = 0; i < raceButtons.size(); i++) {
            int buttonIndex = i;
            raceButtons.get(i).setOnAction(event -> onRaceButtonClicked(raceButtons, buttonIndex));
        }
        for (int i = 0; i < routeButtons.size(); i++) {
            int buttonIndex = i;
            routeButtons.get(i).setOnAction(event -> {onRouteButtonClicked(routeButtons, buttonIndex);});
        }
        startButton.setOnAction(event -> {onStartButtonClicked();});
        homeButton.setOnAction(event -> {getPlayer().getNavigator().launchHomeScreen(getPlayer());});
    }

    @FXML
    public void onHomeButtonClicked() {
        getPlayer().onHomeClicked();
    }

    public void onRaceButtonClicked(List<Button> raceButtons, int buttonIndex) {
        selectedRace = getPlayer().getAvailableRaces().get(buttonIndex);
        raceButtons.get(buttonIndex).setStyle("-fx-background-color: #5dd5e8;");
        route1Button.setDisable(false);
        route2Button.setDisable(false);
        selectedRoute = selectedRace.getRoutes().get(0);
        startButton.setDisable(true);
        updateRouteStats(selectedRoute);
        for (int i = 0; i < raceButtons.size(); i++) {
            if (i != buttonIndex) {
                raceButtons.get(i).setStyle("-fx-background-color: #dfdfdf;");
            }
        }
    }
    public void onRouteButtonClicked(List<Button> routeButtons, int buttonIndex) {
        selectedRoute = selectedRace.getRoutes().get(buttonIndex);
        startButton.setDisable(false);
        updateRouteStats(selectedRoute);
    }

    public void updateRouteStats(Route route) {
        routeDiscriptionLabel.setText(route.getDescription());
        routeDistanceLabel.setText(route.getDistance()+" km");
        routeFuelStopsLabel.setText(route.getFuelStops()+"");
        routeDifficultyLabel.setText(route.getDifficulty()+"");
    }

    public void onStartButtonClicked() {
        getPlayer().setCurrentRace(selectedRace);
        getPlayer().setCurrentRoute(selectedRoute);
        getPlayer().getNavigator().launchRaceScreen(getPlayer());
    }

    public RouteController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/route.fxml";
    }

    @Override
    protected String getTitle() {
        return "Route";
    }
}
