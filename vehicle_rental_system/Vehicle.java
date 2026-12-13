package com.mycompany.vehicle_rental_system;
public abstract class Vehicle implements Rentable {
    
    private String vehicleId;
    private String name;
    private double baseRentalPrice;
    private boolean rented;
    private Customer rentedBy;

    public void setVehicleId(String vehicleId) {this.vehicleId = vehicleId;}
    public void setName(String name) {this.name = name;}
    public void setBaseRentalPrice(double baseRentalPrice) {this.baseRentalPrice = baseRentalPrice;}
    public void setRented(boolean rented) {this.rented = rented;}
    
    public String getVehicleId() {return vehicleId;}
    public String getName() {return name;}
    public double getBaseRentalPrice() {return baseRentalPrice;}
    public boolean getRented() {return rented;}
    
    public Customer getRentedBy(){
    return rentedBy;
    }
   public boolean isRented() {
    return rented;
}
   @Override
    public void rent(int days, Customer c) {
    rented = true;
    rentedBy = c;
}
    @Override
    public String toString() {
        return "ID: " + vehicleId + " | Model: " + name + " | Price/Day: "+ baseRentalPrice + " | Rented: " + rented;
    }
    
    public abstract double calculatePrice(int days);

    public Vehicle(String vehicleId, String name, double baseRentalPrice, boolean rented) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.baseRentalPrice = baseRentalPrice;
        this.rented = rented;
    }
    
    @Override
    public void returnVehicle(){
        rented = false;
        rentedBy = null;
    }
}