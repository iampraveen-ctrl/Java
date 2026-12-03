
class Student {

    private int age = 20;
    String name = "Praveen";
    public int rollNo = 101;


    private void displayAge() {
        System.out.println("Age: " + age);
    }

    void displayName() {
        System.out.println("Name: " + name);
    }

    public void displayRollNo() {
        System.out.println("Roll Number: " + rollNo);
    }

    public static void main(String[] args) {

        Student s = new Student();

        // Calling methods
        s.displayAge();
        s.displayName();
        s.displayRollNo();
    }
}
