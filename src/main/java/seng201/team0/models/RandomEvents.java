package seng201.team0.models;
import java.util.List;
import java.util.Random;
public class RandomEvents {
    public List<String> events = List.of("Breakdown", "Stranded Traveler", "Weather Warning", "Safe");
    public void Breakdown(Cars car) {
        Random random = new Random();
        if (car.getReliability() > random.nextInt(80)+20) {

        }
    }
}
