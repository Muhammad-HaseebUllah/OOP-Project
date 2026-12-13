package com.mycompany.vehicle_rental_system;
public class Bus extends Vehicle{
    
    private int passangerCapacity;

    public Bus(int passangerCapacity, String vehicleId, String name, double baseRentalPrice, boolean rented) {
        super(vehicleId, name, baseRentalPrice, rented);
        this.passangerCapacity = passangerCapacity;
    }
    
    @Override
    public double calculatePrice(int days) {
    return getBaseRentalPrice() * days;
    }
}