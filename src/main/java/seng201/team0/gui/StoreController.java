package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

import java.util.List;

public class StoreController extends ScreenController {

    @FXML
    private Label moneyLabel;
    @FXML
    private Button homeButton;
    @FXML
    private Button garageButton;
    @FXML
    private Button BuyButton;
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

    public void initialize() {
        if (getPlayer().getMyCars().isEmpty()) {
            homeButton.setDisable(true);
        }
        else {
            warningLabel3.setVisible(false);
        }
        warningLabel2.setVisible(false);
        BuyButton.setDisable(true);
        moneyLabel.setText(getPlayer().getMoney()+"");
        selectedCar = getPlayer().getAvailableCars().get(3);
        List<Button> partsButtons = List.of(handelingPartButton,reliabilityPartButton,speedPartButton,fuelEfficencyPartButton);
        List<Button> carButtons = List.of(mcSpeedyButton,sallyButton,tomButton,rustyButton);
        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(carButtons, buttonIndex));
        }
        for (int i = 0; i < partsButtons.size(); i++) {
            int buttonIndex = i;
            partsButtons.get(i).setOnAction(event -> onPartButtonClicked(partsButtons, buttonIndex));
        }

        BuyButton.setOnAction(event -> onBuyClicked());
        garageButton.setOnAction(event -> {getPlayer().getNavigator().launchGarageScreen(getPlayer());});
    }
    @FXML
    public void onHomeButtonClicked() {
        getPlayer().onHomeClicked();
    }
    public void onBuyClicked() {
        if (BuyButton.getText().equals("BUY CAR!")) {
            selectedCar.buy(getPlayer());
            moneyLabel.setText(getPlayer().getMoney()+"");
            homeButton.setDisable(false);
            warningLabel3.setVisible(false);
            getPlayer().setSelectedCar(selectedCar);
        }
        else {
            selectedPart.buy(getPlayer());
            PartsOwnedLabel.setText(getPlayer().getMyParts().get(selectedPart).toString());
        }
        BuyButton.setDisable(true);
        moneyLabel.setText(getPlayer().getMoney()+"");
    }
    private void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        updateCarStats(getPlayer().getAvailableCars().get(carIndex));
        selectedCar = getPlayer().getAvailableCars().get(carIndex);
        BuyButton.setText("BUY CAR!");
        if (getPlayer().myCars.contains(getPlayer().getAvailableCars().get(carIndex))) {
            warningLabel2.setVisible(true);
            BuyButton.setDisable(true);
            getPlayer().setSelectedCar(getPlayer().getAvailableCars().get(carIndex));
        }
        else if (getPlayer().getAvailableCars().get(carIndex).getCost() > getPlayer().getMoney()){
            BuyButton.setDisable(true);
            warningLabel2.setVisible(false);
        }
        else {
            BuyButton.setDisable(false);
            warningLabel2.setVisible(false);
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
        warningLabel2.setVisible(false);
        BuyButton.setText("BUY PART!");
        selectedPart = getPlayer().getAvailableParts().get(partIndex);
        if (getPlayer().getAvailableParts().get(partIndex).getCost() > getPlayer().getMoney()){
            BuyButton.setDisable(true);
        }
        else {
            BuyButton.setDisable(false);
        }
    }

    private void updatePartsStats(Parts parts) {
        PartNameLabel.setText(parts.getName());
        UpgradeTypeLabel.setText(parts.getUpgradeType());
        PartValueLabel.setText(parts.getValue()+"");
        PartsOwnedLabel.setText(getPlayer().getMyParts().get(parts).toString());
        CostLabel.setText(parts.getCost()+"");
    }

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
