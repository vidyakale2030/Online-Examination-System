package gui;
import dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Online Examination System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(235, 243, 255));

        JLabel title = new JLabel("STUDENT LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(115, 35, 250, 35);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(65, 110, 100, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(170, 110, 180, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(65, 160, 100, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(170, 160, 180, 30);
        panel.add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(150, 225, 130, 35);
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());

        getRootPane().setDefaultButton(loginButton);

        add(panel);
        setVisible(true);
    }

    private void login() {

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter username and password."
            );

            return;
        }

        UserDAO dao = new UserDAO();

        int userId = dao.login(username, password);

        if (userId != -1) {

            JOptionPane.showMessageDialog(
                    this, "Login successful!"
            );

            dispose();

            new ProfileFrame(userId);

        } else {

            JOptionPane.showMessageDialog(
                    this, "Invalid username or password!"
            );
        }
    }
}

