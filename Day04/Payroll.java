class Employee {

    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {

    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {
    }

    // Parameterized constructor
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {

        super(id, name, basicSalary);

        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double calculateTotalSalary() {
        double bonus = basicSalary * bonusPercentage / 100;
        return basicSalary + bonus;
    }

    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}

public class Payroll {

    public static void main(String[] args) {

        // Manager registered with full details
        Manager manager1 = new Manager(
            101, "Praveen", 50000, 20, 10
        );

        System.out.println("Manager 1 Details:");
        manager1.displayDetails();

        System.out.println("\n------------------------\n");

        // Manager registered without details
        Manager manager2 = new Manager();

        System.out.println("Manager 2 Details:");
        manager2.displayDetails();

    }
}