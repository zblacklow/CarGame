package seng201.team0.gui;

import javafx.fxml.FXML;
import seng201.team0.Player;

import javafx.scene.control.*;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.List;

/**
 * Screen for the player to selected their route and race using the race.FXML.
 */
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
    private final List <Race> availableRaces = getPlayer().getAvailableRaces();

    /**
     * initializes the screen so that it will be one of two possible sets of races that the player
     * can choose to select and their corresponding routes.
     */
    public void initialize() {
        route1Button.setDisable(true);
        route2Button.setDisable(true);
        race3Button.setVisible(false);
        race4Button.setVisible(false);
        startButton.setDisable(true);
        seasonLengthLabel.setText(getPlayer().getSeasonLength()+"");
        racesRemainingLabel.setText(getPlayer().getRacesLeft()+"");
        List<Button> raceButtons;
        List<Button> routeButtons = List.of(route1Button, route2Button);
        if (availableRaces.get(2).getHours() == 3) {
            raceButtons = updateRace(2,race3Button);
        }else{
            raceButtons = updateRace(3,race4Button);
        }
        for (int i = 0; i < raceButtons.size(); i++) {
            int buttonIndex = i;
            raceButtons.get(i).setOnAction(event -> onRaceButtonClicked(raceButtons, buttonIndex));
        }
        for (int i = 0; i < routeButtons.size(); i++) {
            int buttonIndex = i;
            routeButtons.get(i).setOnAction(event -> onRouteButtonClicked(buttonIndex));
        }
        startButton.setOnAction(event -> onStartButtonClicked());
        homeButton.setOnAction(event -> getPlayer().getNavigator().launchHomeScreen(getPlayer()));
    }

    /**
     * updates the display to show the current routes and returns a list of race buttons.
     * @param raceIndex indexes of the races
     * @param raceButton race buttons
     * @return an updated display
     */
    public List<Button> updateRace(int raceIndex, Button raceButton) {
        raceButton.setVisible(true);
        Race race = getPlayer().getAllRaces().get(raceIndex);
        entriesLabel.setText(race.getEntries()+"");
        prizeMoneyLabel.setText(race.getPrizeMoney()+"");
        hoursLabel.setText(race.getHours()+"");
        return List.of(race1Button, race2Button, raceButton);
    }

    /**
     * When a race is selected from the available buttons, the races
     * corresponding routes appear for the player to choose.
     * @param raceButtons race buttons
     * @param buttonIndex button indexes
     */
    public void onRaceButtonClicked(List<Button> raceButtons, int buttonIndex) {
        selectedRace = availableRaces.get(buttonIndex);
        raceButtons.get(buttonIndex).setStyle("-fx-background-color: #5dd5e8;");
        route1Button.setDisable(false);
        route2Button.setDisable(false);
        selectedRoute = selectedRace.getRoutes().getFirst();
        startButton.setDisable(true);
        updateRouteStats(selectedRoute);
        for (int i = 0; i < raceButtons.size(); i++) {
            if (i != buttonIndex) {
                raceButtons.get(i).setStyle("-fx-background-color: #dfdfdf;");
            }
        }
    }
    /**
     * once a route is selected the race is able to begin.
     * @param buttonIndex index buttons
     */
    public void onRouteButtonClicked(int buttonIndex) {
        selectedRoute = selectedRace.getRoutes().get(buttonIndex);
        startButton.setDisable(false);
        updateRouteStats(selectedRoute);
    }

    /**
     * displays the routes stats.
     * @param route routes
     */
    public void updateRouteStats(Route route) {
        routeDiscriptionLabel.setText(route.getDescription());
        routeDistanceLabel.setText(route.getDistance()+" km");
        routeFuelStopsLabel.setText(route.getFuelStops()+"");
        routeDifficultyLabel.setText(route.getDifficulty());
    }

    /**
     * The race begins when the start button is clicked.
     */
    public void onStartButtonClicked() {
        getPlayer().setCurrentRace(selectedRace);
        getPlayer().setCurrentRoute(selectedRoute);
        getPlayer().getNavigator().launchRaceScreen(getPlayer());
    }
    /**
     *Constructs a new RouteController object associated with the given player.
     * @param player, current player
     */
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
