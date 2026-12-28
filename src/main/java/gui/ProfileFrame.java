package gui;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class ProfileFrame extends JFrame {

    private int userId;

    private JTextField nameField;
    private JPasswordField passwordField;

    private UserDAO dao = new UserDAO();

    public ProfileFrame(int userId) {

        this.userId = userId;

        setTitle("Student Profile");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(235, 243, 255));

        JLabel heading = new JLabel("UPDATE PROFILE");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setBounds(115, 30, 250, 35);
        panel.add(heading);

        JLabel nameLabel = new JLabel("Display Name:");
        nameLabel.setBounds(55, 105, 110, 25);
        panel.add(nameLabel);

        nameField = new JTextField(
                dao.getDisplayName(userId)
        );

        nameField.setBounds(175, 105, 190, 30);
        panel.add(nameField);

        JLabel passwordLabel = new JLabel("New Password:");
        passwordLabel.setBounds(55, 155, 110, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(175, 155, 190, 30);
        panel.add(passwordField);

        JLabel note = new JLabel("Leave password empty to keep current password.");
        note.setFont(new Font("Arial", Font.PLAIN, 11));
        note.setBounds(55, 190, 330, 20);
        panel.add(note);

        JButton updateButton = new JButton("SAVE PROFILE");
        updateButton.setBounds(65, 235, 140, 35);
        panel.add(updateButton);

        JButton startButton = new JButton("START EXAM");
        startButton.setBounds(220, 235, 140, 35);
        panel.add(startButton);

        updateButton.addActionListener(e -> updateProfile());

        startButton.addActionListener(e -> startExam());

        add(panel);
        setVisible(true);
    }

    private void updateProfile() {

        String name = nameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Display name cannot be empty!"
            );

            return;
        }

        if (!password.isEmpty() && password.length() < 6) {

            JOptionPane.showMessageDialog(
                    this, "Password must contain at least 6 characters!"
            );

            return;
        }

        boolean updated =
                dao.updateProfile(userId, name, password);

        if (updated) {

            passwordField.setText("");

            JOptionPane.showMessageDialog(
                    this, "Profile updated successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this, "Profile update failed!"
            );
        }
    }

    private void startExam() {

        if (nameField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter your display name."
            );

            return;
        }

        dispose();

        new ExamFrame(userId);
    }
}
