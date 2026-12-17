class Student {

    int id;
    String name;

    static int count = 0;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        count++;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    static void displayCount() {
        System.out.println("Total Students: " + count);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Praveen");
        Student s2 = new Student(102, "Kumar");
        Student s3 = new Student(103, "Arun");
        Student s4 = new Student(104, "Ram");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayCount();
    }
}