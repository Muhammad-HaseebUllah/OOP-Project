/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gf.project_q2;

/**
 *
 * @author pc
 */
public class  rental_manager {
    private static  int num = 100;
    private static vehicle[] vehicles = new vehicle[num];
    private static customer[] customers = new customer [num];
    private  static  int num_of_vehicles=0;
    private static int num_of_customers = 0;
    private static int num_of_rented= 0;
    
    
    
    
    public static boolean add_customer(customer c) {
        if (num_of_customers >= num) {
            System.out.println("cant add any more customers");
        return false;
    }
        
    
    if (findc(c.getcid()) !=null) {
        System.out.println("this id matches an already existing 1  ");
        return false;
    }
    customers[num_of_customers++] = c;
    return true;
    }
    
    public static void list_customers() {
        System.out.println("list of customers");
        if (num_of_customers == 0 ) {
            System.out.println("there are no customers 111");
            return;
        }
        for (int i = 0 ; i < num_of_customers ; i++) {
        System.out.println(customers[i]);
       }
    }
    public static void return_vehicle(String id) {
        vehicle v = findv(id);
        if(v == null) {
            System.out.println("vehicle not found");
            return;
        }
        if (!v.isrented()) {
            System.out.println("vehicle is not rented");
            return;
        }
        v.return_vehicle();
        System.out.println("vehicle has been returned");
    }
    
    public static boolean add_vehicle(vehicle v) {
        if (num_of_vehicles >= num) {
            System.out.println("cant add any more storage is full");
            return false;
        }
       
        if(findv(v.getid()) !=null){
            System.out.println("a similar id already exists");
            return false;
        }
        vehicles[num_of_vehicles++]=v;
        return true;
    }
   public static vehicle findv(String id) {
            for(int i = 0 ; i  < num_of_vehicles;i++) {
                if (vehicles[i].getid().equals(id)) {
                    return vehicles[i];
                }
            }
            return null;
   }
   public static customer findc(String id) {
       for (int i = 0; i < num_of_customers ;i++) {
           if(customers[i].getcid().equals(id)) {
               return customers[i];
           }
   }
   return null;
   }
   public static void list_of_vehicles(){
       System.out.println("list of vehicles");
       if(num_of_vehicles == 0) {
           System.out.println("there are no vehicles registered");
           return;
       }
       for(int i = 0 ; i < num_of_vehicles; i ++) {
           System.out.println(vehicles[i]);
       }
   }
   public static void rent(String id , String cid , int days) {
       vehicle v = findv(id);
       if (v==null) {
           System.out.println("vehicle isnt found");
           return;
       }
       customer c = findc(cid);
       if (c == null) {
           System.out.println("customer isnt found");
           return;
       }
       if (v.isrented()) {
           System.out.println("vehicle is already rented");
           return;
       }
       double price = v.rent(days, c.getname());
       num_of_rented++;
       System.out.println("vehicle rented  to   " + c.getname() + "  succesfully");
       System.out.println("price is :" + price);
       
       
       
       
       
       
   }
           
   
            
                
            
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
