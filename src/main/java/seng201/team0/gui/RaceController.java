package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import seng201.team0.Player;

import java.util.List;

public class RaceController extends ScreenController{
    @FXML private ProgressBar raceProgressBar;
    @FXML private ProgressBar fuelProgressBar;
    @FXML private Label race1Label;
    @FXML private Label race2Label;
    @FXML private Label race3Label;

    public void initialize() {
        List<Label> raceImages = List.of(race1Label, race2Label, race3Label);
        for (int i = 0; i < raceImages.size(); i++) {
            if (getPlayer().getAvailableRaces().indexOf(getPlayer().getCurrentRace()) != i) {
                raceImages.get(i).setVisible(false);
            }
        }

        fuelProgressBar.setProgress((double) getPlayer().getSelectedCar().getFuel()/100);

    }
    public RaceController(Player player)
    {
        super(player);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/race.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race";
    }
}
