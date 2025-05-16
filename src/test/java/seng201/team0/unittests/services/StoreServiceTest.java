package seng201.team0.unittests.services;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.Player;
import seng201.team0.models.GoodishCar;
import seng201.team0.models.GreatCar;
import seng201.team0.models.SpeedPart;
import seng201.team0.services.StoreService;

import static org.junit.jupiter.api.Assertions.*;

/**
 * tests the {@code StoreService}
 */
public class StoreServiceTest {
    private final Player testPlayer = new Player();
    private final StoreService testStoreService = new StoreService(testPlayer);
    private final GoodishCar testCar = new GoodishCar();

    @Test
    public void hasNoCarsTest() {
        assertTrue(testStoreService.hasNoCars());
    }

    @Test
    public void canBuyCarTest() {
        testPlayer.setMoney(7000);
        assertTrue(testStoreService.canBuyCar(testCar));
        assertFalse(testStoreService.canBuyCar(new GreatCar()));
    }
    @Test
    public void ownsCarTest() {
        assertFalse(testStoreService.ownsCar(testCar));
        testPlayer.getMyCars().add(testCar);
        assertTrue(testStoreService.ownsCar(testCar));
        testPlayer.getMyCars().remove(testCar);
    }

    @Test
    public void buyCarTest() {
        testPlayer.setMoney(7000);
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
        testPlayer.getMyCars().add(testCar);
        testStoreService.sellCar(testCar);
        assertFalse(testStoreService.ownsCar(testCar));
        assertTrue(testStoreService.hasNoCars());
        assertEquals(7000, testPlayer.getMoney());
    }
    @Test
    public void canBuyPartTest() {
        testPlayer.setMoney(500);
        assertTrue(testStoreService.canBuyPart(new SpeedPart()));
        testPlayer.setMoney(499);
        assertFalse(testStoreService.canBuyPart(new SpeedPart()));
    }
    @Test
    public void canSellPartTest() {
        SpeedPart speedPart = (SpeedPart) testPlayer.getAvailableParts().get(2);
        assertFalse(testStoreService.canSellPart(speedPart));
        testPlayer.getMyParts().put(speedPart, 1);
        assertTrue(testStoreService.canSellPart(speedPart));
    }
    @Test
    public void buyPartTest() {
        SpeedPart speedPart = (SpeedPart) testPlayer.getAvailableParts().get(2);
        testPlayer.setMoney(400);
        testStoreService.buyPart(speedPart);
        assertEquals(0, testPlayer.getMyParts().get(speedPart));
        testPlayer.setMoney(500);
        testStoreService.buyPart(speedPart);
        assertEquals(1, testPlayer.getMyParts().get(speedPart));
        assertEquals(0, testPlayer.getMoney());
    }
    @Test
    public void sellPartTest() {
        SpeedPart speedPart = (SpeedPart) testPlayer.getAvailableParts().get(2);
        testPlayer.setMoney(0);
        testStoreService.sellPart(speedPart);
        assertEquals(0, testPlayer.getMyParts().get(speedPart));
        assertEquals(0, testPlayer.getMoney());
        testPlayer.setMoney(500);
        testStoreService.buyPart(speedPart);
        testStoreService.sellPart(speedPart);
        assertEquals(0, testPlayer.getMyParts().get(speedPart));
        assertEquals(500, testPlayer.getMoney());
    }
}
