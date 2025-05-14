package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;
import seng201.team0.services.StoreService;

import java.util.List;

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


    public void initialize() {
        if (storeService.hasNoCars()) {
            setNoCarsVisuals();
        }
        else {
            warningLabel3.setVisible(false);
            sellButton.setDisable(false);
        }
        warningLabel2.setVisible(false);
        buyButton.setDisable(true);
        sellButton.setDisable(true);
        updateMoneyLabel();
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

        buyButton.setOnAction(event -> onBuyClicked());
        sellButton.setOnAction(event -> onSellButtonClicked());
        garageButton.setOnAction(event -> {getPlayer().getNavigator().launchGarageScreen(getPlayer());});
    }

    @FXML
    public void onHomeButtonClicked() {
        getPlayer().onHomeClicked();
    }
    public void onBuyClicked() {
        if (buyButton.getText().equals("BUY CAR!")) {
            storeService.buyCar(selectedCar);
            moneyLabel.setText(getPlayer().getMoney()+"");
            setHasCarsVisuals();
            if (storeService.hasNoCars()) {
                setNoCarsVisuals();
            }
        }
        else {
            storeService.buyPart(selectedPart);
            PartsOwnedLabel.setText(getPlayer().getMyParts().get(selectedPart).toString());
        }
        buyButton.setDisable(true);
        updateMoneyLabel();
    }
    private void onCarButtonClicked(List<Button> carButtons, int carIndex) {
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
        else if (storeService.canBuyCar(selectedCar)){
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

    private void updateCarStats(Cars car) {
        CarNameLabel.setText(car.getName());
        ReliabilityLabel.setText(car.getReliability()+"");
        FuelEfficencyLabel.setText(car.getFuelEfficency()+"");
        SpeedLabel.setText(car.getSpeed()+"");
        HandelingLabel.setText(car.getHandling()+"");
        CostLabel.setText(car.getCost()+"");
    }

    private void onPartButtonClicked(List<Button> partsButtons, int partIndex) {
        selectedPart = getPlayer().getAvailableParts().get(partIndex);
        updatePartsStats(selectedPart);
        warningLabel2.setVisible(false);
        buyButton.setText("BUY PART!");
        sellButton.setText("Sell 1 Part?");
        if (storeService.canBuyPart(selectedPart)) {
            buyButton.setDisable(false);
        } else {
            buyButton.setDisable(true);
        }
        if (storeService.canSellPart(selectedPart)) {
            sellButton.setDisable(false);
        }else{
            sellButton.setDisable(true);
        }
    }

    private void updatePartsStats(Parts parts) {
        PartNameLabel.setText(parts.getName());
        UpgradeTypeLabel.setText(parts.getUpgradeType());
        PartValueLabel.setText(parts.getValue() + "");
        PartsOwnedLabel.setText(getPlayer().getMyParts().get(parts).toString());
        CostLabel.setText(parts.getCost() + "");
    }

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
    public void updateMoneyLabel() {
        moneyLabel.setText(getPlayer().getMoney()+"");
    }
    public void setNoCarsVisuals() {
        homeButton.setDisable(true);
        warningLabel2.setVisible(false);
        garageButton.setDisable(true);
        warningLabel3.setVisible(true);
    }
    public void setHasCarsVisuals() {
        homeButton.setDisable(false);
        garageButton.setDisable(false);
        warningLabel3.setVisible(false);
        warningLabel2.setVisible(false);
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
