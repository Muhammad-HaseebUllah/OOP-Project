package gf.project_q2;

public class RentalManager {
    private static final int MAX = 100;
    private static Vehicle[] vehicles = new Vehicle[MAX];
    private static Customer[] customers = new Customer[MAX];
    private static int vehicleCount = 0;
    private static int customerCount = 0;
    private static int totalRentals = 0;

    public static Vehicle findVehicle(String id) {
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].getId().equals(id)) {
                return vehicles[i];
            }
        }
        return null;
    }

    public static Customer findCustomer(String id) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getId().equals(id)) {
                return customers[i];
            }
        }
        return null;
    }

    public static boolean addVehicle(Vehicle v) {
        if (vehicleCount == MAX) {
            System.out.println("Error: Vehicle list is full.");
            return false;
        }
        if (findVehicle(v.getId()) != null) {
            System.out.println("Error: Vehicle ID already exists.");
            return false;
        }
        vehicles[vehicleCount] = v;
        vehicleCount++;
        return true;
    }

    public static boolean addCustomer(Customer c) {
        if (customerCount == MAX) {
            System.out.println("Error: Customer list is full.");
            return false;
        }
        if (findCustomer(c.getId()) != null) {
            System.out.println("Error: Customer ID already exists.");
            return false;
        }
        customers[customerCount] = c;
        customerCount++;
        return true;
    }

    public static void listVehicles() {
        System.out.println("--- Vehicle List ---");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(vehicles[i]);
        }
    }

    public static void listCustomers() {
        System.out.println("--- Customer List ---");
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
        }
    }

    public static void rentVehicle(Vehicle v, Customer c, int days) {
        v.rent(days, c);
        totalRentals++;
        System.out.println("Vehicle " + v.getId() + " rented successfully to " + c.getName() + ".");
        System.out.println("Total Price = " + v.calculatePrice(days));
    }

    public static void returnVehicle(String id) {
        Vehicle v = findVehicle(id);
        if (v == null) {
            System.out.println("Error: Vehicle not found.");
        } else if (!v.isRented()) {
            System.out.println("Error: Vehicle " + id + " is not rented.");
        } else {
            v.returnVehicle();
            System.out.println("Vehicle " + id + " returned successfully.");
        }
    }
}
