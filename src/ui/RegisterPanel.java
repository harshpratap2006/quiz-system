package ui;

import service.AuthService;
import model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {

    private final AuthService authService = new AuthService();

    public RegisterPanel(MainFrame frame) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Create Account", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 1;
        add(userLabel, gbc);

        JTextField user = new JTextField(18);
        gbc.gridx = 1; gbc.gridy = 1;
        add(user, gbc);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        add(passLabel, gbc);

        JPasswordField pass = new JPasswordField(18);
        gbc.gridx = 1; gbc.gridy = 2;
        add(pass, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back to Login");

        registerBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));

        buttonPanel.add(registerBtn);
        buttonPanel.add(backBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(buttonPanel, gbc);

        // Register action
        registerBtn.addActionListener(e -> {
            try {
                String username = user.getText().trim();
                String password = new String(pass.getPassword());

                // Check duplicate username
                if (authService.isUsernameTaken(username)) {
                    JOptionPane.showMessageDialog(frame,
                            "Username '" + username + "' is already taken. Choose another.",
                            "Duplicate Username", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                boolean ok = authService.register(
                        new User(0, username, password, "USER"));

                if (ok) {
                    JOptionPane.showMessageDialog(frame,
                            "Registration successful! Please login.",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.setPanel(new LoginPanel(frame)); // auto-navigate to login
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Registration failed. Please try again.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame,
                        ex.getMessage(),
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Error: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Back to login
        backBtn.addActionListener(e -> frame.setPanel(new LoginPanel(frame)));
    }
}