package gf.project_q2;

import java.util.Scanner;

public class Project_q2 {
    public static void main(String[] args) {
        
    
     Scanner in = new Scanner(System.in); 
        
      
        
        System.out.println("1. Add new Car  \n" +
                
"2. Add new Bike  \n" +
"3. Add new Bus  \n" +
"4. Add new Customer  \n" +
"5. List all vehicles  \n" +
"6. List all customers  \n" +
"7. Rent a vehicle  \n" +
"8. Return a vehicle  \n" +
"0. Exit  ");

         int choice = in.nextInt();
  switch(choice)  {
      
      
      case 1: {
          System.out.println("enter car id");
          String id = in.nextLine();
          System.out.println("enter car model");
          String model = in.nextLine();
          System.out.println("enter price per day");
          double price = in.nextDouble();
          System.out.println("enter number of seats");
          int seats = in.nextInt();
          if(rental_manager.add_vehicle(new car(id , model , price , seats))) {
              System.out.println("car added");
          }
          
      
        break;  
      }    
      
      case 2 : {
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          break;
      }
      case 3: {
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          break;
      }
      case 4 : {
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
          
      break;    
      }
  }   





















    }
}