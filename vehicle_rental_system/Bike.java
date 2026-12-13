package com.mycompany.vehicle_rental_system;
public class Bike extends Vehicle {

    public Bike(String vehicleId, String name, double baseRentalPrice, boolean rented) {
        super(vehicleId, name, baseRentalPrice, rented);
    }
    
    @Override
    public double calculatePrice(int days) {
    return getBaseRentalPrice() * days;
    }
}