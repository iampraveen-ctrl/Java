abstract class Robot {

    final int id;

    Robot(int id) {
        this.id = id;
    }

    void initialize() {
        System.out.println("Module Initialized");
    }

    abstract void operate();

    void display() {
        System.out.println("Module ID: " + id);
    }
}

class Navigation extends Robot {

    Navigation(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Robot Navigation Started");
    }
}

class ObjectDetection extends Robot {

    ObjectDetection(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Object Detection Started");
    }
}

class ObstacleAvoidance extends Robot {

    ObstacleAvoidance(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Obstacle Avoidance Started");
    }
}

public class ControlSystem{

    public static void main(String[] args) {

        Robot r;

        r = new Navigation(101);
        r.display();
        r.initialize();
        r.operate();

        System.out.println();

        r = new ObjectDetection(102);
        r.display();
        r.initialize();
        r.operate();

        System.out.println();

        r = new ObstacleAvoidance(103);
        r.display();
        r.initialize();
        r.operate();
    }
}