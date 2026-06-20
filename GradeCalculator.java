public class GradeCalculator {

    public static int calculateTotal(
            int math,
            int science,
            int english) {

        return math + science + english;
    }

    public static double calculateAverage(
            int total) {

        return total / 3.0;
    }

    public static String calculateGrade(
            double average) {

        if (average >= 90)
            return "A+";

        else if (average >= 80)
            return "A";

        else if (average >= 70)
            return "B";

        else if (average >= 60)
            return "C";

        else if (average >= 50)
            return "D";

        else
            return "F";
    }
}