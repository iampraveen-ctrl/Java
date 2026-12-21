abstract class Employee {

    final int id;
    final String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void calculateSalary();

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}

class Teaching extends Employee {

    Teaching(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Salary: 30000");
    }
}

class Admin extends Employee {

    Admin(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Salary: 20000");
    }
}

public class EmployeeSalary {

    public static void main(String[] args) {

        Employee e;

        e = new Teaching(101, "Arun");
        e.display();
        e.calculateSalary();

        System.out.println();

        e = new Admin(102, "Bala");
        e.display();
        e.calculateSalary();
    }
}