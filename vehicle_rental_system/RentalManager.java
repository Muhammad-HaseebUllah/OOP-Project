package com.mycompany.vehicle_rental_system;
public class RentalManager {
  
  static final int size = 100;
  
  static Vehicle vehicles[] = new Vehicle[size];
  static Customer customers[] = new Customer[size];
  
  public static int vehicleCount=0;
  public static int customerCount=0;
  public static int totalRentals=0;
  
  public void addCustomer(String customerId, String customerName, String customerContact){
       if (searchCustomer(customerId)) {
        System.out.println("Error: Customer ID already exists.");
        return;
    }
      customers[customerCount] = new Customer(customerId, customerName, customerContact);
      customerCount++;
      System.out.println("Customer added successfully!");
  }
  
  public void addCar(int numberOfSeats, String vehicleId, String name, double baseRentalPrice, boolean rented){
      if (searchVehicle(vehicleId)) {
        System.out.println("Error: Vehicle ID already exists.");
        return;
    }
      vehicles[vehicleCount] = new Car(numberOfSeats, vehicleId, name, baseRentalPrice, false);
      vehicleCount++;
      System.out.println("Car added successfully!");
  }
  
  public void addBike(String vehicleId, String name, double baseRentalPrice, boolean rented){
       if (searchVehicle(vehicleId)) {
        System.out.println("Error: Vehicle ID already exists.");
        return;
    }
      vehicles[vehicleCount] = new Bike(vehicleId, name, baseRentalPrice, false);
      vehicleCount++;
      System.out.println("Bike added successfully!");
  }
  
  public void addBus(int passangerCapacity, String vehicleId, String name, double baseRentalPrice, boolean rented){
      if (searchVehicle(vehicleId)) {
        System.out.println("Error: Vehicle ID already exists.");
        return;
    }
      vehicles[vehicleCount] = new Bus(passangerCapacity, vehicleId, name, baseRentalPrice, false);
      vehicleCount++;
      System.out.println("Bus added successfully!");
  }
  
  public void listAllVehicles(){
      System.out.println("--- Vehicle List ---");
      for(int i = 0; i<vehicleCount; i++){
          System.out.println(vehicles[i].toString());
      }
  }
  
  public void listAllCustomers(){
      System.out.println("--- Customer List ---");
      for(int i = 0; i<customerCount; i++){
          System.out.println(customers[i].toString());
      }
  }
  
  public boolean searchVehicle(String vehicleId){
      for(int i = 0; i<vehicleCount; i++){
          if(vehicles[i].getVehicleId().equals(vehicleId))
              return true;     
      }
      return false;
  }
  
  public boolean searchCustomer(String customerId){
      for(int i = 0; i<customerCount; i++){
          if(customers[i].getCustomerId().equals(customerId))
              return true;
      }
      return false;
  }
  
  public Vehicle getVehicle(String vehicleId){
      for(int i = 0; i<vehicleCount; i++){
          if(vehicles[i].getVehicleId().equals(vehicleId))
              return vehicles[i];     
      }
      return null;
  }
  
  public Customer getCustomer(String customerId){
      for(int i = 0; i<customerCount; i++){
          if(customers[i].getCustomerId().equals(customerId))
              return customers[i];
      }
      return null;
  }
}