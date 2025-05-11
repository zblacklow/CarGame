package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.Player;

import java.io.IOException;

public class ScreenNavigator {
    private final Stage stage;

    private final BorderPane rootPane;

    /**
     * Creates a ScreenNavigator with the given stage.
     *
     * @param stage The JavaFX stage
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }
    public void launchSetupScreen(Player player) {
        ScreenController controller = new SetUpController(player);
        launchScreen(controller);
    }
    public void launchStoreScreen(Player player) {
        ScreenController controller = new StoreController(player);
        launchScreen(controller);
    }
    public void launchHomeScreen(Player player) {
        ScreenController controller = new HomeController(player);
        launchScreen(controller);
    }

    public void launchGarageScreen(Player player) {
        ScreenController controller = new GarageController(player);
        launchScreen(controller);
    }
    public void launchRouteScreen(Player player) {
        ScreenController controller = new RouteController(player);
        launchScreen(controller);
    }
    public void launchRaceScreen(Player player) {
        ScreenController controller = new RaceController(player);
        launchScreen(controller);
    }
    public void launchEndScreen(Player player) {
        ScreenController controller = new EndController(player);
        launchScreen(controller);
    }



    private void launchScreen(ScreenController controller) {
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));
            // Set a controller factory that returns the given ScreenController.
            // This allows us to have screen controllers that take argument(s) in their constructor.
            setupLoader.setControllerFactory(param -> controller);
            Parent setupParent  = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
