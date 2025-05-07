package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Slider;
import javafx.scene.control.Label;
import seng201.team0.Player;

/**
 * Controller for the main.fxml window
 * @author seng201 teaching team
 */
public class SetUpController extends ScreenController{

    @FXML
    private Label moneyLabel;
    @FXML
    private Button shopButton;
    @FXML
    private TextField nameTextField;
    @FXML
    private Slider difficultySlider;
    @FXML
    private Slider seasonSlider;
    @FXML
    private Label warningLabel;

    /**
     * Initialize the window
     *

     */
    public void initialize() {
        shopButton.setDisable(true);
        difficultySlider.valueProperty().addListener((observable, oldValue, newValue) ->
                onSliderChanged(newValue.intValue()));
        nameTextField.textProperty().addListener((observable, oldValue, newValue) -> onTextChanged(newValue));

    }
    @FXML
    public void OnShopButtonClicked() {
        String difficulty = " ";
        if (difficultySlider.valueProperty().intValue() == 1) {
            difficulty  = "Hard";
        }
        else {
            difficulty = "Easy";
        }
        getPlayer().onSetupComplete(String.valueOf(nameTextField.textProperty()), seasonSlider.valueProperty().intValue(), difficulty);

        getPlayer().getNavigator().launchStoreScreen(getPlayer());
    }
    public void onTextChanged(String value) {
        if (value.length() >= 3 && value.length() <= 15 && !containsSpecialCharacters(value)){
            shopButton.setDisable(false);
            warningLabel.setVisible(false);
        }
        else {
            shopButton.setDisable(true);
            warningLabel.setVisible(true);
        }
    }

    public boolean containsSpecialCharacters(String text){
        for (char c : text.toCharArray()) {
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                return true;
            }
        }
        return false;
    }
    public void onSliderChanged(int value) {
        if (value == 1) {
            moneyLabel.setText("4500");
            getPlayer().setMoney(4500);
        }
        else {
            moneyLabel.setText("7000");
            getPlayer().setMoney(7000);
        }
    }
    public SetUpController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/setup.fxml";
    }

    @Override
    protected String getTitle() {
        return "Set up screen";
    }

}

