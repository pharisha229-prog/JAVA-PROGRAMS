
class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    double calculateRental(int days) {
        return rentalRate * days;
    }

    void displayDetails(int days) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: Rs. " + rentalRate);
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: Rs. " + calculateRental(days));
    }
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 100;
    }
}

public class VehicleRentalApplication {
    public static void main(String[] args) {

        Car car = new Car("TN01AB1234", 2000);

        Bike bike = new Bike("TN01CD5678", 500);

        System.out.println("CAR DETAILS");
        car.displayDetails(3);

        System.out.println();

        System.out.println("BIKE DETAILS");
        bike.displayDetails(3);
    }
}
