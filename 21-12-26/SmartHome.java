abstract class Device {

    final int id;

    Device(int id) {
        this.id = id;
    }

    abstract void turnOn();

    void turnOff() {
        System.out.println("Device OFF");
    }

    void display() {
        System.out.println("Device ID: " + id);
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    void turnOn() {
        System.out.println("Light ON");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    void turnOn() {
        System.out.println("Fan ON");
    }
}

class AC extends Device {

    AC(int id) {
        super(id);
    }

    void turnOn() {
        System.out.println("AC ON");
    }
}

public class SmartHome{

    public static void main(String[] args) {

        Device d;

        d = new Light(101);
        d.display();
        d.turnOn();
        d.turnOff();

        System.out.println();

        d = new Fan(102);
        d.display();
        d.turnOn();
        d.turnOff();

        System.out.println();

        d = new AC(103);
        d.display();
        d.turnOn();
        d.turnOff();
    }
}