import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber, String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = Arrays.copyOf(services, services.length);
    }

    Booking(Booking b) {

        this.guestName = b.guestName;
        this.roomNumber = b.roomNumber;
        this.services = Arrays.copyOf(
            b.services, b.services.length
        );
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    void display() {

        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
        System.out.println();
    }

    public static void main(String[] args) {

        String[] originalServices = {
            "Spa", "Breakfast", "Swimming"
        };

        Booking b1 = new Booking(
            "Praveen", 101, originalServices
        );

        Booking b2 = new Booking(b1);

        originalServices[0] = "Changed";

        String[] receivedServices = b1.getServices();
        receivedServices[1] = "Changed";

        System.out.println("Original Booking:");
        b1.display();

        System.out.println("Copied Booking:");
        b2.display();
    }
}