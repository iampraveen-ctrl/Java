abstract class Shape {

    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }
}

class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

class AreaCalculator {

    public static void main(String[] args) {

        Shape[] s = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6)
        };

        Shape largest = s[0];

        for (Shape x : s) {

            System.out.println(x.name + ": " + x.area());

            if (x.area() > largest.area()) {
                largest = x;
            }
        }

        System.out.println("Largest: " + largest.name);
    }
}