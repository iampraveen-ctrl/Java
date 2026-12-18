class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle Started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle Serviced");
    }
}

class PetrolCar extends Vehicle {

    protected void startEngine() {
        System.out.println("Petrol Engine Started");
    }

    public double calculateMileage() {
        return 20;
    }

    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    protected void startEngine() {
        System.out.println("Electric Motor Started");
    }

    public double calculateMileage() {
        return 8;
    }

    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    protected void startEngine() {
        System.out.println("Hybrid Engine Started");
    }

    public double calculateMileage() {
        return 25;
    }

    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class Automobile {
    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();

        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
    }
}