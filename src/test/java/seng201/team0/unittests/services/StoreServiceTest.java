package seng201.team0.unittests.services;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.Player;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.GoodishCar;
import seng201.team0.models.GreatCar;
import seng201.team0.services.StoreService;

import static org.junit.jupiter.api.Assertions.*;

public class StoreServiceTest {
    static Player testPlayer = new Player();
    private final StoreService testStoreService = new StoreService(testPlayer);
    private GoodishCar testCar = new GoodishCar();

    @Test
    public void hasNoCarsTest() {
        assertEquals(true, testStoreService.hasNoCars());
    }
    @Test
    public void canBuyCarTest() {
        testPlayer.setMoney(7000);
        assertTrue(testStoreService.canBuyCar(new GoodishCar()));
        assertFalse(testStoreService.canBuyCar(new GreatCar()));
    }
    @Test
    public void ownsCarTest() {
        assertFalse(testStoreService.ownsCar(testCar));
        testPlayer.myCars.add(testCar);
        assertTrue(testStoreService.ownsCar(testCar));
        testPlayer.myCars.remove(testCar);
    }

    @Test
    public void buyCarTest() {
        assertFalse(testStoreService.ownsCar(testCar));
        assertTrue(testStoreService.hasNoCars());
        testStoreService.buyCar(testCar);
        assertFalse(testStoreService.hasNoCars());
        assertTrue(testStoreService.ownsCar(testCar));
        assertEquals(testCar, testPlayer.getSelectedCar());
        assertEquals(0, testPlayer.getMoney());
    }
    @Test
    public void sellCarTest() {
        testStoreService.sellCar(testCar);
        assertFalse(testStoreService.ownsCar(testCar));
        assertTrue(testStoreService.hasNoCars());
        assertEquals(7000, testPlayer.getMoney());
    }
}
