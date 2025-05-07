package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.Player;

import java.util.List;

public class StoreController extends ScreenController {

    @FXML
    private Label moneyLabel;
    @FXML
    private Button homeButton;
    @FXML
    private Button garageButton;
    @FXML
    private Button onClickedBuy;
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

    List<Button> partsButtons = List.of(handelingPartButton,reliabilityPartButton,speedPartButton,fuelEfficencyPartButton),
    List<Button> carButtons = List.of(mcSpeedyButton,sallyButton,tomButton,rustyButton);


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
