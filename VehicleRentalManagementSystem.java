
class Vehicle {
    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    static void compareCategory(Vehicle v1, Vehicle v2) {
        if (v1.vehicleType.equalsIgnoreCase(v2.vehicleType)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Both vehicles belong to different categories.");
        }
    }

    static void displayTotalVehicles() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }
}

public class VehicleRentalManagementSystem {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");
        Vehicle v4 = new Vehicle("TN04GH3456", "Bus");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        Vehicle.displayTotalVehicles();

        System.out.println();

        Vehicle.compareCategory(v1, v3);
        Vehicle.compareCategory(v1, v2);
    }
}
