package service;

import model.Driver;

import java.util.ArrayList;
import java.util.List;

public class DriverService {
    private List<Driver> drivers = new ArrayList<>();

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public List<Driver> getAvailableDrivers() {

        List<Driver> availableDrivers = new ArrayList<>();

        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                availableDrivers.add(driver);
            }
        }

        return availableDrivers;
    }

    public List<Driver> getAllDrivers() {
        return drivers;
    }
}
