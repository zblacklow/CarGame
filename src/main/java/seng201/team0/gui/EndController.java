package seng201.team0.gui;

import javafx.fxml.FXML;
import seng201.team0.Player;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
public class EndController extends ScreenController {
    @FXML
    private Button quitButton;
    public void initialize() {
        quitButton.setOnAction(e -> System.exit(0));

    }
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
