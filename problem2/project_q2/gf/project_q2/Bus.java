package gf.project_q2;

public class Bus extends Vehicle {
    private int capacity;

    public Bus(String id, String model, double basePrice, int capacity) {
        super(id, model, basePrice);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    // extra service fee of 500
    @Override
    public double calculatePrice(int days) {
        return getBasePrice() * days + 500;
    }
}
