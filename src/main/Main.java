package main;

import model.Driver;
import model.Ride;
import model.Rider;
import service.DriverService;
import service.RideService;
import service.RiderService;
import strategy.DefaultFareStrategy;
import strategy.FareStrategy;
import strategy.NearestDriverStrategy;
import strategy.RideMatchingStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();

        RideMatchingStrategy matchingStrategy =
                new NearestDriverStrategy();

        FareStrategy fareStrategy =
                new DefaultFareStrategy();

        RideService rideService =
                new RideService(matchingStrategy, fareStrategy);

        boolean running = true;

        while (running) {

            printMenu();

            try {

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addRider(riderService);
                        break;

                    case 2:
                        addDriver(driverService);
                        break;

                    case 3:
                        viewAvailableDrivers(driverService);
                        break;

                    case 4:
                        requestRide(
                                riderService,
                                driverService,
                                rideService
                        );
                        break;

                    case 5:
                        completeRide(rideService);
                        break;

                    case 6:
                        viewAllRides(rideService);
                        break;

                    case 7:
                        running = false;
                        System.out.println("Exiting RideWise...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            } catch (Exception e) {

                System.out.println(
                        "Something went wrong: " + e.getMessage()
                );
            }
        }
    }

    private static void printMenu() {

        System.out.println("\n========= RideWise =========");

        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");

        System.out.print("Enter choice: ");
    }

    private static void addRider(RiderService riderService) {

        System.out.print("Enter Rider ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Rider Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Rider Location: ");
        String location = sc.nextLine();

        Rider rider = new Rider(id, name, location);

        riderService.registerRider(rider);

        System.out.println("Rider added successfully.");
    }

    private static void addDriver(DriverService driverService) {

        System.out.print("Enter Driver ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Driver Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Driver Location: ");
        String location = sc.nextLine();

        Driver driver = new Driver(id, name, location);

        driverService.registerDriver(driver);

        System.out.println("Driver added successfully.");
    }

    private static void viewAvailableDrivers(
            DriverService driverService) {

        List<Driver> drivers =
                driverService.getAvailableDrivers();

        if (drivers.isEmpty()) {

            System.out.println("No available drivers.");
            return;
        }

        System.out.println("\nAvailable Drivers:");

        for (Driver driver : drivers) {
            System.out.println(driver);
        }
    }

    private static void requestRide(
            RiderService riderService,
            DriverService driverService,
            RideService rideService) {

        System.out.print("Enter Rider ID: ");
        String riderId = sc.nextLine();

        Rider rider =
                riderService.getRiderById(riderId);

        if (rider == null) {

            System.out.println("Rider not found.");
            return;
        }

        System.out.print("Enter Distance: ");
        double distance =
                Double.parseDouble(sc.nextLine());

        Ride ride = rideService.requestRide(
                rider,
                driverService.getAvailableDrivers(),
                distance
        );

        if (ride != null) {

            System.out.println(
                    "Ride booked with Driver: "
                            + ride.getDriver().getName()
            );
        }
    }

    private static void completeRide(
            RideService rideService) {

        System.out.print("Enter Ride ID: ");
        String rideId = sc.nextLine();

        Ride ride =
                rideService.getRideById(rideId);

        if (ride == null) {

            System.out.println("Ride not found.");
            return;
        }

        rideService.completeRide(ride);

        System.out.println("Ride completed successfully.");
    }

    private static void viewAllRides(
            RideService rideService) {

        List<Ride> rides =
                rideService.getAllRides();

        if (rides.isEmpty()) {

            System.out.println("No rides found.");
            return;
        }

        System.out.println("\nAll Rides:");

        for (Ride ride : rides) {
            System.out.println(ride);
        }
    }
}

