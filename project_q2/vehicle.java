/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gf.project_q2;

/**
 *
 * @author pc
 */
public abstract class vehicle {
    private String id;
    private String model;
    private double base_rental_price;
    private boolean renting_status ;
    private String customer_renting ;
    public vehicle(String id , String model , double base_rental_price ) {
     this.id=id;
     this.model=model;
     this.base_rental_price=base_rental_price;
     this.renting_status=false;
     this.customer_renting= null;
    }
    public String getid() {
        return id;
    }
    public String getmodel() {
        return model;
    }
    public double get_base_rental_price(){
    return base_rental_price;
}
    public boolean getstatus() {
        return renting_status;
    }
    public String  get_customer_renting(){
        return  customer_renting;
    }
    public void setid(String id) {
        this.id=id;
    }
    
    public void setmodel(String model) {
        this.model=model;
    }
           
    public void set_base_rental_price(double base_rental_price) {
        this.base_rental_price=base_rental_price;
    }
    
    public void setstatus(boolean renting_status) {
        this.renting_status=renting_status;
    }
            
    public void set_customer_renting(String customer_renting) {
        this.customer_renting= customer_renting;
    }
    public abstract double calc_price(int days);

    public boolean isrented() {
        if (renting_status == true) {
            return true;
        }
        else { return false;}
    }
    public void isrentable() {
        if (renting_status == true) {
            System.out.println("cannot be rented as it is already rented");
        }
        else { System.out.println("the car  is available for renting");
       }
    }
    public void return_vehicle() {
      renting_status = false;
    }
    public double rent(int days , String customer_name) {
        if (renting_status == true ) {
            System.out.println("cannot be rented as it is already being rented");
           return 0;
        }
     else { customer_renting = customer_name;
           renting_status = true;
             return calc_price(days);
             }
    } 
    @Override
    public String toString() {
     return"|id :"   + id +"|"+ "model :" + model +"|" +"price per day" + base_rental_price + "|" + "rented :" + renting_status;
    }
                        
    
             
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
