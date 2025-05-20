package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Slider;
import javafx.scene.control.Label;
import seng201.team0.Player;

/**
 * Controller for the setup.fxml window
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
    private int money = 8000;
    private String difficulty = "Easy";

    /**
     * Initialize the window
     */
    public void initialize() {
        shopButton.setDisable(true);
        difficultySlider.valueProperty().addListener((observable, oldValue, newValue) ->
                onSliderChanged(newValue.intValue()));
        nameTextField.textProperty().addListener((observable, oldValue, newValue) -> onTextChanged(newValue));
        shopButton.setOnAction(event -> getPlayer().onSetupComplete(nameTextField.getText(), seasonSlider.valueProperty().intValue(), difficulty, money));
    }

    /**
     * the input for the player name must only be alphabetical and between 3 and 15 characters
     * @param value input text
     */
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

    /**
     * checks that the input text doesn't contain any special characters
     * @param text input text
     * @return true or false.
     */
    public boolean containsSpecialCharacters(String text){
        for (char c : text.toCharArray()) {
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                return true;
            }
        }
        return false;
    }

    /**
     * the slider can set the difficulty of the game to being easy or hard depending on the value
     * @param value 0 or 1
     */
    public void onSliderChanged(int value) {
        if (value == 1) {
            moneyLabel.setText("5500");
            money = 5500;
            difficulty = "Hard";
        }
        else {
            moneyLabel.setText("8000");
            money = 8000;
            difficulty = "Easy";
        }
    }
    /**
     *Constructs a new SetupController object associated with the given player.
     * @param player, current player
     */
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

