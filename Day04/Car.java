class Vehicle {

    String number;
    String brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle created");
    }

    Vehicle(String number, String brand, double rent) {
        this.number = number;
        this.brand = brand;
        this.rent = rent;
        System.out.println("Vehicle created");
    }

    Vehicle(Vehicle v) {
        this(v.number, v.brand, v.rent);
    }
}

class Car extends Vehicle {

    int seats;
    boolean ac;

    Car(String number, String brand, double rent, int seats, boolean ac) {
        super(number, brand, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car created");
    }

    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total += total * 0.10;
        }

        return total;
    }

    public static void main(String[] args) {

        Car c = new Car("TN01", "Honda", 1000, 5, true);

        System.out.println("Total Rent: " + c.calculateRent(3));
    }
}

