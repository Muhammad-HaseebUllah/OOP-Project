public class Bike extends Vehicle {
    public Bike(String id, String model, double basePrice) {
        super(id, model, basePrice);
    }

    @Override
    public double calculatePrice(int days) {
        double total = getBasePrice() * days;
        if (days >= 7) {
            total = total * 0.90;
        }
        return total;
    }
}
