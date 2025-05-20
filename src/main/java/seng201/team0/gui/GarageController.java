package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;
import seng201.team0.services.GarageService;

import java.util.List;

/**
 * subclass of {@code ScreenController} that acts as the garage for the player using the garage.FXML,
 * showing their cars and parts that they have, they also can add upgrade parts and refuel their selected cars.
 */
public class GarageController extends ScreenController{
    @FXML
    private Button refuelButton;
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
    private Label PartsOwnedLabel;
    @FXML
    private Button selectCarButton;
    @FXML
    private Button upgradeButton;
    @FXML
    private Button homeButton;
    @FXML
    private Button shopButton;
    @FXML
    private Label moneyLabel;
    @FXML
    private Label currentCarLabel;
    @FXML
    private ProgressBar fuelProgressBar;
    @FXML private Button fixButton;
    @FXML private Label warningLabel5;
    @FXML private Label warningLabel6;

    private Cars clickedCar;
    private Parts selectedPart;
    private final GarageService garageService = new GarageService(getPlayer());

    /**
     * initializes the garage when opened from the store or home screens, updates to the current cars
     * statistics and sets the buttons and labels accordingly, only showing the cars you own and stating
     * the amount of each part the player has in their inventory.
     */
    public void initialize() {
        clickedCar = getPlayer().getSelectedCar();
        currentCarLabel.setText(clickedCar.getName());
        updateCarStats(clickedCar);
        refuelButton.setDisable(true);
        upgradeButton.setDisable(true);
        fixButton.setVisible(false);
        warningLabel5.setVisible(false);
        warningLabel6.setVisible(false);
        updateMoneyLabel();
        List<Button> partsButtons = List.of(handelingPartButton,reliabilityPartButton,speedPartButton,fuelEfficencyPartButton);
        List<Button> carButtons = List.of(mcSpeedyButton,sallyButton,tomButton,rustyButton);
        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(buttonIndex));
            carButtons.get(i).setVisible(getPlayer().myCars.contains(getPlayer().getAvailableCars().get(i)));
        }
        for (int i = 0; i < partsButtons.size(); i++) {
            int buttonIndex = i;
            partsButtons.get(i).setOnAction(event -> onPartButtonClicked(buttonIndex));
        }
        selectCarButton.setOnAction(event -> onSelectCarButtonClicked());
        upgradeButton.setOnAction(event -> onUpgradeButtonClicked());
        refuelButton.setOnAction(event -> onRefuelButtonClicked());
        fixButton.setOnAction(event -> onFixButtonClicked());
        homeButton.setOnAction(event -> getPlayer().getNavigator().launchHomeScreen(getPlayer()));
        shopButton.setOnAction(event -> getPlayer().getNavigator().launchStoreScreen(getPlayer()));
    }

    /**
     * when a car is selected from the inventory the stats are corrected to show for the selected car and
     * the option of the player changing their current car is given if needed.
     * {@param carIndex}
     */
    private void onCarButtonClicked(int carIndex) {
        clickedCar = getPlayer().getAvailableCars().get(carIndex);
        updateCarStats(clickedCar);
        selectCarButton.setDisable(garageService.isSelectedCar(clickedCar));
        refuelButton.setDisable(garageService.hasMaxFuel(clickedCar));
    }

    /**
     * updates the statistics shown on screen to be for the @param car.
     */
    private void updateCarStats(Cars car) {
        CarNameLabel.setText(car.getName());
        ReliabilityLabel.setText(car.getReliability()+"");
        FuelEfficencyLabel.setText(car.getFuelEconomy()+"");
        SpeedLabel.setText(car.getSpeed()+"");
        HandelingLabel.setText(car.getHandling()+"");
        fuelProgressBar.setProgress(car.getFuel()/100);
        if (getPlayer().getSelectedCar().getIsBroken()){
            fixButton.setVisible(true);
            homeButton.setDisable(false);
            shopButton.setDisable(false);
            warningLabel5.setVisible(true);
        }else{
            fixButton.setVisible(false);
            warningLabel5.setVisible(false);
        }
    }

    /**
     * for a selected part {@param partIndex} when clicked, the amount of parts available to the player
     * is shown and the option to add the upgrade to the selected car becomes available.
     */
    private void onPartButtonClicked(int partIndex) {
        warningLabel6.setVisible(false);
        selectedPart = getPlayer().getAvailableParts().get(partIndex);
        updatePartStats(selectedPart);
        upgradeButton.setDisable(garageService.hasNoParts(selectedPart));
    }

    /**
     * updates the stats shown on the screen to be current to the selected part
     * @param part selected part
     */
    public void updatePartStats(Parts part) {
        PartsOwnedLabel.setText(getPlayer().getMyParts().get(part).toString());
    }

    /**
     * updates the players selected car when the select button is pressed, and they will now be racing
     * with them.
     */
    public void onSelectCarButtonClicked() {
        getPlayer().setSelectedCar(clickedCar);
        updateCarStats(clickedCar);
        currentCarLabel.setText(clickedCar.getName());
    }

    /**
     * add the selected upgrade to the clicked on car, catches an error if value goes over 100 and sets
     * the warning onto the screen.
     */
    public void onUpgradeButtonClicked() {
        if (garageService.addUpgrade(clickedCar, selectedPart)){
            refuelButton.setDisable(true);
            updateCarStats(clickedCar);
            updatePartStats(selectedPart);
            upgradeButton.setDisable(true);
        }else{
            warningLabel6.setVisible(true);
        }
    }

    /**
     * When the fix car button is clicked the car is no longer broken and the player can keep racing.
     */
    public void onFixButtonClicked() {
        if (garageService.fixCar(clickedCar)){
            fixButton.setVisible(false);
            warningLabel5.setVisible(false);
            updateMoneyLabel();
        }else {
            fixButton.setDisable(true);
        }
    }
    /**
     * the current cars fuel increases by 50 or to full, and will not allow the player to refuel if the
     * tank is full.
     */
    public void onRefuelButtonClicked() {
        garageService.refuel(clickedCar);
        fuelProgressBar.setProgress(clickedCar.getFuel() / 100);
        updateMoneyLabel();
        refuelButton.setDisable(true);
    }

    /**
     * updates the current money display.
     */
    public void updateMoneyLabel() {
        moneyLabel.setText(getPlayer().getMoney()+"");
    }
    /**
     *Constructs a new GarageController object associated with the given player.
     * @param player, current player
     */
    public GarageController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/garage.fxml";
    }

    @Override
    protected String getTitle() {
        return "The Garage";
    }
}
