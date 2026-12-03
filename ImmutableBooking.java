
import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Constructor
    Booking(String guestName, int roomNumber,
            String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;

        // Defensive copy
        this.services = services.clone();
    }

    // Getter methods
    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String[] getServices() {
        return services.clone();
    }

    // Copy Constructor
    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    // Display method
    public void display() {

        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " +
                           Arrays.toString(services));
        System.out.println("----------------------");
    }
}

public class ImmutableBooking {

    public static void main(String[] args) {

        String[] originalServices = {
            "Spa", "Breakfast", "Swimming"
        };

        // Create booking
        Booking b1 = new Booking(
            "Arun", 101, originalServices
        );

        System.out.println("Original Booking:");
        b1.display();

        // Attempt 1: Change original array
        originalServices[0] = "Gym";

        System.out.println("After Changing Original Array:");
        b1.display();

        // Attempt 2: Change getter array
        String[] received = b1.getServices();
        received[1] = "Lunch";

        System.out.println("After Changing Getter Array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("Copied Booking:");
        b2.display();
    }
}
