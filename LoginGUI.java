import javax.swing.*;
import java.awt.*;

public class LoginGUI extends JFrame {

    public LoginGUI() {

        setTitle("Student Grade Tracker Login");

        setSize(450, 350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        JPanel panel =
                new JPanel();

        panel.setBackground(
                new Color(15, 23, 42));

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        40,
                        30,
                        40));

        JLabel title =
                new JLabel(
                        "STUDENT GRADE TRACKER");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24));

        title.setForeground(
                new Color(
                        16,
                        185,
                        129));

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JLabel userLabel =
                new JLabel(
                        "Username");

        userLabel.setForeground(
                Color.WHITE);

        JTextField usernameField =
                new JTextField();

        usernameField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        35));

        JLabel passLabel =
                new JLabel(
                        "Password");

        passLabel.setForeground(
                Color.WHITE);

        JPasswordField passwordField =
                new JPasswordField();

        passwordField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        35));

        JButton loginBtn =
                new JButton(
                        "Login");

        loginBtn.setBackground(
                new Color(
                        16,
                        185,
                        129));

        loginBtn.setForeground(
                Color.WHITE);

        loginBtn.setFocusPainted(
                false);

        loginBtn.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        loginBtn.addActionListener(e -> {

            String username =
                    usernameField.getText();

            String password =
                    String.valueOf(
                            passwordField.getPassword());

            if(username.equals("admin")
                    && password.equals("1234")) {

                dispose();

                new StudentGradeTrackerGUI();
            }

            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password");
            }
        });

        panel.add(title);

        panel.add(
                Box.createVerticalStrut(
                        30));

        panel.add(userLabel);

        panel.add(
                Box.createVerticalStrut(
                        5));

        panel.add(usernameField);

        panel.add(
                Box.createVerticalStrut(
                        15));

        panel.add(passLabel);

        panel.add(
                Box.createVerticalStrut(
                        5));

        panel.add(passwordField);

        panel.add(
                Box.createVerticalStrut(
                        25));

        panel.add(loginBtn);

        add(panel);

        setVisible(true);
    }
}