package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.Player;

import java.io.IOException;

/**
 * a navigator class of the screens that are accessible to the player and access them
 */
public class ScreenNavigator {
    private final Stage stage;

    private final BorderPane rootPane;

    /**
     * Creates a ScreenNavigator with the given stage.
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
    /**
     * Launches the setup screen for the player
     * @param player, current player
     */
    public void launchSetupScreen(Player player) {
        ScreenController controller = new SetUpController(player);
        launchScreen(controller);
    }

    /**
     * Launches the store screen for the player
     * @param player, current player
     */
    public void launchStoreScreen(Player player) {
        ScreenController controller = new StoreController(player);
        launchScreen(controller);
    }
    /**
     * Launches the home screen for the player
     * @param player, current player
     */
    public void launchHomeScreen(Player player) {
        ScreenController controller = new HomeController(player);
        launchScreen(controller);
    }
    /**
     * Launches the Garage screen for the player
     * @param player, current player
     */
    public void launchGarageScreen(Player player) {
        ScreenController controller = new GarageController(player);
        launchScreen(controller);
    }
    /**
     * Launches the route selection screen for the player
     * @param player, current player
     */
    public void launchRouteScreen(Player player) {
        ScreenController controller = new RouteController(player);
        launchScreen(controller);
    }
    /**
     * Launches the race screen for the player
     * @param player, current player
     */
    public void launchRaceScreen(Player player) {
        ScreenController controller = new RaceController(player);
        launchScreen(controller);
    }
    /**
     * Launches the end screen for the player
     * @param player, current player
     */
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
