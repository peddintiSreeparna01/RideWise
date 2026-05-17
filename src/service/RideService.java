package service;

import model.*;
import strategy.FareStrategy;
import strategy.RideMatchingStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RideService {

    private List<Ride> rides = new ArrayList<>();

    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;

    public RideService(RideMatchingStrategy matchingStrategy,
                       FareStrategy fareStrategy) {

        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(Rider rider,
                            List<Driver> drivers,
                            double distance) {

        Driver assignedDriver =
                matchingStrategy.findDriver(rider, drivers);

        if (assignedDriver == null) {
            System.out.println("No drivers available");
            return null;
        }

        assignedDriver.setAvailable(false);

        Ride ride = new Ride(
                "RIDE-" + (rides.size() + 1),
                rider,
                assignedDriver,
                distance,
                RideStatus.ASSIGNED
        );

        rides.add(ride);

        double fare = fareStrategy.calculateFare(ride);

        System.out.println("Ride booked successfully");
        System.out.println("Driver: " + assignedDriver.getName());
        System.out.println("Fare: " + fare);

        return ride;
    }

    public void completeRide(Ride ride) {

        ride.setStatus(RideStatus.COMPLETED);

        ride.getDriver().setAvailable(true);

        System.out.println("Ride completed");
    }

    public List<Ride> getAllRides() {
        return rides;
    }

    public Ride getRideById(String rideId) {
        for (Ride ride : rides) {
            if (ride.getId().equalsIgnoreCase(rideId)) {
                return ride;
            }
        }
        return null;
    }
}