package com.mycompany.vehicle_rental_system;
import java.util.Scanner;
public class Vehicle_Rental_System {
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    RentalManager rm = new RentalManager();
    
    System.out.print("""
                       ========== Vehicle Rental System ==========
                       1. Add new Car
                       2. Add new Bike
                       3. Add new Bus
                       4. Add new Customer
                       5. List all vehicles
                       6. List all customers
                       7. Rent a vehicle
                       8. Return a vehicle
                       0. Exit
                       """);
    
    int x;
    int duration;
    String customerId;
    String customerName;
    String customerContact;
    String vehicleId;
    String name;
    double baseRentalPrice;
    boolean rented = false;
    int passangers;
      
    do{
        
     System.out.print("Choose an option: ");
     x = input.nextInt();
     
    switch(x){
        
        case 1:{
            System.out.print("Enter Car ID: ");
            vehicleId = input.next();
            input.nextLine();
            
            System.out.print("Enter Model: ");
            name = input.nextLine();
            
            System.out.print("Enter Base Price per Day: ");
            baseRentalPrice = input.nextDouble();
            
            System.out.print("Enter Number of Seats: ");
            passangers = input.nextInt();
            
            rm.addCar(passangers, vehicleId, name, baseRentalPrice, rented);
            System.out.println("---------------------------------------------------------");
        } break;
        case 2:{
            System.out.print("Enter Bike ID: ");
            vehicleId = input.next();
            input.nextLine();
            
            System.out.print("Enter Model: ");
            name = input.nextLine();
            
            System.out.print("Enter Base Price per Day: ");
            baseRentalPrice = input.nextDouble();
            
            rm.addBike(vehicleId, name, baseRentalPrice, rented);
            System.out.println("---------------------------------------------------------");

        }break;
        case 3:{
            System.out.print("Enter Bus ID: ");
            vehicleId = input.next();
            input.nextLine();
            
            System.out.print("Enter Model: ");
            name = input.nextLine();
            
            System.out.print("Enter Base Price per Day: ");
            baseRentalPrice = input.nextDouble();
            
            System.out.print("Enter Capacity: ");
            passangers = input.nextInt();
            
            rm.addBus(passangers, vehicleId, name, baseRentalPrice, rented);
            System.out.println("---------------------------------------------------------");
        } break;
        case 4:{
            System.out.print("Enter Customer ID: ");
            customerId = input.next();
            input.nextLine();
            
            System.out.print("Enter Customer Name: ");
            customerName = input.nextLine();
           
            System.out.print("Enter Customer Phone: ");
            customerContact = input.next();
            input.nextLine();
            
            rm.addCustomer(customerId, customerName, customerContact);
            
            System.out.println("---------------------------------------------------------");
        } break;
        case 5:{
            rm.listAllVehicles();
            System.out.println("---------------------------------------------------------");
        } break;
        case 6:{
            rm.listAllCustomers();
            System.out.println("---------------------------------------------------------");
        } break; 
        case 7:{
            System.out.print("Enter Vehicle ID to rent: ");
            vehicleId = input.next();
            input.nextLine();
            
            if(rm.searchVehicle(vehicleId)){
                Vehicle v = rm.getVehicle(vehicleId);
                
                 if(v.getRented()){
                System.out.println("Error: Vehicle " + vehicleId +" is already rented by customer "+ v.getRentedBy().getCustomerId() + ".");
                System.out.println("---------------------------------------------------------");
                break;
                 }
                 else{
                
                System.out.print("Enter Customer ID: ");
                customerId = input.nextLine();
                
                if(rm.searchCustomer(customerId)){
                    Customer c = rm.getCustomer(customerId);
                    
                    System.out.print("Enter number of days: ");
                    duration = input.nextInt();
                    if(duration<=0){
                    System.out.println("Invalid rental duration.");
                    System.out.println("---------------------------------------------------------");}
                    else{
                    v.rent(duration, c);
                    RentalManager.totalRentals++;
                    System.out.println("Vehicle " + vehicleId + " rented successfully to " + c.getCustomerName() + ".");
                    System.out.println("Total Price = " + v.calculatePrice(duration));
                    System.out.println("---------------------------------------------------------");}
                }
                 
                else{
                    System.out.println("Customer not found.");
                    System.out.println("---------------------------------------------------------");
                }  
            }
            }
            else{
                System.out.println("Vehicle not found."); 
                System.out.println("---------------------------------------------------------");
            } 
        } break;
        case 8:{
            
            System.out.print("Enter Vehicle ID to return: ");
            vehicleId = input.next();
            input.nextLine();
            
            if(rm.searchVehicle(vehicleId)){
                Vehicle v = rm.getVehicle(vehicleId);
                if(v.getRented()){
            v.returnVehicle();
                System.out.println("Vehicle " + v.getVehicleId() + " returned successfully.");
                System.out.println("---------------------------------------------------------");}
                else{
                System.out.println("This vehicle is not currently rented.");
                System.out.println("---------------------------------------------------------");}
            }
            else
                System.out.println("Vehicle not found.");
        } break;
        case 0:{
            System.out.println("Exiting system... Goodbye!");
            x = 0;
        } break;
        default: {
            System.out.println("Invalid option. Please try again.");
            System.out.println("---------------------------------------------------------");
        }
       
    }
    } while(x!=0);
}
}