class TemperatureGradeProcessor {

    public static void main(String[] args) {

        int[][] marks = {
            {95, 92, 90},
            {80, 75, 70},
            {60, 55, 50},
            {20, 30, 35}
        };

        double[] weights = {0.4, 0.3, 0.3};

        for (int i = 0; i < marks.length; i++) {

            int m1 = marks[i][0];
            int m2 = marks[i][1];
            int m3 = marks[i][2];

            double average =
                m1 * weights[0] +
                m2 * weights[1] +
                m3 * weights[2];

            String grade =
                average >= 90 ? "A" :
                average >= 75 ? "B" :
                average >= 60 ? "C" : "F";

            int count =
                (m1 >= 35 ? 1 : 0) +
                (m2 >= 35 ? 1 : 0) +
                (m3 >= 35 ? 1 : 0);

            boolean pass =
                average >= 40 && count >= 2;

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grade);
            System.out.println("Pass: " + pass);
        }
    }
}