abstract class Patient {

    final int id;
    String name;

    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void calculateCharge();

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Name: " + name);
    }
}

class Inpatient extends Patient {

    Inpatient(int id, String name) {
        super(id, name);
    }

    void calculateCharge() {
        int days = 5;
        int amount = days * 2000;
        System.out.println("Treatment Charge: " + amount);
    }
}

class Outpatient extends Patient {

    Outpatient(int id, String name) {
        super(id, name);
    }

    void calculateCharge() {
        int amount = 1000;
        System.out.println("Treatment Charge: " + amount);
    }
}

public class HospitalCharge{

    public static void main(String[] args) {

        Patient p;

        p = new Inpatient(101, "Arun");
        p.display();
        p.calculateCharge();

        System.out.println();

        p = new Outpatient(102, "Bala");
        p.display();
        p.calculateCharge();
    }
}