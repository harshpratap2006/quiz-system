package dao;

import model.Question;
import java.sql.*;
import java.util.*;

public class QuestionDAO {

    public List<Question> getQuestionsByQuiz(int quizId) {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM Questions WHERE quiz_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String[] options = {
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4")
                };

                list.add(new Question(
                        rs.getInt("question_id"),
                        quizId,
                        rs.getString("question_text"),
                        options,
                        rs.getInt("correct_option")
                ));
            }

        } catch (Exception e) {
            throw new AppException("Failed to load questions: " + e.getMessage(), e);
        }

        return list;
    }

    public boolean addQuestion(Question q) {
        String sql = "INSERT INTO Questions(quiz_id, question_text, option1, option2, option3, option4, correct_option) VALUES(?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, q.getQuizId());
            ps.setString(2, q.getQuestionText());
            ps.setString(3, q.getOptions()[0]);
            ps.setString(4, q.getOptions()[1]);
            ps.setString(5, q.getOptions()[2]);
            ps.setString(6, q.getOptions()[3]);
            ps.setInt(7, q.getCorrectOption());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new AppException("Failed to add question: " + e.getMessage(), e);
        }
    }

    public boolean deleteQuestionsByQuiz(int quizId) {
        String sql = "DELETE FROM Questions WHERE quiz_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            return ps.executeUpdate() >= 0;

        } catch (Exception e) {
            throw new AppException("Failed to delete questions: " + e.getMessage(), e);
        }
    }
}