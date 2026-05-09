package ui;

import service.AuthService;
import model.User;
import util.Session;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {

    private final AuthService authService = new AuthService(); // created once

    public LoginPanel(MainFrame frame) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Quiz System Login", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 1;
        add(userLabel, gbc);

        JTextField username = new JTextField(18);
        gbc.gridx = 1; gbc.gridy = 1;
        add(username, gbc);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        add(passLabel, gbc);

        JPasswordField password = new JPasswordField(18);
        gbc.gridx = 1; gbc.gridy = 2;
        add(password, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        registerBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));

        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(buttonPanel, gbc);

        // Login action
        loginBtn.addActionListener(e -> {
            try {
                User user = authService.login(
                        username.getText(),
                        new String(password.getPassword())
                );

                if (user != null) {
                    Session.setUser(user);

                    // Role-based routing
                    if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                        frame.setPanel(new AdminPanel(frame));
                    } else {
                        frame.setPanel(new DashboardPanel(frame));
                    }
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid username or password",
                            "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame,
                        ex.getMessage(),
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Connection error. Please check your database.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Register navigation
        registerBtn.addActionListener(e -> {
            frame.setPanel(new RegisterPanel(frame));
        });
    }
}