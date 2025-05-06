package seng201.team0.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team0.Player;

/**
 * Class that starts the JavaFX application thread.
 * @author seng201 teaching team
 */
public class FXAppEntry extends Application {

    /**
     * Creates the {@link Player} with a {@link ScreenNavigator} for the given {@link Stage}
     * @param primaryStage The current fxml stage, handled by this JavaFX Application class
     */
    @Override
    public void start(Stage primaryStage) {
        new Player(new ScreenNavigator(primaryStage));
    }
}
