# RideWise — Modular Ride-Sharing System

## Overview

RideWise is a console-based ride-sharing application developed using Core Java and Object-Oriented Design principles.

The project demonstrates:

* OOP concepts
* SOLID principles
* Strategy Design Pattern
* Layered architecture
* Low-Level Design (LLD) practices

The system allows riders to request rides, drivers to accept rides, and fares to be calculated using interchangeable pricing strategies.

---

# Features

* Register Riders
* Register Drivers
* View Available Drivers
* Request Ride
* Assign Driver using Strategy Pattern
* Calculate Fare using Pricing Strategy
* Complete Ride
* View All Rides
* Console-based Interactive Menu

---

# Tech Stack

* Java 21
* IntelliJ IDEA
* Core Java
* OOP & SOLID Principles

---

# Project Structure


RideWise/
│
├── model/
│   ├── Rider.java
│   ├── Driver.java
│   ├── Ride.java
│   ├── RideStatus.java
│   └── VehicleType.java
│
├── strategy/
│   ├── RideMatchingStrategy.java
│   ├── NearestDriverStrategy.java
│   ├── LeastActiveDriverStrategy.java
│   ├── FareStrategy.java
│   ├── DefaultFareStrategy.java
│   └── PeakHourFareStrategy.java
│
├── service/
│   ├── RiderService.java
│   ├── DriverService.java
│   └── RideService.java
│
└── main/
    └── Main.java


---

# SOLID Principles Used

## SRP (Single Responsibility Principle)

* Separate services for Rider, Driver, and Ride operations.

## OCP (Open/Closed Principle)

* New ride matching or fare calculation strategies can be added without modifying existing code.

## LSP (Liskov Substitution Principle)

* Any implementation of `RideMatchingStrategy` or `FareStrategy` can replace another seamlessly.

## ISP (Interface Segregation Principle)

* Small and focused interfaces:

  * `RideMatchingStrategy`
  * `FareStrategy`

## DIP (Dependency Inversion Principle)

* `RideService` depends on abstractions (interfaces), not concrete implementations.

---

# Design Patterns Used

## Strategy Pattern

Used for:

* Driver Matching
* Fare Calculation

This enables flexible and extensible business logic.

---

# Sample Flow


1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit


---

# Sample Output


Ride booked successfully
Ride ID: RIDE-1
Driver: Mohith
Fare: 450.0



Ride{id='RIDE-1', rider=vish, driver=mohith, distance=30.0, status=ASSIGNED}


---

# How to Run

1. Clone the repository


git clone <repository-url>


2. Open the project in IntelliJ IDEA

3. Run:


main.Main


4. Use the console menu to interact with the application

---

# Future Enhancements

* Real distance calculation
* Multiple vehicle types
* Surge pricing
* Ride cancellation
* Ride history
* Database integration
* REST APIs using Spring Boot

---

# Author

Sreeparna Peddinti
