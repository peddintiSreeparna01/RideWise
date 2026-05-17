package strategy;

import model.Ride;

public class PeakHourFareStrategy implements FareStrategy {
    private static final double RATE_PER_KM = 15;
    private static final double SURGE_MULTIPLIER = 1.5;
    @Override
    public double calculateFare(Ride ride) {
        return ride.getDistance() * RATE_PER_KM * SURGE_MULTIPLIER;
    }
}