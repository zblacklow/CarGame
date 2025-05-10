package seng201.team0.gui;

import javafx.fxml.FXML;
import seng201.team0.Player;

import javafx.scene.control.*;
import seng201.team0.models.Race;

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
    @FXML
    private Button route1Button;
    @FXML
    private Button route2Button;
    @FXML
    private Button homeButton;
    @FXML
    private Button startButton;

    private Race selectedRace;

    public void initialize() {
        route1Button.setDisable(true);
        route2Button.setDisable(true);
        startButton.setDisable(true);
        seasonLengthLabel.setText(getPlayer().getSeasonLength()+"");
        racesRemainingLabel.setText(getPlayer().getRacesLeft()+"");
        List<Button> raceButtons = List.of(race1Button, race2Button, race3Button);
        List<Button> routeButtons = List.of(route1Button, route2Button);
        for (int i = 0; i < raceButtons.size(); i++) {
            int buttonIndex = i;
            raceButtons.get(i).setOnAction(event -> onRaceButtonClicked(raceButtons, buttonIndex));
        }
    }

    public void onRaceButtonClicked(List<Button> raceButtons, int buttonIndex) {
        selectedRace = getPlayer().getAvailableRaces().get(buttonIndex);
        route1Button.setDisable(false);
        route2Button.setDisable(false);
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
