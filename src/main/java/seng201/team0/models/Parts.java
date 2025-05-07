package seng201.team0.models;

/**
 * A base class for additional buyable car parts that increase the value of a specific
 * car function.
 */

public class Parts {
    public String name;
    public String upgradeType;
    public int value;
    public int cost;

    /**
     * Constructs a new {@code Parts} object with the specified attributes.
     * @param name
     * @param upgradeType
     * @param value
     * @param cost
     */
    public Parts(String name, String upgradeType, int value, int cost) {
        this.name = name;
        this.upgradeType = upgradeType;
        this.value = value;
        this.cost = cost;
    }

    /**
     * Adds an upgrade part onto the list of upgrades if the upgrade doesn't increase the
     * function over 100%. Otherwise, cant add the part and suggests to sell it.
     * @param cars
     */
    public void addValue(seng201.team0.models.Cars cars) {}
}
