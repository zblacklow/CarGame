package seng201.team0.gui;

import seng201.team0.Player;

public class StoreController extends ScreenController {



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
