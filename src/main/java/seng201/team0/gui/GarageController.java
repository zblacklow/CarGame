package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

import java.util.List;

public class GarageController extends ScreenController{
    @FXML
    private Button sellButton;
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

    private Cars clickedCar;
    private Parts selectedPart;

    public void initialize() {
        updateCarStats(getPlayer().getSelectedCar());
        moneyLabel.setText(getPlayer().getMoney()+"");
        clickedCar = getPlayer().getSelectedCar();
        currentCarLabel.setText(getPlayer().getSelectedCar().getName());
        List<Button> partsButtons = List.of(handelingPartButton,reliabilityPartButton,speedPartButton,fuelEfficencyPartButton);
        List<Button> carButtons = List.of(mcSpeedyButton,sallyButton,tomButton,rustyButton);
        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(carButtons, buttonIndex));
            carButtons.get(i).setVisible(getPlayer().myCars.contains(getPlayer().getAvailableCars().get(i)));
        }
        for (int i = 0; i < partsButtons.size(); i++) {
            int buttonIndex = i;
            partsButtons.get(i).setOnAction(event -> onPartButtonClicked(partsButtons, buttonIndex));
        }
        shopButton.setOnAction(event -> {getPlayer().getNavigator().launchStoreScreen(getPlayer());});
        selectCarButton.setOnAction(event -> {onSelectCarButtonClicked();});
        upgradeButton.setOnAction(event -> {onUpgradeButtonClicked();});
        sellButton.setOnAction(event -> {onSellButtonClicked(carButtons);});
    }

    @FXML
    public void onHomeButtonClicked() {
        getPlayer().onHomeClicked();
    }

    private void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        updateCarStats(getPlayer().getAvailableCars().get(carIndex));
        clickedCar = getPlayer().getAvailableCars().get(carIndex);
        sellButton.setText("Sell Car?");
        if (getPlayer().selectedCar.equals(clickedCar)) {
            selectCarButton.setDisable(true);
        }

    }
    private void updateCarStats(Cars car) {
        CarNameLabel.setText(car.getName());
        ReliabilityLabel.setText(car.getReliability()+"");
        FuelEfficencyLabel.setText(car.getFuelEfficency()+"");
        SpeedLabel.setText(car.getSpeed()+"");
        HandelingLabel.setText(car.getHandling()+"");
        CostLabel.setText(car.getCost()+"");
    }
    private void onPartButtonClicked(List<Button> partsButtons, int partIndex) {
        updatePartsStats(getPlayer().getAvailableParts().get(partIndex));
        selectedPart = getPlayer().getAvailableParts().get(partIndex);
        sellButton.setText("Sell Part?");
        if (getPlayer().getMyParts().get(selectedPart) == 0) {
            upgradeButton.setDisable(true);
            sellButton.setDisable(true);
        }else {
            sellButton.setDisable(false);
            upgradeButton.setDisable(false);
        }
    }

    private void updatePartsStats(Parts parts) {
        PartsOwnedLabel.setText(getPlayer().getMyParts().get(parts).toString());
        CostLabel.setText(parts.getCost()+"");
    }

    public void onSelectCarButtonClicked() {
        getPlayer().setSelectedCar(clickedCar);
    }

    public void onUpgradeButtonClicked() {
        clickedCar.addUpgrade(selectedPart, getPlayer());
        updateCarStats(clickedCar);
        updatePartsStats(selectedPart);
        getPlayer().getMyParts().get(selectedPart);
        upgradeButton.setDisable(true);
    }

    public void onSellButtonClicked(List<Button> carButtons) {
        if (sellButton.getText().equals("Sell Car?")) {
            clickedCar.sell(getPlayer());
            moneyLabel.setText(getPlayer().getMoney()+"");
            sellButton.setDisable(true);
            carButtons.get(getPlayer().getAvailableCars().indexOf(clickedCar)).setVisible(false);
            if (getPlayer().getMyCars().isEmpty()) {
                homeButton.setDisable(true);
                upgradeButton.setDisable(true);
            }
        }
        else {
            selectedPart.sell(getPlayer());
            PartsOwnedLabel.setText(getPlayer().getMyParts().get(selectedPart).toString());
        }
        moneyLabel.setText(getPlayer().getMoney()+"");
    }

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
