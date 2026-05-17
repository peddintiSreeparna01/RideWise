package strategy;

import model.Ride;

public class DefaultFareStrategy implements FareStrategy
{ private static final double RATE_PER_KM = 15;
    @Override
    public double calculateFare(Ride ride) {
        return ride.getDistance() * RATE_PER_KM;
    }
}