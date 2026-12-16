class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

class Student extends Person {

    int roll;
    String dept;

    Student(String name, int age, int roll, String dept) {
        super(name, age);
        this.roll = roll;
        this.dept = dept;
    }

    void display() {
        super.display();
        System.out.println(roll + " " + dept);
    }
}

class GraduateStudent extends Student {

    double cgpa;
    String thesis;

    GraduateStudent(String name, int age, int roll, String dept,
                    double cgpa, String thesis) {

        super(name, age, roll, dept);
        this.cgpa = cgpa;
        this.thesis = thesis;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println(cgpa + " " + thesis);
        System.out.println(result());
    }

    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
            "Arun", 22, 101, "CSE", 9.0, "AI"
        );

        GraduateStudent s2 = new GraduateStudent(
            "Bala", 22, 102, "ECE", 7.5, "ML"
        );

        GraduateStudent s3 = new GraduateStudent(
            "Ravi", 23, 103, "IT", 6.5, "Cloud"
        );

        s1.display();
        s2.display();
        s3.display();
    }
}