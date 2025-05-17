package seng201.team0.unittests.services;
import org.junit.jupiter.api.Test;
import seng201.team0.Player;
import seng201.team0.models.BadishCar;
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

    /**
     *Tests that when a player has no cars hasNoCars returns true otherwise returns false
     */
    @Test
    public void hasNoCarsTest() {
        assertTrue(testStoreService.hasNoCars());
        testPlayer.getMyCars().add(testCar);
        assertFalse(testStoreService.hasNoCars());
        testPlayer.getMyCars().remove(testCar);
    }

    /**
     * Tests if a player has enough money for the car canBuyCar returns true otherwise false
     */
    @Test
    public void canAffordCarTest() {
        testPlayer.setMoney(7000);
        assertTrue(testStoreService.canAffordCar(testCar));
        assertFalse(testStoreService.canAffordCar(new GreatCar()));
    }

    /**
     * Tests if a player owns a car owns car returns true false otherwise
     */
    @Test
    public void ownsCarTest() {
        assertFalse(testStoreService.ownsCar(testCar));
        testPlayer.getMyCars().add(testCar);
        assertTrue(testStoreService.ownsCar(testCar));
        testPlayer.getMyCars().remove(testCar);
    }

    /**
     * Tests that once a car is bought it is added to the players list of cars and the players money decreases by the cost
     */
    @Test
    public void buyCarTest() {
        testPlayer.setMoney(5000);
        testStoreService.buyCar(testCar);
        assertFalse(testStoreService.ownsCar(testCar));
        assertTrue(testStoreService.hasNoCars());
        testPlayer.setMoney(7000);
        testStoreService.buyCar(testCar);
        assertFalse(testStoreService.hasNoCars());
        assertTrue(testStoreService.ownsCar(testCar));
        assertEquals(testCar, testPlayer.getSelectedCar());
        assertEquals(0, testPlayer.getMoney());
        testPlayer.setMoney(7000);
        testStoreService.buyCar(testCar);
        assertEquals(7000, testPlayer.getMoney());
    }

    /**
     * tests that after the car is sold it is no longer owned and the money from the car is added to the players money
     */
    @Test
    public void sellCarTest() {
        BadishCar badishCar = new BadishCar();
        testPlayer.setMoney(0);
        testStoreService.sellCar(testCar);
        assertEquals(0, testPlayer.getMoney());
        testPlayer.getMyCars().add(testCar);
        testPlayer.getMyCars().add(badishCar);
        testStoreService.sellCar(testCar);
        assertFalse(testStoreService.ownsCar(testCar));
        assertEquals(7000, testPlayer.getMoney());
        assertEquals(badishCar, testPlayer.getSelectedCar());
        testStoreService.sellCar(badishCar);
        assertNull(testPlayer.getSelectedCar());
        assertTrue(testStoreService.hasNoCars());
    }

    /**
     * tests if the player has enough money to buy the part canBuyPart returns true, false otherwise
     */
    @Test
    public void canBuyPartTest() {
        testPlayer.setMoney(500);
        assertTrue(testStoreService.canBuyPart(new SpeedPart()));
        testPlayer.setMoney(499);
        assertFalse(testStoreService.canBuyPart(new SpeedPart()));
    }
    /**
     * tests if the player has the part to sell Part canSellPart returns true, false otherwise
     */
    @Test
    public void canSellPartTest() {
        SpeedPart speedPart = (SpeedPart) testPlayer.getAvailableParts().get(2);
        assertFalse(testStoreService.canSellPart(speedPart));
        testPlayer.getMyParts().put(speedPart, 1);
        assertTrue(testStoreService.canSellPart(speedPart));
    }
    /**
     * Tests that once a part is bought it is added to the players dictionary of cars and the players money decreases by the cost
     */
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
    /**
     * tests that after the car is sold it is no longer owned and the money from the car is added to the players money
     */
    @Test
    public void sellPartTest() {
        SpeedPart speedPart = (SpeedPart) testPlayer.getAvailableParts().get(2);
        testPlayer.setMoney(0);
        testStoreService.sellPart(speedPart);
        assertEquals(0, testPlayer.getMyParts().get(speedPart));
        assertEquals(0, testPlayer.getMoney());
        testPlayer.setMoney(500);
        testStoreService.buyPart(speedPart);
        testPlayer.setMoney(7000);
        testStoreService.sellPart(speedPart);
        assertEquals(0, testPlayer.getMyParts().get(speedPart));
        assertEquals(7500, testPlayer.getMoney());
    }
}
