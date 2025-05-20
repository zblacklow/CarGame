package seng201.team0.gui;

import javafx.fxml.FXML;
import seng201.team0.Player;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * subclass of {@code screenController} that hold the controls for the end screen once all races
 * within the season has been completed or when the player chooses to end the game from the home screen.
 */
public class EndController extends ScreenController {
    @FXML private Label seasonLengthLabel;
    @FXML private Label completedRacesLabel;
    @FXML private Label averagePlaceLabel;
    @FXML private Label prizeMoneyLabel;
    @FXML private Label nameLabel;
    @FXML private Button quitButton;

    /**
     * initializes the screen when first opened to show the players statistics throughout the game.
     */
    public void initialize() {
        quitButton.setOnAction(e -> System.exit(0));
        nameLabel.setText(getPlayer().getName());
        seasonLengthLabel.setText(getPlayer().getSeasonLength()+"");
        completedRacesLabel.setText(getPlayer().getRacesCompleted()+"");
        averagePlaceLabel.setText(getPlayer().getAveragePlace()+"");
        prizeMoneyLabel.setText(getPlayer().getPrizeMoneyWon()+"");
    }
    /**
     *Constructs a new EndController object associated with the given player.
     * @param player, current player
     */
    public EndController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/end.fxml";
    }

    @Override
    protected String getTitle() {
        return "Home";
    }
}
