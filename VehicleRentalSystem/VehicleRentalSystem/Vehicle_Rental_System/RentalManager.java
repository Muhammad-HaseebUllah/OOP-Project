public class RentalManager {
    private static final int MAX = 100;
    private static Vehicle[] vehicles = new Vehicle[MAX];
    private static Customer[] customers = new Customer[MAX];
    private static int vehicleCount = 0;
    private static int customerCount = 0;
    private static int totalRentals = 0; 

    public static Vehicle findVehicle(String targetId) {
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i].getId().equals(targetId)) {
                return vehicles[i];
            }
        }
        return null;
    }

    public static void listVehicles() {
        System.out.println("--- Vehicle List ---");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(vehicles[i]);
        }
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
        if (vehicleCount >= MAX) { 
            System.out.println("Error: Vehicle list is full.");
            return false;
        }
        if (findVehicle(v.getId()) != null) {
            System.out.println("Error: Vehicle ID already exists.");
            return false;
        }
        vehicles[vehicleCount++] = v; 
        return true;
    }

    public static void rentVehicle(Vehicle vehicleObj, Customer custObj, int days) {
        vehicleObj.rent(days, custObj);
        totalRentals++;
        System.out.println("Vehicle " + vehicleObj.getId() + " rented successfully to " + custObj.getName() + ".");
        System.out.println("Total Price = " + vehicleObj.calculatePrice(days));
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

    public static void listCustomers() {
        System.out.println("--- Customer List ---");
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
        }
    }

    public static void returnVehicle(String id) {
        Vehicle target_veh = findVehicle(id);
        if (target_veh == null) {
            System.out.println("Error: Vehicle not found.");
        } else if (!target_veh.isRented()) {
            System.out.println("Error: Vehicle " + id + " is not rented.");
        } else {
            target_veh.returnVehicle();
            System.out.println("Vehicle " + id + " returned successfully.");
        }
    }
}