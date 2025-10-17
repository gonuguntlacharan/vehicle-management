import java.util.ArrayList;
import java.util.Scanner;

class Vehicle {
    private String number;
    private String model;
    private String owner;
    private String type;

    public Vehicle(String number, String model, String owner, String type) {
        this.number = number;
        this.model = model;
        this.owner = owner;
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Vehicle Number: " + number +
               "\nModel: " + model +
               "\nOwner: " + owner +
               "\nType: " + type + "\n";
    }
}

public class VehicleManagementSystem {
    private static ArrayList<Vehicle> vehicles = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n====== VEHICLE MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Display All Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addVehicle();
                    break;
                case 2:
                    displayVehicles();
                    break;
                case 3:
                    searchVehicle();
                    break;
                case 4:
                    deleteVehicle();
                    break;
                case 5:
                    System.out.println("Exiting system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }

    private static void addVehicle() {
        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();
        System.out.print("Enter Model: ");
        String model = sc.nextLine();
        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();
        System.out.print("Enter Vehicle Type (Car/Bike/Truck): ");
        String type = sc.nextLine();

        vehicles.add(new Vehicle(number, model, owner, type));
        System.out.println("Vehicle added successfully!");
    }

    private static void displayVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found!");
            return;
        }
        System.out.println("\n--- VEHICLE LIST ---");
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    private static void searchVehicle() {
        System.out.print("Enter Vehicle Number to Search: ");
        String number = sc.nextLine();
        for (Vehicle v : vehicles) {
            if (v.getNumber().equalsIgnoreCase(number)) {
                System.out.println("Vehicle Found:\n" + v);
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }

    private static void deleteVehicle() {
        System.out.print("Enter Vehicle Number to Delete: ");
        String number = sc.nextLine();
        for (Vehicle v : vehicles) {
            if (v.getNumber().equalsIgnoreCase(number)) {
                vehicles.remove(v);
                System.out.println("Vehicle deleted successfully!");
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }
}
