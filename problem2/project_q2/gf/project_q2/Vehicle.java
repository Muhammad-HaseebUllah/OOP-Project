package gf.project_q2;

public abstract class Vehicle implements Rentable {
    private String id;
    private String model;
    private double basePrice;
    private boolean rented;
    private Customer rentedBy;

    public Vehicle(String id, String model, double basePrice) {
        this.id = id;
        this.model = model;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public Customer getRentedBy() {
        return rentedBy;
    }

    public abstract double calculatePrice(int days);

    @Override
public void rent(int days, Customer c) {
    if (isRented() || days <= 0 || c == null) {
        return;
    }
    setRented(true);
    rentedBy = c;
}

    @Override
    public void returnVehicle() {
        setRented(false);
        rentedBy = null;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Model: " + model
                + " | Price/Day: " + basePrice + " | Rented: " + rented;
    }
}
