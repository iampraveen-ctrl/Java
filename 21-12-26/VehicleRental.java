abstract class Vehicle {

    final String regNo;
    double rate;

    Vehicle(String regNo, double rate) {
        this.regNo = regNo;
        this.rate = rate;
    }

    abstract void calculateRent(int days);

    void display() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Rate: " + rate);
    }
}

class Car extends Vehicle {

    Car(String regNo, double rate) {
        super(regNo, rate);
    }

    void calculateRent(int days) {
        System.out.println("Car Rent: " + (rate * days));
    }
}

class Bike extends Vehicle {

    Bike(String regNo, double rate) {
        super(regNo, rate);
    }

    void calculateRent(int days) {
        System.out.println("Bike Rent: " + (rate * days));
    }
}

public class VehicleRental{

    public static void main(String[] args) {

        Vehicle v;

        v = new Car("TN01AB1234", 2000);
        v.display();
        v.calculateRent(3);

        System.out.println();

        v = new Bike("TN02CD5678", 500);
        v.display();
        v.calculateRent(3);
    }
}