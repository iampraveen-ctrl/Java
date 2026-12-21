abstract class Employee {

    String name;
    final int policy = 101;

    Employee(String name) {
        this.name = name;
    }

    void attendance(int days) {
        System.out.println("Attendance: " + days);
    }

    abstract void calculateDeduction(int days);

    void report() {
        System.out.println("Employee: " + name);
        System.out.println("Policy Code: " + policy);
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String name) {
        super(name);
    }

    void calculateDeduction(int days) {
        int amount = days * 500;
        System.out.println("Deduction: " + amount);
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String name) {
        super(name);
    }

    void calculateDeduction(int days) {
        int amount = days * 300;
        System.out.println("Deduction: " + amount);
    }
}

public class EmployeeAttendence{

    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee("Arun");
        e.report();
        e.attendance(25);
        e.calculateDeduction(2);

        System.out.println();

        e = new ContractEmployee("Bala");
        e.report();
        e.attendance(25);
        e.calculateDeduction(2);
    }
}