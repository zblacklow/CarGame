package seng201.team0.gui;

import seng201.team0.Player;

public class RouteController extends ScreenController{
    public RouteController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/Route.fxml";
    }

    @Override
    protected String getTitle() {
        return "Route";
    }
}
