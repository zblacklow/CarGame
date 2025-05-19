package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.Player;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Class to test the {@code Player} class.
 */
public class PlayerTest {
    public static Player testPlayer = new Player();
    public static GoodishCar testCar = new GoodishCar();

    @BeforeEach
    public void setUp() {
        testPlayer.setRacesCompleted(0);
        testPlayer.places = new ArrayList();

    }

    @Test
    public void getAveragePlaceTest() {
        assertEquals(0, testPlayer.getAveragePlace());
        testPlayer.setAveragePlace(5);
        testPlayer.addRaceCompleted();
        assertEquals(5, testPlayer.getAveragePlace());
        testPlayer.setAveragePlace(2);
        testPlayer.addRaceCompleted();
        assertEquals(3.0, testPlayer.getAveragePlace());
    }
    @Test
    public void getPrizeTest(){
        testPlayer.setSelectedCar(testCar);
        Race race1 = new Race(5, 4, 1500);
        race1.setRoutes(List.of(new Route("Winding Road Route", 450, 2, "Hard"), new Route("Scenic Route", 400, 3, "Medium")));
        race1.setPlaces(List.of(200,150, 125, 90, 70, 55));
        testPlayer.setCurrentRace(race1);
        assertEquals(List.of(3,900), testPlayer.getPrize(0));
        assertEquals(900, testPlayer.getMoney());
        assertEquals(900, testPlayer.getPrizeMoneyWon());
        testCar.setSpeed(80);
        assertEquals(List.of(2,1200), testPlayer.getPrize(0));
        assertEquals(2100, testPlayer.getMoney());
        assertEquals(2100, testPlayer.getPrizeMoneyWon());
        testCar.setSpeed(0);
        assertEquals(List.of(6,0), testPlayer.getPrize(8));
        assertEquals(2100, testPlayer.getMoney());
        assertEquals(2100, testPlayer.getPrizeMoneyWon());
    }

}

