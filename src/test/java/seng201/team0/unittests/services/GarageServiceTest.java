package seng201.team0.unittests.services;

import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import seng201.team0.Player;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.GarageService;

import static org.junit.jupiter.api.Assertions.*;

public class GarageServiceTest {
    private static GarageService testGarageService;
    private static Player testPlayer;
    private static Cars poorCar = new PoorCar();
    private final SpeedPart testSpeedPart = new SpeedPart();

    @BeforeAll
    public static void init(){
        testPlayer = new Player(new ScreenNavigator(new Stage()));
        testPlayer.myCars.add(poorCar);
        testPlayer.myCars.add(new BadishCar());
        testPlayer.setSelectedCar(poorCar);
        testPlayer.setMoney(1000);
        testGarageService = new GarageService(testPlayer);
    }
    @Test
    public void hasNoPartsTest(){
        assertTrue(testGarageService.hasNoParts(new SpeedPart()));

        testSpeedPart.buy(testPlayer);
        assertFalse(testGarageService.hasNoParts(new SpeedPart()));
    }
    @Test
    public void isSelectedCarTest(){
        assertTrue(testGarageService.isSelectedCar(poorCar));
        assertFalse(testGarageService.isSelectedCar(new BadishCar()));
    }
    @Test
    public void addUpgradeTest(){
        assertEquals(30, testPlayer.getSelectedCar().getSpeed());
        testGarageService.addUpgrade(poorCar, testSpeedPart);
        assertEquals(35, testPlayer.getSelectedCar().getSpeed());
        Parts testPart = new Parts();
    }


}
