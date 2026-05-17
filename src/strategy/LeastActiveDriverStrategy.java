package strategy;

import model.Driver;
import model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        Driver selectedDriver = null;
        int minimumTrips = Integer.MAX_VALUE;
        for (Driver driver : drivers) {
            if (driver.isAvailable() && driver.getCompletedTrips() < minimumTrips) {
                minimumTrips = driver.getCompletedTrips();
                selectedDriver = driver;
            }
        }
        return selectedDriver;
    }
}

