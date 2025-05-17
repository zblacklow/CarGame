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
    public static List<Race> allRaces = new ArrayList<>();

    @BeforeAll
    public static void setUp() {
        testPlayer.racesCompleted = 0;
        testPlayer.places = List.of();

        Race race1 = new Race(5, 4, 1500);
        race1.setRoutes(List.of(new Route("Winding Road Route", 450, 2, "Hard"), new Route("Scenic Route", 400, 3, "Medium")));
        race1.setPlaces(List.of(175,150, 125, 90, 70, 55));
        Race race2 = new Race(7, 3, 2100);
        race2.setRoutes(List.of(new Route("Lonely Road", 700, 4, "Easy"), new Route("Dusty Route", 650, 3, "Medium")));
        race2.setPlaces(List.of(150, 100, 80, 50));
        Race race3 = new Race(3, 6, 900);
        race3.setRoutes(List.of(new Route("Coastal Route", 250, 1, "Hard"), new Route("Smooth sailing Route", 300, 3, "Easy")));
        race3.setPlaces(List.of(145, 130, 110, 95, 80,55, 45));
        Race race4 = new Race(7, 5, 1800);
        race4.setRoutes(List.of(new Route("Mountain Escape Road", 750, 4, "Easy"), new Route("Foggy Route", 600, 2, "Hard")));
        race4.setPlaces(List.of(130,115,90,60,30));
        allRaces = List.of(race1, race2, race3, race4);
    }
    @Test
    public void getAveragePlaceTest(){
        assertEquals(0, testPlayer.getAveragePlace());
        testPlayer.setAveragePlace(5);
        testPlayer.addRaceCompleted();
        assertEquals(5, testPlayer.getAveragePlace());
        testPlayer.setAveragePlace(2);
        testPlayer.addRaceCompleted();
        assertEquals(3.5, testPlayer.getAveragePlace());
    }

    @Test
    public void getAvailableRacesTest(){
        }
    }

