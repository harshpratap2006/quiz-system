package dao;

import model.Quiz;
import java.sql.*;
import java.util.*;

public class QuizDAO {

    public List<Quiz> getAllQuizzes() {
        List<Quiz> list = new ArrayList<>();
        String sql = "SELECT * FROM Quiz";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Quiz(
                        rs.getInt("quiz_id"),
                        rs.getString("title"),
                        rs.getString("difficulty")
                ));
            }

        } catch (Exception e) {
            throw new AppException("Failed to load quizzes: " + e.getMessage(), e);
        }
        return list;
    }

    public boolean addQuiz(Quiz quiz) {
        String sql = "INSERT INTO Quiz(title, difficulty) VALUES(?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, quiz.getTitle());
            ps.setString(2, quiz.getDifficulty());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    quiz.setQuizId(keys.getInt(1));
                }
                return true;
            }

        } catch (Exception e) {
            throw new AppException("Failed to add quiz: " + e.getMessage(), e);
        }
        return false;
    }

    public boolean updateQuiz(Quiz quiz) {
        String sql = "UPDATE Quiz SET title=?, difficulty=? WHERE quiz_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, quiz.getTitle());
            ps.setString(2, quiz.getDifficulty());
            ps.setInt(3, quiz.getQuizId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new AppException("Failed to update quiz: " + e.getMessage(), e);
        }
    }

    public boolean deleteQuiz(int quizId) {
        String sql = "DELETE FROM Quiz WHERE quiz_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new AppException("Failed to delete quiz: " + e.getMessage(), e);
        }
    }
}