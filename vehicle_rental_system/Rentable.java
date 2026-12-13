package com.mycompany.vehicle_rental_system;
public interface Rentable {
    
    public void rent(int days, Customer c);
    public void returnVehicle();
        
}