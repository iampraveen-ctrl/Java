class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    protected void calculateSalary() {
        System.out.println("Basic Salary");
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name) {
        super(id, name);
    }

    protected void calculateSalary() {
        double salary = 20000 + (20000 * 0.20) + (20000 * 0.10);
        System.out.println("Permanent Employee: " + name);
        System.out.println("Salary: " + salary);
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(int id, String name) {
        super(id, name);
    }

    protected void calculateSalary() {
        int salary = 20 * 500;
        System.out.println("Contract Employee: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    protected void calculateSalary() {
        System.out.println("Intern: " + name);
        System.out.println("Salary: 12000");
    }
}

public class Company {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Arun");
        e.calculateSalary();

        e = new ContractEmployee(102, "Bala");
        e.calculateSalary();

        e = new Intern(103, "Kumar");
        e.calculateSalary();
    }
}