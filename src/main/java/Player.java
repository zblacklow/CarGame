import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;

public class Player {
    public String name;
    public int money;
    public int seasonLength;
    public int racesLeft;
    public int averagePlace;
    public ArrayList<Cars> myCars = new ArrayList<>();
    public Dictionary<Parts, Integer> myParts = new Hashtable<>();
    public String difficulty;


}
