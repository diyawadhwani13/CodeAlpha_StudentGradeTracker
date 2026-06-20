import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI extends JFrame {

    DefaultTableModel model;

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");

        setSize(1000, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout());

        mainPanel.setBackground(
                new Color(15,23,42));

        // =========================
        // TITLE
        // =========================

        JLabel title =
                new JLabel(
                        "STUDENT GRADE TRACKER",
                        JLabel.CENTER);

        title.setOpaque(true);

        title.setBackground(
                new Color(15,23,42));

        title.setForeground(
                new Color(16,185,129));

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28));

        title.setPreferredSize(
                new Dimension(
                        100,
                        60));

        // =========================
        // FORM PANEL
        // =========================

        JPanel formPanel =
                new JPanel();

        formPanel.setBackground(
                new Color(30,41,59));

        formPanel.setPreferredSize(
                new Dimension(
                        280,
                        500));

        formPanel.setLayout(
                new BoxLayout(
                        formPanel,
                        BoxLayout.Y_AXIS));

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,20,20,20));

        JLabel nameLabel =
                new JLabel(
                        "Student Name");

        nameLabel.setForeground(
                Color.WHITE);

        JTextField nameField =
                new JTextField();

        JLabel mathLabel =
                new JLabel(
                        "Math Marks");

        mathLabel.setForeground(
                Color.WHITE);

        JTextField mathField =
                new JTextField();

        JLabel scienceLabel =
                new JLabel(
                        "Science Marks");

        scienceLabel.setForeground(
                Color.WHITE);

        JTextField scienceField =
                new JTextField();

        JLabel englishLabel =
                new JLabel(
                        "English Marks");

        englishLabel.setForeground(
                Color.WHITE);

        JTextField englishField =
                new JTextField();

        JButton addBtn =
                new JButton(
                        "Add Student");

        addBtn.setBackground(
                new Color(
                        16,
                        185,
                        129));

        addBtn.setForeground(
                Color.WHITE);

        JButton clearBtn =
                new JButton(
                        "Clear All");

        clearBtn.setBackground(
                new Color(
                        220,
                        38,
                        38));

        clearBtn.setForeground(
                Color.WHITE);

        JButton logoutBtn =
                new JButton(
                        "Logout");

        logoutBtn.setBackground(
                new Color(
                        59,
                        130,
                        246));

        logoutBtn.setForeground(
                Color.WHITE);

        formPanel.add(nameLabel);
        formPanel.add(nameField);

        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(mathLabel);
        formPanel.add(mathField);

        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(scienceLabel);
        formPanel.add(scienceField);

        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(englishLabel);
        formPanel.add(englishField);

        formPanel.add(Box.createVerticalStrut(25));

        formPanel.add(addBtn);

        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(clearBtn);

        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(logoutBtn);

        // =========================
        // TABLE
        // =========================

        String[] columns = {
                "Name",
                "Math",
                "Science",
                "English",
                "Total",
                "Average",
                "Grade"
        };

        model =
                new DefaultTableModel(
                        columns,
                        0);

        JTable table =
                new JTable(model);

        table.setRowHeight(30);

        JScrollPane scrollPane =
                new JScrollPane(table);

        // =========================
        // LOAD SAVED DATA
        // =========================

        ArrayList<Student> students =
                StudentFileManager
                        .loadStudents();

        for(Student s : students) {

            model.addRow(
                    new Object[] {
                            s.name,
                            s.math,
                            s.science,
                            s.english,
                            s.total,
                            s.average,
                            s.grade
                    });
        }

        // =========================
        // ADD STUDENT
        // =========================

        addBtn.addActionListener(e -> {

            try {

                String name =
                        nameField.getText();

                int math =
                        Integer.parseInt(
                                mathField.getText());

                int science =
                        Integer.parseInt(
                                scienceField.getText());

                int english =
                        Integer.parseInt(
                                englishField.getText());

                int total =
                        GradeCalculator
                                .calculateTotal(
                                        math,
                                        science,
                                        english);

                double average =
                        GradeCalculator
                                .calculateAverage(
                                        total);

                String grade =
                        GradeCalculator
                                .calculateGrade(
                                        average);

                Student student =
                        new Student(
                                name,
                                math,
                                science,
                                english,
                                total,
                                average,
                                grade);

                StudentFileManager
                        .saveStudent(
                                student);

                model.addRow(
                        new Object[] {
                                name,
                                math,
                                science,
                                english,
                                total,
                                average,
                                grade
                        });

                nameField.setText("");
                mathField.setText("");
                scienceField.setText("");
                englishField.setText("");

            }

            catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter valid marks.");
            }
        });

        // =========================
        // CLEAR ALL
        // =========================

        clearBtn.addActionListener(e -> {

            model.setRowCount(0);

            StudentFileManager
                    .clearFile();
        });

        // =========================
        // LOGOUT
        // =========================

        logoutBtn.addActionListener(e -> {

            dispose();

            new LoginGUI();
        });

        mainPanel.add(
                title,
                BorderLayout.NORTH);

        mainPanel.add(
                formPanel,
                BorderLayout.WEST);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
}