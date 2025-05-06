package seng201.team0.models;

public class Parts {
    public String name;
    public String upgradeType;
    public int value;
    public int cost;
    public Parts(String name, String upgradeType, int value, int cost) {
        this.name = name;
        this.upgradeType = upgradeType;
        this.value = value;
        this.cost = cost;
    }
    public void addValue(seng201.team0.models.Cars cars) {}
}
