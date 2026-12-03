
public class TemperatureGradeProcessor {

    public static void main(String[] args) {

        int[][] marks = {
            {95, 92, 90},
            {80, 75, 70},
            {60, 55, 65},
            {35, 35, 10}
        };

        double w1 = 0.4, w2 = 0.3, w3 = 0.3;

        for (int i = 0; i < marks.length; i++) {

            int m1 = marks[i][0];
            int m2 = marks[i][1];
            int m3 = marks[i][2];

            double avg = m1 * w1 + m2 * w2 + m3 * w3;

            String grade = avg >= 90 ? "A" :
                           avg >= 75 ? "B" :
                           avg >= 60 ? "C" : "F";

            int count = (m1 >= 35 ? 1 : 0)
                      + (m2 >= 35 ? 1 : 0)
                      + (m3 >= 35 ? 1 : 0);

            boolean pass = avg >= 40 && count >= 2;

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Weighted Average: " + avg);
            System.out.println("Grade: " + grade);
            System.out.println("Pass: " + pass);
        }

        // Short-circuit example
        int x = 10;

        boolean result = x < 5 && ++x > 5;

        System.out.println("\nShort Circuit Result: " + result);
        System.out.println("Value of x: " + x);
    }
}
