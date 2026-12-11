import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);

    public static String readText(String prompt) {
        System.out.print(prompt);
        String text = input.nextLine().trim();
        while (text.length() == 0) {
            System.out.print("Error: Input cannot be empty. " + prompt);
            text = input.nextLine().trim();
        }
        return text;
    }

    public static int readInt(String prompt, int min) {
        int number = min - 1;
        while (number < min) {
            System.out.print(prompt);
            try {
                number = input.nextInt();
            } catch (InputMismatchException e) {
                number = min - 1;
            }
            input.nextLine();
            if (number < min) {
                System.out.println("Error: Invalid number.");
            }
        }
        return number;
    }

    public static double readDouble(String prompt) {
        double number = 0;
        while (number <= 0) {
            System.out.print(prompt);
            try {
                number = input.nextDouble();
            } catch (InputMismatchException e) {
                number = 0;
            }
            input.nextLine();
            if (number <= 0) {
                System.out.println("Error: Invalid number.");
            }
        }
        return number;
    }

    public static void printMenu() {
        System.out.println("========== Vehicle Rental System ==========");
        System.out.println("1. Add new Car");
        System.out.println("2. Add new Bike");
        System.out.println("3. Add new Bus");
        System.out.println("4. Add new Customer");
        System.out.println("5. List all vehicles");
        System.out.println("6. List all customers");
        System.out.println("7. Rent a vehicle");
        System.out.println("8. Return a vehicle");
        System.out.println("0. Exit");
    }

    public static void addVehicle(int type) {
        String name = "Car";
        if (type == 2) {
            name = "Bike";
        } else if (type == 3) {
            name = "Bus";
        }

        String id = readText("Enter " + name + " ID: ");
        String model = readText("Enter Model: ");
        double price = readDouble("Enter Base Price per Day: ");

        Vehicle v;
        if (type == 1) {
            v = new Car(id, model, price, readInt("Enter Number of Seats: ", 1));
        } else if (type == 2) {
            v = new Bike(id, model, price);
        } else {
            v = new Bus(id, model, price, readInt("Enter Capacity: ", 1));
        }

        if (RentalManager.addVehicle(v)) {
            System.out.println(name + " added successfully!");
        }
    }

    public static void addCustomer() {
        String id = readText("Enter Customer ID: ");
        String name = readText("Enter Customer Name: ");
        String phone = readText("Enter Customer Phone: ");
        if (RentalManager.addCustomer(new Customer(id, name, phone))) {
            System.out.println("Customer added successfully!");
        }
    }

    public static void rentVehicle() {
        Vehicle v = RentalManager.findVehicle(readText("Enter Vehicle ID to rent: "));
        if (v == null) {
            System.out.println("Error: Vehicle not found.");
        } else if (v.isRented()) {
            System.out.println("Error: Vehicle " + v.getId()
                    + " is already rented by customer " + v.getRentedBy().getId() + ".");
        } else {
            Customer c = RentalManager.findCustomer(readText("Enter Customer ID: "));
            if (c == null) {
                System.out.println("Error: Customer not found.");
            } else {
                RentalManager.rentVehicle(v, c, readInt("Enter number of days: ", 1));
            }
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Choose an option: ", 0);
            switch (choice) {
                case 1:
                case 2:
                case 3:
                    addVehicle(choice);
                    break;
                case 4:
                    addCustomer();
                    break;
                case 5:
                    RentalManager.listVehicles();
                    break;
                case 6:
                    RentalManager.listCustomers();
                    break;
                case 7:
                    rentVehicle();
                    break;
                case 8:
                    RentalManager.returnVehicle(readText("Enter Vehicle ID to return: "));
                    break;
                case 0:
                    System.out.println("Exiting system... Goodbye!");
                    break;
                default:
                    System.out.println("Error: Invalid option.");
            }
            System.out.println("---------------------------------------------------------");
        } while (choice != 0);
    }
}
