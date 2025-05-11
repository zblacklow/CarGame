package seng201.team0.gui;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

import java.util.List;
public class HomeController extends ScreenController{
    @FXML
    private Button startButton;
    @FXML
    private Button shopButton;
    @FXML
    private Button garageButton;
    @FXML
    private Label moneyLabel;
    @FXML
    private Label seasonLengthLabel;
    @FXML
    private Label racesRemainingLabel;
    @FXML
    private Label selectedCarLabel;
    @FXML
    private Label warningLabel4;
    public void initialize() {
        warningLabel4.setVisible(false);
        if ((getPlayer().getRacesLeft() == 0)|| (getPlayer().getMyCars().size() == 1 && getPlayer().getMyParts().isEmpty() && getPlayer().getMoney() < 50 && getPlayer().getSelectedCar().getFuel() <= 0)) {
            getPlayer().getNavigator().launchEndScreen(getPlayer());
        }
        if (getPlayer().getSelectedCar().getFuel() <= 0) {
            startButton.setDisable(true);
            warningLabel4.setVisible(true);
        }
        moneyLabel.setText(getPlayer().getMoney() + "");
        seasonLengthLabel.setText(getPlayer().getSeasonLength() + "");
        racesRemainingLabel.setText(getPlayer().getRacesLeft()+ "");
        selectedCarLabel.setText(getPlayer().getSelectedCar().getName());
        shopButton.setOnAction(event -> {getPlayer().getNavigator().launchStoreScreen(getPlayer());});
        garageButton.setOnAction(event -> {getPlayer().getNavigator().launchGarageScreen(getPlayer());});
        startButton.setOnAction(event -> {getPlayer().getNavigator().launchRouteScreen(getPlayer());});

    }
    public HomeController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/home.fxml";
    }

    @Override
    protected String getTitle() {
        return "Home";
    }
}

