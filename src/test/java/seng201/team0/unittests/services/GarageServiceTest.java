package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import seng201.team0.Player;
import seng201.team0.models.*;
import seng201.team0.services.GarageService;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the {@code GarageService}
 */
public class GarageServiceTest {
    private static GarageService testGarageService;
    private static Player testPlayer;
    private static final Cars poorCar = new PoorCar();
    private static final Cars badishCar = new BadishCar();
    private final SpeedPart speedPart = (SpeedPart) testPlayer.getAvailableParts().get(2);

    /**
     * before the tests start to be completed a player and garage sevice are initiated to have
     * no parts, some cars and some money.
     */
    @BeforeAll
    public static void init(){
        testPlayer = new Player();
        testPlayer.myCars.add(poorCar);
        testPlayer.myCars.add(badishCar);
        testPlayer.setSelectedCar(poorCar);
        testPlayer.setMoney(10000);
        testGarageService = new GarageService(testPlayer);
    }

    /**
     * tests that the players inventory either stores zero items of a piticular part or more than
     * Zero.
     */
    @Test
    public void hasNoPartsTest(){
        assertTrue(testGarageService.hasNoParts(speedPart));
        speedPart.buy(testPlayer);
        assertFalse(testGarageService.hasNoParts(speedPart));
    }

    /**
     * tests that the selected car is correct and updates.
     */
    @Test
    public void isSelectedCarTest(){
        assertTrue(testGarageService.isSelectedCar(poorCar));
        assertFalse(testGarageService.isSelectedCar(badishCar));
        testPlayer.setSelectedCar(badishCar);
        assertTrue(testGarageService.isSelectedCar(badishCar));
        testPlayer.setSelectedCar(poorCar);
    }

    /**
     * tests that the upgrades are adding the correct value to the Cars specified feature and cost,
     * and that it cannot be a value greater than 100.
     */
    @Test
    public void addUpgradeTest(){
        assertEquals(30, testPlayer.getSelectedCar().getSpeed());
        testGarageService.addUpgrade(poorCar, speedPart);
        assertEquals(30, testPlayer.getSelectedCar().getSpeed());
        speedPart.buy(testPlayer);
        testGarageService.addUpgrade(poorCar, speedPart);
        assertEquals(35, testPlayer.getSelectedCar().getSpeed());
        assertEquals(3000, testPlayer.getSelectedCar().getCost());
        for (int i = 0; i < 13; i++){
            speedPart.buy(testPlayer);
            testGarageService.addUpgrade(poorCar, speedPart);
        }
        assertEquals(100, testPlayer.getSelectedCar().getSpeed());
        speedPart.buy(testPlayer);
        assertFalse(testGarageService.addUpgrade(poorCar, speedPart));
        speedPart.sell(testPlayer);
    }

    /**
     * tests if the value of fuel in a car is at 100 or not.
     */
    @Test
    public void hasMaxFuel(){
        assertTrue(testGarageService.hasMaxFuel(poorCar));
        poorCar.setFuel(40);
        assertFalse(testGarageService.hasMaxFuel(poorCar));
    }

    /**
     * tests that the value of fuel increases by 50 when refueling and stops at 100.
     */
    @Test
    public void refuelTest(){
        poorCar.setFuel(40);
        testPlayer.setMoney(0);
        testGarageService.refuel(poorCar);
        assertEquals(0, testPlayer.getMoney());
        assertEquals(40, poorCar.getFuel());
        testPlayer.setMoney(7000);
        testGarageService.refuel(poorCar);
        assertEquals(90, poorCar.getFuel());
        assertEquals(6950, testPlayer.getMoney());
        testGarageService.refuel(poorCar);
        assertEquals(100, poorCar.getFuel());
        testGarageService.refuel(poorCar);
        assertEquals(100, poorCar.getFuel());
        testPlayer.setMoney(10000);
    }

    /**
     * tests whether are car is determined to be broken.
     */
    @Test
    public void carIsBrokenTest(){
        assertFalse(testGarageService.carIsBroken(poorCar));
        poorCar.setIsBroken(true);
        assertTrue(testGarageService.carIsBroken(poorCar));
    }
    @Test
    public void fixCarTest(){
        testPlayer.setMoney(990);
        assertFalse(testGarageService.fixCar(poorCar));
        testPlayer.setMoney(1100);
        assertTrue(testGarageService.fixCar(poorCar));
    }

}
