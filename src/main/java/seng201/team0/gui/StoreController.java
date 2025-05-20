package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;
import seng201.team0.services.StoreService;

import java.util.List;

/**
 * sets up the Store display when enteried
 */
public class StoreController extends ScreenController {

    @FXML
    private Label moneyLabel;
    @FXML
    private Button homeButton;
    @FXML
    private Button garageButton;
    @FXML
    private Button buyButton;
    @FXML
    private Button mcSpeedyButton;
    @FXML
    private Button sallyButton;
    @FXML
    private Button tomButton;
    @FXML
    private Button rustyButton;
    @FXML
    private Button handelingPartButton;
    @FXML
    private Button reliabilityPartButton;
    @FXML
    private Button speedPartButton;
    @FXML
    private Button fuelEfficencyPartButton;
    @FXML
    private Label CarNameLabel;
    @FXML
    private Label ReliabilityLabel;
    @FXML
    private Label FuelEfficencyLabel;
    @FXML
    private Label SpeedLabel;
    @FXML
    private Label HandelingLabel;
    @FXML
    private Label CostLabel;
    @FXML
    private Label PartNameLabel;
    @FXML
    private Label UpgradeTypeLabel;
    @FXML
    private Label PartValueLabel;
    @FXML
    private Label PartsOwnedLabel;
    @FXML
    private Label warningLabel2;
    @FXML
    private Label warningLabel3;
    private Cars selectedCar;
    private Parts selectedPart;
    @FXML
    private Button sellButton;
    StoreService storeService = new StoreService(getPlayer());

    /**
     * initializes the store, containing cars and parts that can be bought and sold, and limits
     * the player so that they have to have at least one car in their inventory before moving on.
     */
    public void initialize() {
        setHasCarsVisuals();
        if (storeService.hasNoCars()) {
            setNoCarsVisuals();
        }
        updateMoneyLabel();
        if (getPlayer().getSelectedCar() == null) {
            selectedCar = getPlayer().getAvailableCars().get(3);//rusty is the default car
        }else {
            selectedCar = getPlayer().getSelectedCar();
        }
        updateCarStats(selectedCar);
        List<Button> partsButtons = List.of(handelingPartButton,reliabilityPartButton,speedPartButton,fuelEfficencyPartButton);
        List<Button> carButtons = List.of(mcSpeedyButton,sallyButton,tomButton,rustyButton);
        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(buttonIndex));
        }
        for (int i = 0; i < partsButtons.size(); i++) {
            int buttonIndex = i;
            partsButtons.get(i).setOnAction(event -> onPartButtonClicked(buttonIndex));
        }
        buyButton.setOnAction(event -> onBuyClicked());
        sellButton.setOnAction(event -> onSellButtonClicked());
        garageButton.setOnAction(event -> getPlayer().getNavigator().launchGarageScreen(getPlayer()));
        homeButton.setOnAction(event -> getPlayer().getNavigator().launchHomeScreen(getPlayer()));
    }

    /**
     * when the player clicks the buy button, the most resently selcted item, either a car or a part, will
     * be added to the players inventory and the cost will be taken away through the {@code StoreService}.
     */
    public void onBuyClicked() {
        if (buyButton.getText().equals("BUY CAR!")) {
            storeService.buyCar(selectedCar);
            updateMoneyLabel();
            setHasCarsVisuals();

            if (storeService.hasNoCars()) {
                setNoCarsVisuals();
            }
        } else {
            storeService.buyPart(selectedPart);
            PartsOwnedLabel.setText(getPlayer().getMyParts().get(selectedPart).toString());
        }
        buyButton.setDisable(true);
        updateMoneyLabel();
    }

    /**
     * when the player clicked on a car {@param carIndex} the car stats are updated to show the clicked
     * car and the option to buy or sell becomes avalible.
     */
    private void onCarButtonClicked(int carIndex) {
        selectedCar = getPlayer().getAvailableCars().get(carIndex);
        updateCarStats(selectedCar);
        buyButton.setText("BUY CAR!");
        sellButton.setText("Sell Car?");
        if (storeService.ownsCar(selectedCar)) {
            warningLabel2.setVisible(true);
            buyButton.setDisable(true);
            sellButton.setDisable(false);
            getPlayer().setSelectedCar(selectedCar);
        }
        else if (storeService.canAffordCar(selectedCar)){
            buyButton.setDisable(false);
            warningLabel2.setVisible(false);
            sellButton.setDisable(true);
        }
        else {
            buyButton.setDisable(true);
            sellButton.setDisable(true);
            warningLabel2.setVisible(false);
        }
    }

    /**
     * takes the {@param car} and displays the cars current statictics.
     */
    private void updateCarStats(Cars car) {
        CarNameLabel.setText(car.getName());
        ReliabilityLabel.setText(car.getReliability()+"");
        FuelEfficencyLabel.setText(car.getFuelEconomy()+"");
        SpeedLabel.setText(car.getSpeed()+"");
        HandelingLabel.setText(car.getHandling()+"");
        CostLabel.setText(car.getCost()+"");
    }

    /**
     * when the player clicked on a part {@param partIndex} the parts stats are updated to show the clicked
     * part and the option to buy or sell becomes avalible.
     */
    private void onPartButtonClicked(int partIndex) {
        selectedPart = getPlayer().getAvailableParts().get(partIndex);
        updatePartsStats(selectedPart);
        warningLabel2.setVisible(false);
        buyButton.setText("BUY PART!");
        sellButton.setText("Sell 1 Part?");
        buyButton.setDisable(!storeService.canBuyPart(selectedPart));
        sellButton.setDisable(!storeService.canSellPart(selectedPart));
    }

    /**
     * takes the {@param parts} and displays the parts current statisics.
     */
    private void updatePartsStats(Parts parts) {
        PartNameLabel.setText(parts.getName());
        UpgradeTypeLabel.setText(parts.getUpgradeType());
        PartValueLabel.setText(parts.getValue() + "");
        PartsOwnedLabel.setText(getPlayer().getMyParts().get(parts).toString());
        CostLabel.setText(parts.getCost() + "");
    }

    /**
     * takes the most recently selected item, either a car or part, and when the sell button is
     * clicked, sells the part and removes it from the players inventory and updates the players
     * money.
     */
    public void onSellButtonClicked() {
        if (sellButton.getText().equals("Sell Car?")) {
            storeService.sellCar(selectedCar);
            updateMoneyLabel();
            sellButton.setDisable(true);
            if (storeService.hasNoCars()) {
                setNoCarsVisuals();
            }else{
                setHasCarsVisuals();
            }
        }
        else {
            storeService.sellPart(selectedPart);
            PartsOwnedLabel.setText(getPlayer().getMyParts().get(selectedPart).toString());
            sellButton.setDisable(true);
        }
        updateMoneyLabel();
    }

    /**
     * updates the display showing the players current money.
     */
    public void updateMoneyLabel() {
        moneyLabel.setText(getPlayer().getMoney()+"");
    }

    /**
     * updates the buttons and warning so that the waring reads "You must own a car" and the player
     * cannot access another screen.
     */
    public void setNoCarsVisuals() {
        homeButton.setDisable(true);
        warningLabel2.setVisible(false);
        garageButton.setDisable(true);
        warningLabel3.setVisible(true);
        sellButton.setDisable(true);
    }

    /**
     * allows the player to leave the store when called.
     */
    public void setHasCarsVisuals() {
        homeButton.setDisable(false);
        garageButton.setDisable(false);
        warningLabel3.setVisible(false);
        warningLabel2.setVisible(false);
    }

    /**
     *Constructs a new StoreController object associated with the given player.
     * @param player, current player
     */
    public StoreController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/store.fxml";
    }

    @Override
    protected String getTitle() {
        return "The Shop";
    }
}
