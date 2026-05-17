package model;

public class Driver {
    private String id;
    private String name;
    private String  currentLocation;
    private boolean available;
    private int completedTrips;

    public Driver(String id, String name, String currentLocation) {
        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.available = true;
        this.completedTrips = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getCompletedTrips() {
        return completedTrips;
    }

    public void incrementTrips() {
        completedTrips++;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }



    @Override
    public String toString() {
        return "Driver{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location='" + currentLocation + '\'' +
                ", available=" + available +
                '}';
    }


}
