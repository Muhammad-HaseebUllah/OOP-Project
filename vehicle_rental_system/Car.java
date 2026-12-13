package com.mycompany.vehicle_rental_system;
public class Car extends Vehicle {

    private int numberOfSeats;
    
    @Override
    public double calculatePrice(int days) {
    return getBaseRentalPrice() * days;
    }

    public Car(int numberOfSeats, String vehicleId, String name, double baseRentalPrice, boolean rented) {
        super(vehicleId, name, baseRentalPrice, rented);
        this.numberOfSeats = numberOfSeats;
    }
}