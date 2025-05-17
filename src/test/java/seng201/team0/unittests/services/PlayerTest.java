package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeAll;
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

    @BeforeAll
    public static void setUp() {
        testPlayer.racesCompleted = 0;
    }
    @Test
    public void getAveragePlaceTest(){
        assertEquals(0, testPlayer.getAveragePlace());
        testPlayer.setAveragePlace(5);
        testPlayer.addRaceCompleted();
        assertEquals(5, testPlayer.getAveragePlace());
        testPlayer.setAveragePlace(2);
        testPlayer.addRaceCompleted();
        assertEquals(3.0, testPlayer.getAveragePlace());
    }

    @Test
    public void onSetupCompleteTest(){
        testPlayer.onSetupComplete("Traveller Bob", 8,"Easy", 7500);
        assertEquals("Traveller Bob",testPlayer.getName());
        assertEquals(8, testPlayer.getSeasonLength());
        assertEquals("Easy", testPlayer.getDifficulty());
        assertEquals(7500, testPlayer.getMoney());
        }
    }

