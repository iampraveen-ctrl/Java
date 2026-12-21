abstract class Question {

    String text;
    final int marks;

    Question(String text, int marks) {
        this.text = text;
        this.marks = marks;
    }

    abstract void evaluate();

    void display() {
        System.out.println("Question: " + text);
        System.out.println("Marks: " + marks);
    }
}

class MCQ extends Question {

    MCQ(String text, int marks) {
        super(text, marks);
    }

    void evaluate() {
        System.out.println("MCQ Answer Evaluated");
    }
}

class Descriptive extends Question {

    Descriptive(String text, int marks) {
        super(text, marks);
    }

    void evaluate() {
        System.out.println("Descriptive Answer Evaluated");
    }
}

public class QuestionMarks {

    public static void main(String[] args) {

        Question q;

        q = new MCQ("What is Java?", 5);
        q.display();
        q.evaluate();

        System.out.println();

        q = new Descriptive("Explain OOP", 10);
        q.display();
        q.evaluate();
    }
}