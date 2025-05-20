package seng201.team0.gui;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;

/**
 * Controller for the Home screen using the home.FXML
 */
public class HomeController extends ScreenController{
    @FXML
    private Button startButton;
    @FXML
    private Button shopButton;
    @FXML
    private Button garageButton;
    @FXML
    private Button endButton;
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

    /**
     * Sets up the screen so that the home is displayed and the player can go to their; garage, shop and
     * race selection.
     */
    public void initialize() {
        warningLabel4.setVisible(false);
        if (getPlayer().getSelectedCar().getFuel() <= 0) {
            startButton.setDisable(true);
            warningLabel4.setText("You have no fuel, go to the garage to refuel");
            warningLabel4.setVisible(true);
        }
        if (getPlayer().getSelectedCar().getIsBroken()) {
            startButton.setDisable(true);
            warningLabel4.setText("Your car is broken! Go to the garage to fix");
            warningLabel4.setVisible(true);
        }
        moneyLabel.setText(getPlayer().getMoney() + "");
        seasonLengthLabel.setText(getPlayer().getSeasonLength() + "");
        racesRemainingLabel.setText(getPlayer().getRacesLeft()+ "");
        selectedCarLabel.setText(getPlayer().getSelectedCar().getName());
        shopButton.setOnAction(event -> getPlayer().getNavigator().launchStoreScreen(getPlayer()));
        garageButton.setOnAction(event -> getPlayer().getNavigator().launchGarageScreen(getPlayer()));
        startButton.setOnAction(event -> getPlayer().getNavigator().launchRouteScreen(getPlayer()));
        endButton.setOnAction(event -> getPlayer().getNavigator().launchEndScreen(getPlayer()));

    }
    /**
     *Constructs a new HomeController object associated with the given player.
     * @param player, current player
     */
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

