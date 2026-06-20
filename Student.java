public class Student {

    String name;

    int math;
    int science;
    int english;

    int total;

    double average;

    String grade;

    public Student(
            String name,
            int math,
            int science,
            int english,
            int total,
            double average,
            String grade) {

        this.name = name;

        this.math = math;
        this.science = science;
        this.english = english;

        this.total = total;

        this.average = average;

        this.grade = grade;
    }
}