package service;

import dao.UserDAO;
import model.User;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    public User login(String username, String password) {
        validateInput(username, password);
        return userDAO.login(username, password);
    }

    public boolean register(User user) {
        validateInput(user.getUsername(), user.getPassword());
        return userDAO.register(user);
    }

    public boolean isUsernameTaken(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return userDAO.isUsernameTaken(username.trim());
    }

    private void validateInput(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        if (username.trim().length() < 3) {
            throw new IllegalArgumentException("Username must be at least 3 characters");
        }
        if (password.trim().length() < 4) {
            throw new IllegalArgumentException("Password must be at least 4 characters");
        }
    }
}