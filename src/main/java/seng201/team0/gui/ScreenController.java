package seng201.team0.gui;
import seng201.team0.Player;
/**
 * Abstract class that serves as the base for controllers that manage different screens or views in the game.
 */
public abstract class ScreenController {
    private final Player player;
    /**
     * Constructs a new ScreenController with the specified player.
     * @param player, the current player
     */
     protected ScreenController(final Player player) {
        this.player = player;
    }
    /**
     * Gets the FXML file that will be loaded for this controller.
     *
     * @return The full path to the FXML file for this controller
     */
    protected abstract String getFxmlFile();

    /**
     * Gets the screen title for this controller.
     *
     * @return The title to be displayed for this screen
     */
    protected abstract String getTitle();

    /**
     * Gets the Player associated with this screen controller.
     * @return The player for this controller
     */
    protected Player getPlayer() {
        return player;
    }
}
