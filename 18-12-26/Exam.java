class Examination {

    void calculateResult() {
        System.out.println("Examination Result");
    }
}

class TheoryExamination extends Examination {

    void calculateResult() {
        double result = (80 * 0.8) + (90 * 0.2);
        System.out.println("Theory Result: " + result);
    }
}

class PracticalExamination extends Examination {

    void calculateResult() {
        double result = (90 * 0.6) + (80 * 0.4);
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {

    void calculateResult() {
        double result = (85 * 0.7) + (90 * 0.3);
        System.out.println("Project Result: " + result);
    }
}

public class Exam{
    public static void main(String[] args) {

        Examination[] e = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination x : e) {
            x.calculateResult();
        }
    }
}