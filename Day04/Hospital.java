class Staff {

    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double pay() {
        return salary;
    }
}

class Doctor extends Staff {

    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {

        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double pay() {
        return salary + fee * patients;
    }
}

class Nurse extends Staff {

    String shift;
    int ward;

    Nurse(int id, String name, double salary,
          String shift, int ward) {

        super(id, name, salary);
        this.shift = shift;
        this.ward = ward;
    }

    double pay() {
        if (shift.equals("Night")) {
            return salary + 2000;
        }

        return salary;
    }
}

class Technician extends Staff {

    String lab;
    int certificates;

    Technician(int id, String name, double salary,
               String lab, int certificates) {

        super(id, name, salary);
        this.lab = lab;
        this.certificates = certificates;
    }

    double pay() {
        return salary + certificates * 1000;
    }
}

class Hospital {

    public static void main(String[] args) {

        Staff[] s = {
            new Doctor(1, "Arun", 30000, "Heart", 500, 10),
            new Nurse(2, "Bala", 20000, "Night", 1),
            new Technician(3, "Ravi", 25000, "X-Ray", 2)
        };

        for (Staff x : s) {
            System.out.println(x.name + " " + x.pay());
        }
    }
}