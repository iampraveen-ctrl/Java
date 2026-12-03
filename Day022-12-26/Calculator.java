class Calculator {

    int add(int a, int b) {
        System.out.println("Two int values");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("Two double values");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("int and double values");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("Three values");
        return a + b + c;
    }

    int add(int... values) {
        System.out.println("Varargs method");

        int sum = 0;

        for (int n : values) {
            sum += n;
        }

        return sum;
    }

    double area(double radius) {
        System.out.println("Circle Area");
        return 3.14 * radius * radius;
    }

    double area(double length, double width) {
        System.out.println("Rectangle Area");
        return length * width;
    }

    double area(double base, double height, boolean triangle) {
        System.out.println("Triangle Area");
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10.5, 20.5));
        System.out.println(c.add(10, 20.5));
        System.out.println(c.add(10, 20, 30));
        System.out.println(c.add(1, 2, 3, 4, 5));

        // add(5, 10L) selects add(double, double)
        System.out.println(c.add(5, 10L));

        // add('a', 1) selects add(int, int)
        System.out.println(c.add('a', 1));

        // add() selects varargs
        System.out.println(c.add());

        System.out.println(c.area(5));
        System.out.println(c.area(10, 20));
        System.out.println(c.area(10, 20, true));
    }
}