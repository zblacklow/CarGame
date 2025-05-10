package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.*;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import seng201.team0.Player;
import seng201.team0.models.Cars;
import seng201.team0.models.Parts;

import java.util.ArrayList;
import java.util.List;

public class RaceController extends ScreenController{
    @FXML private ProgressBar raceProgressBar;
    @FXML private ProgressBar fuelProgressBar;
    @FXML private Image race1Image;
    @FXML private Image race2Image;
    @FXML private Image race3Image;

    public void initialize() {
        List<Image> raceImages = List.of(race1Image, race2Image, race3Image);
        for (int i = 0; i < raceImages.size(); i++) {
            if (getPlayer().getAvailableRaces().indexOf(getPlayer().getCurrentRace()) != i) {
                raceImages.get(i).cancel();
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
