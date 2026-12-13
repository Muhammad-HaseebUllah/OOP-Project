package com.mycompany.vehicle_rental_system;
public class Customer {
  
    private String customerId;
    private String customerName;
    private String customerContact;

    public Customer(String customerId, String customerName, String customerContact) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerContact = customerContact;
    }

    public String getCustomerId() {return customerId;}
    public String getCustomerName() {return customerName;}
    public String getCustomerContact() { return customerContact;}
    
    @Override
    public String toString() {
        return "ID: " + customerId + " | Name: " + customerName + " | Phone: " + customerContact;
    }
}