class Vehicle {

    static {
        System.out.println("Vehicle Static Block");
    }

    {
        System.out.println("Vehicle Instance Block");
    }

    Vehicle(String name) {
        System.out.println("Vehicle Constructor");
        describe();
    }

    void describe() {
        System.out.println("Vehicle Description");
    }
}

class Car extends Vehicle {

    static {
        System.out.println("Car Static Block");
    }

    int wheels;

    {
        System.out.println("Car Instance Block");
        wheels = 4;
    }

    Car() {
        this(4);
        System.out.println("Car No-Arg Constructor");
    }

    Car(int wheels) {
        super("Generic");
        this.wheels = wheels;
        System.out.println("Car Parameterized Constructor");
    }

    @Override
    void describe() {
        System.out.println("Car Wheels: " + wheels);
    }

    public static void main(String[] args) {

        System.out.println("First Object");
        new Car();

        System.out.println("\nSecond Object");
        new Car();
    }
}