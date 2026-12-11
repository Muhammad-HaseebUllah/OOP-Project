package gf.project_q2;

public class Car extends Vehicle {
    private int seats;

    public Car(String id, String model, double basePrice, int seats) {
        super(id, model, basePrice);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePrice() * days;
    }
}
