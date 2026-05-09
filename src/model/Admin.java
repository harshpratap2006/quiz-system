package model;

public class Admin extends User {

    public Admin(int id, String username, String password) {
        super(id, username, password, "ADMIN");
    }

    // Admin-specific behavior (polymorphism possible)
    public void manageQuiz() {
        System.out.println("Admin managing quizzes...");
    }
}