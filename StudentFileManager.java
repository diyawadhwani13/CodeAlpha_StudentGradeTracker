import java.io.*;
import java.util.ArrayList;

public class StudentFileManager {

    private static final String FILE_NAME =
            "students.txt";

    public static void saveStudent(
            Student student) {

        try {

            FileWriter writer =
                    new FileWriter(
                            FILE_NAME,
                            true);

            writer.write(
                    student.name + ","
                    + student.math + ","
                    + student.science + ","
                    + student.english + ","
                    + student.total + ","
                    + student.average + ","
                    + student.grade
                    + "\n");

            writer.close();
        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students =
                new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    FILE_NAME));

            String line;

            while ((line = reader.readLine())
                    != null) {

                String[] data =
                        line.split(",");

                Student student =
                        new Student(
                                data[0],
                                Integer.parseInt(data[1]),
                                Integer.parseInt(data[2]),
                                Integer.parseInt(data[3]),
                                Integer.parseInt(data[4]),
                                Double.parseDouble(data[5]),
                                data[6]);

                students.add(student);
            }

            reader.close();
        }

        catch (Exception e) {

            return students;
        }

        return students;
    }

    public static void clearFile() {

        try {

            FileWriter writer =
                    new FileWriter(
                            FILE_NAME);

            writer.write("");

            writer.close();
        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }
}
