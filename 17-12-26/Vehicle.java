class Vehicle {

    String number;
    String type;

    static int count = 0;

    Vehicle(String number, String type) {
        this.number = number;
        this.type = type;
        count++;
    }

    void display() {

        System.out.println(number + " " + type);
    }

    static void compare(Vehicle v1, Vehicle v2) {

        if (v1.type.equals(v2.type)) {
            System.out.println("Same Category");
        } else {
            System.out.println("Different Category");
        }
    }

    static void displayCount() {

        System.out.println("Total Vehicles: " + count);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01", "Car");
        Vehicle v2 = new Vehicle("TN02", "Bike");
        Vehicle v3 = new Vehicle("TN03", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.displayCount();

        Vehicle.compare(v1, v2);
        Vehicle.compare(v1, v3);
    }
}