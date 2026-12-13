public class Bus extends Vehicle {
    private int capacity;

    public Bus(String id, String model, double basePrice, int capacity) {
        super(id, model, basePrice);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePrice() * days + 500;
    }
}
